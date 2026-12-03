package defpackage;

import android.content.SharedPreferences;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
public final class gw3 implements Runnable {
    public final byte a;
    public Object b;

    public gw3() {
        this.a = (byte) 27;
    }

    private final void a() {
        boolean z;
        File file;
        int i;
        String str;
        int i2;
        String str2;
        int i3;
        int i4;
        long j;
        boolean z2;
        boolean z3;
        MediaController z4 = MediaController.z();
        rs6 rs6Var = (rs6) this.b;
        u87 u87Var = rs6Var.a;
        pkc pkcVar = rs6Var.b;
        if (u87Var != null && pkcVar != null) {
            String str3 = pkcVar.o;
            long j2 = pkcVar.p;
            long j3 = pkcVar.a;
            long j4 = pkcVar.c;
            long j5 = pkcVar.b;
            int i5 = pkcVar.k;
            int i6 = pkcVar.l;
            int i7 = pkcVar.g;
            int i8 = pkcVar.h;
            int i9 = pkcVar.i;
            int i10 = pkcVar.n;
            int i11 = pkcVar.m;
            int i12 = pkcVar.j;
            if (!vh3.B(u87.B0(u87Var.k)) && !pkcVar.U) {
                z = false;
            } else {
                z = true;
            }
            File file2 = new File(u87Var.k.attachPath);
            if (file2.exists()) {
                file2.delete();
            }
            if (e21.a) {
                file = file2;
                StringBuilder sb = new StringBuilder("begin convert ");
                sb.append(str3);
                sb.append(" startTime = ");
                sb.append(j3);
                sb.append(" avatarStartTime = ");
                sb.append(j4);
                sb.append(" endTime ");
                sb.append(j5);
                sb.append(" rWidth = ");
                sb.append(i5);
                sb.append(" rHeight = ");
                sb.append(i6);
                sb.append(" rotation = ");
                sb.append(i7);
                sb.append(" oWidth = ");
                sb.append(i8);
                sb.append(" oHeight = ");
                sb.append(i9);
                sb.append(" framerate = ");
                sb.append(i10);
                sb.append(" bitrate = ");
                i = i11;
                sb.append(i);
                str = str3;
                sb.append(" originalBitrate = ");
                i2 = i12;
                sb.append(i2);
                ve4.b(sb.toString());
            } else {
                file = file2;
                i = i11;
                str = str3;
                i2 = i12;
            }
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            int i13 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
            if (i13 > 0 && j5 > 0) {
                j = j5 - j3;
                i3 = i2;
                i4 = i;
            } else {
                i3 = i2;
                if (j5 > 0) {
                    i4 = i;
                    j = j5;
                } else {
                    i4 = i;
                    long j6 = pkcVar.v;
                    if (i13 > 0) {
                        j6 -= j3;
                    }
                    j = j6;
                }
            }
            if (i10 == 0) {
                i10 = 25;
            } else if (i10 > 59) {
                i10 = 59;
            }
            if (i7 == 90 || i7 == 270) {
                i6 = i5;
                i5 = i6;
            }
            if (!pkcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
                i10 = 30;
            }
            if (j4 == -1 && pkcVar.H == null && pkcVar.G == null && pkcVar.B == null && pkcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !pkcVar.s && j3 == -1 && pkcVar.a0.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
            long currentTimeMillis = System.currentTimeMillis();
            File file3 = file;
            y70 y70Var = new y70(z4, pkcVar, file3, rs6Var);
            pkcVar.W = true;
            MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
            MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str2, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, y70Var, pkcVar);
            of.soundInfos.addAll(pkcVar.a0);
            boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
            boolean z5 = pkcVar.V;
            if (!z5) {
                synchronized (z4.b) {
                    z5 = pkcVar.V;
                }
            }
            if (e21.a) {
                ve4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z5);
            }
            sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
            long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
            boolean z6 = z5;
            long length = file3.length();
            if (!convertVideo && !z6) {
                z3 = false;
            } else {
                z3 = true;
            }
            pkc pkcVar2 = rs6Var.b;
            boolean z7 = pkcVar2.W;
            if (z7) {
                pkcVar2.W = false;
            }
            pl.e3(new or6(z4, z3, true, rs6Var, file3, 1.0f, lastFrameTimestamp, z7, length));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw3.run():void");
    }

    public gw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

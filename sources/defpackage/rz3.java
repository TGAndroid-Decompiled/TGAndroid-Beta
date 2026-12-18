package defpackage;

import android.content.SharedPreferences;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
public final class rz3 implements Runnable {
    public final byte a;
    public Object b;

    public rz3() {
        this.a = (byte) 26;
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
        MediaController x = MediaController.x();
        u07 u07Var = (u07) this.b;
        ug7 ug7Var = u07Var.a;
        byc bycVar = u07Var.b;
        if (ug7Var != null && bycVar != null) {
            String str3 = bycVar.o;
            long j2 = bycVar.p;
            long j3 = bycVar.a;
            long j4 = bycVar.c;
            long j5 = bycVar.b;
            int i5 = bycVar.k;
            int i6 = bycVar.l;
            int i7 = bycVar.g;
            int i8 = bycVar.h;
            int i9 = bycVar.i;
            int i10 = bycVar.n;
            int i11 = bycVar.m;
            int i12 = bycVar.j;
            if (!gl3.B(ug7.B0(ug7Var.k)) && !bycVar.V) {
                z = false;
            } else {
                z = true;
            }
            File file2 = new File(ug7Var.k.attachPath);
            if (file2.exists()) {
                file2.delete();
            }
            if (g31.a) {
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
                pj4.b(sb.toString());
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
                    long j6 = bycVar.w;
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
            if (!bycVar.Z && i10 > 40 && Math.min(i6, i5) <= 480) {
                i10 = 30;
            }
            if (j4 == -1 && bycVar.I == null && bycVar.H == null && bycVar.C == null && bycVar.B == null && i5 == i8 && i6 == i9 && i7 == 0 && !bycVar.s && j3 == -1 && bycVar.b0.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
            long currentTimeMillis = System.currentTimeMillis();
            File file3 = file;
            u80 u80Var = new u80(x, bycVar, file3, u07Var);
            bycVar.X = true;
            MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
            MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str2, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, u80Var, bycVar);
            of.soundInfos.addAll(bycVar.b0);
            boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
            boolean z4 = bycVar.W;
            if (!z4) {
                synchronized (x.b) {
                    z4 = bycVar.W;
                }
            }
            if (g31.a) {
                pj4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
            }
            sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
            long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
            boolean z5 = z4;
            long length = file3.length();
            if (!convertVideo && !z5) {
                z3 = false;
            } else {
                z3 = true;
            }
            byc bycVar2 = u07Var.b;
            boolean z6 = bycVar2.X;
            if (z6) {
                bycVar2.X = false;
            }
            cm.f3(new yz6(x, z3, true, u07Var, file3, 1.0f, lastFrameTimestamp, z6, length));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rz3.run():void");
    }

    public rz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

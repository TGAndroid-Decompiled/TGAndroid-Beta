package defpackage;

import android.content.SharedPreferences;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
public final class fw3 implements Runnable {
    public final byte a;
    public Object b;

    public fw3() {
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
        MediaController y = MediaController.y();
        ps6 ps6Var = (ps6) this.b;
        s87 s87Var = ps6Var.a;
        okc okcVar = ps6Var.b;
        if (s87Var != null && okcVar != null) {
            String str3 = okcVar.o;
            long j2 = okcVar.p;
            long j3 = okcVar.a;
            long j4 = okcVar.c;
            long j5 = okcVar.b;
            int i5 = okcVar.k;
            int i6 = okcVar.l;
            int i7 = okcVar.g;
            int i8 = okcVar.h;
            int i9 = okcVar.i;
            int i10 = okcVar.n;
            int i11 = okcVar.m;
            int i12 = okcVar.j;
            if (!uh3.B(s87.B0(s87Var.k)) && !okcVar.U) {
                z = false;
            } else {
                z = true;
            }
            File file2 = new File(s87Var.k.attachPath);
            if (file2.exists()) {
                file2.delete();
            }
            if (d21.a) {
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
                ue4.b(sb.toString());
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
                    long j6 = okcVar.v;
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
            if (!okcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
                i10 = 30;
            }
            if (j4 == -1 && okcVar.H == null && okcVar.G == null && okcVar.B == null && okcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !okcVar.s && j3 == -1 && okcVar.a0.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
            long currentTimeMillis = System.currentTimeMillis();
            File file3 = file;
            x70 x70Var = new x70(y, okcVar, file3, ps6Var);
            okcVar.W = true;
            MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
            MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str2, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, x70Var, okcVar);
            of.soundInfos.addAll(okcVar.a0);
            boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
            boolean z4 = okcVar.V;
            if (!z4) {
                synchronized (y.b) {
                    z4 = okcVar.V;
                }
            }
            if (d21.a) {
                ue4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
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
            okc okcVar2 = ps6Var.b;
            boolean z6 = okcVar2.W;
            if (z6) {
                okcVar2.W = false;
            }
            ol.d3(new mr6(y, z3, true, ps6Var, file3, 1.0f, lastFrameTimestamp, z6, length));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw3.run():void");
    }

    public fw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

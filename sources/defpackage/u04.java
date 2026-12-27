package defpackage;

import android.content.SharedPreferences;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
public final class u04 implements Runnable {
    public final byte a;
    public Object b;

    public u04() {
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
        y17 y17Var = (y17) this.b;
        vh7 vh7Var = y17Var.a;
        sje sjeVar = y17Var.b;
        if (vh7Var != null && sjeVar != null) {
            String str3 = sjeVar.o;
            long j2 = sjeVar.p;
            long j3 = sjeVar.a;
            long j4 = sjeVar.c;
            long j5 = sjeVar.b;
            int i5 = sjeVar.k;
            int i6 = sjeVar.l;
            int i7 = sjeVar.g;
            int i8 = sjeVar.h;
            int i9 = sjeVar.i;
            int i10 = sjeVar.n;
            int i11 = sjeVar.m;
            int i12 = sjeVar.j;
            if (!dm3.B(vh7.E0(vh7Var.k)) && !sjeVar.V) {
                z = false;
            } else {
                z = true;
            }
            File file2 = new File(vh7Var.k.attachPath);
            if (file2.exists()) {
                file2.delete();
            }
            if (a41.a) {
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
                mk4.b(sb.toString());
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
                    long j6 = sjeVar.w;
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
            if (!sjeVar.Z && i10 > 40 && Math.min(i6, i5) <= 480) {
                i10 = 30;
            }
            if (j4 == -1 && sjeVar.I == null && sjeVar.H == null && sjeVar.C == null && sjeVar.B == null && i5 == i8 && i6 == i9 && i7 == 0 && !sjeVar.s && j3 == -1 && sjeVar.b0.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
            long currentTimeMillis = System.currentTimeMillis();
            File file3 = file;
            s90 s90Var = new s90(x, sjeVar, file3, y17Var);
            sjeVar.X = true;
            MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
            MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str2, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, s90Var, sjeVar);
            of.soundInfos.addAll(sjeVar.b0);
            boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
            boolean z4 = sjeVar.W;
            if (!z4) {
                synchronized (x.b) {
                    z4 = sjeVar.W;
                }
            }
            if (a41.a) {
                mk4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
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
            sje sjeVar2 = y17Var.b;
            boolean z6 = sjeVar2.X;
            if (z6) {
                sjeVar2.X = false;
            }
            an.h3(new c17(x, z3, true, y17Var, file3, 1.0f, lastFrameTimestamp, z6, length));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u04.run():void");
    }

    public u04(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

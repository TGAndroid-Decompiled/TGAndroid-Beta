package defpackage;

import android.content.SharedPreferences;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
public final class qw3 implements Runnable {
    public final byte a;
    public Object b;

    public qw3() {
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
        mu6 mu6Var = (mu6) this.b;
        pa7 pa7Var = mu6Var.a;
        gnc gncVar = mu6Var.b;
        if (pa7Var != null && gncVar != null) {
            String str3 = gncVar.o;
            long j2 = gncVar.p;
            long j3 = gncVar.a;
            long j4 = gncVar.c;
            long j5 = gncVar.b;
            int i5 = gncVar.k;
            int i6 = gncVar.l;
            int i7 = gncVar.g;
            int i8 = gncVar.h;
            int i9 = gncVar.i;
            int i10 = gncVar.n;
            int i11 = gncVar.m;
            int i12 = gncVar.j;
            if (!gi3.B(pa7.B0(pa7Var.k)) && !gncVar.U) {
                z = false;
            } else {
                z = true;
            }
            File file2 = new File(pa7Var.k.attachPath);
            if (file2.exists()) {
                file2.delete();
            }
            if (o21.a) {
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
                mf4.b(sb.toString());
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
                    long j6 = gncVar.v;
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
            if (!gncVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
                i10 = 30;
            }
            if (j4 == -1 && gncVar.H == null && gncVar.G == null && gncVar.B == null && gncVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !gncVar.s && j3 == -1 && gncVar.a0.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
            long currentTimeMillis = System.currentTimeMillis();
            File file3 = file;
            i80 i80Var = new i80(z4, gncVar, file3, mu6Var);
            gncVar.W = true;
            MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
            MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str2, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, i80Var, gncVar);
            of.soundInfos.addAll(gncVar.a0);
            boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
            boolean z5 = gncVar.V;
            if (!z5) {
                synchronized (z4.b) {
                    z5 = gncVar.V;
                }
            }
            if (o21.a) {
                mf4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z5);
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
            gnc gncVar2 = mu6Var.b;
            boolean z7 = gncVar2.W;
            if (z7) {
                gncVar2.W = false;
            }
            bm.f3(new jt6(z4, z3, true, mu6Var, file3, 1.0f, lastFrameTimestamp, z7, length));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qw3.run():void");
    }

    public qw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

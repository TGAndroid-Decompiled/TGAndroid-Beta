package defpackage;

import android.content.SharedPreferences;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
public final class lv3 implements Runnable {
    public final byte a;
    public Object b;

    public lv3() {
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
        wr6 wr6Var = (wr6) this.b;
        z77 z77Var = wr6Var.a;
        vjc vjcVar = wr6Var.b;
        if (z77Var != null && vjcVar != null) {
            String str3 = vjcVar.o;
            long j2 = vjcVar.p;
            long j3 = vjcVar.a;
            long j4 = vjcVar.c;
            long j5 = vjcVar.b;
            int i5 = vjcVar.k;
            int i6 = vjcVar.l;
            int i7 = vjcVar.g;
            int i8 = vjcVar.h;
            int i9 = vjcVar.i;
            int i10 = vjcVar.n;
            int i11 = vjcVar.m;
            int i12 = vjcVar.j;
            if (!bh3.B(z77.B0(z77Var.k)) && !vjcVar.U) {
                z = false;
            } else {
                z = true;
            }
            File file2 = new File(z77Var.k.attachPath);
            if (file2.exists()) {
                file2.delete();
            }
            if (r11.a) {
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
                zd4.b(sb.toString());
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
                    long j6 = vjcVar.v;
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
            if (!vjcVar.Y && i10 > 40 && Math.min(i6, i5) <= 480) {
                i10 = 30;
            }
            if (j4 == -1 && vjcVar.H == null && vjcVar.G == null && vjcVar.B == null && vjcVar.A == null && i5 == i8 && i6 == i9 && i7 == 0 && !vjcVar.s && j3 == -1 && vjcVar.a0.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
            long currentTimeMillis = System.currentTimeMillis();
            File file3 = file;
            k70 k70Var = new k70(z4, vjcVar, file3, wr6Var);
            vjcVar.W = true;
            MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
            MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str2, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, k70Var, vjcVar);
            of.soundInfos.addAll(vjcVar.a0);
            boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
            boolean z5 = vjcVar.V;
            if (!z5) {
                synchronized (z4.b) {
                    z5 = vjcVar.V;
                }
            }
            if (r11.a) {
                zd4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z5);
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
            vjc vjcVar2 = wr6Var.b;
            boolean z7 = vjcVar2.W;
            if (z7) {
                vjcVar2.W = false;
            }
            gl.d3(new tq6(z4, z3, true, wr6Var, file3, 1.0f, lastFrameTimestamp, z7, length));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv3.run():void");
    }

    public lv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}

package defpackage;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
public final class ac3 implements wk2 {
    public final Context a;
    public final boolean b;

    public ac3(t41 t41Var) {
        this.a = (Context) t41Var.c;
        this.b = t41Var.b;
    }

    public static b94 a(qq4 qq4Var, String str) {
        return b94.c(new IllegalArgumentException(str), 4003, new k44(qq4Var.toString(), (String) null, rj7.m(qq4Var.t), false));
    }

    public static b94 c(qq4 qq4Var, boolean z) {
        String str;
        jm2 jm2Var = qq4Var.L;
        if (z && jm2.h(jm2Var)) {
            str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + jm2Var;
        } else {
            str = "No MIME type is supported by both encoder and muxer.";
        }
        return b94.c(new IllegalArgumentException(str), 4003, new k44(qq4Var.toString(), (String) null, z, false));
    }

    public static vr5 e(vr5 vr5Var, yb3 yb3Var) {
        ArrayList arrayList = new ArrayList(vr5Var.size());
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < vr5Var.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) vr5Var.get(i2);
            int a = yb3Var.a(mediaCodecInfo);
            if (a != Integer.MAX_VALUE) {
                if (a < i) {
                    arrayList.clear();
                    arrayList.add(mediaCodecInfo);
                    i = a;
                } else if (a == i) {
                    arrayList.add(mediaCodecInfo);
                }
            }
        }
        return vr5.q(arrayList);
    }

    @Override
    public final gb3 b(qq4 qq4Var, LogSessionId logSessionId) {
        uh2 uh2Var;
        if (qq4Var.k == -1) {
            pq4 a = qq4Var.a();
            a.i = 131072;
            qq4Var = new qq4(a);
        }
        String str = qq4Var.t;
        if (str != null) {
            MediaFormat d = re.d(qq4Var);
            vr5 e = x44.e(str);
            if (!e.isEmpty()) {
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e.get(0);
                int i = qq4Var.P;
                if (e.isEmpty()) {
                    uh2Var = null;
                } else {
                    ArrayList arrayList = new ArrayList(e.size());
                    int i2 = Integer.MAX_VALUE;
                    for (int i3 = 0; i3 < e.size(); i3++) {
                        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) e.get(i3);
                        int abs = Math.abs(x44.c(mediaCodecInfo2, str, i) - i);
                        if (abs != Integer.MAX_VALUE) {
                            if (abs < i2) {
                                arrayList.clear();
                                arrayList.add(mediaCodecInfo2);
                                i2 = abs;
                            } else if (abs == i2) {
                                arrayList.add(mediaCodecInfo2);
                            }
                        }
                    }
                    MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) vr5.q(arrayList).get(0);
                    int c = x44.c(mediaCodecInfo3, str, i);
                    pq4 a2 = qq4Var.a();
                    a2.O = c;
                    uh2Var = new uh2(mediaCodecInfo3, new qq4(a2), false, (byte) 26);
                }
                if (uh2Var != null) {
                    mediaCodecInfo = (MediaCodecInfo) uh2Var.b;
                    qq4Var = (qq4) uh2Var.c;
                    d = re.d(qq4Var);
                }
                qq4 qq4Var2 = qq4Var;
                MediaFormat mediaFormat = d;
                if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
                    rz.B(mediaFormat, logSessionId);
                }
                return new gb3(this.a, qq4Var2, mediaFormat, mediaCodecInfo.getName(), false, null);
            }
            throw a(qq4Var, "No audio media codec found");
        }
        throw c(qq4Var, false);
    }

    @Override
    public final boolean d() {
        dmf dmfVar = dmf.e;
        return !dmfVar.equals(dmfVar);
    }

    @Override
    public final boolean f() {
        return !true;
    }

    @Override
    public final gb3 g(qq4 qq4Var, LogSessionId logSessionId) {
        boolean z;
        boolean z2;
        boolean z3;
        vr5 g;
        int i;
        String k;
        int i2;
        int i3;
        boolean z4;
        vr5 q;
        qq4 qq4Var2 = qq4Var;
        if (qq4Var2.F == -1.0f || (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse"))) {
            pq4 a = qq4Var2.a();
            a.a(30.0f);
            qq4Var2 = new qq4(a);
        }
        final int i4 = qq4Var2.B;
        final int i5 = qq4Var2.A;
        final String str = qq4Var2.t;
        jm2 jm2Var = qq4Var2.L;
        if (str != null) {
            if (i5 != -1) {
                z = true;
            } else {
                z = false;
            }
            a7i.f(z);
            if (i4 != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            a7i.f(z2);
            if (qq4Var2.G == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            a7i.f(z3);
            int i6 = qq4Var2.i;
            vr5 e = x44.e(str);
            xo8 xo8Var = new xo8() {
                @Override
                public final boolean apply(Object obj) {
                    boolean z5;
                    MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                    xt xtVar = x44.a;
                    int i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 29) {
                        return re.o(mediaCodecInfo);
                    }
                    if (i7 >= 29) {
                        z5 = re.q(mediaCodecInfo);
                    } else {
                        if (!rj7.i(str)) {
                            String c = r1h.c(mediaCodecInfo.getName());
                            if (c.startsWith("arc.") || (!c.startsWith("omx.google.") && !c.startsWith("omx.ffmpeg.") && ((!c.startsWith("omx.sec.") || !c.contains(".sw.")) && !c.equals("omx.qcom.video.decoder.hevcswvdec") && !c.startsWith("c2.android.") && !c.startsWith("c2.google.") && (c.startsWith("omx.") || c.startsWith("c2."))))) {
                                z5 = false;
                            }
                        }
                        z5 = true;
                    }
                    return !z5;
                }
            };
            e.getClass();
            dy5 dy5Var = new dy5(e, xo8Var);
            if (dy5Var instanceof Collection) {
                g = vr5.q((Collection) dy5Var);
            } else {
                ey5 ey5Var = (ey5) dy5Var.iterator();
                if (!ey5Var.hasNext()) {
                    g = wd9.e;
                } else {
                    Object next = ey5Var.next();
                    if (!ey5Var.hasNext()) {
                        g = vr5.u(next);
                    } else {
                        ?? pr5Var = new pr5(4);
                        pr5Var.c(next);
                        while (ey5Var.hasNext()) {
                            pr5Var.c(ey5Var.next());
                        }
                        g = pr5Var.g();
                    }
                }
            }
            if (!g.isEmpty()) {
                e = g;
            }
            zb3 zb3Var = null;
            if (!e.isEmpty()) {
                if (Build.VERSION.SDK_INT >= 33 && jm2.h(jm2Var)) {
                    q = e(e, new y72(str, jm2Var, (byte) 22));
                } else {
                    q = vr5.q(e);
                }
                if (!q.isEmpty()) {
                    final boolean z5 = this.b;
                    vr5 e2 = e(q, new yb3() {
                        @Override
                        public final int a(MediaCodecInfo mediaCodecInfo) {
                            String str2 = str;
                            int i7 = i5;
                            int i8 = i4;
                            Size g2 = x44.g(mediaCodecInfo, str2, i7, i8);
                            if (g2 != null) {
                                if (z5) {
                                    return Math.abs((i7 * i8) - (g2.getHeight() * g2.getWidth()));
                                } else if (g2.getWidth() == i7 && g2.getHeight() == i8) {
                                    return 0;
                                } else {
                                    return Integer.MAX_VALUE;
                                }
                            }
                            return Integer.MAX_VALUE;
                        }
                    });
                    if (!e2.isEmpty()) {
                        Size g2 = x44.g((MediaCodecInfo) e2.get(0), str, i5, i4);
                        g2.getClass();
                        int width = g2.getWidth();
                        int height = g2.getHeight();
                        pq4 a2 = qq4Var2.a();
                        a2.z = width;
                        a2.A = height;
                        qq4 qq4Var3 = new qq4(a2);
                        if (i6 != -1) {
                            log.b("DefaultEncoderFactory", "Using bitrate from requested Format");
                        } else {
                            log.b("DefaultEncoderFactory", "Using Kush Gauge bitrate");
                            i6 = (int) (width * height * qq4Var2.F * 0.07d * 2.0d);
                        }
                        pq4 a3 = qq4Var3.a();
                        vr5 e3 = e(e2, new qi(str, i6, (byte) 7));
                        if (!e3.isEmpty()) {
                            vr5 e4 = e(e3, new wb3(str, (byte) 0));
                            if (!e4.isEmpty()) {
                                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e4.get(0);
                                MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                                videoCapabilities.getClass();
                                int intValue = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i6)).intValue();
                                a3.i = intValue;
                                zb3Var = new zb3(mediaCodecInfo, new qq4(a3), new dmf(intValue, -1, -1, -1));
                            }
                        }
                    }
                }
            }
            if (zb3Var != null) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) zb3Var.b;
                qq4 qq4Var4 = (qq4) zb3Var.c;
                dmf dmfVar = zb3Var.r;
                String str2 = qq4Var4.t;
                str2.getClass();
                MediaFormat d = re.d(qq4Var4);
                d.setInteger("bitrate-mode", 1);
                d.setInteger("frame-rate", Math.round(qq4Var4.F));
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 24 && jm2.h(jm2Var)) {
                    jm2Var.getClass();
                    d.setInteger("profile", ((Integer) x44.d(jm2Var.c, str2).get(0)).intValue());
                }
                if (str2.equals("video/avc")) {
                    int i8 = 8;
                    if (i7 >= 29) {
                        if (jm2Var != null) {
                            wd9 d2 = x44.d(jm2Var.c, "video/avc");
                            if (!d2.isEmpty()) {
                                i8 = ((Integer) d2.get(0)).intValue();
                            }
                        }
                        int b = x44.b(mediaCodecInfo2, "video/avc", i8);
                        if (b != -1) {
                            d.setInteger("profile", i8);
                            if (!d.containsKey("level")) {
                                d.setInteger("level", b);
                            }
                        }
                    } else {
                        if (i7 >= 26) {
                            if (i7 == 27) {
                                String str3 = Build.DEVICE;
                                if (str3.equals("ASUS_X00T_3") || str3.equals("TC77")) {
                                    i3 = 24;
                                    i2 = 1;
                                }
                            }
                            int b2 = x44.b(mediaCodecInfo2, "video/avc", 8);
                            if (b2 != -1) {
                                d.setInteger("profile", 8);
                                if (!d.containsKey("level")) {
                                    d.setInteger("level", b2);
                                }
                                d.setInteger("latency", 1);
                            }
                        } else {
                            i2 = 1;
                            i3 = 24;
                        }
                        if (i7 >= i3) {
                            int b3 = x44.b(mediaCodecInfo2, "video/avc", i2);
                            if (b3 != -1) {
                                z4 = i2;
                            } else {
                                z4 = 0;
                            }
                            a7i.q(z4);
                            d.setInteger("profile", i2);
                            if (!d.containsKey("level")) {
                                d.setInteger("level", b3);
                            }
                        }
                    }
                }
                if (i7 >= 31 && jm2.h(jm2Var)) {
                    if (i7 >= 33 && vr5.q(h1i.a(mediaCodecInfo2.getCapabilitiesForType(str2).colorFormats)).contains(2130750114)) {
                        d.setInteger("color-format", 2130750114);
                    } else {
                        throw a(qq4Var2, "Encoding HDR is not supported on this device.");
                    }
                } else {
                    d.setInteger("color-format", 2130708361);
                }
                if (i7 >= 25) {
                    d.setFloat("i-frame-interval", 1.0f);
                    i = 1;
                } else {
                    i = 1;
                    d.setInteger("i-frame-interval", 1);
                }
                if (i7 >= 25) {
                    d.setInteger("priority", i);
                    if (i7 == 26) {
                        d.setInteger("operating-rate", 30);
                    } else {
                        if (i7 >= 31 && i7 <= 34) {
                            String str4 = Build.SOC_MODEL;
                            if (str4.equals("SM8550") || str4.equals("SM7450") || str4.equals("SM6450") || str4.equals("SC9863A") || str4.equals("T612") || str4.equals("T606") || str4.equals("T603")) {
                                d.setInteger("operating-rate", 1000);
                            }
                        }
                        d.setInteger("operating-rate", Integer.MAX_VALUE);
                    }
                }
                if (i7 >= 35) {
                    d.setInteger("importance", 2000);
                    if (logSessionId != null) {
                        rz.B(d, logSessionId);
                    }
                }
                int i9 = dmfVar.b;
                if (i7 >= 29 && i9 != -1) {
                    d.setInteger("max-bframes", i9);
                }
                int i10 = dmfVar.c;
                int i11 = dmfVar.d;
                if (i7 >= 29 && i10 >= 0) {
                    if (i11 > 0) {
                        Locale locale = Locale.ROOT;
                        k = c50.h(i10, i11, "android.generic.", "+");
                    } else {
                        Locale locale2 = Locale.ROOT;
                        k = loa.k(i10, "android.generic.");
                    }
                    d.setString("ts-schema", k);
                }
                return new gb3(this.a, qq4Var4, d, mediaCodecInfo2.getName(), false, null);
            }
            throw a(qq4Var2, "The requested video encoding format is not supported.");
        }
        throw c(qq4Var2, true);
    }
}

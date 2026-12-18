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
public final class pf3 implements do2 {
    public final Context a;
    public final boolean b;

    public pf3(n51 n51Var) {
        this.a = (Context) n51Var.c;
        this.b = n51Var.b;
    }

    public static td4 e(ew4 ew4Var, String str) {
        return td4.c(new IllegalArgumentException(str), 4003, new w84(ew4Var.toString(), (String) null, ns7.m(ew4Var.t), false));
    }

    public static td4 f(ew4 ew4Var, boolean z) {
        String str;
        rp2 rp2Var = ew4Var.L;
        if (z && rp2.h(rp2Var)) {
            str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + rp2Var;
        } else {
            str = "No MIME type is supported by both encoder and muxer.";
        }
        return td4.c(new IllegalArgumentException(str), 4003, new w84(ew4Var.toString(), (String) null, z, false));
    }

    public static uz5 g(uz5 uz5Var, nf3 nf3Var) {
        ArrayList arrayList = new ArrayList(uz5Var.size());
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < uz5Var.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) uz5Var.get(i2);
            int a = nf3Var.a(mediaCodecInfo);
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
        return uz5.q(arrayList);
    }

    @Override
    public final we3 a(ew4 ew4Var, LogSessionId logSessionId) {
        o97 o97Var;
        if (ew4Var.k == -1) {
            dw4 a = ew4Var.a();
            a.i = 131072;
            ew4Var = new ew4(a);
        }
        String str = ew4Var.t;
        if (str != null) {
            MediaFormat d = ud.d(ew4Var);
            uz5 e = j94.e(str);
            if (!e.isEmpty()) {
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e.get(0);
                int i = ew4Var.P;
                if (e.isEmpty()) {
                    o97Var = null;
                } else {
                    ArrayList arrayList = new ArrayList(e.size());
                    int i2 = Integer.MAX_VALUE;
                    for (int i3 = 0; i3 < e.size(); i3++) {
                        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) e.get(i3);
                        int abs = Math.abs(j94.c(mediaCodecInfo2, str, i) - i);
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
                    MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) uz5.q(arrayList).get(0);
                    int c = j94.c(mediaCodecInfo3, str, i);
                    dw4 a2 = ew4Var.a();
                    a2.O = c;
                    o97Var = new o97(mediaCodecInfo3, new ew4(a2), false);
                }
                if (o97Var != null) {
                    mediaCodecInfo = (MediaCodecInfo) o97Var.a;
                    ew4Var = (ew4) o97Var.b;
                    d = ud.d(ew4Var);
                }
                ew4 ew4Var2 = ew4Var;
                MediaFormat mediaFormat = d;
                if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
                    kz.B(mediaFormat, logSessionId);
                }
                return new we3(this.a, ew4Var2, mediaFormat, mediaCodecInfo.getName(), false, null);
            }
            throw e(ew4Var, "No audio media codec found");
        }
        throw f(ew4Var, false);
    }

    @Override
    public final boolean b() {
        dyc dycVar = dyc.e;
        return !dycVar.equals(dycVar);
    }

    @Override
    public final boolean c() {
        return !true;
    }

    @Override
    public final we3 d(ew4 ew4Var, LogSessionId logSessionId) {
        boolean z;
        boolean z2;
        boolean z3;
        uz5 g;
        int i;
        String l;
        int i2;
        int i3;
        boolean z4;
        uz5 q;
        ew4 ew4Var2 = ew4Var;
        if (ew4Var2.F == -1.0f || (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse"))) {
            dw4 a = ew4Var2.a();
            a.a(30.0f);
            ew4Var2 = new ew4(a);
        }
        final int i4 = ew4Var2.B;
        final int i5 = ew4Var2.A;
        final String str = ew4Var2.t;
        rp2 rp2Var = ew4Var2.L;
        if (str != null) {
            if (i5 != -1) {
                z = true;
            } else {
                z = false;
            }
            nif.f(z);
            if (i4 != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            nif.f(z2);
            if (ew4Var2.G == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            nif.f(z3);
            int i6 = ew4Var2.i;
            uz5 e = j94.e(str);
            dz8 dz8Var = new dz8() {
                @Override
                public final boolean apply(Object obj) {
                    boolean z5;
                    MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                    mt mtVar = j94.a;
                    int i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 29) {
                        return ud.o(mediaCodecInfo);
                    }
                    if (i7 >= 29) {
                        z5 = ud.q(mediaCodecInfo);
                    } else {
                        if (!ns7.i(str)) {
                            String c = vde.c(mediaCodecInfo.getName());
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
            f66 f66Var = new f66(e, dz8Var);
            if (f66Var instanceof Collection) {
                g = uz5.q((Collection) f66Var);
            } else {
                g66 g66Var = (g66) f66Var.iterator();
                if (!g66Var.hasNext()) {
                    g = hp9.e;
                } else {
                    Object next = g66Var.next();
                    if (!g66Var.hasNext()) {
                        g = uz5.u(next);
                    } else {
                        ?? nz5Var = new nz5(4);
                        nz5Var.c(next);
                        while (g66Var.hasNext()) {
                            nz5Var.c(g66Var.next());
                        }
                        g = nz5Var.g();
                    }
                }
            }
            if (!g.isEmpty()) {
                e = g;
            }
            of3 of3Var = null;
            if (!e.isEmpty()) {
                if (Build.VERSION.SDK_INT >= 33 && rp2.h(rp2Var)) {
                    q = g(e, new oa2(str, rp2Var, (byte) 22));
                } else {
                    q = uz5.q(e);
                }
                if (!q.isEmpty()) {
                    final boolean z5 = this.b;
                    uz5 g2 = g(q, new nf3() {
                        @Override
                        public final int a(MediaCodecInfo mediaCodecInfo) {
                            String str2 = str;
                            int i7 = i5;
                            int i8 = i4;
                            Size g3 = j94.g(mediaCodecInfo, str2, i7, i8);
                            if (g3 != null) {
                                if (z5) {
                                    return Math.abs((i7 * i8) - (g3.getHeight() * g3.getWidth()));
                                } else if (g3.getWidth() == i7 && g3.getHeight() == i8) {
                                    return 0;
                                } else {
                                    return Integer.MAX_VALUE;
                                }
                            }
                            return Integer.MAX_VALUE;
                        }
                    });
                    if (!g2.isEmpty()) {
                        Size g3 = j94.g((MediaCodecInfo) g2.get(0), str, i5, i4);
                        g3.getClass();
                        int width = g3.getWidth();
                        int height = g3.getHeight();
                        dw4 a2 = ew4Var2.a();
                        a2.z = width;
                        a2.A = height;
                        ew4 ew4Var3 = new ew4(a2);
                        if (i6 != -1) {
                            v0e.b("DefaultEncoderFactory", "Using bitrate from requested Format");
                        } else {
                            v0e.b("DefaultEncoderFactory", "Using Kush Gauge bitrate");
                            i6 = (int) (width * height * ew4Var2.F * 0.07d * 2.0d);
                        }
                        dw4 a3 = ew4Var3.a();
                        uz5 g4 = g(g2, new rh(str, i6, (byte) 7));
                        if (!g4.isEmpty()) {
                            uz5 g5 = g(g4, new lf3(str, (byte) 0));
                            if (!g5.isEmpty()) {
                                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) g5.get(0);
                                MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                                videoCapabilities.getClass();
                                int intValue = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i6)).intValue();
                                a3.i = intValue;
                                of3Var = new of3(mediaCodecInfo, new ew4(a3), new dyc(intValue, -1, -1, -1));
                            }
                        }
                    }
                }
            }
            if (of3Var != null) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) of3Var.a;
                ew4 ew4Var4 = (ew4) of3Var.b;
                dyc dycVar = of3Var.f;
                String str2 = ew4Var4.t;
                str2.getClass();
                MediaFormat d = ud.d(ew4Var4);
                d.setInteger("bitrate-mode", 1);
                d.setInteger("frame-rate", Math.round(ew4Var4.F));
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 24 && rp2.h(rp2Var)) {
                    rp2Var.getClass();
                    d.setInteger("profile", ((Integer) j94.d(rp2Var.c, str2).get(0)).intValue());
                }
                if (str2.equals("video/avc")) {
                    int i8 = 8;
                    if (i7 >= 29) {
                        if (rp2Var != null) {
                            hp9 d2 = j94.d(rp2Var.c, "video/avc");
                            if (!d2.isEmpty()) {
                                i8 = ((Integer) d2.get(0)).intValue();
                            }
                        }
                        int b = j94.b(mediaCodecInfo2, "video/avc", i8);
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
                            int b2 = j94.b(mediaCodecInfo2, "video/avc", 8);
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
                            int b3 = j94.b(mediaCodecInfo2, "video/avc", i2);
                            if (b3 != -1) {
                                z4 = i2;
                            } else {
                                z4 = 0;
                            }
                            nif.q(z4);
                            d.setInteger("profile", i2);
                            if (!d.containsKey("level")) {
                                d.setInteger("level", b3);
                            }
                        }
                    }
                }
                if (i7 >= 31 && rp2.h(rp2Var)) {
                    if (i7 >= 33 && uz5.q(bcf.a(mediaCodecInfo2.getCapabilitiesForType(str2).colorFormats)).contains(2130750114)) {
                        d.setInteger("color-format", 2130750114);
                    } else {
                        throw e(ew4Var2, "Encoding HDR is not supported on this device.");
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
                        kz.B(d, logSessionId);
                    }
                }
                int i9 = dycVar.b;
                if (i7 >= 29 && i9 != -1) {
                    d.setInteger("max-bframes", i9);
                }
                int i10 = dycVar.c;
                int i11 = dycVar.d;
                if (i7 >= 29 && i10 >= 0) {
                    if (i11 > 0) {
                        Locale locale = Locale.ROOT;
                        l = y40.h(i10, i11, "android.generic.", "+");
                    } else {
                        Locale locale2 = Locale.ROOT;
                        l = le9.l(i10, "android.generic.");
                    }
                    d.setString("ts-schema", l);
                }
                return new we3(this.a, ew4Var4, d, mediaCodecInfo2.getName(), false, null);
            }
            throw e(ew4Var2, "The requested video encoding format is not supported.");
        }
        throw f(ew4Var2, true);
    }
}

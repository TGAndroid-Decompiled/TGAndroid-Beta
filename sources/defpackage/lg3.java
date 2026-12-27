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
public final class lg3 implements xo2 {
    public final Context a;
    public final boolean b;

    public lg3(h61 h61Var) {
        this.a = (Context) h61Var.c;
        this.b = h61Var.b;
    }

    public static qe4 b(cx4 cx4Var, String str) {
        return qe4.c(new IllegalArgumentException(str), 4003, new x94(cx4Var.toString(), (String) null, vt7.m(cx4Var.t), false));
    }

    public static qe4 f(cx4 cx4Var, boolean z) {
        String str;
        lq2 lq2Var = cx4Var.L;
        if (z && lq2.h(lq2Var)) {
            str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + lq2Var;
        } else {
            str = "No MIME type is supported by both encoder and muxer.";
        }
        return qe4.c(new IllegalArgumentException(str), 4003, new x94(cx4Var.toString(), (String) null, z, false));
    }

    public static t06 g(t06 t06Var, jg3 jg3Var) {
        ArrayList arrayList = new ArrayList(t06Var.size());
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < t06Var.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) t06Var.get(i2);
            int a = jg3Var.a(mediaCodecInfo);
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
        return t06.q(arrayList);
    }

    @Override
    public final rf3 a(cx4 cx4Var, LogSessionId logSessionId) {
        sl2 sl2Var;
        if (cx4Var.k == -1) {
            bx4 a = cx4Var.a();
            a.i = 131072;
            cx4Var = new cx4(a);
        }
        String str = cx4Var.t;
        if (str != null) {
            MediaFormat d = te.d(cx4Var);
            t06 e = ka4.e(str);
            if (!e.isEmpty()) {
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e.get(0);
                int i = cx4Var.P;
                if (e.isEmpty()) {
                    sl2Var = null;
                } else {
                    ArrayList arrayList = new ArrayList(e.size());
                    int i2 = Integer.MAX_VALUE;
                    for (int i3 = 0; i3 < e.size(); i3++) {
                        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) e.get(i3);
                        int abs = Math.abs(ka4.c(mediaCodecInfo2, str, i) - i);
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
                    MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) t06.q(arrayList).get(0);
                    int c = ka4.c(mediaCodecInfo3, str, i);
                    bx4 a2 = cx4Var.a();
                    a2.O = c;
                    sl2Var = new sl2(mediaCodecInfo3, new cx4(a2), false, (byte) 21);
                }
                if (sl2Var != null) {
                    mediaCodecInfo = (MediaCodecInfo) sl2Var.b;
                    cx4Var = (cx4) sl2Var.c;
                    d = te.d(cx4Var);
                }
                cx4 cx4Var2 = cx4Var;
                MediaFormat mediaFormat = d;
                if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
                    k00.B(mediaFormat, logSessionId);
                }
                return new rf3(this.a, cx4Var2, mediaFormat, mediaCodecInfo.getName(), false, null);
            }
            throw b(cx4Var, "No audio media codec found");
        }
        throw f(cx4Var, false);
    }

    @Override
    public final boolean c() {
        uje ujeVar = uje.e;
        return !ujeVar.equals(ujeVar);
    }

    @Override
    public final boolean d() {
        return !true;
    }

    @Override
    public final rf3 e(cx4 cx4Var, LogSessionId logSessionId) {
        boolean z;
        boolean z2;
        boolean z3;
        t06 g;
        int i;
        String i2;
        int i3;
        int i4;
        boolean z4;
        t06 q;
        cx4 cx4Var2 = cx4Var;
        if (cx4Var2.F == -1.0f || (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse"))) {
            bx4 a = cx4Var2.a();
            a.a(30.0f);
            cx4Var2 = new cx4(a);
        }
        final int i5 = cx4Var2.B;
        final int i6 = cx4Var2.A;
        final String str = cx4Var2.t;
        lq2 lq2Var = cx4Var2.L;
        if (str != null) {
            if (i6 != -1) {
                z = true;
            } else {
                z = false;
            }
            i4h.f(z);
            if (i5 != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            i4h.f(z2);
            if (cx4Var2.G == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            i4h.f(z3);
            int i7 = cx4Var2.i;
            t06 e = ka4.e(str);
            n09 n09Var = new n09() {
                @Override
                public final boolean apply(Object obj) {
                    boolean z5;
                    MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                    ku kuVar = ka4.a;
                    int i8 = Build.VERSION.SDK_INT;
                    if (i8 >= 29) {
                        return te.o(mediaCodecInfo);
                    }
                    if (i8 >= 29) {
                        z5 = te.q(mediaCodecInfo);
                    } else {
                        if (!vt7.i(str)) {
                            String c = xzf.c(mediaCodecInfo.getName());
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
            f76 f76Var = new f76(e, n09Var);
            if (f76Var instanceof Collection) {
                g = t06.q((Collection) f76Var);
            } else {
                g76 g76Var = (g76) f76Var.iterator();
                if (!g76Var.hasNext()) {
                    g = tq9.e;
                } else {
                    Object next = g76Var.next();
                    if (!g76Var.hasNext()) {
                        g = t06.u(next);
                    } else {
                        ?? m06Var = new m06(4);
                        m06Var.c(next);
                        while (g76Var.hasNext()) {
                            m06Var.c(g76Var.next());
                        }
                        g = m06Var.g();
                    }
                }
            }
            if (!g.isEmpty()) {
                e = g;
            }
            kg3 kg3Var = null;
            if (!e.isEmpty()) {
                if (Build.VERSION.SDK_INT >= 33 && lq2.h(lq2Var)) {
                    q = g(e, new eb2(str, lq2Var, (byte) 22));
                } else {
                    q = t06.q(e);
                }
                if (!q.isEmpty()) {
                    final boolean z5 = this.b;
                    t06 g2 = g(q, new jg3() {
                        @Override
                        public final int a(MediaCodecInfo mediaCodecInfo) {
                            String str2 = str;
                            int i8 = i6;
                            int i9 = i5;
                            Size g3 = ka4.g(mediaCodecInfo, str2, i8, i9);
                            if (g3 != null) {
                                if (z5) {
                                    return Math.abs((i8 * i9) - (g3.getHeight() * g3.getWidth()));
                                } else if (g3.getWidth() == i8 && g3.getHeight() == i9) {
                                    return 0;
                                } else {
                                    return Integer.MAX_VALUE;
                                }
                            }
                            return Integer.MAX_VALUE;
                        }
                    });
                    if (!g2.isEmpty()) {
                        Size g3 = ka4.g((MediaCodecInfo) g2.get(0), str, i6, i5);
                        g3.getClass();
                        int width = g3.getWidth();
                        int height = g3.getHeight();
                        bx4 a2 = cx4Var2.a();
                        a2.z = width;
                        a2.A = height;
                        cx4 cx4Var3 = new cx4(a2);
                        if (i7 != -1) {
                            rmf.b("DefaultEncoderFactory", "Using bitrate from requested Format");
                        } else {
                            rmf.b("DefaultEncoderFactory", "Using Kush Gauge bitrate");
                            i7 = (int) (width * height * cx4Var2.F * 0.07d * 2.0d);
                        }
                        bx4 a3 = cx4Var3.a();
                        t06 g4 = g(g2, new qi(str, i7, (byte) 7));
                        if (!g4.isEmpty()) {
                            t06 g5 = g(g4, new hg3(str, (byte) 0));
                            if (!g5.isEmpty()) {
                                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) g5.get(0);
                                MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                                videoCapabilities.getClass();
                                int intValue = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i7)).intValue();
                                a3.i = intValue;
                                kg3Var = new kg3(mediaCodecInfo, new cx4(a3), new uje(intValue, -1, -1, -1));
                            }
                        }
                    }
                }
            }
            if (kg3Var != null) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) kg3Var.b;
                cx4 cx4Var4 = (cx4) kg3Var.c;
                uje ujeVar = kg3Var.r;
                String str2 = cx4Var4.t;
                str2.getClass();
                MediaFormat d = te.d(cx4Var4);
                d.setInteger("bitrate-mode", 1);
                d.setInteger("frame-rate", Math.round(cx4Var4.F));
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 24 && lq2.h(lq2Var)) {
                    lq2Var.getClass();
                    d.setInteger("profile", ((Integer) ka4.d(lq2Var.c, str2).get(0)).intValue());
                }
                if (str2.equals("video/avc")) {
                    int i9 = 8;
                    if (i8 >= 29) {
                        if (lq2Var != null) {
                            tq9 d2 = ka4.d(lq2Var.c, "video/avc");
                            if (!d2.isEmpty()) {
                                i9 = ((Integer) d2.get(0)).intValue();
                            }
                        }
                        int b = ka4.b(mediaCodecInfo2, "video/avc", i9);
                        if (b != -1) {
                            d.setInteger("profile", i9);
                            if (!d.containsKey("level")) {
                                d.setInteger("level", b);
                            }
                        }
                    } else {
                        if (i8 >= 26) {
                            if (i8 == 27) {
                                String str3 = Build.DEVICE;
                                if (str3.equals("ASUS_X00T_3") || str3.equals("TC77")) {
                                    i4 = 24;
                                    i3 = 1;
                                }
                            }
                            int b2 = ka4.b(mediaCodecInfo2, "video/avc", 8);
                            if (b2 != -1) {
                                d.setInteger("profile", 8);
                                if (!d.containsKey("level")) {
                                    d.setInteger("level", b2);
                                }
                                d.setInteger("latency", 1);
                            }
                        } else {
                            i3 = 1;
                            i4 = 24;
                        }
                        if (i8 >= i4) {
                            int b3 = ka4.b(mediaCodecInfo2, "video/avc", i3);
                            if (b3 != -1) {
                                z4 = i3;
                            } else {
                                z4 = 0;
                            }
                            i4h.q(z4);
                            d.setInteger("profile", i3);
                            if (!d.containsKey("level")) {
                                d.setInteger("level", b3);
                            }
                        }
                    }
                }
                if (i8 >= 31 && lq2.h(lq2Var)) {
                    if (i8 >= 33 && t06.q(wxg.a(mediaCodecInfo2.getCapabilitiesForType(str2).colorFormats)).contains(2130750114)) {
                        d.setInteger("color-format", 2130750114);
                    } else {
                        throw b(cx4Var2, "Encoding HDR is not supported on this device.");
                    }
                } else {
                    d.setInteger("color-format", 2130708361);
                }
                if (i8 >= 25) {
                    d.setFloat("i-frame-interval", 1.0f);
                    i = 1;
                } else {
                    i = 1;
                    d.setInteger("i-frame-interval", 1);
                }
                if (i8 >= 25) {
                    d.setInteger("priority", i);
                    if (i8 == 26) {
                        d.setInteger("operating-rate", 30);
                    } else {
                        if (i8 >= 31 && i8 <= 34) {
                            String str4 = Build.SOC_MODEL;
                            if (str4.equals("SM8550") || str4.equals("SM7450") || str4.equals("SM6450") || str4.equals("SC9863A") || str4.equals("T612") || str4.equals("T606") || str4.equals("T603")) {
                                d.setInteger("operating-rate", 1000);
                            }
                        }
                        d.setInteger("operating-rate", Integer.MAX_VALUE);
                    }
                }
                if (i8 >= 35) {
                    d.setInteger("importance", 2000);
                    if (logSessionId != null) {
                        k00.B(d, logSessionId);
                    }
                }
                int i10 = ujeVar.b;
                if (i8 >= 29 && i10 != -1) {
                    d.setInteger("max-bframes", i10);
                }
                int i11 = ujeVar.c;
                int i12 = ujeVar.d;
                if (i8 >= 29 && i11 >= 0) {
                    if (i12 > 0) {
                        Locale locale = Locale.ROOT;
                        i2 = w50.h(i11, i12, "android.generic.", "+");
                    } else {
                        Locale locale2 = Locale.ROOT;
                        i2 = ayb.i(i11, "android.generic.");
                    }
                    d.setString("ts-schema", i2);
                }
                return new rf3(this.a, cx4Var4, d, mediaCodecInfo2.getName(), false, null);
            }
            throw b(cx4Var2, "The requested video encoding format is not supported.");
        }
        throw f(cx4Var2, true);
    }
}

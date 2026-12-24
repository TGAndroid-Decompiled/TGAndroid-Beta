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
public final class tg3 implements fp2 {
    public final Context a;
    public final boolean b;

    public tg3(n61 n61Var) {
        this.a = (Context) n61Var.c;
        this.b = n61Var.b;
    }

    public static xe4 e(ix4 ix4Var, String str) {
        return xe4.c(new IllegalArgumentException(str), 4003, new da4(ix4Var.toString(), (String) null, zt7.m(ix4Var.t), false));
    }

    public static xe4 f(ix4 ix4Var, boolean z) {
        String str;
        tq2 tq2Var = ix4Var.L;
        if (z && tq2.h(tq2Var)) {
            str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + tq2Var;
        } else {
            str = "No MIME type is supported by both encoder and muxer.";
        }
        return xe4.c(new IllegalArgumentException(str), 4003, new da4(ix4Var.toString(), (String) null, z, false));
    }

    public static b16 g(b16 b16Var, rg3 rg3Var) {
        ArrayList arrayList = new ArrayList(b16Var.size());
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < b16Var.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) b16Var.get(i2);
            int a = rg3Var.a(mediaCodecInfo);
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
        return b16.q(arrayList);
    }

    @Override
    public final zf3 a(ix4 ix4Var, LogSessionId logSessionId) {
        bm2 bm2Var;
        if (ix4Var.k == -1) {
            hx4 a = ix4Var.a();
            a.i = 131072;
            ix4Var = new ix4(a);
        }
        String str = ix4Var.t;
        if (str != null) {
            MediaFormat d = ue.d(ix4Var);
            b16 e = qa4.e(str);
            if (!e.isEmpty()) {
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e.get(0);
                int i = ix4Var.P;
                if (e.isEmpty()) {
                    bm2Var = null;
                } else {
                    ArrayList arrayList = new ArrayList(e.size());
                    int i2 = Integer.MAX_VALUE;
                    for (int i3 = 0; i3 < e.size(); i3++) {
                        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) e.get(i3);
                        int abs = Math.abs(qa4.c(mediaCodecInfo2, str, i) - i);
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
                    MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) b16.q(arrayList).get(0);
                    int c = qa4.c(mediaCodecInfo3, str, i);
                    hx4 a2 = ix4Var.a();
                    a2.O = c;
                    bm2Var = new bm2(mediaCodecInfo3, new ix4(a2), false, (byte) 21);
                }
                if (bm2Var != null) {
                    mediaCodecInfo = (MediaCodecInfo) bm2Var.b;
                    ix4Var = (ix4) bm2Var.c;
                    d = ue.d(ix4Var);
                }
                ix4 ix4Var2 = ix4Var;
                MediaFormat mediaFormat = d;
                if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
                    m00.B(mediaFormat, logSessionId);
                }
                return new zf3(this.a, ix4Var2, mediaFormat, mediaCodecInfo.getName(), false, null);
            }
            throw e(ix4Var, "No audio media codec found");
        }
        throw f(ix4Var, false);
    }

    @Override
    public final boolean b() {
        p0d p0dVar = p0d.e;
        return !p0dVar.equals(p0dVar);
    }

    @Override
    public final boolean c() {
        return !true;
    }

    @Override
    public final zf3 d(ix4 ix4Var, LogSessionId logSessionId) {
        boolean z;
        boolean z2;
        boolean z3;
        b16 g;
        int i;
        String m;
        int i2;
        int i3;
        boolean z4;
        b16 q;
        ix4 ix4Var2 = ix4Var;
        if (ix4Var2.F == -1.0f || (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse"))) {
            hx4 a = ix4Var2.a();
            a.a(30.0f);
            ix4Var2 = new ix4(a);
        }
        final int i4 = ix4Var2.B;
        final int i5 = ix4Var2.A;
        final String str = ix4Var2.t;
        tq2 tq2Var = ix4Var2.L;
        if (str != null) {
            if (i5 != -1) {
                z = true;
            } else {
                z = false;
            }
            alf.f(z);
            if (i4 != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            alf.f(z2);
            if (ix4Var2.G == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            alf.f(z3);
            int i6 = ix4Var2.i;
            b16 e = qa4.e(str);
            q09 q09Var = new q09() {
                @Override
                public final boolean apply(Object obj) {
                    boolean z5;
                    MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                    mu muVar = qa4.a;
                    int i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 29) {
                        return ue.o(mediaCodecInfo);
                    }
                    if (i7 >= 29) {
                        z5 = ue.q(mediaCodecInfo);
                    } else {
                        if (!zt7.i(str)) {
                            String c = mge.c(mediaCodecInfo.getName());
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
            n76 n76Var = new n76(e, q09Var);
            if (n76Var instanceof Collection) {
                g = b16.q((Collection) n76Var);
            } else {
                o76 o76Var = (o76) n76Var.iterator();
                if (!o76Var.hasNext()) {
                    g = zq9.e;
                } else {
                    Object next = o76Var.next();
                    if (!o76Var.hasNext()) {
                        g = b16.u(next);
                    } else {
                        ?? u06Var = new u06(4);
                        u06Var.c(next);
                        while (o76Var.hasNext()) {
                            u06Var.c(o76Var.next());
                        }
                        g = u06Var.g();
                    }
                }
            }
            if (!g.isEmpty()) {
                e = g;
            }
            sg3 sg3Var = null;
            if (!e.isEmpty()) {
                if (Build.VERSION.SDK_INT >= 33 && tq2.h(tq2Var)) {
                    q = g(e, new lb2(str, tq2Var, (byte) 22));
                } else {
                    q = b16.q(e);
                }
                if (!q.isEmpty()) {
                    final boolean z5 = this.b;
                    b16 g2 = g(q, new rg3() {
                        @Override
                        public final int a(MediaCodecInfo mediaCodecInfo) {
                            String str2 = str;
                            int i7 = i5;
                            int i8 = i4;
                            Size g3 = qa4.g(mediaCodecInfo, str2, i7, i8);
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
                        Size g3 = qa4.g((MediaCodecInfo) g2.get(0), str, i5, i4);
                        g3.getClass();
                        int width = g3.getWidth();
                        int height = g3.getHeight();
                        hx4 a2 = ix4Var2.a();
                        a2.z = width;
                        a2.A = height;
                        ix4 ix4Var3 = new ix4(a2);
                        if (i6 != -1) {
                            j3e.b("DefaultEncoderFactory", "Using bitrate from requested Format");
                        } else {
                            j3e.b("DefaultEncoderFactory", "Using Kush Gauge bitrate");
                            i6 = (int) (width * height * ix4Var2.F * 0.07d * 2.0d);
                        }
                        hx4 a3 = ix4Var3.a();
                        b16 g4 = g(g2, new ri(str, i6, (byte) 7));
                        if (!g4.isEmpty()) {
                            b16 g5 = g(g4, new pg3(str, (byte) 0));
                            if (!g5.isEmpty()) {
                                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) g5.get(0);
                                MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                                videoCapabilities.getClass();
                                int intValue = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i6)).intValue();
                                a3.i = intValue;
                                sg3Var = new sg3(mediaCodecInfo, new ix4(a3), new p0d(intValue, -1, -1, -1));
                            }
                        }
                    }
                }
            }
            if (sg3Var != null) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) sg3Var.b;
                ix4 ix4Var4 = (ix4) sg3Var.c;
                p0d p0dVar = sg3Var.r;
                String str2 = ix4Var4.t;
                str2.getClass();
                MediaFormat d = ue.d(ix4Var4);
                d.setInteger("bitrate-mode", 1);
                d.setInteger("frame-rate", Math.round(ix4Var4.F));
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 24 && tq2.h(tq2Var)) {
                    tq2Var.getClass();
                    d.setInteger("profile", ((Integer) qa4.d(tq2Var.c, str2).get(0)).intValue());
                }
                if (str2.equals("video/avc")) {
                    int i8 = 8;
                    if (i7 >= 29) {
                        if (tq2Var != null) {
                            zq9 d2 = qa4.d(tq2Var.c, "video/avc");
                            if (!d2.isEmpty()) {
                                i8 = ((Integer) d2.get(0)).intValue();
                            }
                        }
                        int b = qa4.b(mediaCodecInfo2, "video/avc", i8);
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
                            int b2 = qa4.b(mediaCodecInfo2, "video/avc", 8);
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
                            int b3 = qa4.b(mediaCodecInfo2, "video/avc", i2);
                            if (b3 != -1) {
                                z4 = i2;
                            } else {
                                z4 = 0;
                            }
                            alf.q(z4);
                            d.setInteger("profile", i2);
                            if (!d.containsKey("level")) {
                                d.setInteger("level", b3);
                            }
                        }
                    }
                }
                if (i7 >= 31 && tq2.h(tq2Var)) {
                    if (i7 >= 33 && b16.q(oef.a(mediaCodecInfo2.getCapabilitiesForType(str2).colorFormats)).contains(2130750114)) {
                        d.setInteger("color-format", 2130750114);
                    } else {
                        throw e(ix4Var2, "Encoding HDR is not supported on this device.");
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
                        m00.B(d, logSessionId);
                    }
                }
                int i9 = p0dVar.b;
                if (i7 >= 29 && i9 != -1) {
                    d.setInteger("max-bframes", i9);
                }
                int i10 = p0dVar.c;
                int i11 = p0dVar.d;
                if (i7 >= 29 && i10 >= 0) {
                    if (i11 > 0) {
                        Locale locale = Locale.ROOT;
                        m = y50.h(i10, i11, "android.generic.", "+");
                    } else {
                        Locale locale2 = Locale.ROOT;
                        m = dg9.m(i10, "android.generic.");
                    }
                    d.setString("ts-schema", m);
                }
                return new zf3(this.a, ix4Var4, d, mediaCodecInfo2.getName(), false, null);
            }
            throw e(ix4Var2, "The requested video encoding format is not supported.");
        }
        throw f(ix4Var2, true);
    }
}

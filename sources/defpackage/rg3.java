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
public final class rg3 implements dp2 {
    public final Context a;
    public final boolean b;

    public rg3(l61 l61Var) {
        this.a = (Context) l61Var.c;
        this.b = l61Var.b;
    }

    public static ve4 e(gx4 gx4Var, String str) {
        return ve4.c(new IllegalArgumentException(str), 4003, new ba4(gx4Var.toString(), (String) null, lt7.m(gx4Var.t), false));
    }

    public static ve4 f(gx4 gx4Var, boolean z) {
        String str;
        rq2 rq2Var = gx4Var.L;
        if (z && rq2.h(rq2Var)) {
            str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + rq2Var;
        } else {
            str = "No MIME type is supported by both encoder and muxer.";
        }
        return ve4.c(new IllegalArgumentException(str), 4003, new ba4(gx4Var.toString(), (String) null, z, false));
    }

    public static x06 g(x06 x06Var, pg3 pg3Var) {
        ArrayList arrayList = new ArrayList(x06Var.size());
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < x06Var.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) x06Var.get(i2);
            int a = pg3Var.a(mediaCodecInfo);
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
        return x06.q(arrayList);
    }

    @Override
    public final xf3 a(gx4 gx4Var, LogSessionId logSessionId) {
        zl2 zl2Var;
        if (gx4Var.k == -1) {
            fx4 a = gx4Var.a();
            a.i = 131072;
            gx4Var = new gx4(a);
        }
        String str = gx4Var.t;
        if (str != null) {
            MediaFormat d = ue.d(gx4Var);
            x06 e = oa4.e(str);
            if (!e.isEmpty()) {
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e.get(0);
                int i = gx4Var.P;
                if (e.isEmpty()) {
                    zl2Var = null;
                } else {
                    ArrayList arrayList = new ArrayList(e.size());
                    int i2 = Integer.MAX_VALUE;
                    for (int i3 = 0; i3 < e.size(); i3++) {
                        MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) e.get(i3);
                        int abs = Math.abs(oa4.c(mediaCodecInfo2, str, i) - i);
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
                    MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) x06.q(arrayList).get(0);
                    int c = oa4.c(mediaCodecInfo3, str, i);
                    fx4 a2 = gx4Var.a();
                    a2.O = c;
                    zl2Var = new zl2(mediaCodecInfo3, new gx4(a2), false, (byte) 21);
                }
                if (zl2Var != null) {
                    mediaCodecInfo = (MediaCodecInfo) zl2Var.b;
                    gx4Var = (gx4) zl2Var.c;
                    d = ue.d(gx4Var);
                }
                gx4 gx4Var2 = gx4Var;
                MediaFormat mediaFormat = d;
                if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
                    m00.B(mediaFormat, logSessionId);
                }
                return new xf3(this.a, gx4Var2, mediaFormat, mediaCodecInfo.getName(), false, null);
            }
            throw e(gx4Var, "No audio media codec found");
        }
        throw f(gx4Var, false);
    }

    @Override
    public final boolean b() {
        dzc dzcVar = dzc.e;
        return !dzcVar.equals(dzcVar);
    }

    @Override
    public final boolean c() {
        return !true;
    }

    @Override
    public final xf3 d(gx4 gx4Var, LogSessionId logSessionId) {
        boolean z;
        boolean z2;
        boolean z3;
        x06 g;
        int i;
        String i2;
        int i3;
        int i4;
        boolean z4;
        x06 q;
        gx4 gx4Var2 = gx4Var;
        if (gx4Var2.F == -1.0f || (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse"))) {
            fx4 a = gx4Var2.a();
            a.a(30.0f);
            gx4Var2 = new gx4(a);
        }
        final int i5 = gx4Var2.B;
        final int i6 = gx4Var2.A;
        final String str = gx4Var2.t;
        rq2 rq2Var = gx4Var2.L;
        if (str != null) {
            if (i6 != -1) {
                z = true;
            } else {
                z = false;
            }
            tjf.f(z);
            if (i5 != -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            tjf.f(z2);
            if (gx4Var2.G == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            tjf.f(z3);
            int i7 = gx4Var2.i;
            x06 e = oa4.e(str);
            rz8 rz8Var = new rz8() {
                @Override
                public final boolean apply(Object obj) {
                    boolean z5;
                    MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                    mu muVar = oa4.a;
                    int i8 = Build.VERSION.SDK_INT;
                    if (i8 >= 29) {
                        return ue.o(mediaCodecInfo);
                    }
                    if (i8 >= 29) {
                        z5 = ue.q(mediaCodecInfo);
                    } else {
                        if (!lt7.i(str)) {
                            String c = ife.c(mediaCodecInfo.getName());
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
            k76 k76Var = new k76(e, rz8Var);
            if (k76Var instanceof Collection) {
                g = x06.q((Collection) k76Var);
            } else {
                l76 l76Var = (l76) k76Var.iterator();
                if (!l76Var.hasNext()) {
                    g = zp9.e;
                } else {
                    Object next = l76Var.next();
                    if (!l76Var.hasNext()) {
                        g = x06.u(next);
                    } else {
                        ?? q06Var = new q06(4);
                        q06Var.c(next);
                        while (l76Var.hasNext()) {
                            q06Var.c(l76Var.next());
                        }
                        g = q06Var.g();
                    }
                }
            }
            if (!g.isEmpty()) {
                e = g;
            }
            qg3 qg3Var = null;
            if (!e.isEmpty()) {
                if (Build.VERSION.SDK_INT >= 33 && rq2.h(rq2Var)) {
                    q = g(e, new jb2(str, rq2Var, (byte) 22));
                } else {
                    q = x06.q(e);
                }
                if (!q.isEmpty()) {
                    final boolean z5 = this.b;
                    x06 g2 = g(q, new pg3() {
                        @Override
                        public final int a(MediaCodecInfo mediaCodecInfo) {
                            String str2 = str;
                            int i8 = i6;
                            int i9 = i5;
                            Size g3 = oa4.g(mediaCodecInfo, str2, i8, i9);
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
                        Size g3 = oa4.g((MediaCodecInfo) g2.get(0), str, i6, i5);
                        g3.getClass();
                        int width = g3.getWidth();
                        int height = g3.getHeight();
                        fx4 a2 = gx4Var2.a();
                        a2.z = width;
                        a2.A = height;
                        gx4 gx4Var3 = new gx4(a2);
                        if (i7 != -1) {
                            b2e.b("DefaultEncoderFactory", "Using bitrate from requested Format");
                        } else {
                            b2e.b("DefaultEncoderFactory", "Using Kush Gauge bitrate");
                            i7 = (int) (width * height * gx4Var2.F * 0.07d * 2.0d);
                        }
                        fx4 a3 = gx4Var3.a();
                        x06 g4 = g(g2, new ri(str, i7, (byte) 7));
                        if (!g4.isEmpty()) {
                            x06 g5 = g(g4, new ng3(str, (byte) 0));
                            if (!g5.isEmpty()) {
                                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) g5.get(0);
                                MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                                videoCapabilities.getClass();
                                int intValue = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i7)).intValue();
                                a3.i = intValue;
                                qg3Var = new qg3(mediaCodecInfo, new gx4(a3), new dzc(intValue, -1, -1, -1));
                            }
                        }
                    }
                }
            }
            if (qg3Var != null) {
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) qg3Var.b;
                gx4 gx4Var4 = (gx4) qg3Var.c;
                dzc dzcVar = qg3Var.r;
                String str2 = gx4Var4.t;
                str2.getClass();
                MediaFormat d = ue.d(gx4Var4);
                d.setInteger("bitrate-mode", 1);
                d.setInteger("frame-rate", Math.round(gx4Var4.F));
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 24 && rq2.h(rq2Var)) {
                    rq2Var.getClass();
                    d.setInteger("profile", ((Integer) oa4.d(rq2Var.c, str2).get(0)).intValue());
                }
                if (str2.equals("video/avc")) {
                    int i9 = 8;
                    if (i8 >= 29) {
                        if (rq2Var != null) {
                            zp9 d2 = oa4.d(rq2Var.c, "video/avc");
                            if (!d2.isEmpty()) {
                                i9 = ((Integer) d2.get(0)).intValue();
                            }
                        }
                        int b = oa4.b(mediaCodecInfo2, "video/avc", i9);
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
                            int b2 = oa4.b(mediaCodecInfo2, "video/avc", 8);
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
                            int b3 = oa4.b(mediaCodecInfo2, "video/avc", i3);
                            if (b3 != -1) {
                                z4 = i3;
                            } else {
                                z4 = 0;
                            }
                            tjf.q(z4);
                            d.setInteger("profile", i3);
                            if (!d.containsKey("level")) {
                                d.setInteger("level", b3);
                            }
                        }
                    }
                }
                if (i8 >= 31 && rq2.h(rq2Var)) {
                    if (i8 >= 33 && x06.q(hdf.a(mediaCodecInfo2.getCapabilitiesForType(str2).colorFormats)).contains(2130750114)) {
                        d.setInteger("color-format", 2130750114);
                    } else {
                        throw e(gx4Var2, "Encoding HDR is not supported on this device.");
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
                        m00.B(d, logSessionId);
                    }
                }
                int i10 = dzcVar.b;
                if (i8 >= 29 && i10 != -1) {
                    d.setInteger("max-bframes", i10);
                }
                int i11 = dzcVar.c;
                int i12 = dzcVar.d;
                if (i8 >= 29 && i11 >= 0) {
                    if (i12 > 0) {
                        Locale locale = Locale.ROOT;
                        i2 = y50.h(i11, i12, "android.generic.", "+");
                    } else {
                        Locale locale2 = Locale.ROOT;
                        i2 = bxb.i(i11, "android.generic.");
                    }
                    d.setString("ts-schema", i2);
                }
                return new xf3(this.a, gx4Var4, d, mediaCodecInfo2.getName(), false, null);
            }
            throw e(gx4Var2, "The requested video encoding format is not supported.");
        }
        throw f(gx4Var2, true);
    }
}

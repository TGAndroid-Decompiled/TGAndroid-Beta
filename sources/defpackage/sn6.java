package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import j$.util.Objects;
import java.util.HashSet;
public final class sn6 {
    public static final cib m = n2f.a(new l40((byte) 4));
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public int j;
    public int k;
    public float l;

    public sn6(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z4;
        this.f = z5;
        this.h = z6;
        this.i = lh7.m(str2);
        this.l = -3.4028235E38f;
        this.j = -1;
        this.k = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Range<Double> achievableFrameRatesFor;
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(xec.g(i, widthAlignment) * widthAlignment, xec.g(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        if (d != -1.0d && d >= 1.0d) {
            double floor = Math.floor(d);
            if (videoCapabilities.areSizeAndRateSupported(i3, i4, floor)) {
                if (Build.VERSION.SDK_INT < 24 || (achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4)) == null || floor <= achievableFrameRatesFor.getUpper().doubleValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return videoCapabilities.isSizeSupported(i3, i4);
    }

    public static defpackage.sn6 i(java.lang.String r11, java.lang.String r12, java.lang.String r13, android.media.MediaCodecInfo.CodecCapabilities r14, boolean r15, boolean r16, boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn6.i(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean, boolean, boolean):sn6");
    }

    public final fa3 b(ip4 ip4Var, ip4 ip4Var2) {
        int i;
        ip4 ip4Var3;
        ip4 ip4Var4;
        int i2;
        int i3;
        String str = ip4Var.t;
        km2 km2Var = ip4Var.L;
        String str2 = ip4Var2.t;
        km2 km2Var2 = ip4Var2.L;
        boolean equals = Objects.equals(str, str2);
        boolean z = false;
        if (!equals) {
            i = 8;
        } else {
            i = 0;
        }
        if (this.i) {
            if (ip4Var.G != ip4Var2.G) {
                i |= 1024;
            }
            z = (ip4Var.A == ip4Var2.A && ip4Var.B == ip4Var2.B) ? true : true;
            if (!this.e && z) {
                i |= 512;
            }
            if ((!km2.e(km2Var) || !km2.e(km2Var2)) && !Objects.equals(km2Var, km2Var2)) {
                i |= 2048;
            }
            HashSet hashSet = ku6.a;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !ip4Var.b(ip4Var2)) {
                i |= 2;
            }
            int i4 = ip4Var.D;
            if (i4 != -1 && (i3 = ip4Var.E) != -1 && i4 == ip4Var2.D && i3 == ip4Var2.E && z) {
                i |= 2;
            }
            if (i == 0 && Objects.equals(ip4Var2.t, "video/dolby-vision")) {
                Pair b = al2.b(ip4Var);
                Pair b2 = al2.b(ip4Var2);
                if (b == null || b2 == null || !((Integer) b.first).equals(b2.first)) {
                    i |= 2;
                }
            }
            if (i == 0) {
                if (ip4Var.b(ip4Var2)) {
                    i2 = 3;
                } else {
                    i2 = 2;
                }
                return new fa3(this.a, ip4Var, ip4Var2, i2, 0);
            }
            ip4Var3 = ip4Var;
            ip4Var4 = ip4Var2;
        } else {
            ip4Var3 = ip4Var;
            ip4Var4 = ip4Var2;
            if (ip4Var3.N != ip4Var4.N) {
                i |= 4096;
            }
            if (ip4Var3.P != ip4Var4.P) {
                i |= 8192;
            }
            if (ip4Var3.Q != ip4Var4.Q) {
                i |= 16384;
            }
            String str3 = this.b;
            if (i == 0 && (str3.equals("audio/mp4a-latm") || str3.equals("audio/ac4"))) {
                Pair b3 = al2.b(ip4Var3);
                Pair b4 = al2.b(ip4Var4);
                if (b3 != null && b4 != null) {
                    int intValue = ((Integer) b3.first).intValue();
                    int intValue2 = ((Integer) b4.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new fa3(this.a, ip4Var3, ip4Var4, 3, 0);
                    }
                    if (str3.equals("audio/ac4") && b3.equals(b4)) {
                        return new fa3(this.a, ip4Var3, ip4Var4, 3, 0);
                    }
                }
            }
            if (i == 0 && (str3.equals("audio/eac3-joc") || str3.equals("audio/eac3"))) {
                return new fa3(this.a, ip4Var3, ip4Var4, 3, 0);
            }
            if (!ip4Var3.b(ip4Var4)) {
                i |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i |= 2;
            }
            if (i == 0) {
                return new fa3(this.a, ip4Var3, ip4Var4, 1, 0);
            }
        }
        return new fa3(this.a, ip4Var3, ip4Var4, 0, i);
    }

    public final boolean c(android.content.Context r21, defpackage.ip4 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn6.c(android.content.Context, ip4, boolean):boolean");
    }

    public final boolean d(ip4 ip4Var) {
        if (Objects.equals(ip4Var.t, "audio/flac") && ip4Var.Q == 22 && Build.VERSION.SDK_INT < 34 && this.a.equals("c2.android.flac.decoder")) {
            return false;
        }
        return true;
    }

    public final boolean e(Context context, ip4 ip4Var) {
        int i;
        int i2;
        String str = ip4Var.t;
        String str2 = this.b;
        if ((!str2.equals(str) && !str2.equals(bo6.c(ip4Var))) || !c(context, ip4Var, true) || !d(ip4Var)) {
            return false;
        }
        if (this.i) {
            int i3 = ip4Var.A;
            if (i3 > 0 && (i2 = ip4Var.B) > 0) {
                return g(i3, i2, ip4Var.F);
            }
        } else {
            int i4 = ip4Var.P;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
            if (i4 != -1) {
                if (codecCapabilities == null) {
                    h("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    h("sampleRate.aCaps");
                    return false;
                } else if (!audioCapabilities.isSampleRateSupported(i4)) {
                    h("sampleRate.support, " + i4);
                    return false;
                }
            }
            int i5 = ip4Var.N;
            if (i5 != -1) {
                if (codecCapabilities == null) {
                    h("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    h("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((Build.VERSION.SDK_INT < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                    if ("audio/ac3".equals(str2)) {
                        i = 6;
                    } else if ("audio/eac3".equals(str2)) {
                        i = 16;
                    } else {
                        i = 30;
                    }
                    bid.f("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.a + ", [" + maxInputChannelCount + " to " + i + "]");
                    maxInputChannelCount = i;
                }
                if (maxInputChannelCount < i5) {
                    h("channelCount.support, " + i5);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean f(ip4 ip4Var) {
        boolean z;
        if (this.i) {
            return this.e;
        }
        zk2 d = al2.d(ip4Var);
        if (d != null && (z = d.c)) {
            yye.p(z);
            if (d.a == 42) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(int i, int i2, double d) {
        int i3;
        Boolean bool;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            h("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            h("sizeAndRate.vCaps");
            return false;
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 29) {
            if (i4 >= 29 && ((bool = cwe.a) == null || !bool.booleanValue())) {
                i3 = rr.a(videoCapabilities, i, i2, d);
            } else {
                i3 = 0;
            }
            if (i3 != 2) {
                if (i3 == 1) {
                    StringBuilder p = ks2.p("sizeAndRate.cover, ", i, "x", i2, "@");
                    p.append(d);
                    h(p.toString());
                    return false;
                }
            }
            return true;
        }
        if (!a(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                HashSet hashSet = ku6.a;
                String str = this.a;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i2, i, d)) {
                    StringBuilder p2 = ks2.p("sizeAndRate.rotated, ", i, "x", i2, "@");
                    p2.append(d);
                    StringBuilder l = mqb.l("AssumedSupport [", p2.toString(), "] [", str, ", ");
                    l.append(this.b);
                    l.append("] [");
                    l.append(xec.a);
                    l.append("]");
                    bid.b("MediaCodecInfo", l.toString());
                    return true;
                }
            }
            StringBuilder p3 = ks2.p("sizeAndRate.support, ", i, "x", i2, "@");
            p3.append(d);
            h(p3.toString());
            return false;
        }
        return true;
    }

    public final void h(String str) {
        StringBuilder p = km8.p("NoSupport [", str, "] [");
        p.append(this.a);
        p.append(", ");
        p.append(this.b);
        p.append("] [");
        p.append(xec.a);
        p.append("]");
        bid.b("MediaCodecInfo", p.toString());
    }

    public final String toString() {
        return this.a;
    }
}

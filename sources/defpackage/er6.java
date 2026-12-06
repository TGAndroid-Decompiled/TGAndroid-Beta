package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import j$.util.Objects;
import java.util.HashSet;
public final class er6 {
    public static final dnb m = g8f.a(new o50((byte) 4));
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

    public er6(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z4;
        this.f = z5;
        this.h = z6;
        this.i = al7.m(str2);
        this.l = -3.4028235E38f;
        this.j = -1;
        this.k = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Range<Double> achievableFrameRatesFor;
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(dkc.g(i, widthAlignment) * widthAlignment, dkc.g(i2, heightAlignment) * heightAlignment);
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

    public static defpackage.er6 i(java.lang.String r11, java.lang.String r12, java.lang.String r13, android.media.MediaCodecInfo.CodecCapabilities r14, boolean r15, boolean r16, boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er6.i(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean, boolean, boolean):er6");
    }

    public final ac3 b(or4 or4Var, or4 or4Var2) {
        int i;
        or4 or4Var3;
        or4 or4Var4;
        int i2;
        int i3;
        String str = or4Var.t;
        wn2 wn2Var = or4Var.L;
        String str2 = or4Var2.t;
        wn2 wn2Var2 = or4Var2.L;
        boolean equals = Objects.equals(str, str2);
        boolean z = false;
        if (!equals) {
            i = 8;
        } else {
            i = 0;
        }
        if (this.i) {
            if (or4Var.G != or4Var2.G) {
                i |= 1024;
            }
            z = (or4Var.A == or4Var2.A && or4Var.B == or4Var2.B) ? true : true;
            if (!this.e && z) {
                i |= 512;
            }
            if ((!wn2.e(wn2Var) || !wn2.e(wn2Var2)) && !Objects.equals(wn2Var, wn2Var2)) {
                i |= 2048;
            }
            HashSet hashSet = ux6.a;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !or4Var.b(or4Var2)) {
                i |= 2;
            }
            int i4 = or4Var.D;
            if (i4 != -1 && (i3 = or4Var.E) != -1 && i4 == or4Var2.D && i3 == or4Var2.E && z) {
                i |= 2;
            }
            if (i == 0 && Objects.equals(or4Var2.t, "video/dolby-vision")) {
                Pair b = mm2.b(or4Var);
                Pair b2 = mm2.b(or4Var2);
                if (b == null || b2 == null || !((Integer) b.first).equals(b2.first)) {
                    i |= 2;
                }
            }
            if (i == 0) {
                if (or4Var.b(or4Var2)) {
                    i2 = 3;
                } else {
                    i2 = 2;
                }
                return new ac3(this.a, or4Var, or4Var2, i2, 0);
            }
            or4Var3 = or4Var;
            or4Var4 = or4Var2;
        } else {
            or4Var3 = or4Var;
            or4Var4 = or4Var2;
            if (or4Var3.N != or4Var4.N) {
                i |= 4096;
            }
            if (or4Var3.P != or4Var4.P) {
                i |= 8192;
            }
            if (or4Var3.Q != or4Var4.Q) {
                i |= 16384;
            }
            String str3 = this.b;
            if (i == 0 && (str3.equals("audio/mp4a-latm") || str3.equals("audio/ac4"))) {
                Pair b3 = mm2.b(or4Var3);
                Pair b4 = mm2.b(or4Var4);
                if (b3 != null && b4 != null) {
                    int intValue = ((Integer) b3.first).intValue();
                    int intValue2 = ((Integer) b4.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new ac3(this.a, or4Var3, or4Var4, 3, 0);
                    }
                    if (str3.equals("audio/ac4") && b3.equals(b4)) {
                        return new ac3(this.a, or4Var3, or4Var4, 3, 0);
                    }
                }
            }
            if (i == 0 && (str3.equals("audio/eac3-joc") || str3.equals("audio/eac3"))) {
                return new ac3(this.a, or4Var3, or4Var4, 3, 0);
            }
            if (!or4Var3.b(or4Var4)) {
                i |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i |= 2;
            }
            if (i == 0) {
                return new ac3(this.a, or4Var3, or4Var4, 1, 0);
            }
        }
        return new ac3(this.a, or4Var3, or4Var4, 0, i);
    }

    public final boolean c(android.content.Context r21, defpackage.or4 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er6.c(android.content.Context, or4, boolean):boolean");
    }

    public final boolean d(or4 or4Var) {
        if (Objects.equals(or4Var.t, "audio/flac") && or4Var.Q == 22 && Build.VERSION.SDK_INT < 34 && this.a.equals("c2.android.flac.decoder")) {
            return false;
        }
        return true;
    }

    public final boolean e(Context context, or4 or4Var) {
        int i;
        int i2;
        String str = or4Var.t;
        String str2 = this.b;
        if ((!str2.equals(str) && !str2.equals(nr6.c(or4Var))) || !c(context, or4Var, true) || !d(or4Var)) {
            return false;
        }
        if (this.i) {
            int i3 = or4Var.A;
            if (i3 > 0 && (i2 = or4Var.B) > 0) {
                return g(i3, i2, or4Var.F);
            }
        } else {
            int i4 = or4Var.P;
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
            int i5 = or4Var.N;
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
                    vnd.f("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.a + ", [" + maxInputChannelCount + " to " + i + "]");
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

    public final boolean f(or4 or4Var) {
        boolean z;
        if (this.i) {
            return this.e;
        }
        lm2 d = mm2.d(or4Var);
        if (d != null && (z = d.c)) {
            u4f.p(z);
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
            if (i4 >= 29 && ((bool = x1f.a) == null || !bool.booleanValue())) {
                i3 = js.a(videoCapabilities, i, i2, d);
            } else {
                i3 = 0;
            }
            if (i3 != 2) {
                if (i3 == 1) {
                    StringBuilder o = gu2.o("sizeAndRate.cover, ", i, "x", i2, "@");
                    o.append(d);
                    h(o.toString());
                    return false;
                }
            }
            return true;
        }
        if (!a(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                HashSet hashSet = ux6.a;
                String str = this.a;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i2, i, d)) {
                    StringBuilder o2 = gu2.o("sizeAndRate.rotated, ", i, "x", i2, "@");
                    o2.append(d);
                    StringBuilder l = pvb.l("AssumedSupport [", o2.toString(), "] [", str, ", ");
                    l.append(this.b);
                    l.append("] [");
                    l.append(dkc.a);
                    l.append("]");
                    vnd.b("MediaCodecInfo", l.toString());
                    return true;
                }
            }
            StringBuilder o3 = gu2.o("sizeAndRate.support, ", i, "x", i2, "@");
            o3.append(d);
            h(o3.toString());
            return false;
        }
        return true;
    }

    public final void h(String str) {
        StringBuilder p = er8.p("NoSupport [", str, "] [");
        p.append(this.a);
        p.append(", ");
        p.append(this.b);
        p.append("] [");
        p.append(dkc.a);
        p.append("]");
        vnd.b("MediaCodecInfo", p.toString());
    }

    public final String toString() {
        return this.a;
    }
}

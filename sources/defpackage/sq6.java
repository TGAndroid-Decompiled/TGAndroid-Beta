package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import j$.util.Objects;
import java.util.HashSet;
public final class sq6 {
    public static final nib m = cbi.a(new j60((byte) 4));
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

    public sq6(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z4;
        this.f = z5;
        this.h = z6;
        this.i = rj7.m(str2);
        this.l = -3.4028235E38f;
        this.j = -1;
        this.k = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Range<Double> achievableFrameRatesFor;
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(pjf.g(i, widthAlignment) * widthAlignment, pjf.g(i2, heightAlignment) * heightAlignment);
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

    public static defpackage.sq6 i(java.lang.String r11, java.lang.String r12, java.lang.String r13, android.media.MediaCodecInfo.CodecCapabilities r14, boolean r15, boolean r16, boolean r17, boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq6.i(java.lang.String, java.lang.String, java.lang.String, android.media.MediaCodecInfo$CodecCapabilities, boolean, boolean, boolean, boolean):sq6");
    }

    public final ma3 b(qq4 qq4Var, qq4 qq4Var2) {
        int i;
        qq4 qq4Var3;
        qq4 qq4Var4;
        int i2;
        int i3;
        String str = qq4Var.t;
        jm2 jm2Var = qq4Var.L;
        String str2 = qq4Var2.t;
        jm2 jm2Var2 = qq4Var2.L;
        boolean equals = Objects.equals(str, str2);
        boolean z = false;
        if (!equals) {
            i = 8;
        } else {
            i = 0;
        }
        if (this.i) {
            if (qq4Var.G != qq4Var2.G) {
                i |= 1024;
            }
            z = (qq4Var.A == qq4Var2.A && qq4Var.B == qq4Var2.B) ? true : true;
            if (!this.e && z) {
                i |= 512;
            }
            if ((!jm2.g(jm2Var) || !jm2.g(jm2Var2)) && !Objects.equals(jm2Var, jm2Var2)) {
                i |= 2048;
            }
            HashSet hashSet = xw6.a;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !qq4Var.c(qq4Var2)) {
                i |= 2;
            }
            int i4 = qq4Var.D;
            if (i4 != -1 && (i3 = qq4Var.E) != -1 && i4 == qq4Var2.D && i3 == qq4Var2.E && z) {
                i |= 2;
            }
            if (i == 0 && Objects.equals(qq4Var2.t, "video/dolby-vision")) {
                Pair c = zk2.c(qq4Var);
                Pair c2 = zk2.c(qq4Var2);
                if (c == null || c2 == null || !((Integer) c.first).equals(c2.first)) {
                    i |= 2;
                }
            }
            if (i == 0) {
                if (qq4Var.c(qq4Var2)) {
                    i2 = 3;
                } else {
                    i2 = 2;
                }
                return new ma3(this.a, qq4Var, qq4Var2, i2, 0);
            }
            qq4Var3 = qq4Var;
            qq4Var4 = qq4Var2;
        } else {
            qq4Var3 = qq4Var;
            qq4Var4 = qq4Var2;
            if (qq4Var3.N != qq4Var4.N) {
                i |= 4096;
            }
            if (qq4Var3.P != qq4Var4.P) {
                i |= 8192;
            }
            if (qq4Var3.Q != qq4Var4.Q) {
                i |= 16384;
            }
            String str3 = this.b;
            if (i == 0 && (str3.equals("audio/mp4a-latm") || str3.equals("audio/ac4"))) {
                Pair c3 = zk2.c(qq4Var3);
                Pair c4 = zk2.c(qq4Var4);
                if (c3 != null && c4 != null) {
                    int intValue = ((Integer) c3.first).intValue();
                    int intValue2 = ((Integer) c4.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new ma3(this.a, qq4Var3, qq4Var4, 3, 0);
                    }
                    if (str3.equals("audio/ac4") && c3.equals(c4)) {
                        return new ma3(this.a, qq4Var3, qq4Var4, 3, 0);
                    }
                }
            }
            if (i == 0 && (str3.equals("audio/eac3-joc") || str3.equals("audio/eac3"))) {
                return new ma3(this.a, qq4Var3, qq4Var4, 3, 0);
            }
            if (!qq4Var3.c(qq4Var4)) {
                i |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i |= 2;
            }
            if (i == 0) {
                return new ma3(this.a, qq4Var3, qq4Var4, 1, 0);
            }
        }
        return new ma3(this.a, qq4Var3, qq4Var4, 0, i);
    }

    public final boolean c(android.content.Context r21, defpackage.qq4 r22, boolean r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq6.c(android.content.Context, qq4, boolean):boolean");
    }

    public final boolean d(qq4 qq4Var) {
        if (Objects.equals(qq4Var.t, "audio/flac") && qq4Var.Q == 22 && Build.VERSION.SDK_INT < 34 && this.a.equals("c2.android.flac.decoder")) {
            return false;
        }
        return true;
    }

    public final boolean e(Context context, qq4 qq4Var) {
        int i;
        int i2;
        String str = qq4Var.t;
        String str2 = this.b;
        if ((!str2.equals(str) && !str2.equals(br6.c(qq4Var))) || !c(context, qq4Var, true) || !d(qq4Var)) {
            return false;
        }
        if (this.i) {
            int i3 = qq4Var.A;
            if (i3 > 0 && (i2 = qq4Var.B) > 0) {
                return g(i3, i2, qq4Var.F);
            }
        } else {
            int i4 = qq4Var.P;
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
            int i5 = qq4Var.N;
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
                    log.g("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.a + ", [" + maxInputChannelCount + " to " + i + "]");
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

    public final boolean f(qq4 qq4Var) {
        boolean z;
        if (this.i) {
            return this.e;
        }
        yk2 e = zk2.e(qq4Var);
        if (e != null && (z = e.c)) {
            a7i.q(z);
            if (e.a == 42) {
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
            if (i4 >= 29 && ((bool = p3i.a) == null || !bool.booleanValue())) {
                i3 = re.a(videoCapabilities, i, i2, d);
            } else {
                i3 = 0;
            }
            if (i3 != 2) {
                if (i3 == 1) {
                    StringBuilder p = os2.p("sizeAndRate.cover, ", i, "x", i2, "@");
                    p.append(d);
                    h(p.toString());
                    return false;
                }
            }
            return true;
        }
        if (!a(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                HashSet hashSet = xw6.a;
                String str = this.a;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i2, i, d)) {
                    StringBuilder p2 = os2.p("sizeAndRate.rotated, ", i, "x", i2, "@");
                    p2.append(d);
                    StringBuilder o = loa.o("AssumedSupport [", p2.toString(), "] [", str, ", ");
                    o.append(this.b);
                    o.append("] [");
                    o.append(pjf.a);
                    o.append("]");
                    log.b("MediaCodecInfo", o.toString());
                    return true;
                }
            }
            StringBuilder p3 = os2.p("sizeAndRate.support, ", i, "x", i2, "@");
            p3.append(d);
            h(p3.toString());
            return false;
        }
        return true;
    }

    public final void h(String str) {
        StringBuilder p = qp8.p("NoSupport [", str, "] [");
        p.append(this.a);
        p.append(", ");
        p.append(this.b);
        p.append("] [");
        p.append(pjf.a);
        p.append("]");
        log.b("MediaCodecInfo", p.toString());
    }

    public final String toString() {
        return this.a;
    }
}

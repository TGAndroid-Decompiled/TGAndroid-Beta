package defpackage;

import android.media.MediaCodecInfo;
import android.os.Build;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public abstract class bo6 {
    public static final HashMap a = new HashMap();

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayList.size() == 1 && ((sn6) arrayList.get(0)).a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(sn6.i("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false));
            }
            Collections.sort(arrayList, new kz0(new kr5((byte) 26), (byte) 4));
        }
        if (Build.VERSION.SDK_INT < 32 && arrayList.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((sn6) arrayList.get(0)).a)) {
            arrayList.add((sn6) arrayList.remove(0));
        }
    }

    public static MediaCodecInfo.CodecProfileLevel b(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    public static String c(ip4 ip4Var) {
        zk2 d;
        boolean z;
        String str = ip4Var.t;
        if ("audio/eac3-joc".equals(str)) {
            if (!Objects.equals(Build.MANUFACTURER, "Google")) {
                return "audio/eac3";
            }
            return null;
        } else if (!"audio/vnd.dts.hd".equals(str) && !"audio/vnd.dts.uhd;profile=p2".equals(str)) {
            if ("video/dolby-vision".equals(str) && (d = al2.d(ip4Var)) != null && (z = d.c)) {
                yye.p(z);
                int i = d.a;
                if (i != 16 && i != 256) {
                    if (i == 512) {
                        return "video/avc";
                    }
                    if (i == 1024) {
                        km2 km2Var = ip4Var.L;
                        if (km2Var == null || km2Var.c != 6 || km2Var.b != 1) {
                            return "video/av01";
                        }
                        return null;
                    }
                } else {
                    return "video/hevc";
                }
            }
            if ("video/mv-hevc".equals(str)) {
                return "video/hevc";
            }
            return null;
        } else {
            return "audio/vnd.dts";
        }
    }

    public static String d(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        String[] supportedTypes;
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        } else if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        } else if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        } else {
            if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
                return "audio/x-lg-flac";
            }
            if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
                return "audio/lg-ac3";
            }
            return null;
        }
    }

    public static synchronized List e(String str, boolean z, boolean z2) {
        synchronized (bo6.class) {
            xn6 xn6Var = new xn6(str, z, z2);
            HashMap hashMap = a;
            List list = (List) hashMap.get(xn6Var);
            if (list != null) {
                return list;
            }
            ArrayList f = f(xn6Var, new o31(z, z2, str.equals("video/mv-hevc")));
            if (z && f.isEmpty() && Build.VERSION.SDK_INT == 23) {
                f = f(xn6Var, new cdf((byte) 21));
                if (!f.isEmpty()) {
                    bid.f("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((sn6) f.get(0)).a);
                }
            }
            a(str, f);
            op5 q = op5.q(f);
            hashMap.put(xn6Var, q);
            return q;
        }
    }

    public static java.util.ArrayList f(defpackage.xn6 r20, defpackage.zn6 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bo6.f(xn6, zn6):java.util.ArrayList");
    }

    public static rb9 g(ip4 ip4Var, boolean z, boolean z2) {
        Iterable e;
        List e2 = e(ip4Var.t, z, z2);
        String c = c(ip4Var);
        if (c == null) {
            mp5 mp5Var = op5.b;
            e = rb9.e;
        } else {
            e = e(c, z, z2);
        }
        lp5 p = op5.p();
        p.d(e2);
        p.d(e);
        return p.f();
    }

    public static boolean h(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
        if (!mediaCodecInfo.isEncoder()) {
            if (z || !str.endsWith(".secure")) {
                int i = Build.VERSION.SDK_INT;
                if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(Build.MANUFACTURER))) {
                    String str3 = Build.DEVICE;
                    if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                        return false;
                    }
                }
                if (i != 23 || !"audio/eac3-joc".equals(str2) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean i(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isHardwareAccelerated();
        }
        return !j(mediaCodecInfo, str);
    }

    public static boolean j(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (!lh7.i(str)) {
            String c = gud.c(mediaCodecInfo.getName());
            if (!c.startsWith("arc.")) {
                if (!c.startsWith("omx.google.") && !c.startsWith("omx.ffmpeg.")) {
                    if ((!c.startsWith("omx.sec.") || !c.contains(".sw.")) && !c.equals("omx.qcom.video.decoder.hevcswvdec") && !c.startsWith("c2.android.") && !c.startsWith("c2.google.")) {
                        if (c.startsWith("omx.") || c.startsWith("c2.")) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }
}

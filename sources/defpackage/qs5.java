package defpackage;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class qs5 implements nd8 {
    public final ns5 a;
    public final js5 b;
    public static final Pattern c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern d = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");
    public static final Pattern e = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");
    public static final Pattern f = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");
    public static final Pattern h = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");
    public static final Pattern n = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern r = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");
    public static final Pattern s = Pattern.compile("SAMPLE-RATE=(\\d+)\\b");
    public static final Pattern w = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");
    public static final Pattern x = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern y = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern H = Pattern.compile("MIME=\"(.+?)\"");
    public static final Pattern I = Pattern.compile("CACHED=\"(.+?)\"");
    public static final Pattern J = Pattern.compile("DOCID=\"(.+?)\"");
    public static final Pattern K = Pattern.compile("DOCFILENAME=\"(.+?)\"");
    public static final Pattern L = Pattern.compile("ACCOUNT=\"(.+?)\"");
    public static final Pattern M = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern N = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern O = Pattern.compile("SCORE=([\\d\\.]+)\\b");
    public static final Pattern P = Pattern.compile("SERVER-URI=\"((?:.|\f)+?)\"");
    public static final Pattern Q = Pattern.compile("PATHWAY-ID=\"((?:.|\f)+?)\"");
    public static final Pattern R = Pattern.compile("STABLE-VARIANT-ID=\"((?:.|\f)+?)\"");
    public static final Pattern S = Pattern.compile("STABLE-RENDITION-ID=\"((?:.|\f)+?)\"");
    public static final Pattern T = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern U = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    public static final Pattern V = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");
    public static final Pattern W = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    public static final Pattern X = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern Y = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern Z = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    public static final Pattern a0 = a("CAN-SKIP-DATERANGES");
    public static final Pattern b0 = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    public static final Pattern c0 = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern d0 = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern e0 = a("CAN-BLOCK-RELOAD");
    public static final Pattern f0 = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern g0 = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern h0 = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern i0 = Pattern.compile("LAST-MSN=(\\d+)\\b");
    public static final Pattern j0 = Pattern.compile("LAST-PART=(\\d+)\\b");
    public static final Pattern k0 = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern l0 = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern m0 = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern n0 = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    public static final Pattern o0 = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    public static final Pattern p0 = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern q0 = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");
    public static final Pattern r0 = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");
    public static final Pattern s0 = Pattern.compile("URI=\"((?:.|\f)+?)\"");
    public static final Pattern t0 = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern u0 = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern v0 = Pattern.compile("TYPE=(PART|MAP)");
    public static final Pattern w0 = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");
    public static final Pattern x0 = Pattern.compile("NAME=\"((?:.|\f)+?)\"");
    public static final Pattern y0 = Pattern.compile("QUERYPARAM=\"((?:.|\f)+?)\"");
    public static final Pattern z0 = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");
    public static final Pattern A0 = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");
    public static final Pattern B0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern C0 = a("AUTOSELECT");
    public static final Pattern D0 = a("DEFAULT");
    public static final Pattern E0 = a("FORCED");
    public static final Pattern F0 = a("INDEPENDENT");
    public static final Pattern G0 = a("GAP");
    public static final Pattern H0 = a("PRECISE");
    public static final Pattern I0 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");
    public static final Pattern J0 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");
    public static final Pattern K0 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");
    public static final Pattern L0 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");
    public static final Pattern M0 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");
    public static final Pattern N0 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");
    public static final Pattern O0 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");
    public static final Pattern P0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");
    public static final Pattern Q0 = a("END-ON-NEXT");
    public static final Pattern R0 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");
    public static final Pattern S0 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");
    public static final Pattern T0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern U0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");
    public static final Pattern V0 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");
    public static final Pattern W0 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");
    public static final Pattern X0 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");
    public static final Pattern Y0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");
    public static final Pattern Z0 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");
    public static final Pattern a1 = Pattern.compile("X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b");
    public static final Pattern b1 = Pattern.compile("X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b");
    public static final Pattern c1 = Pattern.compile("X-SKIP-CONTROL-LABEL-ID=\"((?:.|\f)+?)\"");
    public static final Pattern d1 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");
    public static final Pattern e1 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public qs5(ns5 ns5Var, js5 js5Var) {
        this.a = ns5Var;
        this.b = js5Var;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static vw3 b(String str, uw3[] uw3VarArr) {
        uw3[] uw3VarArr2 = new uw3[uw3VarArr.length];
        for (int i = 0; i < uw3VarArr.length; i++) {
            uw3 uw3Var = uw3VarArr[i];
            uw3VarArr2[i] = new uw3(uw3Var.b, uw3Var.c, uw3Var.d, null);
        }
        return new vw3(str, true, uw3VarArr2);
    }

    public static uw3 c(String str, String str2, HashMap hashMap, uz4 uz4Var) {
        String j = j(str, r0, "1", hashMap, uz4Var);
        boolean equals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = s0;
        if (equals) {
            String k = k(str, pattern, hashMap, uz4Var);
            return new uw3(r71.e, null, "video/mp4", Base64.decode(k.substring(k.indexOf(44)), 0));
        } else if ("com.widevine".equals(str2)) {
            UUID uuid = r71.e;
            String str3 = ovc.a;
            return new uw3(uuid, null, "hls", str.getBytes(StandardCharsets.UTF_8));
        } else if (!"com.microsoft.playready".equals(str2) || !"1".equals(j)) {
            return null;
        } else {
            String k2 = k(str, pattern, hashMap, uz4Var);
            byte[] decode = Base64.decode(k2.substring(k2.indexOf(44)), 0);
            UUID uuid2 = r71.f;
            return new uw3(uuid2, null, "video/mp4", ejf.a(uuid2, null, decode));
        }
    }

    public static defpackage.js5 d(defpackage.ns5 r140, defpackage.js5 r141, defpackage.re3 r142, android.net.Uri r143, defpackage.uz4 r144) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs5.d(ns5, js5, re3, android.net.Uri, uz4):js5");
    }

    public static defpackage.ns5 e(defpackage.re3 r51, android.net.Uri r52, defpackage.uz4 r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs5.e(re3, android.net.Uri, uz4):ns5");
    }

    public static boolean f(String str, Pattern pattern, uz4 uz4Var) {
        int i = uz4.b;
        Matcher b = uz4Var.b(pattern, str);
        if (b.find()) {
            return "YES".equals(b.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern, double d2, uz4 uz4Var) {
        int i = uz4.b;
        Matcher b = uz4Var.b(pattern, str);
        if (b.find()) {
            String group = b.group(1);
            group.getClass();
            return Double.parseDouble(group);
        }
        return d2;
    }

    public static int h(String str, Pattern pattern, uz4 uz4Var) {
        int i = uz4.b;
        Matcher b = uz4Var.b(pattern, str);
        if (b.find()) {
            String group = b.group(1);
            group.getClass();
            return Integer.parseInt(group);
        }
        return -1;
    }

    public static long i(String str, Pattern pattern, uz4 uz4Var) {
        int i = uz4.b;
        Matcher b = uz4Var.b(pattern, str);
        if (b.find()) {
            String group = b.group(1);
            group.getClass();
            return Long.parseLong(group);
        }
        return -1L;
    }

    public static String j(String str, Pattern pattern, String str2, Map map, uz4 uz4Var) {
        int i = uz4.b;
        Matcher b = uz4Var.b(pattern, str);
        if (b.find()) {
            str2 = b.group(1);
            str2.getClass();
        }
        if (!map.isEmpty() && str2 != null) {
            return l(str2, map, uz4Var);
        }
        return str2;
    }

    public static String k(String str, Pattern pattern, Map map, uz4 uz4Var) {
        String j = j(str, pattern, null, map, uz4Var);
        if (j != null) {
            return j;
        }
        throw md8.b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String l(String str, Map map, uz4 uz4Var) {
        int i = uz4.b;
        Matcher b = uz4Var.b(d1, str);
        StringBuffer stringBuffer = new StringBuffer();
        while (b.find()) {
            String group = b.group(1);
            if (map.containsKey(group)) {
                b.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(group)));
            }
        }
        b.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static void m(String str, HashMap hashMap) {
        if (!hashMap.containsKey(str)) {
            return;
        }
        throw md8.b("duplicate variable name \"" + str + "\"", null);
    }

    @Override
    public final java.lang.Object b1(android.net.Uri r8, defpackage.mb3 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qs5.b1(android.net.Uri, mb3):java.lang.Object");
    }
}

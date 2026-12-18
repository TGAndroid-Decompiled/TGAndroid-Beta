package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
public final class mc7 {
    public static final vz5 f;
    public static final gm1 g;
    public static final HashMap h;
    public static final mc7 i;
    public static final hn4 j;
    public final String a;
    public final String b;
    public final vz5 c;
    public String d;
    public int e;

    static {
        vz5 vz5Var;
        String c = vde.c(StandardCharsets.UTF_8.name());
        hn4 hn4Var = new hn4((byte) 10);
        sje.a("charset", c);
        bt2 bt2Var = (bt2) hn4Var.b;
        if (bt2Var == null) {
            bt2Var = bt2.b();
            hn4Var.b = bt2Var;
        }
        oz5 oz5Var = (oz5) bt2Var.get("charset");
        if (oz5Var == null) {
            xu4 xu4Var = uz5.b;
            sje.b(4, "expectedSize");
            oz5Var = new nz5(4);
            bt2 bt2Var2 = (bt2) hn4Var.b;
            if (bt2Var2 == null) {
                bt2Var2 = bt2.b();
                hn4Var.b = bt2Var2;
            }
            bt2Var2.put("charset", oz5Var);
        }
        oz5Var.a(c);
        bt2 bt2Var3 = (bt2) hn4Var.b;
        if (bt2Var3 == null) {
            vz5Var = p84.h;
        } else {
            Set entrySet = bt2Var3.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                vz5Var = p84.h;
            } else {
                ys2 ys2Var = (ys2) entrySet;
                lq lqVar = new lq(ys2Var.b.size());
                Iterator it = ys2Var.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    hp9 g2 = ((sz5) entry.getValue()).g();
                    lqVar.x(key, g2);
                    i2 += g2.d;
                }
                vz5Var = new vz5(lqVar.d(true), i2);
            }
        }
        f = vz5Var;
        hm1 hm1Var = hm1.d;
        hm1 hm1Var2 = hm1.e;
        hm1Var2.getClass();
        im1 im1Var = new im1(hm1Var2);
        hm1Var.getClass();
        g = new gm1(new gm1(new gm1(hm1Var, im1Var), new km1(' ', (byte) 1)), nm1.a("()<>@,;:\\\"/[]?=").c());
        nm1.a("\"\\\r").c().getClass();
        nm1.a(" \t\r\n");
        h = new HashMap();
        a("*", "*");
        a("text", "*");
        a("image", "*");
        a("audio", "*");
        a("video", "*");
        a("application", "*");
        a("font", "*");
        b("text", "cache-manifest");
        b("text", "css");
        b("text", "csv");
        b("text", "html");
        b("text", "calendar");
        b("text", "markdown");
        b("text", "plain");
        b("text", "javascript");
        b("text", "tab-separated-values");
        b("text", "vcard");
        b("text", "vnd.wap.wml");
        b("text", "xml");
        b("text", "vtt");
        a("image", "bmp");
        a("image", "x-canon-crw");
        a("image", "gif");
        a("image", "vnd.microsoft.icon");
        a("image", "jpeg");
        a("image", "png");
        a("image", "vnd.adobe.photoshop");
        b("image", "svg+xml");
        a("image", "tiff");
        a("image", "webp");
        a("image", "heif");
        a("image", "jp2");
        a("audio", "mp4");
        a("audio", "mpeg");
        a("audio", "ogg");
        a("audio", "webm");
        a("audio", "l16");
        a("audio", "l24");
        a("audio", "basic");
        a("audio", "aac");
        a("audio", "vorbis");
        a("audio", "x-ms-wma");
        a("audio", "x-ms-wax");
        a("audio", "vnd.rn-realaudio");
        a("audio", "vnd.wave");
        a("video", "mp4");
        a("video", "mpeg");
        a("video", "ogg");
        a("video", "quicktime");
        a("video", "webm");
        a("video", "x-ms-wmv");
        a("video", "x-flv");
        a("video", "3gpp");
        a("video", "3gpp2");
        b("application", "xml");
        b("application", "atom+xml");
        a("application", "x-bzip2");
        b("application", "dart");
        a("application", "vnd.apple.pkpass");
        a("application", "vnd.ms-fontobject");
        a("application", "epub+zip");
        a("application", "x-www-form-urlencoded");
        a("application", "pkcs12");
        a("application", "binary");
        a("application", "geo+json");
        a("application", "x-gzip");
        a("application", "hal+json");
        b("application", "javascript");
        a("application", "jose");
        a("application", "jose+json");
        i = b("application", "json");
        a("application", "jwt");
        b("application", "manifest+json");
        a("application", "vnd.google-earth.kml+xml");
        a("application", "vnd.google-earth.kmz");
        a("application", "mbox");
        a("application", "x-apple-aspen-config");
        a("application", "vnd.ms-excel");
        a("application", "vnd.ms-outlook");
        a("application", "vnd.ms-powerpoint");
        a("application", "msword");
        a("application", "dash+xml");
        a("application", "wasm");
        a("application", "x-nacl");
        a("application", "x-pnacl");
        a("application", "octet-stream");
        a("application", "ogg");
        a("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
        a("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
        a("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        a("application", "vnd.oasis.opendocument.graphics");
        a("application", "vnd.oasis.opendocument.presentation");
        a("application", "vnd.oasis.opendocument.spreadsheet");
        a("application", "vnd.oasis.opendocument.text");
        b("application", "opensearchdescription+xml");
        a("application", "pdf");
        a("application", "postscript");
        a("application", "protobuf");
        b("application", "rdf+xml");
        b("application", "rtf");
        a("application", "font-sfnt");
        a("application", "x-shockwave-flash");
        a("application", "vnd.sketchup.skp");
        b("application", "soap+xml");
        a("application", "x-tar");
        a("application", "font-woff");
        a("application", "font-woff2");
        b("application", "xhtml+xml");
        b("application", "xrd+xml");
        a("application", "zip");
        a("font", "collection");
        a("font", "otf");
        a("font", "sfnt");
        a("font", "ttf");
        a("font", "woff");
        a("font", "woff2");
        j = new hn4(new ix2("; ", (byte) 1), (byte) 11);
    }

    public mc7(String str, String str2, vz5 vz5Var) {
        this.a = str;
        this.b = str2;
        this.c = vz5Var;
    }

    public static void a(String str, String str2) {
        mc7 mc7Var = new mc7(str, str2, p84.h);
        h.put(mc7Var, mc7Var);
    }

    public static mc7 b(String str, String str2) {
        mc7 mc7Var = new mc7(str, str2, f);
        h.put(mc7Var, mc7Var);
        StandardCharsets.UTF_8.getClass();
        return mc7Var;
    }

    public final ix6 c() {
        return new ix6(this.c.a(), new br4(new p51((byte) 13), (byte) 14));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof mc7) {
                mc7 mc7Var = (mc7) obj;
                if (this.a.equals(mc7Var.a) && this.b.equals(mc7Var.b) && c().equals(mc7Var.c())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i2 = this.e;
        if (i2 == 0) {
            int hashCode = Arrays.hashCode(new Object[]{this.a, this.b, c()});
            this.e = hashCode;
            return hashCode;
        }
        return i2;
    }

    public final String toString() {
        String str = this.d;
        if (str == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append('/');
            sb.append(this.b);
            vz5 vz5Var = this.c;
            if (vz5Var.l() != 0) {
                sb.append("; ");
                Collection g2 = new qv7(vz5Var, new br4(new p51((byte) 12), (byte) 14)).g();
                hn4 hn4Var = j;
                hn4Var.getClass();
                try {
                    hn4Var.G0(sb, g2.iterator());
                } catch (IOException e) {
                    tr7.i(e);
                    return null;
                }
            }
            String sb2 = sb.toString();
            this.d = sb2;
            return sb2;
        }
        return str;
    }
}

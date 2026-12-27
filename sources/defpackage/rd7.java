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
public final class rd7 {
    public static final u06 f;
    public static final ym1 g;
    public static final HashMap h;
    public static final rd7 i;
    public static final kc5 j;
    public final String a;
    public final String b;
    public final u06 c;
    public String d;
    public int e;

    static {
        u06 u06Var;
        String c = xzf.c(StandardCharsets.UTF_8.name());
        kc5 kc5Var = new kc5((byte) 3);
        u5g.a("charset", c);
        wt2 wt2Var = (wt2) kc5Var.b;
        if (wt2Var == null) {
            wt2Var = wt2.b();
            kc5Var.b = wt2Var;
        }
        n06 n06Var = (n06) wt2Var.get("charset");
        if (n06Var == null) {
            vv4 vv4Var = t06.b;
            u5g.b(4, "expectedSize");
            n06Var = new m06(4);
            wt2 wt2Var2 = (wt2) kc5Var.b;
            if (wt2Var2 == null) {
                wt2Var2 = wt2.b();
                kc5Var.b = wt2Var2;
            }
            wt2Var2.put("charset", n06Var);
        }
        n06Var.a(c);
        wt2 wt2Var3 = (wt2) kc5Var.b;
        if (wt2Var3 == null) {
            u06Var = q94.h;
        } else {
            Set entrySet = wt2Var3.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                u06Var = q94.h;
            } else {
                tt2 tt2Var = (tt2) entrySet;
                jr jrVar = new jr(tt2Var.b.size());
                Iterator it = tt2Var.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    tq9 g2 = ((r06) entry.getValue()).g();
                    jrVar.x(key, g2);
                    i2 += g2.d;
                }
                u06Var = new u06(jrVar.e(true), i2);
            }
        }
        f = u06Var;
        zm1 zm1Var = zm1.d;
        zm1 zm1Var2 = zm1.e;
        zm1Var2.getClass();
        an1 an1Var = new an1(zm1Var2);
        zm1Var.getClass();
        g = new ym1(new ym1(new ym1(zm1Var, an1Var), new cn1(' ', (byte) 1)), fn1.a("()<>@,;:\\\"/[]?=").c());
        fn1.a("\"\\\r").c().getClass();
        fn1.a(" \t\r\n");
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
        j = new kc5(new dw3("; ", (byte) 1), (byte) 4);
    }

    public rd7(String str, String str2, u06 u06Var) {
        this.a = str;
        this.b = str2;
        this.c = u06Var;
    }

    public static void a(String str, String str2) {
        rd7 rd7Var = new rd7(str, str2, q94.h);
        h.put(rd7Var, rd7Var);
    }

    public static rd7 b(String str, String str2) {
        rd7 rd7Var = new rd7(str, str2, f);
        h.put(rd7Var, rd7Var);
        StandardCharsets.UTF_8.getClass();
        return rd7Var;
    }

    public final ly6 c() {
        return new ly6(this.c.a(), new zo4(new j61((byte) 13), (byte) 15));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof rd7) {
                rd7 rd7Var = (rd7) obj;
                if (this.a.equals(rd7Var.a) && this.b.equals(rd7Var.b) && c().equals(rd7Var.c())) {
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
            u06 u06Var = this.c;
            if (u06Var.l() != 0) {
                sb.append("; ");
                Collection g2 = new xw7(u06Var, new zo4(new j61((byte) 12), (byte) 15)).g();
                kc5 kc5Var = j;
                kc5Var.getClass();
                try {
                    kc5Var.O0(sb, g2.iterator());
                } catch (IOException e) {
                    bt7.j(e);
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

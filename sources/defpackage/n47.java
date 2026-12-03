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
public final class n47 {
    public static final ls5 f;
    public static final al1 g;
    public static final HashMap h;
    public static final n47 i;
    public static final ap3 j;
    public final String a;
    public final String b;
    public final ls5 c;
    public String d;
    public int e;

    static {
        ls5 ls5Var;
        String c = gyd.c(StandardCharsets.UTF_8.name());
        e3e.a("charset", c);
        cr2 b = cr2.b();
        ds5 ds5Var = (ds5) b.get("charset");
        if (ds5Var == null) {
            is5 is5Var = ks5.b;
            e3e.b(4, "expectedSize");
            ds5Var = new cs5(4);
            b.put("charset", ds5Var);
        }
        ds5Var.a(c);
        Set entrySet = b.entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            ls5Var = z44.h;
        } else {
            zq2 zq2Var = (zq2) entrySet;
            xp xpVar = new xp(zq2Var.b.size());
            Iterator it = zq2Var.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                te9 f2 = ((hs5) entry.getValue()).f();
                xpVar.x(key, f2);
                i2 += f2.d;
            }
            ls5Var = new ls5(xpVar.e(true), i2);
        }
        f = ls5Var;
        bl1 bl1Var = bl1.d;
        bl1 bl1Var2 = bl1.e;
        bl1Var2.getClass();
        cl1 cl1Var = new cl1(bl1Var2);
        bl1Var.getClass();
        g = new al1(new al1(new al1(bl1Var, cl1Var), new el1(' ', (byte) 1)), hl1.a("()<>@,;:\\\"/[]?=").c());
        hl1.a("\"\\\r").c().getClass();
        hl1.a(" \t\r\n");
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
        j = new ap3(new se3("; "), (byte) 11);
    }

    public n47(String str, String str2, ls5 ls5Var) {
        this.a = str;
        this.b = str2;
        this.c = ls5Var;
    }

    public static void a(String str, String str2) {
        n47 n47Var = new n47(str, str2, z44.h);
        h.put(n47Var, n47Var);
    }

    public static n47 b(String str, String str2) {
        n47 n47Var = new n47(str, str2, f);
        h.put(n47Var, n47Var);
        StandardCharsets.UTF_8.getClass();
        return n47Var;
    }

    public final to6 c() {
        return new to6(this.c.a(), new do4(new o41((byte) 13), (byte) 14));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof n47) {
                n47 n47Var = (n47) obj;
                if (this.a.equals(n47Var.a) && this.b.equals(n47Var.b) && c().equals(n47Var.c())) {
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
            ls5 ls5Var = this.c;
            if (ls5Var.f != 0) {
                sb.append("; ");
                Collection g2 = new in7(ls5Var, new do4(new o41((byte) 12), (byte) 14)).g();
                ap3 ap3Var = j;
                ap3Var.getClass();
                try {
                    ap3Var.u(sb, g2.iterator());
                } catch (IOException e) {
                    c37.c(e);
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

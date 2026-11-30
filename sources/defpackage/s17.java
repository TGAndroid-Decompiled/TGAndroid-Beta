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
public final class s17 {
    public static final pp5 f;
    public static final ak1 g;
    public static final HashMap h;
    public static final s17 i;
    public static final jj3 j;
    public final String a;
    public final String b;
    public final pp5 c;
    public String d;
    public int e;

    static {
        pp5 pp5Var;
        String c = gud.c(StandardCharsets.UTF_8.name());
        xyd.a("charset", c);
        up2 b = up2.b();
        hp5 hp5Var = (hp5) b.get("charset");
        if (hp5Var == null) {
            mp5 mp5Var = op5.b;
            xyd.b(4, "expectedSize");
            hp5Var = new gp5(4);
            b.put("charset", hp5Var);
        }
        hp5Var.a(c);
        Set entrySet = b.entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            pp5Var = e34.h;
        } else {
            rp2 rp2Var = (rp2) entrySet;
            kp kpVar = new kp(rp2Var.b.size());
            Iterator it = rp2Var.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                rb9 f2 = ((lp5) entry.getValue()).f();
                kpVar.x(key, f2);
                i2 += f2.d;
            }
            pp5Var = new pp5(kpVar.d(true), i2);
        }
        f = pp5Var;
        bk1 bk1Var = bk1.d;
        bk1 bk1Var2 = bk1.e;
        bk1Var2.getClass();
        ck1 ck1Var = new ck1(bk1Var2);
        bk1Var.getClass();
        g = new ak1(new ak1(new ak1(bk1Var, ck1Var), new ek1(' ', (byte) 1)), hk1.a("()<>@,;:\\\"/[]?=").c());
        hk1.a("\"\\\r").c().getClass();
        hk1.a(" \t\r\n");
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
        j = new jj3(new px5("; ", (byte) 0), (byte) 14);
    }

    public s17(String str, String str2, pp5 pp5Var) {
        this.a = str;
        this.b = str2;
        this.c = pp5Var;
    }

    public static void a(String str, String str2) {
        s17 s17Var = new s17(str, str2, e34.h);
        h.put(s17Var, s17Var);
    }

    public static s17 b(String str, String str2) {
        s17 s17Var = new s17(str, str2, f);
        h.put(s17Var, s17Var);
        StandardCharsets.UTF_8.getClass();
        return s17Var;
    }

    public final xl6 c() {
        return new xl6(this.c.a(), new hk4(new q31((byte) 13), (byte) 14));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof s17) {
                s17 s17Var = (s17) obj;
                if (this.a.equals(s17Var.a) && this.b.equals(s17Var.b) && c().equals(s17Var.c())) {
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
            pp5 pp5Var = this.c;
            if (pp5Var.f != 0) {
                sb.append("; ");
                Collection g2 = new qk7(pp5Var, new hk4(new q31((byte) 12), (byte) 14)).g();
                jj3 jj3Var = j;
                jj3Var.getClass();
                try {
                    jj3Var.g(sb, g2.iterator());
                } catch (IOException e) {
                    l07.e(e);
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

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
public final class u27 {
    public static final tq5 f;
    public static final ak1 g;
    public static final HashMap h;
    public static final u27 i;
    public static final h44 j;
    public final String a;
    public final String b;
    public final tq5 c;
    public String d;
    public int e;

    static {
        tq5 tq5Var;
        String c = dwd.c(StandardCharsets.UTF_8.name());
        x0e.a("charset", c);
        vp2 b = vp2.b();
        lq5 lq5Var = (lq5) b.get("charset");
        if (lq5Var == null) {
            qq5 qq5Var = sq5.b;
            x0e.b(4, "expectedSize");
            lq5Var = new kq5(4);
            b.put("charset", lq5Var);
        }
        lq5Var.a(c);
        Set entrySet = b.entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            tq5Var = h34.h;
        } else {
            sp2 sp2Var = (sp2) entrySet;
            kp kpVar = new kp(sp2Var.b.size());
            Iterator it = sp2Var.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                yc9 f2 = ((pq5) entry.getValue()).f();
                kpVar.x(key, f2);
                i2 += f2.d;
            }
            tq5Var = new tq5(kpVar.d(true), i2);
        }
        f = tq5Var;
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
        j = new h44(new sy5("; ", (byte) 0), (byte) 12);
    }

    public u27(String str, String str2, tq5 tq5Var) {
        this.a = str;
        this.b = str2;
        this.c = tq5Var;
    }

    public static void a(String str, String str2) {
        u27 u27Var = new u27(str, str2, h34.h);
        h.put(u27Var, u27Var);
    }

    public static u27 b(String str, String str2) {
        u27 u27Var = new u27(str, str2, f);
        h.put(u27Var, u27Var);
        StandardCharsets.UTF_8.getClass();
        return u27Var;
    }

    public final bn6 c() {
        return new bn6(this.c.a(), new bj4(new q31((byte) 13), (byte) 14));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof u27) {
                u27 u27Var = (u27) obj;
                if (this.a.equals(u27Var.a) && this.b.equals(u27Var.b) && c().equals(u27Var.c())) {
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
            tq5 tq5Var = this.c;
            if (tq5Var.f != 0) {
                sb.append("; ");
                Collection g2 = new sl7(tq5Var, new bj4(new q31((byte) 12), (byte) 14)).g();
                h44 h44Var = j;
                h44Var.getClass();
                try {
                    h44Var.C(sb, g2.iterator());
                } catch (IOException e) {
                    j17.c(e);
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

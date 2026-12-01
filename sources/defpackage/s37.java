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
public final class s37 {
    public static final pr5 f;
    public static final mk1 g;
    public static final HashMap h;
    public static final s37 i;
    public static final eo3 j;
    public final String a;
    public final String b;
    public final pr5 c;
    public String d;
    public int e;

    static {
        pr5 pr5Var;
        String c = dxd.c(StandardCharsets.UTF_8.name());
        b2e.a("charset", c);
        oq2 b = oq2.b();
        hr5 hr5Var = (hr5) b.get("charset");
        if (hr5Var == null) {
            mr5 mr5Var = or5.b;
            b2e.b(4, "expectedSize");
            hr5Var = new gr5(4);
            b.put("charset", hr5Var);
        }
        hr5Var.a(c);
        Set entrySet = b.entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            pr5Var = d44.h;
        } else {
            lq2 lq2Var = (lq2) entrySet;
            jp jpVar = new jp(lq2Var.b.size());
            Iterator it = lq2Var.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                zd9 f2 = ((lr5) entry.getValue()).f();
                jpVar.x(key, f2);
                i2 += f2.d;
            }
            pr5Var = new pr5(jpVar.e(true), i2);
        }
        f = pr5Var;
        nk1 nk1Var = nk1.d;
        nk1 nk1Var2 = nk1.e;
        nk1Var2.getClass();
        ok1 ok1Var = new ok1(nk1Var2);
        nk1Var.getClass();
        g = new mk1(new mk1(new mk1(nk1Var, ok1Var), new qk1(' ', (byte) 1)), tk1.a("()<>@,;:\\\"/[]?=").c());
        tk1.a("\"\\\r").c().getClass();
        tk1.a(" \t\r\n");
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
        j = new eo3(new yd3("; ", (byte) 1), (byte) 13);
    }

    public s37(String str, String str2, pr5 pr5Var) {
        this.a = str;
        this.b = str2;
        this.c = pr5Var;
    }

    public static void a(String str, String str2) {
        s37 s37Var = new s37(str, str2, d44.h);
        h.put(s37Var, s37Var);
    }

    public static s37 b(String str, String str2) {
        s37 s37Var = new s37(str, str2, f);
        h.put(s37Var, s37Var);
        StandardCharsets.UTF_8.getClass();
        return s37Var;
    }

    public final yn6 c() {
        return new yn6(this.c.a(), new th4(new b41((byte) 13), (byte) 16));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof s37) {
                s37 s37Var = (s37) obj;
                if (this.a.equals(s37Var.a) && this.b.equals(s37Var.b) && c().equals(s37Var.c())) {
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
            pr5 pr5Var = this.c;
            if (pr5Var.f != 0) {
                sb.append("; ");
                Collection g2 = new rm7(pr5Var, new th4(new b41((byte) 12), (byte) 16)).g();
                eo3 eo3Var = j;
                eo3Var.getClass();
                try {
                    eo3Var.u(sb, g2.iterator());
                } catch (IOException e) {
                    h27.c(e);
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

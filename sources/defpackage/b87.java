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
public final class b87 {
    public static final gv5 f;
    public static final ol1 g;
    public static final HashMap h;
    public static final b87 i;
    public static final nk4 j;
    public final String a;
    public final String b;
    public final gv5 c;
    public String d;
    public int e;

    static {
        gv5 gv5Var;
        String c = aug.c(StandardCharsets.UTF_8.name());
        int i2 = 0;
        be3 be3Var = new be3((byte) 14, false);
        seh.a("charset", c);
        ir2 ir2Var = (ir2) be3Var.b;
        if (ir2Var == null) {
            ir2Var = ir2.b();
            be3Var.b = ir2Var;
        }
        zu5 zu5Var = (zu5) ir2Var.get("charset");
        if (zu5Var == null) {
            yr4 yr4Var = fv5.b;
            seh.b(4, "expectedSize");
            zu5Var = new yu5(4);
            ir2 ir2Var2 = (ir2) be3Var.b;
            if (ir2Var2 == null) {
                ir2Var2 = ir2.b();
                be3Var.b = ir2Var2;
            }
            ir2Var2.put("charset", zu5Var);
        }
        zu5Var.a(c);
        ir2 ir2Var3 = (ir2) be3Var.b;
        if (ir2Var3 == null) {
            gv5Var = b64.h;
        } else {
            Set entrySet = ir2Var3.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                gv5Var = b64.h;
            } else {
                fr2 fr2Var = (fr2) entrySet;
                wq wqVar = new wq(fr2Var.b.size());
                Iterator it = fr2Var.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    gj9 g2 = ((dv5) entry.getValue()).g();
                    wqVar.x(key, g2);
                    i2 += g2.d;
                }
                gv5Var = new gv5(wqVar.d(true), i2);
            }
        }
        f = gv5Var;
        pl1 pl1Var = pl1.d;
        pl1 pl1Var2 = pl1.e;
        pl1Var2.getClass();
        ql1 ql1Var = new ql1(pl1Var2);
        pl1Var.getClass();
        g = new ol1(new ol1(new ol1(pl1Var, ql1Var), new sl1(' ', (byte) 1)), vl1.a("()<>@,;:\\\"/[]?=").c());
        vl1.a("\"\\\r").c().getClass();
        vl1.a(" \t\r\n");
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
        j = new nk4(new hx5("; "));
    }

    public b87(String str, String str2, gv5 gv5Var) {
        this.a = str;
        this.b = str2;
        this.c = gv5Var;
    }

    public static void a(String str, String str2) {
        b87 b87Var = new b87(str, str2, b64.h);
        h.put(b87Var, b87Var);
    }

    public static b87 b(String str, String str2) {
        b87 b87Var = new b87(str, str2, f);
        h.put(b87Var, b87Var);
        StandardCharsets.UTF_8.getClass();
        return b87Var;
    }

    public final us6 c() {
        return new us6(this.c.a(), new cf3(new h51((byte) 13), (byte) 19));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof b87) {
                b87 b87Var = (b87) obj;
                if (this.a.equals(b87Var.a) && this.b.equals(b87Var.b) && c().equals(b87Var.c())) {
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
            gv5 gv5Var = this.c;
            if (gv5Var.l() != 0) {
                sb.append("; ");
                Collection g2 = new yq7(gv5Var, new cf3(new h51((byte) 12), (byte) 19)).g();
                nk4 nk4Var = j;
                nk4Var.getClass();
                try {
                    nk4Var.l1(sb, g2.iterator());
                } catch (IOException e) {
                    dn7.j(e);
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

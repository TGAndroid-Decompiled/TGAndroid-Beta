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
public final class d57 {
    public static final zs5 f;
    public static final fl1 g;
    public static final HashMap h;
    public static final d57 i;
    public static final pm4 j;
    public final String a;
    public final String b;
    public final zs5 c;
    public String d;
    public int e;

    static {
        zs5 zs5Var;
        String c = a0e.c(StandardCharsets.UTF_8.name());
        z4e.a("charset", c);
        gr2 b = gr2.b();
        rs5 rs5Var = (rs5) b.get("charset");
        if (rs5Var == null) {
            ws5 ws5Var = ys5.b;
            z4e.b(4, "expectedSize");
            rs5Var = new qs5(4);
            b.put("charset", rs5Var);
        }
        rs5Var.a(c);
        Set entrySet = b.entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            zs5Var = d54.h;
        } else {
            dr2 dr2Var = (dr2) entrySet;
            cq cqVar = new cq(dr2Var.b.size());
            Iterator it = dr2Var.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                ig9 f2 = ((vs5) entry.getValue()).f();
                cqVar.x(key, f2);
                i2 += f2.d;
            }
            zs5Var = new zs5(cqVar.e(true), i2);
        }
        f = zs5Var;
        gl1 gl1Var = gl1.d;
        gl1 gl1Var2 = gl1.e;
        gl1Var2.getClass();
        hl1 hl1Var = new hl1(gl1Var2);
        gl1Var.getClass();
        g = new fl1(new fl1(new fl1(gl1Var, hl1Var), new jl1(' ', (byte) 1)), ml1.a("()<>@,;:\\\"/[]?=").c());
        ml1.a("\"\\\r").c().getClass();
        ml1.a(" \t\r\n");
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
        j = new pm4(new xe3("; "));
    }

    public d57(String str, String str2, zs5 zs5Var) {
        this.a = str;
        this.b = str2;
        this.c = zs5Var;
    }

    public static void a(String str, String str2) {
        d57 d57Var = new d57(str, str2, d54.h);
        h.put(d57Var, d57Var);
    }

    public static d57 b(String str, String str2) {
        d57 d57Var = new d57(str, str2, f);
        h.put(d57Var, d57Var);
        StandardCharsets.UTF_8.getClass();
        return d57Var;
    }

    public final jp6 c() {
        return new jp6(this.c.a(), new kt4(new t41((byte) 13), (byte) 12));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof d57) {
                d57 d57Var = (d57) obj;
                if (this.a.equals(d57Var.a) && this.b.equals(d57Var.b) && c().equals(d57Var.c())) {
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
            zs5 zs5Var = this.c;
            if (zs5Var.f != 0) {
                sb.append("; ");
                Collection g2 = new zn7(zs5Var, new kt4(new t41((byte) 12), (byte) 12)).g();
                pm4 pm4Var = j;
                pm4Var.getClass();
                try {
                    pm4Var.L(sb, g2.iterator());
                } catch (IOException e) {
                    s37.b(e);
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

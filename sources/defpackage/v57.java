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
public final class v57 {
    public static final cu5 f;
    public static final hl1 g;
    public static final HashMap h;
    public static final v57 i;
    public static final av4 j;
    public final String a;
    public final String b;
    public final cu5 c;
    public String d;
    public int e;

    static {
        cu5 cu5Var;
        String c = m0e.c(StandardCharsets.UTF_8.name());
        l5e.a("charset", c);
        kr2 b = kr2.b();
        ut5 ut5Var = (ut5) b.get("charset");
        if (ut5Var == null) {
            zt5 zt5Var = bu5.b;
            l5e.b(4, "expectedSize");
            ut5Var = new tt5(4);
            b.put("charset", ut5Var);
        }
        ut5Var.a(c);
        Set entrySet = b.entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            cu5Var = f54.h;
        } else {
            hr2 hr2Var = (hr2) entrySet;
            jq jqVar = new jq(hr2Var.b.size());
            Iterator it = hr2Var.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                dh9 f2 = ((yt5) entry.getValue()).f();
                jqVar.w(key, f2);
                i2 += f2.d;
            }
            cu5Var = new cu5(jqVar.e(true), i2);
        }
        f = cu5Var;
        il1 il1Var = il1.d;
        il1 il1Var2 = il1.e;
        il1Var2.getClass();
        jl1 jl1Var = new jl1(il1Var2);
        il1Var.getClass();
        g = new hl1(new hl1(new hl1(il1Var, jl1Var), new ll1(' ', (byte) 1)), ol1.a("()<>@,;:\\\"/[]?=").c());
        ol1.a("\"\\\r").c().getClass();
        ol1.a(" \t\r\n");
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
        j = new av4(new c26("; "));
    }

    public v57(String str, String str2, cu5 cu5Var) {
        this.a = str;
        this.b = str2;
        this.c = cu5Var;
    }

    public static void a(String str, String str2) {
        v57 v57Var = new v57(str, str2, f54.h);
        h.put(v57Var, v57Var);
    }

    public static v57 b(String str, String str2) {
        v57 v57Var = new v57(str, str2, f);
        h.put(v57Var, v57Var);
        StandardCharsets.UTF_8.getClass();
        return v57Var;
    }

    public final pq6 c() {
        return new pq6(this.c.a(), new dd3(new y41((byte) 13), (byte) 20));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof v57) {
                v57 v57Var = (v57) obj;
                if (this.a.equals(v57Var.a) && this.b.equals(v57Var.b) && c().equals(v57Var.c())) {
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
            cu5 cu5Var = this.c;
            if (cu5Var.f != 0) {
                sb.append("; ");
                Collection g2 = new to7(cu5Var, new dd3(new y41((byte) 12), (byte) 20)).g();
                av4 av4Var = j;
                av4Var.getClass();
                try {
                    av4Var.P(sb, g2.iterator());
                } catch (IOException e) {
                    k47.b(e);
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

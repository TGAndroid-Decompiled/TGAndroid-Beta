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
public final class q67 {
    public static final xu5 f;
    public static final kl1 g;
    public static final HashMap h;
    public static final q67 i;
    public static final t64 j;
    public final String a;
    public final String b;
    public final xu5 c;
    public String d;
    public int e;

    static {
        xu5 xu5Var;
        String c = f2e.c(StandardCharsets.UTF_8.name());
        i7e.a("charset", c);
        wr2 b = wr2.b();
        pu5 pu5Var = (pu5) b.get("charset");
        if (pu5Var == null) {
            uu5 uu5Var = wu5.b;
            i7e.b(4, "expectedSize");
            pu5Var = new ou5(4);
            b.put("charset", pu5Var);
        }
        pu5Var.a(c);
        Set entrySet = b.entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            xu5Var = t54.h;
        } else {
            tr2 tr2Var = (tr2) entrySet;
            kq kqVar = new kq(tr2Var.b.size());
            Iterator it = tr2Var.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                fi9 f2 = ((tu5) entry.getValue()).f();
                kqVar.w(key, f2);
                i2 += f2.d;
            }
            xu5Var = new xu5(kqVar.e(true), i2);
        }
        f = xu5Var;
        ll1 ll1Var = ll1.d;
        ll1 ll1Var2 = ll1.e;
        ll1Var2.getClass();
        ml1 ml1Var = new ml1(ll1Var2);
        ll1Var.getClass();
        g = new kl1(new kl1(new kl1(ll1Var, ml1Var), new ol1(' ', (byte) 1)), rl1.a("()<>@,;:\\\"/[]?=").c());
        rl1.a("\"\\\r").c().getClass();
        rl1.a(" \t\r\n");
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
        j = new t64(new y26("; "));
    }

    public q67(String str, String str2, xu5 xu5Var) {
        this.a = str;
        this.b = str2;
        this.c = xu5Var;
    }

    public static void a(String str, String str2) {
        q67 q67Var = new q67(str, str2, t54.h);
        h.put(q67Var, q67Var);
    }

    public static q67 b(String str, String str2) {
        q67 q67Var = new q67(str, str2, f);
        h.put(q67Var, q67Var);
        StandardCharsets.UTF_8.getClass();
        return q67Var;
    }

    public final jr6 c() {
        return new jr6(this.c.a(), new ul4(new y41((byte) 13), (byte) 16));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof q67) {
                q67 q67Var = (q67) obj;
                if (this.a.equals(q67Var.a) && this.b.equals(q67Var.b) && c().equals(q67Var.c())) {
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
            xu5 xu5Var = this.c;
            if (xu5Var.f != 0) {
                sb.append("; ");
                Collection g2 = new pp7(xu5Var, new ul4(new y41((byte) 12), (byte) 16)).g();
                t64 t64Var = j;
                t64Var.getClass();
                try {
                    t64Var.i0(sb, g2.iterator());
                } catch (IOException e) {
                    f57.a(e);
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

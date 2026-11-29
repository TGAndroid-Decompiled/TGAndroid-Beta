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
public final class m27 {
    public static final lq5 f;
    public static final yk1 g;
    public static final HashMap h;
    public static final m27 i;
    public static final a54 j;
    public final String a;
    public final String b;
    public final lq5 c;
    public String d;
    public int e;

    static {
        lq5 lq5Var;
        String c = wud.c(StandardCharsets.UTF_8.name());
        qzd.a("charset", c);
        rq2 b = rq2.b();
        dq5 dq5Var = (dq5) b.get("charset");
        if (dq5Var == null) {
            iq5 iq5Var = kq5.b;
            qzd.b(4, "expectedSize");
            dq5Var = new cq5(4);
            b.put("charset", dq5Var);
        }
        dq5Var.a(c);
        Set entrySet = b.entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            lq5Var = a44.h;
        } else {
            oq2 oq2Var = (oq2) entrySet;
            kq kqVar = new kq(oq2Var.b.size());
            Iterator it = oq2Var.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                bc9 f2 = ((hq5) entry.getValue()).f();
                kqVar.x(key, f2);
                i2 += f2.d;
            }
            lq5Var = new lq5(kqVar.e(true), i2);
        }
        f = lq5Var;
        zk1 zk1Var = zk1.d;
        zk1 zk1Var2 = zk1.e;
        zk1Var2.getClass();
        al1 al1Var = new al1(zk1Var2);
        zk1Var.getClass();
        g = new yk1(new yk1(new yk1(zk1Var, al1Var), new cl1(' ', (byte) 1)), fl1.a("()<>@,;:\\\"/[]?=").c());
        fl1.a("\"\\\r").c().getClass();
        fl1.a(" \t\r\n");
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
        j = new a54(new ky5("; ", (byte) 0), (byte) 12);
    }

    public m27(String str, String str2, lq5 lq5Var) {
        this.a = str;
        this.b = str2;
        this.c = lq5Var;
    }

    public static void a(String str, String str2) {
        m27 m27Var = new m27(str, str2, a44.h);
        h.put(m27Var, m27Var);
    }

    public static m27 b(String str, String str2) {
        m27 m27Var = new m27(str, str2, f);
        h.put(m27Var, m27Var);
        StandardCharsets.UTF_8.getClass();
        return m27Var;
    }

    public final sm6 c() {
        return new sm6(this.c.a(), new dj4(new p41((byte) 13), (byte) 14));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof m27) {
                m27 m27Var = (m27) obj;
                if (this.a.equals(m27Var.a) && this.b.equals(m27Var.b) && c().equals(m27Var.c())) {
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
            lq5 lq5Var = this.c;
            if (lq5Var.f != 0) {
                sb.append("; ");
                Collection g2 = new ll7(lq5Var, new dj4(new p41((byte) 12), (byte) 14)).g();
                a54 a54Var = j;
                a54Var.getClass();
                try {
                    a54Var.C(sb, g2.iterator());
                } catch (IOException e) {
                    c17.c(e);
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

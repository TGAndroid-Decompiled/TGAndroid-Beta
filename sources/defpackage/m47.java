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
public final class m47 {
    public static final ks5 f;
    public static final zk1 g;
    public static final HashMap h;
    public static final m47 i;
    public static final zo3 j;
    public final String a;
    public final String b;
    public final ks5 c;
    public String d;
    public int e;

    static {
        ks5 ks5Var;
        String c = hyd.c(StandardCharsets.UTF_8.name());
        f3e.a("charset", c);
        br2 b = br2.b();
        cs5 cs5Var = (cs5) b.get("charset");
        if (cs5Var == null) {
            hs5 hs5Var = js5.b;
            f3e.b(4, "expectedSize");
            cs5Var = new bs5(4);
            b.put("charset", cs5Var);
        }
        cs5Var.a(c);
        Set entrySet = b.entrySet();
        if (((AbstractCollection) entrySet).isEmpty()) {
            ks5Var = y44.h;
        } else {
            yq2 yq2Var = (yq2) entrySet;
            wp wpVar = new wp(yq2Var.b.size());
            Iterator it = yq2Var.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                te9 f2 = ((gs5) entry.getValue()).f();
                wpVar.x(key, f2);
                i2 += f2.d;
            }
            ks5Var = new ks5(wpVar.e(true), i2);
        }
        f = ks5Var;
        al1 al1Var = al1.d;
        al1 al1Var2 = al1.e;
        al1Var2.getClass();
        bl1 bl1Var = new bl1(al1Var2);
        al1Var.getClass();
        g = new zk1(new zk1(new zk1(al1Var, bl1Var), new dl1(' ', (byte) 1)), gl1.a("()<>@,;:\\\"/[]?=").c());
        gl1.a("\"\\\r").c().getClass();
        gl1.a(" \t\r\n");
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
        j = new zo3(new re3("; "), (byte) 11);
    }

    public m47(String str, String str2, ks5 ks5Var) {
        this.a = str;
        this.b = str2;
        this.c = ks5Var;
    }

    public static void a(String str, String str2) {
        m47 m47Var = new m47(str, str2, y44.h);
        h.put(m47Var, m47Var);
    }

    public static m47 b(String str, String str2) {
        m47 m47Var = new m47(str, str2, f);
        h.put(m47Var, m47Var);
        StandardCharsets.UTF_8.getClass();
        return m47Var;
    }

    public final so6 c() {
        return new so6(this.c.a(), new co4(new n41((byte) 13), (byte) 14));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof m47) {
                m47 m47Var = (m47) obj;
                if (this.a.equals(m47Var.a) && this.b.equals(m47Var.b) && c().equals(m47Var.c())) {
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
            ks5 ks5Var = this.c;
            if (ks5Var.f != 0) {
                sb.append("; ");
                Collection g2 = new in7(ks5Var, new co4(new n41((byte) 12), (byte) 14)).g();
                zo3 zo3Var = j;
                zo3Var.getClass();
                try {
                    zo3Var.u(sb, g2.iterator());
                } catch (IOException e) {
                    b37.c(e);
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

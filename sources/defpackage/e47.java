package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
public final class e47 {
    public static final wr5 f;
    public static final vk1 g;
    public static final HashMap h;
    public static final e47 i;
    public static final b93 j;
    public final String a;
    public final String b;
    public final wr5 c;
    public String d;
    public int e;

    static {
        wr5 wr5Var;
        String c = r1h.c(StandardCharsets.UTF_8.name());
        bn3 bn3Var = new bn3((byte) 12);
        knh.a("charset", c);
        sp2 sp2Var = (sp2) bn3Var.b;
        if (sp2Var == null) {
            sp2Var = sp2.b();
            bn3Var.b = sp2Var;
        }
        qr5 qr5Var = (qr5) sp2Var.get("charset");
        if (qr5Var == null) {
            mp4 mp4Var = vr5.b;
            knh.b(4, "expectedSize");
            qr5Var = new pr5(4);
            sp2 sp2Var2 = (sp2) bn3Var.b;
            if (sp2Var2 == null) {
                sp2Var2 = sp2.b();
                bn3Var.b = sp2Var2;
            }
            sp2Var2.put("charset", qr5Var);
        }
        qr5Var.a(c);
        sp2 sp2Var3 = (sp2) bn3Var.b;
        if (sp2Var3 == null) {
            wr5Var = d44.h;
        } else {
            Set entrySet = sp2Var3.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                wr5Var = d44.h;
            } else {
                pp2 pp2Var = (pp2) entrySet;
                yq yqVar = new yq(pp2Var.b.size(), (byte) 6);
                Iterator it = pp2Var.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    wd9 g2 = ((tr5) entry.getValue()).g();
                    yqVar.y(key, g2);
                    i2 += g2.d;
                }
                wr5Var = new wr5(yqVar.e(true), i2);
            }
        }
        f = wr5Var;
        wk1 wk1Var = wk1.d;
        wk1 wk1Var2 = wk1.e;
        wk1Var2.getClass();
        xk1 xk1Var = new xk1(wk1Var2);
        wk1Var.getClass();
        g = new vk1(new vk1(new vk1(wk1Var, xk1Var), new zk1(' ', (byte) 1)), cl1.a("()<>@,;:\\\"/[]?=").c());
        cl1.a("\"\\\r").c().getClass();
        cl1.a(" \t\r\n");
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
        a("image", "avif");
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
        a("application", "cbor");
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
        j = new b93(new xt2("; "));
    }

    public e47(String str, String str2, wr5 wr5Var) {
        this.a = str;
        this.b = str2;
        this.c = wr5Var;
    }

    public static void a(String str, String str2) {
        e47 e47Var = new e47(str, str2, d44.h);
        h.put(e47Var, e47Var);
    }

    public static e47 b(String str, String str2) {
        e47 e47Var = new e47(str, str2, f);
        h.put(e47Var, e47Var);
        StandardCharsets.UTF_8.getClass();
        return e47Var;
    }

    public final yo6 c() {
        return new yo6(this.c.a(), new q56(new v41((byte) 13), (byte) 7));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof e47) {
                e47 e47Var = (e47) obj;
                if (this.a.equals(e47Var.a) && this.b.equals(e47Var.b) && c().equals(e47Var.c())) {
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
            int hash = Objects.hash(this.a, this.b, c());
            this.e = hash;
            return hash;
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
            wr5 wr5Var = this.c;
            if (wr5Var.l() != 0) {
                sb.append("; ");
                Collection g2 = new tm7(wr5Var, new q56(new v41((byte) 12), (byte) 22)).g();
                b93 b93Var = j;
                b93Var.getClass();
                try {
                    b93Var.c(sb, g2.iterator());
                } catch (IOException e) {
                    xi7.j(e);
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

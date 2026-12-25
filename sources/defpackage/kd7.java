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
public final class kd7 {
    public static final y06 f;
    public static final cn1 g;
    public static final HashMap h;
    public static final kd7 i;
    public static final jo4 j;
    public final String a;
    public final String b;
    public final y06 c;
    public String d;
    public int e;

    static {
        y06 y06Var;
        String c = ife.c(StandardCharsets.UTF_8.name());
        int i2 = 0;
        jo4 jo4Var = new jo4((byte) 11, false);
        fle.a("charset", c);
        cu2 cu2Var = (cu2) jo4Var.b;
        if (cu2Var == null) {
            cu2Var = cu2.b();
            jo4Var.b = cu2Var;
        }
        r06 r06Var = (r06) cu2Var.get("charset");
        if (r06Var == null) {
            zv4 zv4Var = x06.b;
            fle.b(4, "expectedSize");
            r06Var = new q06(4);
            cu2 cu2Var2 = (cu2) jo4Var.b;
            if (cu2Var2 == null) {
                cu2Var2 = cu2.b();
                jo4Var.b = cu2Var2;
            }
            cu2Var2.put("charset", r06Var);
        }
        r06Var.a(c);
        cu2 cu2Var3 = (cu2) jo4Var.b;
        if (cu2Var3 == null) {
            y06Var = u94.h;
        } else {
            Set entrySet = cu2Var3.entrySet();
            if (((AbstractCollection) entrySet).isEmpty()) {
                y06Var = u94.h;
            } else {
                zt2 zt2Var = (zt2) entrySet;
                lr lrVar = new lr(zt2Var.b.size());
                Iterator it = zt2Var.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    zp9 g2 = ((v06) entry.getValue()).g();
                    lrVar.x(key, g2);
                    i2 += g2.d;
                }
                y06Var = new y06(lrVar.e(true), i2);
            }
        }
        f = y06Var;
        dn1 dn1Var = dn1.d;
        dn1 dn1Var2 = dn1.e;
        dn1Var2.getClass();
        en1 en1Var = new en1(dn1Var2);
        dn1Var.getClass();
        g = new cn1(new cn1(new cn1(dn1Var, en1Var), new gn1(' ', (byte) 1)), jn1.a("()<>@,;:\\\"/[]?=").c());
        jn1.a("\"\\\r").c().getClass();
        jn1.a(" \t\r\n");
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
        j = new jo4(new jy2("; "), (byte) 12);
    }

    public kd7(String str, String str2, y06 y06Var) {
        this.a = str;
        this.b = str2;
        this.c = y06Var;
    }

    public static void a(String str, String str2) {
        kd7 kd7Var = new kd7(str, str2, u94.h);
        h.put(kd7Var, kd7Var);
    }

    public static kd7 b(String str, String str2) {
        kd7 kd7Var = new kd7(str, str2, f);
        h.put(kd7Var, kd7Var);
        StandardCharsets.UTF_8.getClass();
        return kd7Var;
    }

    public final dy6 c() {
        return new dy6(this.c.a(), new sp4(new n61((byte) 13), (byte) 17));
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof kd7) {
                kd7 kd7Var = (kd7) obj;
                if (this.a.equals(kd7Var.a) && this.b.equals(kd7Var.b) && c().equals(kd7Var.c())) {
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
            y06 y06Var = this.c;
            if (y06Var.l() != 0) {
                sb.append("; ");
                Collection g2 = new nw7(y06Var, new sp4(new n61((byte) 12), (byte) 17)).g();
                jo4 jo4Var = j;
                jo4Var.getClass();
                try {
                    jo4Var.E0(sb, g2.iterator());
                } catch (IOException e) {
                    rs7.h(e);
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

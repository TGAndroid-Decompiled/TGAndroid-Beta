package defpackage;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.messenger.Utilities;
public final class f48 {
    public static final f48 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final vt4 d;

    static {
        f48 f48Var = new f48("roboto", "PhotoEditorTypefaceRoboto", new vt4((d48) new ms7((byte) 17)));
        e = f48Var;
        f = Arrays.asList(f48Var, new f48("italic", "PhotoEditorTypefaceItalic", new vt4((d48) new ms7((byte) 18))), new f48("serif", "PhotoEditorTypefaceSerif", new vt4((d48) new ms7((byte) 19))), new f48("condensed", "PhotoEditorTypefaceCondensed", new vt4((d48) new ms7((byte) 20))), new f48("mono", "PhotoEditorTypefaceMono", new vt4((d48) new ms7((byte) 21))), new f48("mw_bold", "PhotoEditorTypefaceMerriweather", new vt4((d48) new ms7((byte) 22))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public f48(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new vt4(new d48() {
            @Override
            public final Typeface a() {
                Typeface createFromFile;
                createFromFile = Typeface.createFromFile(font.getFile());
                return createFromFile;
            }
        });
    }

    public static List a() {
        ArrayList arrayList = h;
        if (arrayList == null) {
            if (arrayList == null && !i) {
                i = true;
                Utilities.i.b(new in6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f48.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, e48 e48Var) {
        Charset charset;
        if (e48Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + e48Var.d);
        byte[] bArr = new byte[e48Var.c];
        randomAccessFile.read(bArr);
        if (e48Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        vt4 vt4Var = this.d;
        Typeface typeface = (Typeface) vt4Var.c;
        if (typeface == null) {
            Typeface a = ((d48) vt4Var.b).a();
            vt4Var.c = a;
            return a;
        }
        return typeface;
    }

    public f48(String str, String str2, vt4 vt4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = vt4Var;
    }
}

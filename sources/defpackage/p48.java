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
public final class p48 {
    public static final p48 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final jf4 d;

    static {
        p48 p48Var = new p48("roboto", "PhotoEditorTypefaceRoboto", new jf4((n48) new yl7((byte) 22)));
        e = p48Var;
        f = Arrays.asList(p48Var, new p48("italic", "PhotoEditorTypefaceItalic", new jf4((n48) new yl7((byte) 23))), new p48("serif", "PhotoEditorTypefaceSerif", new jf4((n48) new yl7((byte) 24))), new p48("condensed", "PhotoEditorTypefaceCondensed", new jf4((n48) new yl7((byte) 25))), new p48("mono", "PhotoEditorTypefaceMono", new jf4((n48) new yl7((byte) 26))), new p48("mw_bold", "PhotoEditorTypefaceMerriweather", new jf4((n48) new yl7((byte) 27))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public p48(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new jf4(new n48() {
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
                Utilities.i.b(new yt6((byte) 9));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p48.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, o48 o48Var) {
        Charset charset;
        if (o48Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + o48Var.d);
        byte[] bArr = new byte[o48Var.c];
        randomAccessFile.read(bArr);
        if (o48Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        jf4 jf4Var = this.d;
        Typeface typeface = (Typeface) jf4Var.c;
        if (typeface == null) {
            Typeface a = ((n48) jf4Var.b).a();
            jf4Var.c = a;
            return a;
        }
        return typeface;
    }

    public p48(String str, String str2, jf4 jf4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = jf4Var;
    }
}

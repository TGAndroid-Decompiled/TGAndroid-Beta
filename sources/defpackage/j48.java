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
public final class j48 {
    public static final j48 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final xt4 d;

    static {
        j48 j48Var = new j48("roboto", "PhotoEditorTypefaceRoboto", new xt4((h48) new ps7((byte) 17)));
        e = j48Var;
        f = Arrays.asList(j48Var, new j48("italic", "PhotoEditorTypefaceItalic", new xt4((h48) new ps7((byte) 18))), new j48("serif", "PhotoEditorTypefaceSerif", new xt4((h48) new ps7((byte) 19))), new j48("condensed", "PhotoEditorTypefaceCondensed", new xt4((h48) new ps7((byte) 20))), new j48("mono", "PhotoEditorTypefaceMono", new xt4((h48) new ps7((byte) 21))), new j48("mw_bold", "PhotoEditorTypefaceMerriweather", new xt4((h48) new ps7((byte) 22))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public j48(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new xt4(new h48() {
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
                Utilities.i.b(new kn6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j48.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, i48 i48Var) {
        Charset charset;
        if (i48Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + i48Var.d);
        byte[] bArr = new byte[i48Var.c];
        randomAccessFile.read(bArr);
        if (i48Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        xt4 xt4Var = this.d;
        Typeface typeface = (Typeface) xt4Var.c;
        if (typeface == null) {
            Typeface a = ((h48) xt4Var.b).a();
            xt4Var.c = a;
            return a;
        }
        return typeface;
    }

    public j48(String str, String str2, xt4 xt4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = xt4Var;
    }
}

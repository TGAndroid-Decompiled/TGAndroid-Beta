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
public final class t08 {
    public static final t08 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final sp4 d;

    static {
        t08 t08Var = new t08("roboto", "PhotoEditorTypefaceRoboto", new sp4((r08) new qt7((byte) 11)));
        e = t08Var;
        f = Arrays.asList(t08Var, new t08("italic", "PhotoEditorTypefaceItalic", new sp4((r08) new qt7((byte) 12))), new t08("serif", "PhotoEditorTypefaceSerif", new sp4((r08) new qt7((byte) 13))), new t08("condensed", "PhotoEditorTypefaceCondensed", new sp4((r08) new qt7((byte) 14))), new t08("mono", "PhotoEditorTypefaceMono", new sp4((r08) new qt7((byte) 15))), new t08("mw_bold", "PhotoEditorTypefaceMerriweather", new sp4((r08) new qt7((byte) 16))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public t08(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new sp4(new r08() {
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
                Utilities.i.c(new qk6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t08.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, s08 s08Var) {
        Charset charset;
        if (s08Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + s08Var.d);
        byte[] bArr = new byte[s08Var.c];
        randomAccessFile.read(bArr);
        if (s08Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        sp4 sp4Var = this.d;
        Typeface typeface = (Typeface) sp4Var.c;
        if (typeface == null) {
            Typeface a = ((r08) sp4Var.b).a();
            sp4Var.c = a;
            return a;
        }
        return typeface;
    }

    public t08(String str, String str2, sp4 sp4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = sp4Var;
    }
}

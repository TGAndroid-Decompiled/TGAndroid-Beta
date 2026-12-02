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
public final class u08 {
    public static final u08 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final tp4 d;

    static {
        u08 u08Var = new u08("roboto", "PhotoEditorTypefaceRoboto", new tp4((s08) new rt7((byte) 11)));
        e = u08Var;
        f = Arrays.asList(u08Var, new u08("italic", "PhotoEditorTypefaceItalic", new tp4((s08) new rt7((byte) 12))), new u08("serif", "PhotoEditorTypefaceSerif", new tp4((s08) new rt7((byte) 13))), new u08("condensed", "PhotoEditorTypefaceCondensed", new tp4((s08) new rt7((byte) 14))), new u08("mono", "PhotoEditorTypefaceMono", new tp4((s08) new rt7((byte) 15))), new u08("mw_bold", "PhotoEditorTypefaceMerriweather", new tp4((s08) new rt7((byte) 16))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public u08(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new tp4(new s08() {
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
                Utilities.i.c(new rk6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u08.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, t08 t08Var) {
        Charset charset;
        if (t08Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + t08Var.d);
        byte[] bArr = new byte[t08Var.c];
        randomAccessFile.read(bArr);
        if (t08Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        tp4 tp4Var = this.d;
        Typeface typeface = (Typeface) tp4Var.c;
        if (typeface == null) {
            Typeface a = ((s08) tp4Var.b).a();
            tp4Var.c = a;
            return a;
        }
        return typeface;
    }

    public u08(String str, String str2, tp4 tp4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = tp4Var;
    }
}

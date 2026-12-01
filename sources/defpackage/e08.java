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
public final class e08 {
    public static final e08 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final zo4 d;

    static {
        e08 e08Var = new e08("roboto", "PhotoEditorTypefaceRoboto", new zo4((c08) new bt7((byte) 12)));
        e = e08Var;
        f = Arrays.asList(e08Var, new e08("italic", "PhotoEditorTypefaceItalic", new zo4((c08) new bt7((byte) 13))), new e08("serif", "PhotoEditorTypefaceSerif", new zo4((c08) new bt7((byte) 14))), new e08("condensed", "PhotoEditorTypefaceCondensed", new zo4((c08) new bt7((byte) 15))), new e08("mono", "PhotoEditorTypefaceMono", new zo4((c08) new bt7((byte) 16))), new e08("mw_bold", "PhotoEditorTypefaceMerriweather", new zo4((c08) new bt7((byte) 17))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public e08(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new zo4(new c08() {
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
                Utilities.i.c(new wj6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e08.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, d08 d08Var) {
        Charset charset;
        if (d08Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + d08Var.d);
        byte[] bArr = new byte[d08Var.c];
        randomAccessFile.read(bArr);
        if (d08Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        zo4 zo4Var = this.d;
        Typeface typeface = (Typeface) zo4Var.c;
        if (typeface == null) {
            Typeface a = ((c08) zo4Var.b).a();
            zo4Var.c = a;
            return a;
        }
        return typeface;
    }

    public e08(String str, String str2, zo4 zo4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = zo4Var;
    }
}

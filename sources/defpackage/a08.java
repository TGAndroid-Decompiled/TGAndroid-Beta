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
public final class a08 {
    public static final a08 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final zo4 d;

    static {
        a08 a08Var = new a08("roboto", "PhotoEditorTypefaceRoboto", new zo4((yz7) new xs7((byte) 12)));
        e = a08Var;
        f = Arrays.asList(a08Var, new a08("italic", "PhotoEditorTypefaceItalic", new zo4((yz7) new xs7((byte) 13))), new a08("serif", "PhotoEditorTypefaceSerif", new zo4((yz7) new xs7((byte) 14))), new a08("condensed", "PhotoEditorTypefaceCondensed", new zo4((yz7) new xs7((byte) 15))), new a08("mono", "PhotoEditorTypefaceMono", new zo4((yz7) new xs7((byte) 16))), new a08("mw_bold", "PhotoEditorTypefaceMerriweather", new zo4((yz7) new xs7((byte) 17))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public a08(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new zo4(new yz7() {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a08.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, zz7 zz7Var) {
        Charset charset;
        if (zz7Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + zz7Var.d);
        byte[] bArr = new byte[zz7Var.c];
        randomAccessFile.read(bArr);
        if (zz7Var.a == 1) {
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
            Typeface a = ((yz7) zo4Var.b).a();
            zo4Var.c = a;
            return a;
        }
        return typeface;
    }

    public a08(String str, String str2, zo4 zo4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = zo4Var;
    }
}

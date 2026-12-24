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
public final class b68 {
    public static final b68 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final xq4 d;

    static {
        b68 b68Var = new b68("roboto", "PhotoEditorTypefaceRoboto", new xq4((z58) new ut7((byte) 17)));
        e = b68Var;
        f = Arrays.asList(b68Var, new b68("italic", "PhotoEditorTypefaceItalic", new xq4((z58) new ut7((byte) 18))), new b68("serif", "PhotoEditorTypefaceSerif", new xq4((z58) new ut7((byte) 19))), new b68("condensed", "PhotoEditorTypefaceCondensed", new xq4((z58) new ut7((byte) 20))), new b68("mono", "PhotoEditorTypefaceMono", new xq4((z58) new ut7((byte) 21))), new b68("mw_bold", "PhotoEditorTypefaceMerriweather", new xq4((z58) new ut7((byte) 22))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public b68(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new xq4(new z58() {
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
                Utilities.i.b(new ft6((byte) 10));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b68.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, a68 a68Var) {
        Charset charset;
        if (a68Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + a68Var.d);
        byte[] bArr = new byte[a68Var.c];
        randomAccessFile.read(bArr);
        if (a68Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        xq4 xq4Var = this.d;
        Typeface typeface = (Typeface) xq4Var.c;
        if (typeface == null) {
            Typeface a = ((z58) xq4Var.b).a();
            xq4Var.c = a;
            return a;
        }
        return typeface;
    }

    public b68(String str, String str2, xq4 xq4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = xq4Var;
    }
}

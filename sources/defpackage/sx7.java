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
public final class sx7 {
    public static final sx7 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final rn4 d;

    static {
        sx7 sx7Var = new sx7("roboto", "PhotoEditorTypefaceRoboto", new rn4((qx7) new gw7((byte) 2)));
        e = sx7Var;
        f = Arrays.asList(sx7Var, new sx7("italic", "PhotoEditorTypefaceItalic", new rn4((qx7) new gw7((byte) 3))), new sx7("serif", "PhotoEditorTypefaceSerif", new rn4((qx7) new gw7((byte) 4))), new sx7("condensed", "PhotoEditorTypefaceCondensed", new rn4((qx7) new gw7((byte) 5))), new sx7("mono", "PhotoEditorTypefaceMono", new rn4((qx7) new gw7((byte) 6))), new sx7("mw_bold", "PhotoEditorTypefaceMerriweather", new rn4((qx7) new gw7((byte) 7))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public sx7(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new rn4(new qx7() {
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
                Utilities.i.c(new uh6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sx7.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, rx7 rx7Var) {
        Charset charset;
        if (rx7Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + rx7Var.d);
        byte[] bArr = new byte[rx7Var.c];
        randomAccessFile.read(bArr);
        if (rx7Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        rn4 rn4Var = this.d;
        Typeface typeface = (Typeface) rn4Var.c;
        if (typeface == null) {
            Typeface a = ((qx7) rn4Var.b).a();
            rn4Var.c = a;
            return a;
        }
        return typeface;
    }

    public sx7(String str, String str2, rn4 rn4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = rn4Var;
    }
}

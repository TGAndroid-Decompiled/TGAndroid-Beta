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
public final class b28 {
    public static final b28 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final cq4 d;

    static {
        b28 b28Var = new b28("roboto", "PhotoEditorTypefaceRoboto", new cq4((z18) new ms7((byte) 16)));
        e = b28Var;
        f = Arrays.asList(b28Var, new b28("italic", "PhotoEditorTypefaceItalic", new cq4((z18) new ms7((byte) 17))), new b28("serif", "PhotoEditorTypefaceSerif", new cq4((z18) new ms7((byte) 18))), new b28("condensed", "PhotoEditorTypefaceCondensed", new cq4((z18) new ms7((byte) 19))), new b28("mono", "PhotoEditorTypefaceMono", new cq4((z18) new ms7((byte) 20))), new b28("mw_bold", "PhotoEditorTypefaceMerriweather", new cq4((z18) new ms7((byte) 21))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public b28(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new cq4(new z18() {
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
                Utilities.i.b(new cl6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b28.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, a28 a28Var) {
        Charset charset;
        if (a28Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + a28Var.d);
        byte[] bArr = new byte[a28Var.c];
        randomAccessFile.read(bArr);
        if (a28Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        cq4 cq4Var = this.d;
        Typeface typeface = (Typeface) cq4Var.c;
        if (typeface == null) {
            Typeface a = ((z18) cq4Var.b).a();
            cq4Var.c = a;
            return a;
        }
        return typeface;
    }

    public b28(String str, String str2, cq4 cq4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = cq4Var;
    }
}

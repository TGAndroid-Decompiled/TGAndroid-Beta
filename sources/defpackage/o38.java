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
public final class o38 {
    public static final o38 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final kt4 d;

    static {
        o38 o38Var = new o38("roboto", "PhotoEditorTypefaceRoboto", new kt4((m38) new yt7((byte) 16)));
        e = o38Var;
        f = Arrays.asList(o38Var, new o38("italic", "PhotoEditorTypefaceItalic", new kt4((m38) new yt7((byte) 17))), new o38("serif", "PhotoEditorTypefaceSerif", new kt4((m38) new yt7((byte) 18))), new o38("condensed", "PhotoEditorTypefaceCondensed", new kt4((m38) new yt7((byte) 19))), new o38("mono", "PhotoEditorTypefaceMono", new kt4((m38) new yt7((byte) 20))), new o38("mw_bold", "PhotoEditorTypefaceMerriweather", new kt4((m38) new yt7((byte) 21))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public o38(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new kt4(new m38() {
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
                Utilities.i.b(new lm6((byte) 12));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o38.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, n38 n38Var) {
        Charset charset;
        if (n38Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + n38Var.d);
        byte[] bArr = new byte[n38Var.c];
        randomAccessFile.read(bArr);
        if (n38Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        kt4 kt4Var = this.d;
        Typeface typeface = (Typeface) kt4Var.c;
        if (typeface == null) {
            Typeface a = ((m38) kt4Var.b).a();
            kt4Var.c = a;
            return a;
        }
        return typeface;
    }

    public o38(String str, String str2, kt4 kt4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = kt4Var;
    }
}

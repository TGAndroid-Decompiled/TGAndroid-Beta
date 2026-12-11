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
public final class c38 {
    public static final c38 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final it4 d;

    static {
        c38 c38Var = new c38("roboto", "PhotoEditorTypefaceRoboto", new it4((a38) new mt7((byte) 16)));
        e = c38Var;
        f = Arrays.asList(c38Var, new c38("italic", "PhotoEditorTypefaceItalic", new it4((a38) new mt7((byte) 17))), new c38("serif", "PhotoEditorTypefaceSerif", new it4((a38) new mt7((byte) 18))), new c38("condensed", "PhotoEditorTypefaceCondensed", new it4((a38) new mt7((byte) 19))), new c38("mono", "PhotoEditorTypefaceMono", new it4((a38) new mt7((byte) 20))), new c38("mw_bold", "PhotoEditorTypefaceMerriweather", new it4((a38) new mt7((byte) 21))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public c38(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new it4(new a38() {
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
                Utilities.i.b(new km6((byte) 12));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c38.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, b38 b38Var) {
        Charset charset;
        if (b38Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + b38Var.d);
        byte[] bArr = new byte[b38Var.c];
        randomAccessFile.read(bArr);
        if (b38Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        it4 it4Var = this.d;
        Typeface typeface = (Typeface) it4Var.c;
        if (typeface == null) {
            Typeface a = ((a38) it4Var.b).a();
            it4Var.c = a;
            return a;
        }
        return typeface;
    }

    public c38(String str, String str2, it4 it4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = it4Var;
    }
}

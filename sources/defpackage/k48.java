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
public final class k48 {
    public static final k48 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final yt4 d;

    static {
        k48 k48Var = new k48("roboto", "PhotoEditorTypefaceRoboto", new yt4((i48) new qs7((byte) 17)));
        e = k48Var;
        f = Arrays.asList(k48Var, new k48("italic", "PhotoEditorTypefaceItalic", new yt4((i48) new qs7((byte) 18))), new k48("serif", "PhotoEditorTypefaceSerif", new yt4((i48) new qs7((byte) 19))), new k48("condensed", "PhotoEditorTypefaceCondensed", new yt4((i48) new qs7((byte) 20))), new k48("mono", "PhotoEditorTypefaceMono", new yt4((i48) new qs7((byte) 21))), new k48("mw_bold", "PhotoEditorTypefaceMerriweather", new yt4((i48) new qs7((byte) 22))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public k48(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new yt4(new i48() {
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
                Utilities.i.b(new ln6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k48.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, j48 j48Var) {
        Charset charset;
        if (j48Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + j48Var.d);
        byte[] bArr = new byte[j48Var.c];
        randomAccessFile.read(bArr);
        if (j48Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        yt4 yt4Var = this.d;
        Typeface typeface = (Typeface) yt4Var.c;
        if (typeface == null) {
            Typeface a = ((i48) yt4Var.b).a();
            yt4Var.c = a;
            return a;
        }
        return typeface;
    }

    public k48(String str, String str2, yt4 yt4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = yt4Var;
    }
}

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
public final class ob8 {
    public static final ob8 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final at4 d;

    static {
        ob8 ob8Var = new ob8("roboto", "PhotoEditorTypefaceRoboto", new at4(new rs7((byte) 22), (byte) 17));
        e = ob8Var;
        f = Arrays.asList(ob8Var, new ob8("italic", "PhotoEditorTypefaceItalic", new at4(new rs7((byte) 23), (byte) 17)), new ob8("serif", "PhotoEditorTypefaceSerif", new at4(new rs7((byte) 24), (byte) 17)), new ob8("condensed", "PhotoEditorTypefaceCondensed", new at4(new rs7((byte) 25), (byte) 17)), new ob8("mono", "PhotoEditorTypefaceMono", new at4(new rs7((byte) 26), (byte) 17)), new ob8("mw_bold", "PhotoEditorTypefaceMerriweather", new at4(new rs7((byte) 27), (byte) 17)));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public ob8(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new at4(new mb8() {
            @Override
            public final Typeface a() {
                Typeface createFromFile;
                createFromFile = Typeface.createFromFile(font.getFile());
                return createFromFile;
            }
        }, (byte) 17);
    }

    public static List a() {
        ArrayList arrayList = h;
        if (arrayList == null) {
            if (arrayList == null && !i) {
                i = true;
                Utilities.i.b(new sy6((byte) 10));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob8.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, nb8 nb8Var) {
        Charset charset;
        if (nb8Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + nb8Var.d);
        byte[] bArr = new byte[nb8Var.c];
        randomAccessFile.read(bArr);
        if (nb8Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        at4 at4Var = this.d;
        Typeface typeface = (Typeface) at4Var.c;
        if (typeface == null) {
            Typeface a = ((mb8) at4Var.b).a();
            at4Var.c = a;
            return a;
        }
        return typeface;
    }

    public ob8(String str, String str2, at4 at4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = at4Var;
    }
}

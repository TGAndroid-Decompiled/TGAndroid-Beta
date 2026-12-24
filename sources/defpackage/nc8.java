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
public final class nc8 {
    public static final nc8 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final ct4 d;

    static {
        nc8 nc8Var = new nc8("roboto", "PhotoEditorTypefaceRoboto", new ct4(new ft7((byte) 22), (byte) 17));
        e = nc8Var;
        f = Arrays.asList(nc8Var, new nc8("italic", "PhotoEditorTypefaceItalic", new ct4(new ft7((byte) 23), (byte) 17)), new nc8("serif", "PhotoEditorTypefaceSerif", new ct4(new ft7((byte) 24), (byte) 17)), new nc8("condensed", "PhotoEditorTypefaceCondensed", new ct4(new ft7((byte) 25), (byte) 17)), new nc8("mono", "PhotoEditorTypefaceMono", new ct4(new ft7((byte) 26), (byte) 17)), new nc8("mw_bold", "PhotoEditorTypefaceMerriweather", new ct4(new ft7((byte) 27), (byte) 17)));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public nc8(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new ct4(new lc8() {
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
                Utilities.i.b(new hz6((byte) 10));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nc8.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, mc8 mc8Var) {
        Charset charset;
        if (mc8Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + mc8Var.d);
        byte[] bArr = new byte[mc8Var.c];
        randomAccessFile.read(bArr);
        if (mc8Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        ct4 ct4Var = this.d;
        Typeface typeface = (Typeface) ct4Var.c;
        if (typeface == null) {
            Typeface a = ((lc8) ct4Var.b).a();
            ct4Var.c = a;
            return a;
        }
        return typeface;
    }

    public nc8(String str, String str2, ct4 ct4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = ct4Var;
    }
}

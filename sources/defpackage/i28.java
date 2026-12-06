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
public final class i28 {
    public static final i28 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final et4 d;

    static {
        i28 i28Var = new i28("roboto", "PhotoEditorTypefaceRoboto", new et4((g28) new ts7((byte) 16)));
        e = i28Var;
        f = Arrays.asList(i28Var, new i28("italic", "PhotoEditorTypefaceItalic", new et4((g28) new ts7((byte) 17))), new i28("serif", "PhotoEditorTypefaceSerif", new et4((g28) new ts7((byte) 18))), new i28("condensed", "PhotoEditorTypefaceCondensed", new et4((g28) new ts7((byte) 19))), new i28("mono", "PhotoEditorTypefaceMono", new et4((g28) new ts7((byte) 20))), new i28("mw_bold", "PhotoEditorTypefaceMerriweather", new et4((g28) new ts7((byte) 21))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public i28(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new et4(new g28() {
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
                Utilities.i.b(new hl6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i28.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, h28 h28Var) {
        Charset charset;
        if (h28Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + h28Var.d);
        byte[] bArr = new byte[h28Var.c];
        randomAccessFile.read(bArr);
        if (h28Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        et4 et4Var = this.d;
        Typeface typeface = (Typeface) et4Var.c;
        if (typeface == null) {
            Typeface a = ((g28) et4Var.b).a();
            et4Var.c = a;
            return a;
        }
        return typeface;
    }

    public i28(String str, String str2, et4 et4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = et4Var;
    }
}

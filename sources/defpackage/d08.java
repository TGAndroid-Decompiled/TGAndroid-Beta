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
public final class d08 {
    public static final d08 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final ap4 d;

    static {
        d08 d08Var = new d08("roboto", "PhotoEditorTypefaceRoboto", new ap4((b08) new at7((byte) 12)));
        e = d08Var;
        f = Arrays.asList(d08Var, new d08("italic", "PhotoEditorTypefaceItalic", new ap4((b08) new at7((byte) 13))), new d08("serif", "PhotoEditorTypefaceSerif", new ap4((b08) new at7((byte) 14))), new d08("condensed", "PhotoEditorTypefaceCondensed", new ap4((b08) new at7((byte) 15))), new d08("mono", "PhotoEditorTypefaceMono", new ap4((b08) new at7((byte) 16))), new d08("mw_bold", "PhotoEditorTypefaceMerriweather", new ap4((b08) new at7((byte) 17))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public d08(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new ap4(new b08() {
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
                Utilities.i.c(new xj6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d08.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, c08 c08Var) {
        Charset charset;
        if (c08Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + c08Var.d);
        byte[] bArr = new byte[c08Var.c];
        randomAccessFile.read(bArr);
        if (c08Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        ap4 ap4Var = this.d;
        Typeface typeface = (Typeface) ap4Var.c;
        if (typeface == null) {
            Typeface a = ((b08) ap4Var.b).a();
            ap4Var.c = a;
            return a;
        }
        return typeface;
    }

    public d08(String str, String str2, ap4 ap4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = ap4Var;
    }
}

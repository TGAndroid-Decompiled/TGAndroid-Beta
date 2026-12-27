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
public final class jc8 {
    public static final jc8 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final us4 d;

    static {
        jc8 jc8Var = new jc8("roboto", "PhotoEditorTypefaceRoboto", new us4(new bt7((byte) 22), (byte) 17));
        e = jc8Var;
        f = Arrays.asList(jc8Var, new jc8("italic", "PhotoEditorTypefaceItalic", new us4(new bt7((byte) 23), (byte) 17)), new jc8("serif", "PhotoEditorTypefaceSerif", new us4(new bt7((byte) 24), (byte) 17)), new jc8("condensed", "PhotoEditorTypefaceCondensed", new us4(new bt7((byte) 25), (byte) 17)), new jc8("mono", "PhotoEditorTypefaceMono", new us4(new bt7((byte) 26), (byte) 17)), new jc8("mw_bold", "PhotoEditorTypefaceMerriweather", new us4(new bt7((byte) 27), (byte) 17)));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public jc8(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new us4(new hc8() {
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
                Utilities.i.b(new w07((byte) 9));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc8.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, ic8 ic8Var) {
        Charset charset;
        if (ic8Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + ic8Var.d);
        byte[] bArr = new byte[ic8Var.c];
        randomAccessFile.read(bArr);
        if (ic8Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        us4 us4Var = this.d;
        Typeface typeface = (Typeface) us4Var.c;
        if (typeface == null) {
            Typeface a = ((hc8) us4Var.b).a();
            us4Var.c = a;
            return a;
        }
        return typeface;
    }

    public jc8(String str, String str2, us4 us4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = us4Var;
    }
}

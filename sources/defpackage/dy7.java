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
public final class dy7 {
    public static final dy7 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final do4 d;

    static {
        dy7 dy7Var = new dy7("roboto", "PhotoEditorTypefaceRoboto", new do4((by7) new pw7((byte) 7)));
        e = dy7Var;
        f = Arrays.asList(dy7Var, new dy7("italic", "PhotoEditorTypefaceItalic", new do4((by7) new pw7((byte) 8))), new dy7("serif", "PhotoEditorTypefaceSerif", new do4((by7) new pw7((byte) 9))), new dy7("condensed", "PhotoEditorTypefaceCondensed", new do4((by7) new pw7((byte) 10))), new dy7("mono", "PhotoEditorTypefaceMono", new do4((by7) new pw7((byte) 11))), new dy7("mw_bold", "PhotoEditorTypefaceMerriweather", new do4((by7) new pw7((byte) 12))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public dy7(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new do4(new by7() {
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
                Utilities.i.c(new qi6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy7.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, cy7 cy7Var) {
        Charset charset;
        if (cy7Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + cy7Var.d);
        byte[] bArr = new byte[cy7Var.c];
        randomAccessFile.read(bArr);
        if (cy7Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        do4 do4Var = this.d;
        Typeface typeface = (Typeface) do4Var.c;
        if (typeface == null) {
            Typeface a = ((by7) do4Var.b).a();
            do4Var.c = a;
            return a;
        }
        return typeface;
    }

    public dy7(String str, String str2, do4 do4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = do4Var;
    }
}

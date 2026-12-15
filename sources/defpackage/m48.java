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
public final class m48 {
    public static final m48 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final yt4 d;

    static {
        m48 m48Var = new m48("roboto", "PhotoEditorTypefaceRoboto", new yt4((k48) new ss7((byte) 17)));
        e = m48Var;
        f = Arrays.asList(m48Var, new m48("italic", "PhotoEditorTypefaceItalic", new yt4((k48) new ss7((byte) 18))), new m48("serif", "PhotoEditorTypefaceSerif", new yt4((k48) new ss7((byte) 19))), new m48("condensed", "PhotoEditorTypefaceCondensed", new yt4((k48) new ss7((byte) 20))), new m48("mono", "PhotoEditorTypefaceMono", new yt4((k48) new ss7((byte) 21))), new m48("mw_bold", "PhotoEditorTypefaceMerriweather", new yt4((k48) new ss7((byte) 22))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public m48(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new yt4(new k48() {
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
                Utilities.i.b(new nn6((byte) 11));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m48.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, l48 l48Var) {
        Charset charset;
        if (l48Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + l48Var.d);
        byte[] bArr = new byte[l48Var.c];
        randomAccessFile.read(bArr);
        if (l48Var.a == 1) {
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
            Typeface a = ((k48) yt4Var.b).a();
            yt4Var.c = a;
            return a;
        }
        return typeface;
    }

    public m48(String str, String str2, yt4 yt4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = yt4Var;
    }
}

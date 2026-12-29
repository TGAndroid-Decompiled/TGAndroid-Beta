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
public final class i68 {
    public static final i68 e;
    public static final List f;
    public static final List g;
    public static ArrayList h;
    public static boolean i;
    public final String a;
    public final String b;
    public final String c;
    public final kf4 d;

    static {
        i68 i68Var = new i68("roboto", "PhotoEditorTypefaceRoboto", new kf4((g68) new dn7((byte) 21)));
        e = i68Var;
        f = Arrays.asList(i68Var, new i68("italic", "PhotoEditorTypefaceItalic", new kf4((g68) new dn7((byte) 22))), new i68("serif", "PhotoEditorTypefaceSerif", new kf4((g68) new dn7((byte) 23))), new i68("condensed", "PhotoEditorTypefaceCondensed", new kf4((g68) new dn7((byte) 24))), new i68("mono", "PhotoEditorTypefaceMono", new kf4((g68) new dn7((byte) 25))), new i68("mw_bold", "PhotoEditorTypefaceMerriweather", new kf4((g68) new dn7((byte) 26))));
        g = Arrays.asList("Google Sans", "Dancing Script", "Carrois Gothic SC", "Cutive Mono", "Droid Sans Mono", "Coming Soon");
    }

    public i68(final Font font, String str) {
        this.a = str;
        this.c = str;
        this.b = null;
        this.d = new kf4(new g68() {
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
                Utilities.i.b(new ln6((byte) 13));
            }
            return f;
        }
        return arrayList;
    }

    public static void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i68.c():void");
    }

    public static String e(RandomAccessFile randomAccessFile, int i2, h68 h68Var) {
        Charset charset;
        if (h68Var == null) {
            return null;
        }
        randomAccessFile.seek(i2 + h68Var.d);
        byte[] bArr = new byte[h68Var.c];
        randomAccessFile.read(bArr);
        if (h68Var.a == 1) {
            charset = StandardCharsets.UTF_16BE;
        } else {
            charset = StandardCharsets.UTF_8;
        }
        return new String(bArr, charset);
    }

    public final Typeface b() {
        kf4 kf4Var = this.d;
        Typeface typeface = (Typeface) kf4Var.c;
        if (typeface == null) {
            Typeface a = ((g68) kf4Var.b).a();
            kf4Var.c = a;
            return a;
        }
        return typeface;
    }

    public i68(String str, String str2, kf4 kf4Var) {
        this.a = str;
        this.b = str2;
        this.c = null;
        this.d = kf4Var;
    }
}

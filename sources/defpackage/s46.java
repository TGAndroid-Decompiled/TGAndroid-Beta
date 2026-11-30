package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class s46 {
    public static final int a = 0;

    static {
        er5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
    }

    public static long a(int i) {
        switch (i) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case 5:
                return 5L;
            case 6:
                return 6L;
            default:
                wd6.i(jl9.j(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static wv6 b(tv6 tv6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        vv6 vv6Var = new vv6();
        vv6Var.k("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = tv6Var.a;
        Bundle bundle = tv6Var.K;
        Integer num = tv6Var.q;
        Uri uri2 = tv6Var.n;
        if (charSequence != null) {
            vv6Var.l(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = tv6Var.e;
        if (charSequence2 != null) {
            vv6Var.l(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = tv6Var.f;
        if (charSequence3 != null) {
            vv6Var.l(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = tv6Var.g;
        if (charSequence4 != null) {
            vv6Var.l(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = tv6Var.b;
        if (charSequence5 != null) {
            vv6Var.l(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = tv6Var.c;
        if (charSequence6 != null) {
            vv6Var.l(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = tv6Var.d;
        if (charSequence7 != null) {
            vv6Var.l(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = tv6Var.u;
        if (num2 != null) {
            vv6Var.i(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = tv6Var.A;
        if (charSequence8 != null) {
            vv6Var.l(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = tv6Var.B;
        if (charSequence9 != null) {
            vv6Var.l(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            vv6Var.k("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            vv6Var.k("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            vv6Var.k("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            vv6Var.k("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            vv6Var.h("android.media.metadata.DISPLAY_ICON", bitmap);
            vv6Var.h("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            vv6Var.i(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = tv6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        vv6Var.i(j, "android.media.metadata.DURATION");
        i69 d = d(tv6Var.i);
        if (d != null) {
            vv6Var.j("android.media.metadata.USER_RATING", d);
        }
        i69 d2 = d(tv6Var.j);
        if (d2 != null) {
            vv6Var.j("android.media.metadata.RATING", d2);
        }
        Integer num3 = tv6Var.J;
        if (num3 != null) {
            vv6Var.i(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        vv6Var.i(((Number) obj).longValue(), str2);
                    }
                } else {
                    vv6Var.l((CharSequence) obj, str2);
                }
            }
        }
        return new wv6(vv6Var.a);
    }

    public static g69 c(i69 i69Var) {
        if (i69Var != null) {
            float f = i69Var.b;
            int i = i69Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (i69Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new xh5(z);
                    }
                    return new xh5();
                case 2:
                    if (i69Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new hvb(z);
                    }
                    return new hvb();
                case 3:
                    if (i69Var.b()) {
                        return new aza(3, i69Var.a());
                    }
                    return new aza(3);
                case 4:
                    if (i69Var.b()) {
                        return new aza(4, i69Var.a());
                    }
                    return new aza(4);
                case 5:
                    if (i69Var.b()) {
                        return new aza(5, i69Var.a());
                    }
                    return new aza(5);
                case 6:
                    if (i69Var.b()) {
                        return new z98((i == 6 && i69Var.b()) ? -1.0f : -1.0f);
                    }
                    return new z98();
                default:
                    return null;
            }
        }
        return null;
    }

    public static i69 d(g69 g69Var) {
        if (g69Var != null) {
            int e = e(g69Var);
            if (!g69Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new i69(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((xh5) g69Var).c) {
                        f = 1.0f;
                    }
                    return new i69(1, f);
                case 2:
                    if (((hvb) g69Var).c) {
                        f = 1.0f;
                    }
                    return new i69(2, f);
                case 3:
                case 4:
                case 5:
                    return i69.d(((aza) g69Var).c, e);
                case 6:
                    return i69.c(((z98) g69Var).b);
            }
        }
        return null;
    }

    public static int e(g69 g69Var) {
        if (g69Var instanceof xh5) {
            return 1;
        }
        if (g69Var instanceof hvb) {
            return 2;
        }
        if (g69Var instanceof aza) {
            int i = ((aza) g69Var).b;
            int i2 = 3;
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    i2 = 5;
                    if (i != 5) {
                        return 0;
                    }
                }
            }
            return i2;
        } else if (g69Var instanceof z98) {
            return 6;
        } else {
            return 0;
        }
    }
}

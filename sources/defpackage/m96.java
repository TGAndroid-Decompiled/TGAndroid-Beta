package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class m96 {
    public static final int a = 0;

    static {
        rv5.t("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                ej6.j(mob.j(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static e17 b(c17 c17Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        be3 be3Var = new be3((byte) 23);
        be3Var.M("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = c17Var.a;
        Bundle bundle = c17Var.K;
        Integer num = c17Var.q;
        Uri uri2 = c17Var.n;
        if (charSequence != null) {
            be3Var.N(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = c17Var.e;
        if (charSequence2 != null) {
            be3Var.N(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = c17Var.f;
        if (charSequence3 != null) {
            be3Var.N(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = c17Var.g;
        if (charSequence4 != null) {
            be3Var.N(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = c17Var.b;
        if (charSequence5 != null) {
            be3Var.N(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = c17Var.c;
        if (charSequence6 != null) {
            be3Var.N(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = c17Var.d;
        if (charSequence7 != null) {
            be3Var.N(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = c17Var.u;
        if (num2 != null) {
            be3Var.K(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = c17Var.A;
        if (charSequence8 != null) {
            be3Var.N(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = c17Var.B;
        if (charSequence9 != null) {
            be3Var.N(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            be3Var.M("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            be3Var.M("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            be3Var.M("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            be3Var.M("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            be3Var.J("android.media.metadata.DISPLAY_ICON", bitmap);
            be3Var.J("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            be3Var.K(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = c17Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        be3Var.K(j, "android.media.metadata.DURATION");
        cd9 d = d(c17Var.i);
        if (d != null) {
            be3Var.L("android.media.metadata.USER_RATING", d);
        }
        cd9 d2 = d(c17Var.j);
        if (d2 != null) {
            be3Var.L("android.media.metadata.RATING", d2);
        }
        Integer num3 = c17Var.J;
        if (num3 != null) {
            be3Var.K(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        be3Var.K(((Number) obj).longValue(), str2);
                    }
                } else {
                    be3Var.N((CharSequence) obj, str2);
                }
            }
        }
        return new e17((Bundle) be3Var.b);
    }

    public static ad9 c(cd9 cd9Var) {
        if (cd9Var != null) {
            float f = cd9Var.b;
            int i = cd9Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (cd9Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new km5(z);
                    }
                    return new km5();
                case 2:
                    if (cd9Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new jpe(z);
                    }
                    return new jpe();
                case 3:
                    if (cd9Var.b()) {
                        return new d5b(3, cd9Var.a());
                    }
                    return new d5b(3);
                case 4:
                    if (cd9Var.b()) {
                        return new d5b(4, cd9Var.a());
                    }
                    return new d5b(4);
                case 5:
                    if (cd9Var.b()) {
                        return new d5b(5, cd9Var.a());
                    }
                    return new d5b(5);
                case 6:
                    if (cd9Var.b()) {
                        return new zg8((i == 6 && cd9Var.b()) ? -1.0f : -1.0f);
                    }
                    return new zg8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static cd9 d(ad9 ad9Var) {
        if (ad9Var != null) {
            int e = e(ad9Var);
            if (!ad9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new cd9(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((km5) ad9Var).c) {
                        f = 1.0f;
                    }
                    return new cd9(1, f);
                case 2:
                    if (((jpe) ad9Var).c) {
                        f = 1.0f;
                    }
                    return new cd9(2, f);
                case 3:
                case 4:
                case 5:
                    return cd9.d(((d5b) ad9Var).c, e);
                case 6:
                    return cd9.c(((zg8) ad9Var).b);
            }
        }
        return null;
    }

    public static int e(ad9 ad9Var) {
        if (ad9Var instanceof km5) {
            return 1;
        }
        if (ad9Var instanceof jpe) {
            return 2;
        }
        if (ad9Var instanceof d5b) {
            int i = ((d5b) ad9Var).b;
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
        } else if (ad9Var instanceof zg8) {
            return 6;
        } else {
            return 0;
        }
    }
}

package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class b66 {
    public static final int a = 0;

    static {
        hs5.t("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                qf6.j(loa.k(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static hx6 b(ex6 ex6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        fx6 fx6Var = new fx6((byte) 0);
        fx6Var.u2("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = ex6Var.a;
        Bundle bundle = ex6Var.K;
        Integer num = ex6Var.q;
        Uri uri2 = ex6Var.n;
        if (charSequence != null) {
            fx6Var.v2(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = ex6Var.e;
        if (charSequence2 != null) {
            fx6Var.v2(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = ex6Var.f;
        if (charSequence3 != null) {
            fx6Var.v2(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = ex6Var.g;
        if (charSequence4 != null) {
            fx6Var.v2(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = ex6Var.b;
        if (charSequence5 != null) {
            fx6Var.v2(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = ex6Var.c;
        if (charSequence6 != null) {
            fx6Var.v2(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = ex6Var.d;
        if (charSequence7 != null) {
            fx6Var.v2(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = ex6Var.u;
        if (num2 != null) {
            fx6Var.s2(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = ex6Var.A;
        if (charSequence8 != null) {
            fx6Var.v2(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = ex6Var.B;
        if (charSequence9 != null) {
            fx6Var.v2(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            fx6Var.u2("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            fx6Var.u2("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            fx6Var.u2("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            fx6Var.u2("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            fx6Var.r2("android.media.metadata.DISPLAY_ICON", bitmap);
            fx6Var.r2("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            fx6Var.s2(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = ex6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        fx6Var.s2(j, "android.media.metadata.DURATION");
        u79 d = d(ex6Var.i);
        if (d != null) {
            fx6Var.t2("android.media.metadata.USER_RATING", d);
        }
        u79 d2 = d(ex6Var.j);
        if (d2 != null) {
            fx6Var.t2("android.media.metadata.RATING", d2);
        }
        Integer num3 = ex6Var.J;
        if (num3 != null) {
            fx6Var.s2(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        fx6Var.s2(((Number) obj).longValue(), str2);
                    }
                } else {
                    fx6Var.v2((CharSequence) obj, str2);
                }
            }
        }
        return new hx6((Bundle) fx6Var.b);
    }

    public static s79 c(u79 u79Var) {
        if (u79Var != null) {
            float f = u79Var.b;
            int i = u79Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (u79Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new gj5(z);
                    }
                    return new gj5();
                case 2:
                    if (u79Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new fye(z);
                    }
                    return new fye();
                case 3:
                    if (u79Var.b()) {
                        return new hya(3, u79Var.a());
                    }
                    return new hya(3);
                case 4:
                    if (u79Var.b()) {
                        return new hya(4, u79Var.a());
                    }
                    return new hya(4);
                case 5:
                    if (u79Var.b()) {
                        return new hya(5, u79Var.a());
                    }
                    return new hya(5);
                case 6:
                    if (u79Var.b()) {
                        return new dc8((i == 6 && u79Var.b()) ? -1.0f : -1.0f);
                    }
                    return new dc8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static u79 d(s79 s79Var) {
        if (s79Var != null) {
            int e = e(s79Var);
            if (!s79Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new u79(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((gj5) s79Var).c) {
                        f = 1.0f;
                    }
                    return new u79(1, f);
                case 2:
                    if (((fye) s79Var).c) {
                        f = 1.0f;
                    }
                    return new u79(2, f);
                case 3:
                case 4:
                case 5:
                    return u79.d(((hya) s79Var).c, e);
                case 6:
                    return u79.c(((dc8) s79Var).b);
            }
        }
        return null;
    }

    public static int e(s79 s79Var) {
        if (s79Var instanceof gj5) {
            return 1;
        }
        if (s79Var instanceof fye) {
            return 2;
        }
        if (s79Var instanceof hya) {
            int i = ((hya) s79Var).b;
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
        } else if (s79Var instanceof dc8) {
            return 6;
        } else {
            return 0;
        }
    }
}

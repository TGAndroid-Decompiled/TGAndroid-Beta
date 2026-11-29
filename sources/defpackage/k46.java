package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class k46 {
    public static final int a = 0;

    static {
        wq5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                no5.i(mk9.k(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static nv6 b(lv6 lv6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        mv6 mv6Var = new mv6();
        mv6Var.k("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = lv6Var.a;
        Bundle bundle = lv6Var.K;
        Integer num = lv6Var.q;
        Uri uri2 = lv6Var.n;
        if (charSequence != null) {
            mv6Var.l(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = lv6Var.e;
        if (charSequence2 != null) {
            mv6Var.l(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = lv6Var.f;
        if (charSequence3 != null) {
            mv6Var.l(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = lv6Var.g;
        if (charSequence4 != null) {
            mv6Var.l(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = lv6Var.b;
        if (charSequence5 != null) {
            mv6Var.l(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = lv6Var.c;
        if (charSequence6 != null) {
            mv6Var.l(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = lv6Var.d;
        if (charSequence7 != null) {
            mv6Var.l(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = lv6Var.u;
        if (num2 != null) {
            mv6Var.i(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = lv6Var.A;
        if (charSequence8 != null) {
            mv6Var.l(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = lv6Var.B;
        if (charSequence9 != null) {
            mv6Var.l(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            mv6Var.k("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            mv6Var.k("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            mv6Var.k("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            mv6Var.k("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            mv6Var.h("android.media.metadata.DISPLAY_ICON", bitmap);
            mv6Var.h("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            mv6Var.i(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = lv6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        mv6Var.i(j, "android.media.metadata.DURATION");
        j59 d = d(lv6Var.i);
        if (d != null) {
            mv6Var.j("android.media.metadata.USER_RATING", d);
        }
        j59 d2 = d(lv6Var.j);
        if (d2 != null) {
            mv6Var.j("android.media.metadata.RATING", d2);
        }
        Integer num3 = lv6Var.J;
        if (num3 != null) {
            mv6Var.i(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        mv6Var.i(((Number) obj).longValue(), str2);
                    }
                } else {
                    mv6Var.l((CharSequence) obj, str2);
                }
            }
        }
        return new nv6(mv6Var.a);
    }

    public static h59 c(j59 j59Var) {
        if (j59Var != null) {
            float f = j59Var.b;
            int i = j59Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (j59Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new oh5(z);
                    }
                    return new oh5();
                case 2:
                    if (j59Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new mub(z);
                    }
                    return new mub();
                case 3:
                    if (j59Var.b()) {
                        return new aya(3, j59Var.a());
                    }
                    return new aya(3);
                case 4:
                    if (j59Var.b()) {
                        return new aya(4, j59Var.a());
                    }
                    return new aya(4);
                case 5:
                    if (j59Var.b()) {
                        return new aya(5, j59Var.a());
                    }
                    return new aya(5);
                case 6:
                    if (j59Var.b()) {
                        return new d98((i == 6 && j59Var.b()) ? -1.0f : -1.0f);
                    }
                    return new d98();
                default:
                    return null;
            }
        }
        return null;
    }

    public static j59 d(h59 h59Var) {
        if (h59Var != null) {
            int e = e(h59Var);
            if (!h59Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new j59(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((oh5) h59Var).c) {
                        f = 1.0f;
                    }
                    return new j59(1, f);
                case 2:
                    if (((mub) h59Var).c) {
                        f = 1.0f;
                    }
                    return new j59(2, f);
                case 3:
                case 4:
                case 5:
                    return j59.d(((aya) h59Var).c, e);
                case 6:
                    return j59.c(((d98) h59Var).b);
            }
        }
        return null;
    }

    public static int e(h59 h59Var) {
        if (h59Var instanceof oh5) {
            return 1;
        }
        if (h59Var instanceof mub) {
            return 2;
        }
        if (h59Var instanceof aya) {
            int i = ((aya) h59Var).b;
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
        } else if (h59Var instanceof d98) {
            return 6;
        } else {
            return 0;
        }
    }
}

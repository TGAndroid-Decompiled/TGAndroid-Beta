package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class p36 {
    public static final int a = 0;

    static {
        aq5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                kr5.i(ck9.k(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static tu6 b(ru6 ru6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        su6 su6Var = new su6();
        su6Var.k("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = ru6Var.a;
        Bundle bundle = ru6Var.K;
        Integer num = ru6Var.q;
        Uri uri2 = ru6Var.n;
        if (charSequence != null) {
            su6Var.l(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = ru6Var.e;
        if (charSequence2 != null) {
            su6Var.l(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = ru6Var.f;
        if (charSequence3 != null) {
            su6Var.l(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = ru6Var.g;
        if (charSequence4 != null) {
            su6Var.l(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = ru6Var.b;
        if (charSequence5 != null) {
            su6Var.l(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = ru6Var.c;
        if (charSequence6 != null) {
            su6Var.l(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = ru6Var.d;
        if (charSequence7 != null) {
            su6Var.l(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = ru6Var.u;
        if (num2 != null) {
            su6Var.i(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = ru6Var.A;
        if (charSequence8 != null) {
            su6Var.l(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = ru6Var.B;
        if (charSequence9 != null) {
            su6Var.l(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            su6Var.k("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            su6Var.k("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            su6Var.k("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            su6Var.k("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            su6Var.h("android.media.metadata.DISPLAY_ICON", bitmap);
            su6Var.h("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            su6Var.i(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = ru6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        su6Var.i(j, "android.media.metadata.DURATION");
        c59 d = d(ru6Var.i);
        if (d != null) {
            su6Var.j("android.media.metadata.USER_RATING", d);
        }
        c59 d2 = d(ru6Var.j);
        if (d2 != null) {
            su6Var.j("android.media.metadata.RATING", d2);
        }
        Integer num3 = ru6Var.J;
        if (num3 != null) {
            su6Var.i(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        su6Var.i(((Number) obj).longValue(), str2);
                    }
                } else {
                    su6Var.l((CharSequence) obj, str2);
                }
            }
        }
        return new tu6(su6Var.a);
    }

    public static a59 c(c59 c59Var) {
        if (c59Var != null) {
            float f = c59Var.b;
            int i = c59Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (c59Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new tg5(z);
                    }
                    return new tg5();
                case 2:
                    if (c59Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new aub(z);
                    }
                    return new aub();
                case 3:
                    if (c59Var.b()) {
                        return new txa(3, c59Var.a());
                    }
                    return new txa(3);
                case 4:
                    if (c59Var.b()) {
                        return new txa(4, c59Var.a());
                    }
                    return new txa(4);
                case 5:
                    if (c59Var.b()) {
                        return new txa(5, c59Var.a());
                    }
                    return new txa(5);
                case 6:
                    if (c59Var.b()) {
                        return new s88((i == 6 && c59Var.b()) ? -1.0f : -1.0f);
                    }
                    return new s88();
                default:
                    return null;
            }
        }
        return null;
    }

    public static c59 d(a59 a59Var) {
        if (a59Var != null) {
            int e = e(a59Var);
            if (!a59Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new c59(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((tg5) a59Var).c) {
                        f = 1.0f;
                    }
                    return new c59(1, f);
                case 2:
                    if (((aub) a59Var).c) {
                        f = 1.0f;
                    }
                    return new c59(2, f);
                case 3:
                case 4:
                case 5:
                    return c59.d(((txa) a59Var).c, e);
                case 6:
                    return c59.c(((s88) a59Var).b);
            }
        }
        return null;
    }

    public static int e(a59 a59Var) {
        if (a59Var instanceof tg5) {
            return 1;
        }
        if (a59Var instanceof aub) {
            return 2;
        }
        if (a59Var instanceof txa) {
            int i = ((txa) a59Var).b;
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
        } else if (a59Var instanceof s88) {
            return 6;
        } else {
            return 0;
        }
    }
}

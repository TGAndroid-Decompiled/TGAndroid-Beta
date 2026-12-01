package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class q56 {
    public static final int a = 0;

    static {
        bs5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                ue6.j(mm9.j(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static uw6 b(rw6 rw6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        tw6 tw6Var = new tw6();
        tw6Var.k("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = rw6Var.a;
        Bundle bundle = rw6Var.K;
        Integer num = rw6Var.q;
        Uri uri2 = rw6Var.n;
        if (charSequence != null) {
            tw6Var.l(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = rw6Var.e;
        if (charSequence2 != null) {
            tw6Var.l(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = rw6Var.f;
        if (charSequence3 != null) {
            tw6Var.l(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = rw6Var.g;
        if (charSequence4 != null) {
            tw6Var.l(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = rw6Var.b;
        if (charSequence5 != null) {
            tw6Var.l(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = rw6Var.c;
        if (charSequence6 != null) {
            tw6Var.l(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = rw6Var.d;
        if (charSequence7 != null) {
            tw6Var.l(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = rw6Var.u;
        if (num2 != null) {
            tw6Var.i(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = rw6Var.A;
        if (charSequence8 != null) {
            tw6Var.l(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = rw6Var.B;
        if (charSequence9 != null) {
            tw6Var.l(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            tw6Var.k("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            tw6Var.k("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            tw6Var.k("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            tw6Var.k("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            tw6Var.h("android.media.metadata.DISPLAY_ICON", bitmap);
            tw6Var.h("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            tw6Var.i(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = rw6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        tw6Var.i(j, "android.media.metadata.DURATION");
        k79 d = d(rw6Var.i);
        if (d != null) {
            tw6Var.j("android.media.metadata.USER_RATING", d);
        }
        k79 d2 = d(rw6Var.j);
        if (d2 != null) {
            tw6Var.j("android.media.metadata.RATING", d2);
        }
        Integer num3 = rw6Var.J;
        if (num3 != null) {
            tw6Var.i(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        tw6Var.i(((Number) obj).longValue(), str2);
                    }
                } else {
                    tw6Var.l((CharSequence) obj, str2);
                }
            }
        }
        return new uw6(tw6Var.a);
    }

    public static i79 c(k79 k79Var) {
        if (k79Var != null) {
            float f = k79Var.b;
            int i = k79Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (k79Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new vi5(z);
                    }
                    return new vi5();
                case 2:
                    if (k79Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new mwb(z);
                    }
                    return new mwb();
                case 3:
                    if (k79Var.b()) {
                        return new e0b(3, k79Var.a());
                    }
                    return new e0b(3);
                case 4:
                    if (k79Var.b()) {
                        return new e0b(4, k79Var.a());
                    }
                    return new e0b(4);
                case 5:
                    if (k79Var.b()) {
                        return new e0b(5, k79Var.a());
                    }
                    return new e0b(5);
                case 6:
                    if (k79Var.b()) {
                        return new db8((i == 6 && k79Var.b()) ? -1.0f : -1.0f);
                    }
                    return new db8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static k79 d(i79 i79Var) {
        if (i79Var != null) {
            int e = e(i79Var);
            if (!i79Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new k79(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((vi5) i79Var).c) {
                        f = 1.0f;
                    }
                    return new k79(1, f);
                case 2:
                    if (((mwb) i79Var).c) {
                        f = 1.0f;
                    }
                    return new k79(2, f);
                case 3:
                case 4:
                case 5:
                    return k79.d(((e0b) i79Var).c, e);
                case 6:
                    return k79.c(((db8) i79Var).b);
            }
        }
        return null;
    }

    public static int e(i79 i79Var) {
        if (i79Var instanceof vi5) {
            return 1;
        }
        if (i79Var instanceof mwb) {
            return 2;
        }
        if (i79Var instanceof e0b) {
            int i = ((e0b) i79Var).b;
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
        } else if (i79Var instanceof db8) {
            return 6;
        } else {
            return 0;
        }
    }
}

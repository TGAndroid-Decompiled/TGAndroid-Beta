package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class j66 {
    public static final int a = 0;

    static {
        us5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                nf6.i(cn9.k(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static lx6 b(jx6 jx6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        kx6 kx6Var = new kx6();
        kx6Var.k("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = jx6Var.a;
        Bundle bundle = jx6Var.K;
        Integer num = jx6Var.q;
        Uri uri2 = jx6Var.n;
        if (charSequence != null) {
            kx6Var.l(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = jx6Var.e;
        if (charSequence2 != null) {
            kx6Var.l(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = jx6Var.f;
        if (charSequence3 != null) {
            kx6Var.l(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = jx6Var.g;
        if (charSequence4 != null) {
            kx6Var.l(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = jx6Var.b;
        if (charSequence5 != null) {
            kx6Var.l(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = jx6Var.c;
        if (charSequence6 != null) {
            kx6Var.l(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = jx6Var.d;
        if (charSequence7 != null) {
            kx6Var.l(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = jx6Var.u;
        if (num2 != null) {
            kx6Var.i(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = jx6Var.A;
        if (charSequence8 != null) {
            kx6Var.l(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = jx6Var.B;
        if (charSequence9 != null) {
            kx6Var.l(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            kx6Var.k("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            kx6Var.k("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            kx6Var.k("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            kx6Var.k("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            kx6Var.h("android.media.metadata.DISPLAY_ICON", bitmap);
            kx6Var.h("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            kx6Var.i(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = jx6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        kx6Var.i(j, "android.media.metadata.DURATION");
        d89 d = d(jx6Var.i);
        if (d != null) {
            kx6Var.j("android.media.metadata.USER_RATING", d);
        }
        d89 d2 = d(jx6Var.j);
        if (d2 != null) {
            kx6Var.j("android.media.metadata.RATING", d2);
        }
        Integer num3 = jx6Var.J;
        if (num3 != null) {
            kx6Var.i(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        kx6Var.i(((Number) obj).longValue(), str2);
                    }
                } else {
                    kx6Var.l((CharSequence) obj, str2);
                }
            }
        }
        return new lx6(kx6Var.a);
    }

    public static b89 c(d89 d89Var) {
        if (d89Var != null) {
            float f = d89Var.b;
            int i = d89Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (d89Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new oj5(z);
                    }
                    return new oj5();
                case 2:
                    if (d89Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new gxb(z);
                    }
                    return new gxb();
                case 3:
                    if (d89Var.b()) {
                        return new x0b(3, d89Var.a());
                    }
                    return new x0b(3);
                case 4:
                    if (d89Var.b()) {
                        return new x0b(4, d89Var.a());
                    }
                    return new x0b(4);
                case 5:
                    if (d89Var.b()) {
                        return new x0b(5, d89Var.a());
                    }
                    return new x0b(5);
                case 6:
                    if (d89Var.b()) {
                        return new tb8((i == 6 && d89Var.b()) ? -1.0f : -1.0f);
                    }
                    return new tb8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static d89 d(b89 b89Var) {
        if (b89Var != null) {
            int e = e(b89Var);
            if (!b89Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new d89(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((oj5) b89Var).c) {
                        f = 1.0f;
                    }
                    return new d89(1, f);
                case 2:
                    if (((gxb) b89Var).c) {
                        f = 1.0f;
                    }
                    return new d89(2, f);
                case 3:
                case 4:
                case 5:
                    return d89.d(((x0b) b89Var).c, e);
                case 6:
                    return d89.c(((tb8) b89Var).b);
            }
        }
        return null;
    }

    public static int e(b89 b89Var) {
        if (b89Var instanceof oj5) {
            return 1;
        }
        if (b89Var instanceof gxb) {
            return 2;
        }
        if (b89Var instanceof x0b) {
            int i = ((x0b) b89Var).b;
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
        } else if (b89Var instanceof tb8) {
            return 6;
        } else {
            return 0;
        }
    }
}

package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class u66 {
    public static final int a = 0;

    static {
        dt5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                zf6.i(io9.j(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static yx6 b(vx6 vx6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        ap3 ap3Var = new ap3((byte) 20);
        ap3Var.W("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = vx6Var.a;
        Bundle bundle = vx6Var.K;
        Integer num = vx6Var.q;
        Uri uri2 = vx6Var.n;
        if (charSequence != null) {
            ap3Var.X(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = vx6Var.e;
        if (charSequence2 != null) {
            ap3Var.X(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = vx6Var.f;
        if (charSequence3 != null) {
            ap3Var.X(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = vx6Var.g;
        if (charSequence4 != null) {
            ap3Var.X(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = vx6Var.b;
        if (charSequence5 != null) {
            ap3Var.X(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = vx6Var.c;
        if (charSequence6 != null) {
            ap3Var.X(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = vx6Var.d;
        if (charSequence7 != null) {
            ap3Var.X(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = vx6Var.u;
        if (num2 != null) {
            ap3Var.U(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = vx6Var.A;
        if (charSequence8 != null) {
            ap3Var.X(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = vx6Var.B;
        if (charSequence9 != null) {
            ap3Var.X(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            ap3Var.W("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            ap3Var.W("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            ap3Var.W("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            ap3Var.W("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            ap3Var.T("android.media.metadata.DISPLAY_ICON", bitmap);
            ap3Var.T("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            ap3Var.U(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = vx6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        ap3Var.U(j, "android.media.metadata.DURATION");
        n99 d = d(vx6Var.i);
        if (d != null) {
            ap3Var.V("android.media.metadata.USER_RATING", d);
        }
        n99 d2 = d(vx6Var.j);
        if (d2 != null) {
            ap3Var.V("android.media.metadata.RATING", d2);
        }
        Integer num3 = vx6Var.J;
        if (num3 != null) {
            ap3Var.U(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        ap3Var.U(((Number) obj).longValue(), str2);
                    }
                } else {
                    ap3Var.X((CharSequence) obj, str2);
                }
            }
        }
        return new yx6((Bundle) ap3Var.a);
    }

    public static l99 c(n99 n99Var) {
        if (n99Var != null) {
            float f = n99Var.b;
            int i = n99Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (n99Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new yj5(z);
                    }
                    return new yj5();
                case 2:
                    if (n99Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new xyb(z);
                    }
                    return new xyb();
                case 3:
                    if (n99Var.b()) {
                        return new l2b(3, n99Var.a());
                    }
                    return new l2b(3);
                case 4:
                    if (n99Var.b()) {
                        return new l2b(4, n99Var.a());
                    }
                    return new l2b(4);
                case 5:
                    if (n99Var.b()) {
                        return new l2b(5, n99Var.a());
                    }
                    return new l2b(5);
                case 6:
                    if (n99Var.b()) {
                        return new cd8((i == 6 && n99Var.b()) ? -1.0f : -1.0f);
                    }
                    return new cd8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static n99 d(l99 l99Var) {
        if (l99Var != null) {
            int e = e(l99Var);
            if (!l99Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new n99(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((yj5) l99Var).c) {
                        f = 1.0f;
                    }
                    return new n99(1, f);
                case 2:
                    if (((xyb) l99Var).c) {
                        f = 1.0f;
                    }
                    return new n99(2, f);
                case 3:
                case 4:
                case 5:
                    return n99.d(((l2b) l99Var).c, e);
                case 6:
                    return n99.c(((cd8) l99Var).b);
            }
        }
        return null;
    }

    public static int e(l99 l99Var) {
        if (l99Var instanceof yj5) {
            return 1;
        }
        if (l99Var instanceof xyb) {
            return 2;
        }
        if (l99Var instanceof l2b) {
            int i = ((l2b) l99Var).b;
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
        } else if (l99Var instanceof cd8) {
            return 6;
        } else {
            return 0;
        }
    }
}

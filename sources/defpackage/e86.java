package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class e86 {
    public static final int a = 0;

    static {
        nu5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                ih6.i(gp9.k(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static wy6 b(uy6 uy6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        av4 av4Var = new av4((byte) 14);
        av4Var.d0("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = uy6Var.a;
        Bundle bundle = uy6Var.K;
        Integer num = uy6Var.q;
        Uri uri2 = uy6Var.n;
        if (charSequence != null) {
            av4Var.f0(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = uy6Var.e;
        if (charSequence2 != null) {
            av4Var.f0(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = uy6Var.f;
        if (charSequence3 != null) {
            av4Var.f0(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = uy6Var.g;
        if (charSequence4 != null) {
            av4Var.f0(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = uy6Var.b;
        if (charSequence5 != null) {
            av4Var.f0(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = uy6Var.c;
        if (charSequence6 != null) {
            av4Var.f0(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = uy6Var.d;
        if (charSequence7 != null) {
            av4Var.f0(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = uy6Var.u;
        if (num2 != null) {
            av4Var.b0(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = uy6Var.A;
        if (charSequence8 != null) {
            av4Var.f0(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = uy6Var.B;
        if (charSequence9 != null) {
            av4Var.f0(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            av4Var.d0("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            av4Var.d0("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            av4Var.d0("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            av4Var.d0("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            av4Var.Z("android.media.metadata.DISPLAY_ICON", bitmap);
            av4Var.Z("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            av4Var.b0(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = uy6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        av4Var.b0(j, "android.media.metadata.DURATION");
        sa9 d = d(uy6Var.i);
        if (d != null) {
            av4Var.c0("android.media.metadata.USER_RATING", d);
        }
        sa9 d2 = d(uy6Var.j);
        if (d2 != null) {
            av4Var.c0("android.media.metadata.RATING", d2);
        }
        Integer num3 = uy6Var.J;
        if (num3 != null) {
            av4Var.b0(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        av4Var.b0(((Number) obj).longValue(), str2);
                    }
                } else {
                    av4Var.f0((CharSequence) obj, str2);
                }
            }
        }
        return new wy6((Bundle) av4Var.a);
    }

    public static qa9 c(sa9 sa9Var) {
        if (sa9Var != null) {
            float f = sa9Var.b;
            int i = sa9Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (sa9Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new hl5(z);
                    }
                    return new hl5();
                case 2:
                    if (sa9Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new tzb(z);
                    }
                    return new tzb();
                case 3:
                    if (sa9Var.b()) {
                        return new l3b(3, sa9Var.a());
                    }
                    return new l3b(3);
                case 4:
                    if (sa9Var.b()) {
                        return new l3b(4, sa9Var.a());
                    }
                    return new l3b(4);
                case 5:
                    if (sa9Var.b()) {
                        return new l3b(5, sa9Var.a());
                    }
                    return new l3b(5);
                case 6:
                    if (sa9Var.b()) {
                        return new fe8((i == 6 && sa9Var.b()) ? -1.0f : -1.0f);
                    }
                    return new fe8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static sa9 d(qa9 qa9Var) {
        if (qa9Var != null) {
            int e = e(qa9Var);
            if (!qa9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new sa9(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((hl5) qa9Var).c) {
                        f = 1.0f;
                    }
                    return new sa9(1, f);
                case 2:
                    if (((tzb) qa9Var).c) {
                        f = 1.0f;
                    }
                    return new sa9(2, f);
                case 3:
                case 4:
                case 5:
                    return sa9.d(((l3b) qa9Var).c, e);
                case 6:
                    return sa9.c(((fe8) qa9Var).b);
            }
        }
        return null;
    }

    public static int e(qa9 qa9Var) {
        if (qa9Var instanceof hl5) {
            return 1;
        }
        if (qa9Var instanceof tzb) {
            return 2;
        }
        if (qa9Var instanceof l3b) {
            int i = ((l3b) qa9Var).b;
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
        } else if (qa9Var instanceof fe8) {
            return 6;
        } else {
            return 0;
        }
    }
}

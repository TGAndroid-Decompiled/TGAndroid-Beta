package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class kf6 {
    public static final int a = 0;

    static {
        f16.t("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                po6.j(ayb.i(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static u67 b(t67 t67Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        hk3 hk3Var = new hk3((byte) 24);
        hk3Var.O("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = t67Var.a;
        Bundle bundle = t67Var.K;
        Integer num = t67Var.q;
        Uri uri2 = t67Var.n;
        if (charSequence != null) {
            hk3Var.P(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = t67Var.e;
        if (charSequence2 != null) {
            hk3Var.P(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = t67Var.f;
        if (charSequence3 != null) {
            hk3Var.P(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = t67Var.g;
        if (charSequence4 != null) {
            hk3Var.P(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = t67Var.b;
        if (charSequence5 != null) {
            hk3Var.P(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = t67Var.c;
        if (charSequence6 != null) {
            hk3Var.P(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = t67Var.d;
        if (charSequence7 != null) {
            hk3Var.P(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = t67Var.u;
        if (num2 != null) {
            hk3Var.M(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = t67Var.A;
        if (charSequence8 != null) {
            hk3Var.P(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = t67Var.B;
        if (charSequence9 != null) {
            hk3Var.P(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            hk3Var.O("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            hk3Var.O("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            hk3Var.O("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            hk3Var.O("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            hk3Var.L("android.media.metadata.DISPLAY_ICON", bitmap);
            hk3Var.L("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            hk3Var.M(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = t67Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        hk3Var.M(j, "android.media.metadata.DURATION");
        kk9 d = d(t67Var.i);
        if (d != null) {
            hk3Var.N("android.media.metadata.USER_RATING", d);
        }
        kk9 d2 = d(t67Var.j);
        if (d2 != null) {
            hk3Var.N("android.media.metadata.RATING", d2);
        }
        Integer num3 = t67Var.J;
        if (num3 != null) {
            hk3Var.M(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        hk3Var.M(((Number) obj).longValue(), str2);
                    }
                } else {
                    hk3Var.P((CharSequence) obj, str2);
                }
            }
        }
        return new u67((Bundle) hk3Var.b);
    }

    public static ik9 c(kk9 kk9Var) {
        if (kk9Var != null) {
            float f = kk9Var.b;
            int i = kk9Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (kk9Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new xr5(z);
                    }
                    return new xr5();
                case 2:
                    if (kk9Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new gvd(z);
                    }
                    return new gvd();
                case 3:
                    if (kk9Var.b()) {
                        return new oeb(3, kk9Var.a());
                    }
                    return new oeb(3);
                case 4:
                    if (kk9Var.b()) {
                        return new oeb(4, kk9Var.a());
                    }
                    return new oeb(4);
                case 5:
                    if (kk9Var.b()) {
                        return new oeb(5, kk9Var.a());
                    }
                    return new oeb(5);
                case 6:
                    if (kk9Var.b()) {
                        return new ln8((i == 6 && kk9Var.b()) ? -1.0f : -1.0f);
                    }
                    return new ln8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static kk9 d(ik9 ik9Var) {
        if (ik9Var != null) {
            int e = e(ik9Var);
            if (!ik9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new kk9(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((xr5) ik9Var).c) {
                        f = 1.0f;
                    }
                    return new kk9(1, f);
                case 2:
                    if (((gvd) ik9Var).c) {
                        f = 1.0f;
                    }
                    return new kk9(2, f);
                case 3:
                case 4:
                case 5:
                    return kk9.d(((oeb) ik9Var).c, e);
                case 6:
                    return kk9.c(((ln8) ik9Var).b);
            }
        }
        return null;
    }

    public static int e(ik9 ik9Var) {
        if (ik9Var instanceof xr5) {
            return 1;
        }
        if (ik9Var instanceof gvd) {
            return 2;
        }
        if (ik9Var instanceof oeb) {
            int i = ((oeb) ik9Var).b;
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
        } else if (ik9Var instanceof ln8) {
            return 6;
        } else {
            return 0;
        }
    }
}

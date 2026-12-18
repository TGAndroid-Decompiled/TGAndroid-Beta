package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class je6 {
    public static final int a = 0;

    static {
        g06.t("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                nn6.k(le9.l(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static p57 b(o57 o57Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        kn4 kn4Var = new kn4((byte) 19);
        kn4Var.z("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = o57Var.a;
        Bundle bundle = o57Var.K;
        Integer num = o57Var.q;
        Uri uri2 = o57Var.n;
        if (charSequence != null) {
            kn4Var.A(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = o57Var.e;
        if (charSequence2 != null) {
            kn4Var.A(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = o57Var.f;
        if (charSequence3 != null) {
            kn4Var.A(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = o57Var.g;
        if (charSequence4 != null) {
            kn4Var.A(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = o57Var.b;
        if (charSequence5 != null) {
            kn4Var.A(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = o57Var.c;
        if (charSequence6 != null) {
            kn4Var.A(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = o57Var.d;
        if (charSequence7 != null) {
            kn4Var.A(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = o57Var.u;
        if (num2 != null) {
            kn4Var.x(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = o57Var.A;
        if (charSequence8 != null) {
            kn4Var.A(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = o57Var.B;
        if (charSequence9 != null) {
            kn4Var.A(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            kn4Var.z("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            kn4Var.z("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            kn4Var.z("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            kn4Var.z("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            kn4Var.v("android.media.metadata.DISPLAY_ICON", bitmap);
            kn4Var.v("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            kn4Var.x(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = o57Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        kn4Var.x(j, "android.media.metadata.DURATION");
        vi9 d = d(o57Var.i);
        if (d != null) {
            kn4Var.y("android.media.metadata.USER_RATING", d);
        }
        vi9 d2 = d(o57Var.j);
        if (d2 != null) {
            kn4Var.y("android.media.metadata.RATING", d2);
        }
        Integer num3 = o57Var.J;
        if (num3 != null) {
            kn4Var.x(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        kn4Var.x(((Number) obj).longValue(), str2);
                    }
                } else {
                    kn4Var.A((CharSequence) obj, str2);
                }
            }
        }
        return new p57((Bundle) kn4Var.a);
    }

    public static ti9 c(vi9 vi9Var) {
        if (vi9Var != null) {
            float f = vi9Var.b;
            int i = vi9Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (vi9Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new zq5(z);
                    }
                    return new zq5();
                case 2:
                    if (vi9Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new aac(z);
                    }
                    return new aac();
                case 3:
                    if (vi9Var.b()) {
                        return new xcb(3, vi9Var.a());
                    }
                    return new xcb(3);
                case 4:
                    if (vi9Var.b()) {
                        return new xcb(4, vi9Var.a());
                    }
                    return new xcb(4);
                case 5:
                    if (vi9Var.b()) {
                        return new xcb(5, vi9Var.a());
                    }
                    return new xcb(5);
                case 6:
                    if (vi9Var.b()) {
                        return new dm8((i == 6 && vi9Var.b()) ? -1.0f : -1.0f);
                    }
                    return new dm8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static vi9 d(ti9 ti9Var) {
        if (ti9Var != null) {
            int e = e(ti9Var);
            if (!ti9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new vi9(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((zq5) ti9Var).c) {
                        f = 1.0f;
                    }
                    return new vi9(1, f);
                case 2:
                    if (((aac) ti9Var).c) {
                        f = 1.0f;
                    }
                    return new vi9(2, f);
                case 3:
                case 4:
                case 5:
                    return vi9.d(((xcb) ti9Var).c, e);
                case 6:
                    return vi9.c(((dm8) ti9Var).b);
            }
        }
        return null;
    }

    public static int e(ti9 ti9Var) {
        if (ti9Var instanceof zq5) {
            return 1;
        }
        if (ti9Var instanceof aac) {
            return 2;
        }
        if (ti9Var instanceof xcb) {
            int i = ((xcb) ti9Var).b;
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
        } else if (ti9Var instanceof dm8) {
            return 6;
        } else {
            return 0;
        }
    }
}

package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class d96 {
    public static final int a = 0;

    static {
        lv5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                hi6.j(qs9.j(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static vz6 b(tz6 tz6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        w64 w64Var = new w64((byte) 18);
        w64Var.u0("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = tz6Var.a;
        Bundle bundle = tz6Var.K;
        Integer num = tz6Var.q;
        Uri uri2 = tz6Var.n;
        if (charSequence != null) {
            w64Var.v0(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = tz6Var.e;
        if (charSequence2 != null) {
            w64Var.v0(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = tz6Var.f;
        if (charSequence3 != null) {
            w64Var.v0(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = tz6Var.g;
        if (charSequence4 != null) {
            w64Var.v0(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = tz6Var.b;
        if (charSequence5 != null) {
            w64Var.v0(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = tz6Var.c;
        if (charSequence6 != null) {
            w64Var.v0(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = tz6Var.d;
        if (charSequence7 != null) {
            w64Var.v0(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = tz6Var.u;
        if (num2 != null) {
            w64Var.s0(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = tz6Var.A;
        if (charSequence8 != null) {
            w64Var.v0(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = tz6Var.B;
        if (charSequence9 != null) {
            w64Var.v0(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            w64Var.u0("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            w64Var.u0("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            w64Var.u0("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            w64Var.u0("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            w64Var.r0("android.media.metadata.DISPLAY_ICON", bitmap);
            w64Var.r0("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            w64Var.s0(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = tz6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        w64Var.s0(j, "android.media.metadata.DURATION");
        xb9 d = d(tz6Var.i);
        if (d != null) {
            w64Var.t0("android.media.metadata.USER_RATING", d);
        }
        xb9 d2 = d(tz6Var.j);
        if (d2 != null) {
            w64Var.t0("android.media.metadata.RATING", d2);
        }
        Integer num3 = tz6Var.J;
        if (num3 != null) {
            w64Var.s0(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        w64Var.s0(((Number) obj).longValue(), str2);
                    }
                } else {
                    w64Var.v0((CharSequence) obj, str2);
                }
            }
        }
        return new vz6((Bundle) w64Var.a);
    }

    public static vb9 c(xb9 xb9Var) {
        if (xb9Var != null) {
            float f = xb9Var.b;
            int i = xb9Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (xb9Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new fm5(z);
                    }
                    return new fm5();
                case 2:
                    if (xb9Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new t1c(z);
                    }
                    return new t1c();
                case 3:
                    if (xb9Var.b()) {
                        return new b5b(3, xb9Var.a());
                    }
                    return new b5b(3);
                case 4:
                    if (xb9Var.b()) {
                        return new b5b(4, xb9Var.a());
                    }
                    return new b5b(4);
                case 5:
                    if (xb9Var.b()) {
                        return new b5b(5, xb9Var.a());
                    }
                    return new b5b(5);
                case 6:
                    if (xb9Var.b()) {
                        return new lf8((i == 6 && xb9Var.b()) ? -1.0f : -1.0f);
                    }
                    return new lf8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static xb9 d(vb9 vb9Var) {
        if (vb9Var != null) {
            int e = e(vb9Var);
            if (!vb9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new xb9(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((fm5) vb9Var).c) {
                        f = 1.0f;
                    }
                    return new xb9(1, f);
                case 2:
                    if (((t1c) vb9Var).c) {
                        f = 1.0f;
                    }
                    return new xb9(2, f);
                case 3:
                case 4:
                case 5:
                    return xb9.d(((b5b) vb9Var).c, e);
                case 6:
                    return xb9.c(((lf8) vb9Var).b);
            }
        }
        return null;
    }

    public static int e(vb9 vb9Var) {
        if (vb9Var instanceof fm5) {
            return 1;
        }
        if (vb9Var instanceof t1c) {
            return 2;
        }
        if (vb9Var instanceof b5b) {
            int i = ((b5b) vb9Var).b;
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
        } else if (vb9Var instanceof lf8) {
            return 6;
        } else {
            return 0;
        }
    }
}

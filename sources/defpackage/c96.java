package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class c96 {
    public static final int a = 0;

    static {
        kv5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                gi6.j(ps9.j(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static uz6 b(sz6 sz6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        v64 v64Var = new v64((byte) 18);
        v64Var.u0("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = sz6Var.a;
        Bundle bundle = sz6Var.K;
        Integer num = sz6Var.q;
        Uri uri2 = sz6Var.n;
        if (charSequence != null) {
            v64Var.v0(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = sz6Var.e;
        if (charSequence2 != null) {
            v64Var.v0(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = sz6Var.f;
        if (charSequence3 != null) {
            v64Var.v0(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = sz6Var.g;
        if (charSequence4 != null) {
            v64Var.v0(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = sz6Var.b;
        if (charSequence5 != null) {
            v64Var.v0(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = sz6Var.c;
        if (charSequence6 != null) {
            v64Var.v0(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = sz6Var.d;
        if (charSequence7 != null) {
            v64Var.v0(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = sz6Var.u;
        if (num2 != null) {
            v64Var.s0(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = sz6Var.A;
        if (charSequence8 != null) {
            v64Var.v0(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = sz6Var.B;
        if (charSequence9 != null) {
            v64Var.v0(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            v64Var.u0("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            v64Var.u0("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            v64Var.u0("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            v64Var.u0("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            v64Var.r0("android.media.metadata.DISPLAY_ICON", bitmap);
            v64Var.r0("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            v64Var.s0(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = sz6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        v64Var.s0(j, "android.media.metadata.DURATION");
        wb9 d = d(sz6Var.i);
        if (d != null) {
            v64Var.t0("android.media.metadata.USER_RATING", d);
        }
        wb9 d2 = d(sz6Var.j);
        if (d2 != null) {
            v64Var.t0("android.media.metadata.RATING", d2);
        }
        Integer num3 = sz6Var.J;
        if (num3 != null) {
            v64Var.s0(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        v64Var.s0(((Number) obj).longValue(), str2);
                    }
                } else {
                    v64Var.v0((CharSequence) obj, str2);
                }
            }
        }
        return new uz6((Bundle) v64Var.a);
    }

    public static ub9 c(wb9 wb9Var) {
        if (wb9Var != null) {
            float f = wb9Var.b;
            int i = wb9Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (wb9Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new em5(z);
                    }
                    return new em5();
                case 2:
                    if (wb9Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new r1c(z);
                    }
                    return new r1c();
                case 3:
                    if (wb9Var.b()) {
                        return new a5b(3, wb9Var.a());
                    }
                    return new a5b(3);
                case 4:
                    if (wb9Var.b()) {
                        return new a5b(4, wb9Var.a());
                    }
                    return new a5b(4);
                case 5:
                    if (wb9Var.b()) {
                        return new a5b(5, wb9Var.a());
                    }
                    return new a5b(5);
                case 6:
                    if (wb9Var.b()) {
                        return new kf8((i == 6 && wb9Var.b()) ? -1.0f : -1.0f);
                    }
                    return new kf8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static wb9 d(ub9 ub9Var) {
        if (ub9Var != null) {
            int e = e(ub9Var);
            if (!ub9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new wb9(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((em5) ub9Var).c) {
                        f = 1.0f;
                    }
                    return new wb9(1, f);
                case 2:
                    if (((r1c) ub9Var).c) {
                        f = 1.0f;
                    }
                    return new wb9(2, f);
                case 3:
                case 4:
                case 5:
                    return wb9.d(((a5b) ub9Var).c, e);
                case 6:
                    return wb9.c(((kf8) ub9Var).b);
            }
        }
        return null;
    }

    public static int e(ub9 ub9Var) {
        if (ub9Var instanceof em5) {
            return 1;
        }
        if (ub9Var instanceof r1c) {
            return 2;
        }
        if (ub9Var instanceof a5b) {
            int i = ((a5b) ub9Var).b;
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
        } else if (ub9Var instanceof kf8) {
            return 6;
        } else {
            return 0;
        }
    }
}

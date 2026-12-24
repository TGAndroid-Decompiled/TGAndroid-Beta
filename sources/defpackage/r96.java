package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class r96 {
    public static final int a = 0;

    static {
        xv5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                vi6.i(nu9.k(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static z07 b(x07 x07Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        zd3 zd3Var = new zd3((byte) 23);
        zd3Var.M0("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = x07Var.a;
        Bundle bundle = x07Var.K;
        Integer num = x07Var.q;
        Uri uri2 = x07Var.n;
        if (charSequence != null) {
            zd3Var.O0(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = x07Var.e;
        if (charSequence2 != null) {
            zd3Var.O0(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = x07Var.f;
        if (charSequence3 != null) {
            zd3Var.O0(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = x07Var.g;
        if (charSequence4 != null) {
            zd3Var.O0(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = x07Var.b;
        if (charSequence5 != null) {
            zd3Var.O0(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = x07Var.c;
        if (charSequence6 != null) {
            zd3Var.O0(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = x07Var.d;
        if (charSequence7 != null) {
            zd3Var.O0(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = x07Var.u;
        if (num2 != null) {
            zd3Var.J0(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = x07Var.A;
        if (charSequence8 != null) {
            zd3Var.O0(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = x07Var.B;
        if (charSequence9 != null) {
            zd3Var.O0(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            zd3Var.M0("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            zd3Var.M0("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            zd3Var.M0("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            zd3Var.M0("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            zd3Var.H0("android.media.metadata.DISPLAY_ICON", bitmap);
            zd3Var.H0("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            zd3Var.J0(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = x07Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        zd3Var.J0(j, "android.media.metadata.DURATION");
        vd9 d = d(x07Var.i);
        if (d != null) {
            zd3Var.L0("android.media.metadata.USER_RATING", d);
        }
        vd9 d2 = d(x07Var.j);
        if (d2 != null) {
            zd3Var.L0("android.media.metadata.RATING", d2);
        }
        Integer num3 = x07Var.J;
        if (num3 != null) {
            zd3Var.J0(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        zd3Var.J0(((Number) obj).longValue(), str2);
                    }
                } else {
                    zd3Var.O0((CharSequence) obj, str2);
                }
            }
        }
        return new z07((Bundle) zd3Var.a);
    }

    public static td9 c(vd9 vd9Var) {
        if (vd9Var != null) {
            float f = vd9Var.b;
            int i = vd9Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (vd9Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new sm5(z);
                    }
                    return new sm5();
                case 2:
                    if (vd9Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new f4c(z);
                    }
                    return new f4c();
                case 3:
                    if (vd9Var.b()) {
                        return new w6b(3, vd9Var.a());
                    }
                    return new w6b(3);
                case 4:
                    if (vd9Var.b()) {
                        return new w6b(4, vd9Var.a());
                    }
                    return new w6b(4);
                case 5:
                    if (vd9Var.b()) {
                        return new w6b(5, vd9Var.a());
                    }
                    return new w6b(5);
                case 6:
                    if (vd9Var.b()) {
                        return new bh8((i == 6 && vd9Var.b()) ? -1.0f : -1.0f);
                    }
                    return new bh8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static vd9 d(td9 td9Var) {
        if (td9Var != null) {
            int e = e(td9Var);
            if (!td9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new vd9(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((sm5) td9Var).c) {
                        f = 1.0f;
                    }
                    return new vd9(1, f);
                case 2:
                    if (((f4c) td9Var).c) {
                        f = 1.0f;
                    }
                    return new vd9(2, f);
                case 3:
                case 4:
                case 5:
                    return vd9.d(((w6b) td9Var).c, e);
                case 6:
                    return vd9.c(((bh8) td9Var).b);
            }
        }
        return null;
    }

    public static int e(td9 td9Var) {
        if (td9Var instanceof sm5) {
            return 1;
        }
        if (td9Var instanceof f4c) {
            return 2;
        }
        if (td9Var instanceof w6b) {
            int i = ((w6b) td9Var).b;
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
        } else if (td9Var instanceof bh8) {
            return 6;
        } else {
            return 0;
        }
    }
}

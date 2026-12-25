package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class pf6 {
    public static final int a = 0;

    static {
        j16.t("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                to6.k(bxb.i(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static m67 b(l67 l67Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        mo4 mo4Var = new mo4((byte) 18);
        mo4Var.A("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = l67Var.a;
        Bundle bundle = l67Var.K;
        Integer num = l67Var.q;
        Uri uri2 = l67Var.n;
        if (charSequence != null) {
            mo4Var.F(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = l67Var.e;
        if (charSequence2 != null) {
            mo4Var.F(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = l67Var.f;
        if (charSequence3 != null) {
            mo4Var.F(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = l67Var.g;
        if (charSequence4 != null) {
            mo4Var.F(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = l67Var.b;
        if (charSequence5 != null) {
            mo4Var.F(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = l67Var.c;
        if (charSequence6 != null) {
            mo4Var.F(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = l67Var.d;
        if (charSequence7 != null) {
            mo4Var.F(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = l67Var.u;
        if (num2 != null) {
            mo4Var.y(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = l67Var.A;
        if (charSequence8 != null) {
            mo4Var.F(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = l67Var.B;
        if (charSequence9 != null) {
            mo4Var.F(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            mo4Var.A("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            mo4Var.A("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            mo4Var.A("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            mo4Var.A("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            mo4Var.v("android.media.metadata.DISPLAY_ICON", bitmap);
            mo4Var.v("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            mo4Var.y(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = l67Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        mo4Var.y(j, "android.media.metadata.DURATION");
        pj9 d = d(l67Var.i);
        if (d != null) {
            mo4Var.z("android.media.metadata.USER_RATING", d);
        }
        pj9 d2 = d(l67Var.j);
        if (d2 != null) {
            mo4Var.z("android.media.metadata.RATING", d2);
        }
        Integer num3 = l67Var.J;
        if (num3 != null) {
            mo4Var.y(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        mo4Var.y(((Number) obj).longValue(), str2);
                    }
                } else {
                    mo4Var.F((CharSequence) obj, str2);
                }
            }
        }
        return new m67((Bundle) mo4Var.b);
    }

    public static nj9 c(pj9 pj9Var) {
        if (pj9Var != null) {
            float f = pj9Var.b;
            int i = pj9Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (pj9Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new cs5(z);
                    }
                    return new cs5();
                case 2:
                    if (pj9Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new uac(z);
                    }
                    return new uac();
                case 3:
                    if (pj9Var.b()) {
                        return new vdb(3, pj9Var.a());
                    }
                    return new vdb(3);
                case 4:
                    if (pj9Var.b()) {
                        return new vdb(4, pj9Var.a());
                    }
                    return new vdb(4);
                case 5:
                    if (pj9Var.b()) {
                        return new vdb(5, pj9Var.a());
                    }
                    return new vdb(5);
                case 6:
                    if (pj9Var.b()) {
                        return new pm8((i == 6 && pj9Var.b()) ? -1.0f : -1.0f);
                    }
                    return new pm8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static pj9 d(nj9 nj9Var) {
        if (nj9Var != null) {
            int e = e(nj9Var);
            if (!nj9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new pj9(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((cs5) nj9Var).c) {
                        f = 1.0f;
                    }
                    return new pj9(1, f);
                case 2:
                    if (((uac) nj9Var).c) {
                        f = 1.0f;
                    }
                    return new pj9(2, f);
                case 3:
                case 4:
                case 5:
                    return pj9.d(((vdb) nj9Var).c, e);
                case 6:
                    return pj9.c(((pm8) nj9Var).b);
            }
        }
        return null;
    }

    public static int e(nj9 nj9Var) {
        if (nj9Var instanceof cs5) {
            return 1;
        }
        if (nj9Var instanceof uac) {
            return 2;
        }
        if (nj9Var instanceof vdb) {
            int i = ((vdb) nj9Var).b;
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
        } else if (nj9Var instanceof pm8) {
            return 6;
        } else {
            return 0;
        }
    }
}

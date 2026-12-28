package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class i96 {
    public static final int a = 0;

    static {
        pv5.t("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                ji6.l(emb.j(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static xz6 b(vz6 vz6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        ae3 ae3Var = new ae3((byte) 23);
        ae3Var.M("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = vz6Var.a;
        Bundle bundle = vz6Var.K;
        Integer num = vz6Var.q;
        Uri uri2 = vz6Var.n;
        if (charSequence != null) {
            ae3Var.N(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = vz6Var.e;
        if (charSequence2 != null) {
            ae3Var.N(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = vz6Var.f;
        if (charSequence3 != null) {
            ae3Var.N(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = vz6Var.g;
        if (charSequence4 != null) {
            ae3Var.N(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = vz6Var.b;
        if (charSequence5 != null) {
            ae3Var.N(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = vz6Var.c;
        if (charSequence6 != null) {
            ae3Var.N(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = vz6Var.d;
        if (charSequence7 != null) {
            ae3Var.N(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = vz6Var.u;
        if (num2 != null) {
            ae3Var.K(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = vz6Var.A;
        if (charSequence8 != null) {
            ae3Var.N(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = vz6Var.B;
        if (charSequence9 != null) {
            ae3Var.N(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            ae3Var.M("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            ae3Var.M("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            ae3Var.M("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            ae3Var.M("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            ae3Var.J("android.media.metadata.DISPLAY_ICON", bitmap);
            ae3Var.J("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            ae3Var.K(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = vz6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        ae3Var.K(j, "android.media.metadata.DURATION");
        jb9 d = d(vz6Var.i);
        if (d != null) {
            ae3Var.L("android.media.metadata.USER_RATING", d);
        }
        jb9 d2 = d(vz6Var.j);
        if (d2 != null) {
            ae3Var.L("android.media.metadata.RATING", d2);
        }
        Integer num3 = vz6Var.J;
        if (num3 != null) {
            ae3Var.K(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        ae3Var.K(((Number) obj).longValue(), str2);
                    }
                } else {
                    ae3Var.N((CharSequence) obj, str2);
                }
            }
        }
        return new xz6((Bundle) ae3Var.b);
    }

    public static hb9 c(jb9 jb9Var) {
        if (jb9Var != null) {
            float f = jb9Var.b;
            int i = jb9Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (jb9Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new im5(z);
                    }
                    return new im5();
                case 2:
                    if (jb9Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new lme(z);
                    }
                    return new lme();
                case 3:
                    if (jb9Var.b()) {
                        return new k3b(3, jb9Var.a());
                    }
                    return new k3b(3);
                case 4:
                    if (jb9Var.b()) {
                        return new k3b(4, jb9Var.a());
                    }
                    return new k3b(4);
                case 5:
                    if (jb9Var.b()) {
                        return new k3b(5, jb9Var.a());
                    }
                    return new k3b(5);
                case 6:
                    if (jb9Var.b()) {
                        return new hf8((i == 6 && jb9Var.b()) ? -1.0f : -1.0f);
                    }
                    return new hf8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static jb9 d(hb9 hb9Var) {
        if (hb9Var != null) {
            int e = e(hb9Var);
            if (!hb9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new jb9(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((im5) hb9Var).c) {
                        f = 1.0f;
                    }
                    return new jb9(1, f);
                case 2:
                    if (((lme) hb9Var).c) {
                        f = 1.0f;
                    }
                    return new jb9(2, f);
                case 3:
                case 4:
                case 5:
                    return jb9.d(((k3b) hb9Var).c, e);
                case 6:
                    return jb9.c(((hf8) hb9Var).b);
            }
        }
        return null;
    }

    public static int e(hb9 hb9Var) {
        if (hb9Var instanceof im5) {
            return 1;
        }
        if (hb9Var instanceof lme) {
            return 2;
        }
        if (hb9Var instanceof k3b) {
            int i = ((k3b) hb9Var).b;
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
        } else if (hb9Var instanceof hf8) {
            return 6;
        } else {
            return 0;
        }
    }
}

package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class p56 {
    public static final int a = 0;

    static {
        as5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                te6.i(nm9.j(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static tw6 b(qw6 qw6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        sw6 sw6Var = new sw6();
        sw6Var.k("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = qw6Var.a;
        Bundle bundle = qw6Var.K;
        Integer num = qw6Var.q;
        Uri uri2 = qw6Var.n;
        if (charSequence != null) {
            sw6Var.l(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = qw6Var.e;
        if (charSequence2 != null) {
            sw6Var.l(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = qw6Var.f;
        if (charSequence3 != null) {
            sw6Var.l(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = qw6Var.g;
        if (charSequence4 != null) {
            sw6Var.l(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = qw6Var.b;
        if (charSequence5 != null) {
            sw6Var.l(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = qw6Var.c;
        if (charSequence6 != null) {
            sw6Var.l(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = qw6Var.d;
        if (charSequence7 != null) {
            sw6Var.l(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = qw6Var.u;
        if (num2 != null) {
            sw6Var.i(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = qw6Var.A;
        if (charSequence8 != null) {
            sw6Var.l(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = qw6Var.B;
        if (charSequence9 != null) {
            sw6Var.l(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            sw6Var.k("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            sw6Var.k("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            sw6Var.k("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            sw6Var.k("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            sw6Var.h("android.media.metadata.DISPLAY_ICON", bitmap);
            sw6Var.h("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            sw6Var.i(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = qw6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        sw6Var.i(j, "android.media.metadata.DURATION");
        m79 d = d(qw6Var.i);
        if (d != null) {
            sw6Var.j("android.media.metadata.USER_RATING", d);
        }
        m79 d2 = d(qw6Var.j);
        if (d2 != null) {
            sw6Var.j("android.media.metadata.RATING", d2);
        }
        Integer num3 = qw6Var.J;
        if (num3 != null) {
            sw6Var.i(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        sw6Var.i(((Number) obj).longValue(), str2);
                    }
                } else {
                    sw6Var.l((CharSequence) obj, str2);
                }
            }
        }
        return new tw6(sw6Var.a);
    }

    public static k79 c(m79 m79Var) {
        if (m79Var != null) {
            float f = m79Var.b;
            int i = m79Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (m79Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new ui5(z);
                    }
                    return new ui5();
                case 2:
                    if (m79Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new owb(z);
                    }
                    return new owb();
                case 3:
                    if (m79Var.b()) {
                        return new f0b(3, m79Var.a());
                    }
                    return new f0b(3);
                case 4:
                    if (m79Var.b()) {
                        return new f0b(4, m79Var.a());
                    }
                    return new f0b(4);
                case 5:
                    if (m79Var.b()) {
                        return new f0b(5, m79Var.a());
                    }
                    return new f0b(5);
                case 6:
                    if (m79Var.b()) {
                        return new eb8((i == 6 && m79Var.b()) ? -1.0f : -1.0f);
                    }
                    return new eb8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static m79 d(k79 k79Var) {
        if (k79Var != null) {
            int e = e(k79Var);
            if (!k79Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new m79(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((ui5) k79Var).c) {
                        f = 1.0f;
                    }
                    return new m79(1, f);
                case 2:
                    if (((owb) k79Var).c) {
                        f = 1.0f;
                    }
                    return new m79(2, f);
                case 3:
                case 4:
                case 5:
                    return m79.d(((f0b) k79Var).c, e);
                case 6:
                    return m79.c(((eb8) k79Var).b);
            }
        }
        return null;
    }

    public static int e(k79 k79Var) {
        if (k79Var instanceof ui5) {
            return 1;
        }
        if (k79Var instanceof owb) {
            return 2;
        }
        if (k79Var instanceof f0b) {
            int i = ((f0b) k79Var).b;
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
        } else if (k79Var instanceof eb8) {
            return 6;
        } else {
            return 0;
        }
    }
}

package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
public abstract class g86 {
    public static final int a = 0;

    static {
        ou5.s("android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.DURATION", "android.media.metadata.ALBUM", "android.media.metadata.AUTHOR", "android.media.metadata.WRITER", "android.media.metadata.COMPOSER", "android.media.metadata.COMPILATION", "android.media.metadata.DATE", "android.media.metadata.YEAR", "android.media.metadata.GENRE", "android.media.metadata.TRACK_NUMBER", "android.media.metadata.NUM_TRACKS", "android.media.metadata.DISC_NUMBER", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.ART", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART", "android.media.metadata.ALBUM_ART_URI", "android.media.metadata.USER_RATING", "android.media.metadata.RATING", "android.media.metadata.DISPLAY_TITLE", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION", "android.media.metadata.DISPLAY_ICON", "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.MEDIA_ID", "android.media.metadata.MEDIA_URI", "android.media.metadata.BT_FOLDER_TYPE", "android.media.metadata.ADVERTISEMENT", "android.media.metadata.DOWNLOAD_STATUS", "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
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
                jh6.j(op9.k(i, "Unrecognized FolderType: "));
                return 0L;
        }
    }

    public static iz6 b(gz6 gz6Var, String str, Uri uri, long j, Bitmap bitmap) {
        Long l;
        cv4 cv4Var = new cv4((byte) 14);
        cv4Var.k0("android.media.metadata.MEDIA_ID", str);
        CharSequence charSequence = gz6Var.a;
        Bundle bundle = gz6Var.K;
        Integer num = gz6Var.q;
        Uri uri2 = gz6Var.n;
        if (charSequence != null) {
            cv4Var.l0(charSequence, "android.media.metadata.TITLE");
        }
        CharSequence charSequence2 = gz6Var.e;
        if (charSequence2 != null) {
            cv4Var.l0(charSequence2, "android.media.metadata.DISPLAY_TITLE");
        }
        CharSequence charSequence3 = gz6Var.f;
        if (charSequence3 != null) {
            cv4Var.l0(charSequence3, "android.media.metadata.DISPLAY_SUBTITLE");
        }
        CharSequence charSequence4 = gz6Var.g;
        if (charSequence4 != null) {
            cv4Var.l0(charSequence4, "android.media.metadata.DISPLAY_DESCRIPTION");
        }
        CharSequence charSequence5 = gz6Var.b;
        if (charSequence5 != null) {
            cv4Var.l0(charSequence5, "android.media.metadata.ARTIST");
        }
        CharSequence charSequence6 = gz6Var.c;
        if (charSequence6 != null) {
            cv4Var.l0(charSequence6, "android.media.metadata.ALBUM");
        }
        CharSequence charSequence7 = gz6Var.d;
        if (charSequence7 != null) {
            cv4Var.l0(charSequence7, "android.media.metadata.ALBUM_ARTIST");
        }
        Integer num2 = gz6Var.u;
        if (num2 != null) {
            cv4Var.h0(num2.intValue(), "android.media.metadata.YEAR");
        }
        CharSequence charSequence8 = gz6Var.A;
        if (charSequence8 != null) {
            cv4Var.l0(charSequence8, "android.media.metadata.WRITER");
        }
        CharSequence charSequence9 = gz6Var.B;
        if (charSequence9 != null) {
            cv4Var.l0(charSequence9, "android.media.metadata.COMPOSER");
        }
        if (uri != null) {
            cv4Var.k0("android.media.metadata.MEDIA_URI", uri.toString());
        }
        if (uri2 != null) {
            cv4Var.k0("android.media.metadata.DISPLAY_ICON_URI", uri2.toString());
            cv4Var.k0("android.media.metadata.ALBUM_ART_URI", uri2.toString());
            cv4Var.k0("android.media.metadata.ART_URI", uri2.toString());
        }
        if (bitmap != null) {
            cv4Var.g0("android.media.metadata.DISPLAY_ICON", bitmap);
            cv4Var.g0("android.media.metadata.ALBUM_ART", bitmap);
        }
        if (num != null && num.intValue() != -1) {
            cv4Var.h0(a(num.intValue()), "android.media.metadata.BT_FOLDER_TYPE");
        }
        if (j == -9223372036854775807L && (l = gz6Var.h) != null) {
            j = l.longValue();
        }
        if (j == -9223372036854775807L) {
            j = -1;
        }
        cv4Var.h0(j, "android.media.metadata.DURATION");
        bb9 d = d(gz6Var.i);
        if (d != null) {
            cv4Var.j0("android.media.metadata.USER_RATING", d);
        }
        bb9 d2 = d(gz6Var.j);
        if (d2 != null) {
            cv4Var.j0("android.media.metadata.RATING", d2);
        }
        Integer num3 = gz6Var.J;
        if (num3 != null) {
            cv4Var.h0(num3.intValue(), "androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null) {
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null && !(obj instanceof CharSequence)) {
                    if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
                        cv4Var.h0(((Number) obj).longValue(), str2);
                    }
                } else {
                    cv4Var.l0((CharSequence) obj, str2);
                }
            }
        }
        return new iz6((Bundle) cv4Var.a);
    }

    public static za9 c(bb9 bb9Var) {
        if (bb9Var != null) {
            float f = bb9Var.b;
            int i = bb9Var.a;
            boolean z = true;
            switch (i) {
                case 1:
                    if (bb9Var.b()) {
                        if (i != 1 || f != 1.0f) {
                            z = false;
                        }
                        return new il5(z);
                    }
                    return new il5();
                case 2:
                    if (bb9Var.b()) {
                        if (i != 2 || f != 1.0f) {
                            z = false;
                        }
                        return new yzb(z);
                    }
                    return new yzb();
                case 3:
                    if (bb9Var.b()) {
                        return new p3b(3, bb9Var.a());
                    }
                    return new p3b(3);
                case 4:
                    if (bb9Var.b()) {
                        return new p3b(4, bb9Var.a());
                    }
                    return new p3b(4);
                case 5:
                    if (bb9Var.b()) {
                        return new p3b(5, bb9Var.a());
                    }
                    return new p3b(5);
                case 6:
                    if (bb9Var.b()) {
                        return new oe8((i == 6 && bb9Var.b()) ? -1.0f : -1.0f);
                    }
                    return new oe8();
                default:
                    return null;
            }
        }
        return null;
    }

    public static bb9 d(za9 za9Var) {
        if (za9Var != null) {
            int e = e(za9Var);
            if (!za9Var.b()) {
                switch (e) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return new bb9(e, -1.0f);
                    default:
                        return null;
                }
            }
            float f = 0.0f;
            switch (e) {
                case 1:
                    if (((il5) za9Var).c) {
                        f = 1.0f;
                    }
                    return new bb9(1, f);
                case 2:
                    if (((yzb) za9Var).c) {
                        f = 1.0f;
                    }
                    return new bb9(2, f);
                case 3:
                case 4:
                case 5:
                    return bb9.d(((p3b) za9Var).c, e);
                case 6:
                    return bb9.c(((oe8) za9Var).b);
            }
        }
        return null;
    }

    public static int e(za9 za9Var) {
        if (za9Var instanceof il5) {
            return 1;
        }
        if (za9Var instanceof yzb) {
            return 2;
        }
        if (za9Var instanceof p3b) {
            int i = ((p3b) za9Var).b;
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
        } else if (za9Var instanceof oe8) {
            return 6;
        } else {
            return 0;
        }
    }
}

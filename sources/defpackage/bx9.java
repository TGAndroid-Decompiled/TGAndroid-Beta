package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
public final class bx9 extends ax9 {
    public byte d;

    public static bx9 d(String str, SharedPreferences sharedPreferences) {
        ?? ax9Var = new ax9();
        ax9Var.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        ax9Var.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        ax9Var.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return ax9Var;
    }

    @Override
    public final void b() {
        super.b();
        y2f.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(xd6.M0(2131745640, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(xd6.M0(2131745633, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(hl.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(xd6.M0(2131745641, null));
        }
        LongSparseArray l = wec.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(xd6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}

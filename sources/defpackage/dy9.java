package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
public final class dy9 extends cy9 {
    public byte d;

    public static dy9 d(String str, SharedPreferences sharedPreferences) {
        ?? cy9Var = new cy9();
        cy9Var.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        cy9Var.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        cy9Var.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return cy9Var;
    }

    @Override
    public final void b() {
        super.b();
        b4f.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(ve6.M0(2131745640, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(ve6.M0(2131745633, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(gl.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(ve6.M0(2131745641, null));
        }
        LongSparseArray l = bgc.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(ve6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}

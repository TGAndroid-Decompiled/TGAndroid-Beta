package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
public final class dw9 extends cw9 {
    public byte d;

    public static dw9 d(String str, SharedPreferences sharedPreferences) {
        ?? cw9Var = new cw9();
        cw9Var.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        cw9Var.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        cw9Var.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return cw9Var;
    }

    @Override
    public final void b() {
        super.b();
        o1f.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(nd6.M0(2131745616, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(nd6.M0(2131745609, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(hm.i0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(nd6.M0(2131745617, null));
        }
        LongSparseArray l = aec.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(nd6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}

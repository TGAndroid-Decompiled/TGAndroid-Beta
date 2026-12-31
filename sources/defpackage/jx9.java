package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
public final class jx9 extends ix9 {
    public byte d;

    public static jx9 d(String str, SharedPreferences sharedPreferences) {
        ?? ix9Var = new ix9();
        ix9Var.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        ix9Var.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        ix9Var.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return ix9Var;
    }

    @Override
    public final void b() {
        super.b();
        r8i.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(rf6.M0(2131745449, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(rf6.M0(2131745442, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(pm.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(rf6.M0(2131745450, null));
        }
        LongSparseArray l = zhf.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(rf6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}

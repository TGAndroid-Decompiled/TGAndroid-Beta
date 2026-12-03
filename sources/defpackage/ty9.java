package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
public final class ty9 extends sy9 {
    public byte d;

    public static ty9 d(String str, SharedPreferences sharedPreferences) {
        ?? sy9Var = new sy9();
        sy9Var.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        sy9Var.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        sy9Var.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return sy9Var;
    }

    @Override
    public final void b() {
        super.b();
        z4f.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(of6.M0(2131745635, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(of6.M0(2131745628, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(ol.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(of6.M0(2131745636, null));
        }
        LongSparseArray l = xgc.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(of6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}

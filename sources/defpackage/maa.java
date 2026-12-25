package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
public final class maa extends laa {
    public byte d;

    public static maa d(String str, SharedPreferences sharedPreferences) {
        ?? laaVar = new laa();
        laaVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        laaVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        laaVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return laaVar;
    }

    @Override
    public final void b() {
        super.b();
        plf.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(uo6.M0(2131745482, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(uo6.M0(2131745475, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(cn.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(uo6.M0(2131745483, null));
        }
        LongSparseArray l = yuc.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(uo6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}

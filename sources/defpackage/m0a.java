package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
public final class m0a extends l0a {
    public byte d;

    public static m0a d(String str, SharedPreferences sharedPreferences) {
        ?? l0aVar = new l0a();
        l0aVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        l0aVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        l0aVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return l0aVar;
    }

    @Override
    public final void b() {
        super.b();
        y6f.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(fg6.M0(2131745593, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(fg6.M0(2131745586, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(ul.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(fg6.M0(2131745594, null));
        }
        LongSparseArray l = uic.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(fg6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}

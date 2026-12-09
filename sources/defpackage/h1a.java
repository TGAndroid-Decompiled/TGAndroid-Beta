package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
public final class h1a extends g1a {
    public byte d;

    public static h1a d(String str, SharedPreferences sharedPreferences) {
        ?? g1aVar = new g1a();
        g1aVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        g1aVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        g1aVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return g1aVar;
    }

    @Override
    public final void b() {
        super.b();
        t7f.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(kh6.M0(2131745584, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(kh6.M0(2131745577, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(bm.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(kh6.M0(2131745585, null));
        }
        LongSparseArray l = njc.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(kh6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}

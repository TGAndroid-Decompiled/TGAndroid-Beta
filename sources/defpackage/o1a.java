package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
public final class o1a extends n1a {
    public byte d;

    public static o1a d(String str, SharedPreferences sharedPreferences) {
        ?? n1aVar = new n1a();
        n1aVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        n1aVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        n1aVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return n1aVar;
    }

    @Override
    public final void b() {
        super.b();
        ywh.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(ki6.M0(2131745482, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(ki6.M0(2131745475, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(nm.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(ki6.M0(2131745483, null));
        }
        LongSparseArray l = b6f.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(ki6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}

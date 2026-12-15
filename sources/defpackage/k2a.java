package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
public final class k2a extends j2a {
    public byte d;

    public static k2a d(String str, SharedPreferences sharedPreferences) {
        ?? j2aVar = new j2a();
        j2aVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        j2aVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        j2aVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return j2aVar;
    }

    @Override
    public final void b() {
        super.b();
        t9f.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(ki6.M0(2131745560, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(ki6.M0(2131745553, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(bm.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(ki6.M0(2131745561, null));
        }
        LongSparseArray l = ilc.h(i).l(this.d);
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

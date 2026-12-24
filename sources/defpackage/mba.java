package defpackage;

import android.content.SharedPreferences;
import android.util.LongSparseArray;
public final class mba extends lba {
    public byte d;

    public static mba d(String str, SharedPreferences sharedPreferences) {
        ?? lbaVar = new lba();
        lbaVar.a = sharedPreferences.getBoolean(str.concat("_save_gallery_photo"), false);
        lbaVar.b = sharedPreferences.getBoolean(str.concat("_save_gallery_video"), false);
        lbaVar.c = sharedPreferences.getLong(str.concat("_save_gallery_limitVideo"), 104857600L);
        return lbaVar;
    }

    @Override
    public final void b() {
        super.b();
        xmf.f(this.d);
    }

    public final CharSequence c(int i) {
        StringBuilder sb = new StringBuilder();
        if (a()) {
            if (this.a) {
                sb.append(xo6.M0(2131745479, null));
            }
            if (this.b) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(xo6.M0(2131745472, null));
                long j = this.c;
                if (j > 0 && j < 4194304000L) {
                    sb.append(" (");
                    sb.append(cn.j0(this.c, true, false));
                    sb.append(")");
                }
            }
        } else {
            sb.append(xo6.M0(2131745480, null));
        }
        LongSparseArray l = hwc.h(i).l(this.d);
        if (l.size() != 0) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(xo6.G(l.size(), "Exception", Integer.valueOf(l.size())));
        }
        return sb;
    }

    public final void e(String str, SharedPreferences sharedPreferences) {
        sharedPreferences.edit().putBoolean(str.concat("_save_gallery_photo"), this.a).putBoolean(str.concat("_save_gallery_video"), this.b).putLong(str.concat("_save_gallery_limitVideo"), this.c).apply();
    }
}

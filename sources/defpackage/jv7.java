package defpackage;

import android.content.SharedPreferences;
public final class jv7 {
    public final int a;

    public jv7(int i) {
        this.a = i;
    }

    public final void a(defpackage.fjc r17, android.content.SharedPreferences.Editor r18, long r19, long r21, int r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv7.a(fjc, android.content.SharedPreferences$Editor, long, long, int):void");
    }

    public final SharedPreferences b() {
        return gg7.w1(this.a).c4;
    }

    public final int c(int i, long j, long j2, String str) {
        String r = vu7.r(j, j2, true);
        SharedPreferences b = b();
        if (b.contains(str + r)) {
            return zo6.i(str, r, b(), i);
        }
        return zo6.i(str, vu7.r(j, 0L, true), b(), i);
    }

    public final long d(long j, long j2) {
        String r = vu7.r(j, j2, true);
        SharedPreferences b = b();
        if (b.contains("sound_document_id_" + r)) {
            SharedPreferences b2 = b();
            return b2.getLong("sound_document_id_" + r, 0L);
        }
        String r2 = vu7.r(j, 0L, true);
        SharedPreferences b3 = b();
        return b3.getLong("sound_document_id_" + r2, 0L);
    }

    public final boolean e(long j, long j2) {
        String r = vu7.r(j, j2, false);
        SharedPreferences b = b();
        if (b.contains("custom_" + r)) {
            SharedPreferences b2 = b();
            return b2.getBoolean("custom_" + r, false);
        }
        String r2 = vu7.r(j, 0L, false);
        SharedPreferences b3 = b();
        return b3.getBoolean("custom_" + r2, false);
    }

    public final String f(long j, long j2) {
        String r = vu7.r(j, j2, false);
        SharedPreferences b = b();
        if (b.contains("sound_path_" + r)) {
            SharedPreferences b2 = b();
            return b2.getString("sound_path_" + r, null);
        }
        String r2 = vu7.r(j, 0L, false);
        SharedPreferences b3 = b();
        return b3.getString("sound_path_" + r2, null);
    }
}

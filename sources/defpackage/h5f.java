package defpackage;

import android.content.SharedPreferences;
public final class h5f implements Runnable {
    public final byte a;
    public final r5f b;

    public h5f(r5f r5fVar, byte b) {
        this.a = b;
        this.b = r5fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r5f r5fVar = this.b;
        switch (b) {
            case 0:
                ws7 f = ws7.f(r5fVar.currentAccount);
                int i = gg7.A5;
                f.k(2, 512);
                return;
            default:
                r5fVar.a.b();
                r5fVar.b.b();
                r5fVar.d.clear();
                SharedPreferences.Editor edit = r5fVar.getUserConfig().j().edit();
                for (String str : r5fVar.getUserConfig().j().getAll().keySet()) {
                    if (str.startsWith("topics_load_offset_message_id_")) {
                        edit.remove(str);
                    }
                    if (str.startsWith("topics_load_offset_date_")) {
                        edit.remove(str);
                    }
                    if (str.startsWith("topics_load_offset_topic_id_")) {
                        edit.remove(str);
                    }
                    if (str.startsWith("topics_end_reached_")) {
                        edit.remove(str);
                    }
                }
                edit.apply();
                return;
        }
    }
}

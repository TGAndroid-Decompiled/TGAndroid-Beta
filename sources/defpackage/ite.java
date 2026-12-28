package defpackage;

import android.content.SharedPreferences;
public final class ite implements Runnable {
    public final byte a;
    public final tte b;

    public ite(tte tteVar, byte b) {
        this.a = b;
        this.b = tteVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tte tteVar = this.b;
        switch (b) {
            case 0:
                yv7 f = yv7.f(tteVar.currentAccount);
                int i = gj7.A5;
                f.k(2, 512);
                return;
            default:
                tteVar.a.b();
                tteVar.b.b();
                tteVar.d.clear();
                SharedPreferences.Editor edit = tteVar.getUserConfig().j().edit();
                for (String str : tteVar.getUserConfig().j().getAll().keySet()) {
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

package defpackage;

import android.content.SharedPreferences;
public final class j2e implements Runnable {
    public final byte a;
    public final u2e b;

    public j2e(u2e u2eVar, byte b) {
        this.a = b;
        this.b = u2eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u2e u2eVar = this.b;
        switch (b) {
            case 0:
                e38 f = e38.f(u2eVar.currentAccount);
                int i = kq7.A5;
                f.k(2, 512);
                return;
            default:
                u2eVar.a.b();
                u2eVar.b.b();
                u2eVar.d.clear();
                SharedPreferences.Editor edit = u2eVar.getUserConfig().j().edit();
                for (String str : u2eVar.getUserConfig().j().getAll().keySet()) {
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

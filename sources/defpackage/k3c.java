package defpackage;

import android.content.SharedPreferences;
public final class k3c implements Runnable {
    public final byte a;
    public final v3c b;

    public k3c(v3c v3cVar, byte b) {
        this.a = b;
        this.b = v3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v3c v3cVar = this.b;
        switch (b) {
            case 0:
                nr7 f = nr7.f(v3cVar.currentAccount);
                int i = fg7.s5;
                f.k(2, 512);
                return;
            default:
                v3cVar.a.b();
                v3cVar.b.b();
                v3cVar.d.clear();
                SharedPreferences.Editor edit = v3cVar.getUserConfig().j().edit();
                for (String str : v3cVar.getUserConfig().j().getAll().keySet()) {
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

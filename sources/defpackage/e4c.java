package defpackage;

import android.content.SharedPreferences;
public final class e4c implements Runnable {
    public final byte a;
    public final p4c b;

    public e4c(p4c p4cVar, byte b) {
        this.a = b;
        this.b = p4cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p4c p4cVar = this.b;
        switch (b) {
            case 0:
                ds7 f = ds7.f(p4cVar.currentAccount);
                int i = yg7.s5;
                f.k(2, 512);
                return;
            default:
                p4cVar.a.b();
                p4cVar.b.b();
                p4cVar.d.clear();
                SharedPreferences.Editor edit = p4cVar.getUserConfig().j().edit();
                for (String str : p4cVar.getUserConfig().j().getAll().keySet()) {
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

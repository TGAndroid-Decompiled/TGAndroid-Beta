package defpackage;

import android.content.SharedPreferences;
public final class f4c implements Runnable {
    public final byte a;
    public final q4c b;

    public f4c(q4c q4cVar, byte b) {
        this.a = b;
        this.b = q4cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q4c q4cVar = this.b;
        switch (b) {
            case 0:
                es7 f = es7.f(q4cVar.currentAccount);
                int i = ah7.u5;
                f.k(2, 512);
                return;
            default:
                q4cVar.a.b();
                q4cVar.b.b();
                q4cVar.d.clear();
                SharedPreferences.Editor edit = q4cVar.getUserConfig().j().edit();
                for (String str : q4cVar.getUserConfig().j().getAll().keySet()) {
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

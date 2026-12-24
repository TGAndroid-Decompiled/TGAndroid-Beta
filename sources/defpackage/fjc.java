package defpackage;

import android.content.SharedPreferences;
public final class fjc implements Runnable {
    public final byte a;
    public final qjc b;

    public fjc(qjc qjcVar, byte b) {
        this.a = b;
        this.b = qjcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qjc qjcVar = this.b;
        switch (b) {
            case 0:
                j38 f = j38.f(qjcVar.currentAccount);
                int i = pq7.A5;
                f.k(2, 512);
                return;
            default:
                qjcVar.a.b();
                qjcVar.b.b();
                qjcVar.d.clear();
                SharedPreferences.Editor edit = qjcVar.getUserConfig().j().edit();
                for (String str : qjcVar.getUserConfig().j().getAll().keySet()) {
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

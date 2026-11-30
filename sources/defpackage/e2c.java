package defpackage;

import android.content.SharedPreferences;
public final class e2c implements Runnable {
    public final byte a;
    public final p2c b;

    public e2c(p2c p2cVar, byte b) {
        this.a = b;
        this.b = p2cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p2c p2cVar = this.b;
        switch (b) {
            case 0:
                lq7 f = lq7.f(p2cVar.currentAccount);
                int i = ef7.s5;
                f.k(2, 512);
                return;
            default:
                p2cVar.a.b();
                p2cVar.b.b();
                p2cVar.d.clear();
                SharedPreferences.Editor edit = p2cVar.getUserConfig().j().edit();
                for (String str : p2cVar.getUserConfig().j().getAll().keySet()) {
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

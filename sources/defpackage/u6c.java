package defpackage;

import android.content.SharedPreferences;
public final class u6c implements Runnable {
    public final byte a;
    public final f7c b;

    public u6c(f7c f7cVar, byte b) {
        this.a = b;
        this.b = f7cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f7c f7cVar = this.b;
        switch (b) {
            case 0:
                dv7 f = dv7.f(f7cVar.currentAccount);
                int i = xi7.w5;
                f.k(2, 512);
                return;
            default:
                f7cVar.a.b();
                f7cVar.b.b();
                f7cVar.d.clear();
                SharedPreferences.Editor edit = f7cVar.getUserConfig().j().edit();
                for (String str : f7cVar.getUserConfig().j().getAll().keySet()) {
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

package defpackage;

import android.content.SharedPreferences;
public final class a6c implements Runnable {
    public final byte a;
    public final l6c b;

    public a6c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                yt7 f = yt7.f(l6cVar.currentAccount);
                int i = qh7.w5;
                f.k(2, 512);
                return;
            default:
                l6cVar.a.b();
                l6cVar.b.b();
                l6cVar.d.clear();
                SharedPreferences.Editor edit = l6cVar.getUserConfig().j().edit();
                for (String str : l6cVar.getUserConfig().j().getAll().keySet()) {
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

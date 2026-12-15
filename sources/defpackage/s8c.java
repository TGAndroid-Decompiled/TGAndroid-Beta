package defpackage;

import android.content.SharedPreferences;
public final class s8c implements Runnable {
    public final byte a;
    public final d9c b;

    public s8c(d9c d9cVar, byte b) {
        this.a = b;
        this.b = d9cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d9c d9cVar = this.b;
        switch (b) {
            case 0:
                uv7 f = uv7.f(d9cVar.currentAccount);
                int i = oj7.w5;
                f.k(2, 512);
                return;
            default:
                d9cVar.a.b();
                d9cVar.b.b();
                d9cVar.d.clear();
                SharedPreferences.Editor edit = d9cVar.getUserConfig().j().edit();
                for (String str : d9cVar.getUserConfig().j().getAll().keySet()) {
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

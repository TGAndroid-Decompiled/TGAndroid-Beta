package defpackage;

import android.content.SharedPreferences;
public final class o6c implements Runnable {
    public final byte a;
    public final z6c b;

    public o6c(z6c z6cVar, byte b) {
        this.a = b;
        this.b = z6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z6c z6cVar = this.b;
        switch (b) {
            case 0:
                ru7 f = ru7.f(z6cVar.currentAccount);
                int i = li7.w5;
                f.k(2, 512);
                return;
            default:
                z6cVar.a.b();
                z6cVar.b.b();
                z6cVar.d.clear();
                SharedPreferences.Editor edit = z6cVar.getUserConfig().j().edit();
                for (String str : z6cVar.getUserConfig().j().getAll().keySet()) {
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

package defpackage;

import android.content.SharedPreferences;
public final class o8c implements Runnable {
    public final byte a;
    public final z8c b;

    public o8c(z8c z8cVar, byte b) {
        this.a = b;
        this.b = z8cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z8c z8cVar = this.b;
        switch (b) {
            case 0:
                rv7 f = rv7.f(z8cVar.currentAccount);
                int i = lj7.w5;
                f.k(2, 512);
                return;
            default:
                z8cVar.a.b();
                z8cVar.b.b();
                z8cVar.d.clear();
                SharedPreferences.Editor edit = z8cVar.getUserConfig().j().edit();
                for (String str : z8cVar.getUserConfig().j().getAll().keySet()) {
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

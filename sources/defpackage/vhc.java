package defpackage;

import android.content.SharedPreferences;
public final class vhc implements Runnable {
    public final byte a;
    public final gic b;

    public vhc(gic gicVar, byte b) {
        this.a = b;
        this.b = gicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gic gicVar = this.b;
        switch (b) {
            case 0:
                v28 f = v28.f(gicVar.currentAccount);
                int i = cq7.A5;
                f.k(2, 512);
                return;
            default:
                gicVar.a.b();
                gicVar.b.b();
                gicVar.d.clear();
                SharedPreferences.Editor edit = gicVar.getUserConfig().j().edit();
                for (String str : gicVar.getUserConfig().j().getAll().keySet()) {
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

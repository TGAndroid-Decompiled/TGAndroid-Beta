package defpackage;

import android.content.SharedPreferences;
public final class hbc implements Runnable {
    public final byte a;
    public final sbc b;

    public hbc(sbc sbcVar, byte b) {
        this.a = b;
        this.b = sbcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sbc sbcVar = this.b;
        switch (b) {
            case 0:
                xw7 f = xw7.f(sbcVar.currentAccount);
                int i = pk7.w5;
                f.k(2, 512);
                return;
            default:
                sbcVar.a.b();
                sbcVar.b.b();
                sbcVar.d.clear();
                SharedPreferences.Editor edit = sbcVar.getUserConfig().j().edit();
                for (String str : sbcVar.getUserConfig().j().getAll().keySet()) {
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

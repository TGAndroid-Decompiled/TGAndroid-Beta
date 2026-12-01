package defpackage;

import android.content.SharedPreferences;
public final class h3c implements Runnable {
    public final byte a;
    public final s3c b;

    public h3c(s3c s3cVar, byte b) {
        this.a = b;
        this.b = s3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s3c s3cVar = this.b;
        switch (b) {
            case 0:
                kr7 f = kr7.f(s3cVar.currentAccount);
                int i = fg7.s5;
                f.k(2, 512);
                return;
            default:
                s3cVar.a.b();
                s3cVar.b.b();
                s3cVar.d.clear();
                SharedPreferences.Editor edit = s3cVar.getUserConfig().j().edit();
                for (String str : s3cVar.getUserConfig().j().getAll().keySet()) {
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

package defpackage;

import android.content.Intent;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class nl implements Runnable {
    public final byte a;
    public final Intent b;

    public nl(Intent intent, byte b) {
        this.a = b;
        this.b = intent;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Intent intent = this.b;
        switch (b) {
            case 0:
                try {
                    int i = b6f.w0;
                    a.v();
                    if (!nm.r2(false) && !fna.A) {
                        String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            String stringExtra2 = intent.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_URI");
                            long parseLong = Long.parseLong(intent.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_CHAT_ID"));
                            qzc b2 = gj7.w1(i).b2(Long.valueOf(parseLong));
                            if (b2 == null && (b2 = xl7.b0(i).k0(parseLong)) != null) {
                                gj7.w1(i).p4(b2, true, false);
                            }
                            if (b2 != null) {
                                hx2.r(i);
                                if (stringExtra2 != null) {
                                    Utilities.h.b(new nw2(stringExtra2, (byte) 0));
                                }
                                vfa.B(i).q0(tfa.c(stringExtra, b2.id, null, null, null, true, null, null, null, true, 0, 0, null, false));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 1:
                a.b.sendBroadcast(intent);
                return;
            case 2:
                a.b.sendBroadcast(intent);
                return;
            case 3:
                a.b.sendBroadcast(intent);
                return;
            case 4:
                try {
                    a.b.sendBroadcast(intent);
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                a.b.sendBroadcast(intent);
                return;
        }
    }
}

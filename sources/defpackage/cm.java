package defpackage;

import android.content.Intent;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class cm implements Runnable {
    public final byte a;
    public final Intent b;

    public cm(Intent intent, byte b) {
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
                    int i = hwc.w0;
                    a.v();
                    if (!cn.r2(false) && !yxa.A) {
                        String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            String stringExtra2 = intent.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_URI");
                            long parseLong = Long.parseLong(intent.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_CHAT_ID"));
                            TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(parseLong));
                            if (a2 == null && (a2 = et7.a0(i).j0(parseLong)) != null) {
                                pq7.v1(i).n4(a2, true, false);
                            }
                            if (a2 != null) {
                                j03.r(i);
                                if (stringExtra2 != null) {
                                    Utilities.h.b(new pz2(stringExtra2, (byte) 0));
                                }
                                eqa.B(i).q0(cqa.b(stringExtra, a2.id, null, null, null, true, null, null, null, true, 0, 0, null, false));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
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

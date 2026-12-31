package defpackage;

import android.content.Intent;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class pl implements Runnable {
    public final byte a;
    public final Intent b;

    public pl(Intent intent, byte b) {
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
                    int i = zhf.w0;
                    a.v();
                    if (!pm.r2(false) && !oia.A) {
                        String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            String stringExtra2 = intent.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_URI");
                            long parseLong = Long.parseLong(intent.getStringExtra("com.google.android.voicesearch.extra.RECIPIENT_CONTACT_CHAT_ID"));
                            s8d b2 = gg7.w1(i).b2(Long.valueOf(parseLong));
                            if (b2 == null && (b2 = wi7.c0(i).l0(parseLong)) != null) {
                                gg7.w1(i).n4(b2, true, false);
                            }
                            if (b2 != null) {
                                uv2.r(i);
                                if (stringExtra2 != null) {
                                    Utilities.h.b(new av2(stringExtra2, (byte) 0));
                                }
                                hba.B(i).q0(fba.d(stringExtra, b2.id, null, null, null, true, null, null, null, true, 0, 0, null, false));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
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

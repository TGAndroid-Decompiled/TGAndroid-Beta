package defpackage;

import android.content.ContentValues;
import android.net.Uri;
import java.io.OutputStreamWriter;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;
public final class av2 implements Runnable {
    public final byte a;
    public final String b;

    public av2(z8g z8gVar, String str) {
        this.a = (byte) 11;
        this.b = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                Uri parse = Uri.parse(this.b);
                ContentValues contentValues = new ContentValues();
                contentValues.put("last_time_contacted", Long.valueOf(System.currentTimeMillis()));
                a.b.getContentResolver().update(parse, contentValues, null, null);
                return;
            case 1:
                sc4.h(this.b).e(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    OutputStreamWriter outputStreamWriter = qe4.j().a;
                    outputStreamWriter.write(qe4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    qe4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    OutputStreamWriter outputStreamWriter2 = qe4.j().a;
                    outputStreamWriter2.write(qe4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    qe4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    OutputStreamWriter outputStreamWriter3 = qe4.j().a;
                    outputStreamWriter3.write(qe4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    qe4.j().a.flush();
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (pm.H1(e3)) {
                        LaunchActivity.E(1);
                        return;
                    }
                    return;
                }
            case 5:
                String str4 = this.b;
                int i = GcmPushListenerService.n;
                if (n21.a) {
                    qe4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                q85 q85Var = syh.b;
                if (q85Var != null && str5.equals(q85Var.d)) {
                    syh.b.c("STORAGE_CANCELED");
                    syh.b.e();
                    return;
                }
                return;
            case 7:
                cf6.j(this.b);
                return;
            case 8:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                ws7.e().k(267, str6);
                return;
            case 9:
                cf6.g(cf6.s(this.b), null);
                return;
            case 10:
                pm.g(this.b);
                return;
            default:
                throw null;
        }
    }

    public av2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}

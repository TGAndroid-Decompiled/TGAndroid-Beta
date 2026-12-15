package defpackage;

import android.content.ContentValues;
import android.net.Uri;
import java.io.OutputStreamWriter;
import org.telegram.messenger.GcmPushListenerService;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.a;
import org.telegram.ui.LaunchActivity;
public final class ix2 implements Runnable {
    public final byte a;
    public final String b;

    public ix2(yad yadVar, String str) {
        this.a = (byte) 9;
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
                ee4.h(this.b).d(0L);
                return;
            case 2:
                String str = this.b;
                try {
                    OutputStreamWriter outputStreamWriter = cg4.j().a;
                    outputStreamWriter.write(cg4.j().b.format(System.currentTimeMillis()) + " W/tmessages: " + str + "\n");
                    cg4.j().a.flush();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                String str2 = this.b;
                try {
                    OutputStreamWriter outputStreamWriter2 = cg4.j().a;
                    outputStreamWriter2.write(cg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str2 + "\n");
                    cg4.j().a.flush();
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
            case 4:
                String str3 = this.b;
                try {
                    OutputStreamWriter outputStreamWriter3 = cg4.j().a;
                    outputStreamWriter3.write(cg4.j().b.format(System.currentTimeMillis()) + " D/tmessages: " + str3 + "\n");
                    cg4.j().a.flush();
                    return;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (bm.G1(e3)) {
                        LaunchActivity.E(1);
                        return;
                    }
                    return;
                }
            case 5:
                String str4 = this.b;
                int i = GcmPushListenerService.n;
                if (o21.a) {
                    cg4.b("Refreshed FCM token: " + str4);
                }
                a.v();
                PushListenerController.sendRegistrationToServer(2, str4);
                return;
            case 6:
                String str5 = this.b;
                v95 v95Var = kze.b;
                if (v95Var != null && str5.equals(v95Var.d)) {
                    kze.b.c("STORAGE_CANCELED");
                    kze.b.e();
                    return;
                }
                return;
            case 7:
                String str6 = this.b;
                int i2 = SmsReceiver.a;
                sv7.e().k(263, str6);
                return;
            case 8:
                bm.g(this.b);
                return;
            default:
                throw null;
        }
    }

    public ix2(String str, byte b) {
        this.a = b;
        this.b = str;
    }
}

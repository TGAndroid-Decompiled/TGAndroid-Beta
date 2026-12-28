package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
public final class f6g implements Runnable {
    public static final lj0 c = new lj0("RevokeAccessOperation", new String[0]);
    public final String a;
    public final fab b;

    public f6g(String str) {
        dvh.f(str);
        this.a = str;
        this.b = new fab(null, (byte) 0);
    }

    @Override
    public final void run() {
        lj0 lj0Var = c;
        Status status = Status.h;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=".concat(this.a)).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.e;
            } else {
                Log.e(lj0Var.b, lj0Var.b("Unable to revoke access!", new Object[0]));
            }
            lj0Var.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e) {
            Log.e(lj0Var.b, lj0Var.b("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]));
        } catch (Exception e2) {
            Log.e(lj0Var.b, lj0Var.b("Exception when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]));
        }
        this.b.a(status);
    }
}

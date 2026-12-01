package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import org.telegram.messenger.a;
public final class sn4 {
    public static sn4 b;
    public static sn4 c;
    public final SharedPreferences a;

    public sn4(Context context) {
        boolean isEmpty;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.a = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    synchronized (this) {
                        isEmpty = sharedPreferences.getAll().isEmpty();
                    }
                    if (!isEmpty) {
                        Log.i("FirebaseMessaging", "App restored, clearing state");
                        a();
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
                }
            }
        }
    }

    public static sn4 b(boolean z) {
        if (z) {
            sn4 sn4Var = c;
            if (sn4Var == null) {
                Point point = gl.q;
                sn4 sn4Var2 = new sn4("pip_round_", point.x, point.y);
                c = sn4Var2;
                return sn4Var2;
            }
            return sn4Var;
        }
        sn4 sn4Var3 = b;
        if (sn4Var3 == null) {
            Point point2 = gl.q;
            sn4 sn4Var4 = new sn4("pip_floating_", point2.x, point2.y);
            b = sn4Var4;
            return sn4Var4;
        }
        return sn4Var3;
    }

    public final synchronized void a() {
        this.a.edit().clear().commit();
    }

    public sn4(String str, int i, int i2) {
        this.a = a.b.getSharedPreferences(m00.h(i, i2, str, "_"), 0);
    }
}

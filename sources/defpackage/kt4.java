package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import org.telegram.messenger.a;
public final class kt4 {
    public static kt4 b;
    public static kt4 c;
    public final SharedPreferences a;

    public kt4(Context context) {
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

    public static kt4 b(boolean z) {
        if (z) {
            kt4 kt4Var = c;
            if (kt4Var == null) {
                Point point = cm.q;
                kt4 kt4Var2 = new kt4("pip_round_", point.x, point.y);
                c = kt4Var2;
                return kt4Var2;
            }
            return kt4Var;
        }
        kt4 kt4Var3 = b;
        if (kt4Var3 == null) {
            Point point2 = cm.q;
            kt4 kt4Var4 = new kt4("pip_floating_", point2.x, point2.y);
            b = kt4Var4;
            return kt4Var4;
        }
        return kt4Var3;
    }

    public final synchronized void a() {
        this.a.edit().clear().commit();
    }

    public kt4(String str, int i, int i2) {
        this.a = a.b.getSharedPreferences(y40.h(i, i2, str, "_"), 0);
    }
}

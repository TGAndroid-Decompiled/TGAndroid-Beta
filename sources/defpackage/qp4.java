package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import org.telegram.messenger.a;
public final class qp4 {
    public static qp4 b;
    public static qp4 c;
    public final SharedPreferences a;

    public qp4(Context context) {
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

    public static qp4 b(boolean z) {
        if (z) {
            qp4 qp4Var = c;
            if (qp4Var == null) {
                Point point = bm.q;
                qp4 qp4Var2 = new qp4("pip_round_", point.x, point.y);
                c = qp4Var2;
                return qp4Var2;
            }
            return qp4Var;
        }
        qp4 qp4Var3 = b;
        if (qp4Var3 == null) {
            Point point2 = bm.q;
            qp4 qp4Var4 = new qp4("pip_floating_", point2.x, point2.y);
            b = qp4Var4;
            return qp4Var4;
        }
        return qp4Var3;
    }

    public final synchronized void a() {
        this.a.edit().clear().commit();
    }

    public qp4(String str, int i, int i2) {
        this.a = a.b.getSharedPreferences(o40.i(i, i2, str, "_"), 0);
    }
}

package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
public abstract class htd {
    public static final Object a = new Object();
    public static czc b;

    public static void a(Context context) {
        if (b == null) {
            czc czcVar = new czc(context);
            b = czcVar;
            synchronized (czcVar.a) {
                czcVar.g = true;
            }
        }
    }

    public static void b(Intent intent) {
        synchronized (a) {
            if (b != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                b.c();
            }
        }
    }

    public static void c(Context context, eed eedVar, Intent intent) {
        synchronized (a) {
            a(context);
            boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
            intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
            if (!booleanExtra) {
                b.a();
            }
            eedVar.b(intent).addOnCompleteListener(new d3c(intent, (byte) 15));
        }
    }

    public static ComponentName d(Context context, Intent intent) {
        synchronized (a) {
            a(context);
            boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
            intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
            ComponentName startService = context.startService(intent);
            if (startService == null) {
                return null;
            }
            if (!booleanExtra) {
                b.a();
            }
            return startService;
        }
    }
}

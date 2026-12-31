package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class d7f implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public d7f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }

    @Override
    public final Object call() {
        c7f c7fVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                hj7 hj7Var = (hj7) this.d;
                rk4 rk4Var = (rk4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                al4 al4Var = (al4) this.g;
                synchronized (c7f.class) {
                    WeakReference weakReference = c7f.d;
                    if (weakReference != null) {
                        c7fVar = (c7f) weakReference.get();
                    } else {
                        c7fVar = null;
                    }
                    if (c7fVar == null) {
                        c7f c7fVar2 = new c7f(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        c7fVar2.b();
                        c7f.d = new WeakReference(c7fVar2);
                        c7fVar = c7fVar2;
                    }
                }
                return new e7f(hj7Var, c7fVar, new c27(rk4Var, firebaseMessaging, al4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (rjf) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

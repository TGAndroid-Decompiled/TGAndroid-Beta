package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class s5c implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public s5c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        r5c r5cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                fj7 fj7Var = (fj7) this.d;
                ik4 ik4Var = (ik4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                rk4 rk4Var = (rk4) this.g;
                synchronized (r5c.class) {
                    WeakReference weakReference = r5c.d;
                    if (weakReference != null) {
                        r5cVar = (r5c) weakReference.get();
                    } else {
                        r5cVar = null;
                    }
                    if (r5cVar == null) {
                        r5c r5cVar2 = new r5c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        r5cVar2.b();
                        r5c.d = new WeakReference(r5cVar2);
                        r5cVar = r5cVar2;
                    }
                }
                return new t5c(fj7Var, r5cVar, new gs9(ik4Var, firebaseMessaging, rk4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (lhc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

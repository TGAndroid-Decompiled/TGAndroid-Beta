package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class q3c implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public q3c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        p3c p3cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                xh7 xh7Var = (xh7) this.d;
                oj4 oj4Var = (oj4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                xj4 xj4Var = (xj4) this.g;
                synchronized (p3c.class) {
                    WeakReference weakReference = p3c.d;
                    if (weakReference != null) {
                        p3cVar = (p3c) weakReference.get();
                    } else {
                        p3cVar = null;
                    }
                    if (p3cVar == null) {
                        p3c p3cVar2 = new p3c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        p3cVar2.b();
                        p3c.d = new WeakReference(p3cVar2);
                        p3cVar = p3cVar2;
                    }
                }
                return new r3c(xh7Var, p3cVar, new gq9(oj4Var, firebaseMessaging, xj4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (kfc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

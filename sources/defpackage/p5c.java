package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class p5c implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public p5c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        o5c o5cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                ej7 ej7Var = (ej7) this.d;
                ik4 ik4Var = (ik4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                rk4 rk4Var = (rk4) this.g;
                synchronized (o5c.class) {
                    WeakReference weakReference = o5c.d;
                    if (weakReference != null) {
                        o5cVar = (o5c) weakReference.get();
                    } else {
                        o5cVar = null;
                    }
                    if (o5cVar == null) {
                        o5c o5cVar2 = new o5c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        o5cVar2.b();
                        o5c.d = new WeakReference(o5cVar2);
                        o5cVar = o5cVar2;
                    }
                }
                return new q5c(ej7Var, o5cVar, new ds9(ik4Var, firebaseMessaging, rk4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (ihc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class b9c implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public b9c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        a9c a9cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                wl7 wl7Var = (wl7) this.d;
                sl4 sl4Var = (sl4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                bm4 bm4Var = (bm4) this.g;
                synchronized (a9c.class) {
                    WeakReference weakReference = a9c.d;
                    if (weakReference != null) {
                        a9cVar = (a9c) weakReference.get();
                    } else {
                        a9cVar = null;
                    }
                    if (a9cVar == null) {
                        a9c a9cVar2 = new a9c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        a9cVar2.b();
                        a9c.d = new WeakReference(a9cVar2);
                        a9cVar = a9cVar2;
                    }
                }
                return new c9c(wl7Var, a9cVar, new kv9(sl4Var, firebaseMessaging, bm4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (zkc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class nac implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public nac(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        mac macVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                gm7 gm7Var = (gm7) this.d;
                gm4 gm4Var = (gm4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                pm4 pm4Var = (pm4) this.g;
                synchronized (mac.class) {
                    WeakReference weakReference = mac.d;
                    if (weakReference != null) {
                        macVar = (mac) weakReference.get();
                    } else {
                        macVar = null;
                    }
                    if (macVar == null) {
                        mac macVar2 = new mac(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        macVar2.b();
                        mac.d = new WeakReference(macVar2);
                        macVar = macVar2;
                    }
                }
                return new oac(gm7Var, macVar, new ym9(gm4Var, firebaseMessaging, pm4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (jmc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

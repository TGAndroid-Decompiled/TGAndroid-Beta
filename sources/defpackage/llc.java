package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class llc implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public llc(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        klc klcVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                pt7 pt7Var = (pt7) this.d;
                hr4 hr4Var = (hr4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                qr4 qr4Var = (qr4) this.g;
                synchronized (klc.class) {
                    WeakReference weakReference = klc.d;
                    if (weakReference != null) {
                        klcVar = (klc) weakReference.get();
                    } else {
                        klcVar = null;
                    }
                    if (klcVar == null) {
                        klc klcVar2 = new klc(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        klcVar2.b();
                        klc.d = new WeakReference(klcVar2);
                        klcVar = klcVar2;
                    }
                }
                return new mlc(pt7Var, klcVar, new xh8(hr4Var, firebaseMessaging, qr4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (dyc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

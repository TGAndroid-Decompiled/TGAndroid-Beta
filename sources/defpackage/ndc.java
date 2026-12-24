package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class ndc implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ndc(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        mdc mdcVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                on7 on7Var = (on7) this.d;
                dm4 dm4Var = (dm4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                lm4 lm4Var = (lm4) this.g;
                synchronized (mdc.class) {
                    WeakReference weakReference = mdc.d;
                    if (weakReference != null) {
                        mdcVar = (mdc) weakReference.get();
                    } else {
                        mdcVar = null;
                    }
                    if (mdcVar == null) {
                        mdc mdcVar2 = new mdc(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        mdcVar2.b();
                        mdc.d = new WeakReference(mdcVar2);
                        mdcVar = mdcVar2;
                    }
                }
                return new odc(on7Var, mdcVar, new on9(dm4Var, firebaseMessaging, lm4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (vpc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

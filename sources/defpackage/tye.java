package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class tye implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public tye(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        sye syeVar;
        sye syeVar2;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                nn7 nn7Var = (nn7) this.d;
                en4 en4Var = (en4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                nn4 nn4Var = (nn4) this.g;
                synchronized (sye.class) {
                    WeakReference weakReference = sye.d;
                    if (weakReference != null) {
                        syeVar = (sye) weakReference.get();
                    } else {
                        syeVar = null;
                    }
                    if (syeVar == null) {
                        sye syeVar3 = new sye(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        syeVar3.b();
                        sye.d = new WeakReference(syeVar3);
                        syeVar2 = syeVar3;
                    } else {
                        syeVar2 = syeVar;
                    }
                }
                return new uye(nn7Var, syeVar2, new cc7(en4Var, firebaseMessaging, nn4Var, (byte) 20, (byte) 0), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (nbf) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

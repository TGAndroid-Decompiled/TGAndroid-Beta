package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class uac implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public uac(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        tac tacVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                jm7 jm7Var = (jm7) this.d;
                im4 im4Var = (im4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                rm4 rm4Var = (rm4) this.g;
                synchronized (tac.class) {
                    WeakReference weakReference = tac.d;
                    if (weakReference != null) {
                        tacVar = (tac) weakReference.get();
                    } else {
                        tacVar = null;
                    }
                    if (tacVar == null) {
                        tac tacVar2 = new tac(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        tacVar2.b();
                        tac.d = new WeakReference(tacVar2);
                        tacVar = tacVar2;
                    }
                }
                return new vac(jm7Var, tacVar, new bn9(im4Var, firebaseMessaging, rm4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (qmc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

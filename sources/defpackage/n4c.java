package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class n4c implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public n4c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        m4c m4cVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                ei7 ei7Var = (ei7) this.d;
                mj4 mj4Var = (mj4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                vj4 vj4Var = (vj4) this.g;
                synchronized (m4c.class) {
                    WeakReference weakReference = m4c.d;
                    if (weakReference != null) {
                        m4cVar = (m4c) weakReference.get();
                    } else {
                        m4cVar = null;
                    }
                    if (m4cVar == null) {
                        m4c m4cVar2 = new m4c(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        m4cVar2.b();
                        m4c.d = new WeakReference(m4cVar2);
                        m4cVar = m4cVar2;
                    }
                }
                return new o4c(ei7Var, m4cVar, new er9(mj4Var, firebaseMessaging, vj4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (ggc) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

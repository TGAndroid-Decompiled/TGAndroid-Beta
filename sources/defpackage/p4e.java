package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class p4e implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public p4e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        o4e o4eVar;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                lt7 lt7Var = (lt7) this.d;
                yq4 yq4Var = (yq4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                hr4 hr4Var = (hr4) this.g;
                synchronized (o4e.class) {
                    WeakReference weakReference = o4e.d;
                    if (weakReference != null) {
                        o4eVar = (o4e) weakReference.get();
                    } else {
                        o4eVar = null;
                    }
                    if (o4eVar == null) {
                        o4e o4eVar2 = new o4e(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        o4eVar2.b();
                        o4e.d = new WeakReference(o4eVar2);
                        o4eVar = o4eVar2;
                    }
                }
                return new q4e(lt7Var, o4eVar, new sh8(yq4Var, firebaseMessaging, hr4Var), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (jhe) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

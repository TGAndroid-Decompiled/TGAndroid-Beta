package defpackage;

import android.content.Context;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;
public final class pve implements Callable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public pve(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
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
        ove oveVar;
        ove oveVar2;
        Void lambda$emulateSendNFT$23;
        switch (this.a) {
            case 0:
                Context context = (Context) this.b;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                im7 im7Var = (im7) this.d;
                dn4 dn4Var = (dn4) this.e;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f;
                mn4 mn4Var = (mn4) this.g;
                synchronized (ove.class) {
                    WeakReference weakReference = ove.d;
                    if (weakReference != null) {
                        oveVar = (ove) weakReference.get();
                    } else {
                        oveVar = null;
                    }
                    if (oveVar == null) {
                        ove oveVar3 = new ove(context.getSharedPreferences("com.google.android.gms.appid", 0), scheduledThreadPoolExecutor);
                        oveVar3.b();
                        ove.d = new WeakReference(oveVar3);
                        oveVar2 = oveVar3;
                    } else {
                        oveVar2 = oveVar;
                    }
                }
                return new qve(im7Var, oveVar2, new wa7(dn4Var, firebaseMessaging, mn4Var, (byte) 20, (byte) 0), context, scheduledThreadPoolExecutor);
            default:
                lambda$emulateSendNFT$23 = ((WalletEngine2) this.b).lambda$emulateSendNFT$23((AtomicBoolean) this.c, (String) this.d, (String) this.e, (String) this.f, (w7f) this.g);
                return lambda$emulateSendNFT$23;
        }
    }
}

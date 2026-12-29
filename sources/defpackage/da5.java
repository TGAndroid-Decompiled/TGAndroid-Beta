package defpackage;

import android.app.Activity;
import android.net.Uri;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Wallet.c;
public final class da5 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public da5(kj8 kj8Var, String str, int i, TLObject tLObject, boolean z, k2d k2dVar) {
        this.a = (byte) 1;
        this.d = kj8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = k2dVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da5.run():void");
    }

    public da5(fs9 fs9Var, Uri uri, boolean z, String str, int i, nm0 nm0Var) {
        this.a = (byte) 2;
        this.d = fs9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = nm0Var;
    }

    public da5(Activity activity, int i, y6c y6cVar, boolean z, r3c r3cVar, HashSet hashSet) {
        this.a = (byte) 5;
        this.d = activity;
        this.b = i;
        this.e = y6cVar;
        this.c = z;
        this.f = r3cVar;
        this.h = hashSet;
    }

    public da5(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public da5(c cVar, boolean z, pa5 pa5Var, zld zldVar, int i, nbf nbfVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = pa5Var;
        this.f = zldVar;
        this.b = i;
        this.h = nbfVar;
    }
}

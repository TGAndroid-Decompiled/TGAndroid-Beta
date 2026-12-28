package defpackage;

import android.app.Activity;
import android.net.Uri;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Wallet.c;
public final class ca5 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ca5(sh8 sh8Var, String str, int i, TLObject tLObject, boolean z, qzc qzcVar) {
        this.a = (byte) 1;
        this.d = sh8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = qzcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca5.run():void");
    }

    public ca5(mq9 mq9Var, Uri uri, boolean z, String str, int i, nm0 nm0Var) {
        this.a = (byte) 2;
        this.d = mq9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = nm0Var;
    }

    public ca5(Activity activity, int i, h4c h4cVar, boolean z, a1c a1cVar, HashSet hashSet) {
        this.a = (byte) 5;
        this.d = activity;
        this.b = i;
        this.e = h4cVar;
        this.c = z;
        this.f = a1cVar;
        this.h = hashSet;
    }

    public ca5(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public ca5(c cVar, boolean z, oa5 oa5Var, fjd fjdVar, int i, w7f w7fVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = oa5Var;
        this.f = fjdVar;
        this.b = i;
        this.h = w7fVar;
    }
}

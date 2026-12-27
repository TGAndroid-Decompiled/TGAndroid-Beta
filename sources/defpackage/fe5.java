package defpackage;

import android.app.Activity;
import android.net.Uri;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class fe5 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public fe5(bq8 bq8Var, String str, int i, TLObject tLObject, boolean z, TLRPC.User user) {
        this.a = (byte) 1;
        this.d = bq8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = user;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe5.run():void");
    }

    public fe5(uz9 uz9Var, Uri uri, boolean z, String str, int i, jn0 jn0Var) {
        this.a = (byte) 2;
        this.d = uz9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = jn0Var;
    }

    public fe5(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 5;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public fe5(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public fe5(c cVar, boolean z, re5 re5Var, wqc wqcVar, int i, jhe jheVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = re5Var;
        this.f = wqcVar;
        this.b = i;
        this.h = jheVar;
    }
}

package defpackage;

import android.app.Activity;
import android.net.Uri;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class j65 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public j65(lr7 lr7Var, TLObject tLObject, hr7 hr7Var, int i, String str, boolean z) {
        this.a = (byte) 1;
        this.d = lr7Var;
        this.e = tLObject;
        this.f = hr7Var;
        this.b = i;
        this.h = str;
        this.c = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j65.run():void");
    }

    public j65(sf8 sf8Var, String str, int i, TLObject tLObject, boolean z, TLRPC.User user) {
        this.a = (byte) 2;
        this.d = sf8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = user;
    }

    public j65(dp9 dp9Var, Uri uri, boolean z, String str, int i, kl0 kl0Var) {
        this.a = (byte) 3;
        this.d = dp9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = kl0Var;
    }

    public j65(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 6;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public j65(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public j65(c cVar, boolean z, v65 v65Var, TL_wallet.proofChallenge proofchallenge, int i, yjc yjcVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = v65Var;
        this.f = proofchallenge;
        this.b = i;
        this.h = yjcVar;
    }
}

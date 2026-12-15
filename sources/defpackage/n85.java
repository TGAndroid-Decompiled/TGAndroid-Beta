package defpackage;

import android.app.Activity;
import android.net.Uri;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class n85 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public n85(nt7 nt7Var, TLObject tLObject, jt7 jt7Var, int i, String str, boolean z) {
        this.a = (byte) 1;
        this.d = nt7Var;
        this.e = tLObject;
        this.f = jt7Var;
        this.b = i;
        this.h = str;
        this.c = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n85.run():void");
    }

    public n85(ai8 ai8Var, String str, int i, TLObject tLObject, boolean z, TLRPC.User user) {
        this.a = (byte) 2;
        this.d = ai8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = user;
    }

    public n85(kr9 kr9Var, Uri uri, boolean z, String str, int i, wl0 wl0Var) {
        this.a = (byte) 3;
        this.d = kr9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = wl0Var;
    }

    public n85(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 6;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public n85(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public n85(c cVar, boolean z, z85 z85Var, TL_wallet.proofChallenge proofchallenge, int i, smc smcVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = z85Var;
        this.f = proofchallenge;
        this.b = i;
        this.h = smcVar;
    }
}

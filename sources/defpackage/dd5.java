package defpackage;

import android.app.Activity;
import android.net.Uri;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class dd5 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public dd5(pz7 pz7Var, TLObject tLObject, lz7 lz7Var, int i, String str, boolean z) {
        this.a = (byte) 1;
        this.d = pz7Var;
        this.e = tLObject;
        this.f = lz7Var;
        this.b = i;
        this.h = str;
        this.c = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd5.run():void");
    }

    public dd5(so8 so8Var, String str, int i, TLObject tLObject, boolean z, TLRPC.User user) {
        this.a = (byte) 2;
        this.d = so8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = user;
    }

    public dd5(ky9 ky9Var, Uri uri, boolean z, String str, int i, mm0 mm0Var) {
        this.a = (byte) 3;
        this.d = ky9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = mm0Var;
    }

    public dd5(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 6;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public dd5(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public dd5(c cVar, boolean z, pd5 pd5Var, TL_wallet.proofChallenge proofchallenge, int i, rvc rvcVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = pd5Var;
        this.f = proofchallenge;
        this.b = i;
        this.h = rvcVar;
    }
}

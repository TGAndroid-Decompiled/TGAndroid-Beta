package defpackage;

import android.app.Activity;
import android.net.Uri;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class p85 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public p85(pt7 pt7Var, TLObject tLObject, lt7 lt7Var, int i, String str, boolean z) {
        this.a = (byte) 1;
        this.d = pt7Var;
        this.e = tLObject;
        this.f = lt7Var;
        this.b = i;
        this.h = str;
        this.c = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p85.run():void");
    }

    public p85(ci8 ci8Var, String str, int i, TLObject tLObject, boolean z, TLRPC.User user) {
        this.a = (byte) 2;
        this.d = ci8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = user;
    }

    public p85(mr9 mr9Var, Uri uri, boolean z, String str, int i, wl0 wl0Var) {
        this.a = (byte) 3;
        this.d = mr9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = wl0Var;
    }

    public p85(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 6;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public p85(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public p85(c cVar, boolean z, b95 b95Var, TL_wallet.proofChallenge proofchallenge, int i, vmc vmcVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = b95Var;
        this.f = proofchallenge;
        this.b = i;
        this.h = vmcVar;
    }
}

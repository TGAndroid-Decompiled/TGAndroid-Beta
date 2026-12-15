package defpackage;

import android.app.Activity;
import android.net.Uri;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class m85 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public m85(mt7 mt7Var, TLObject tLObject, it7 it7Var, int i, String str, boolean z) {
        this.a = (byte) 1;
        this.d = mt7Var;
        this.e = tLObject;
        this.f = it7Var;
        this.b = i;
        this.h = str;
        this.c = z;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m85.run():void");
    }

    public m85(zh8 zh8Var, String str, int i, TLObject tLObject, boolean z, TLRPC.User user) {
        this.a = (byte) 2;
        this.d = zh8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = user;
    }

    public m85(jr9 jr9Var, Uri uri, boolean z, String str, int i, wl0 wl0Var) {
        this.a = (byte) 3;
        this.d = jr9Var;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = wl0Var;
    }

    public m85(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 6;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public m85(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public m85(c cVar, boolean z, y85 y85Var, TL_wallet.proofChallenge proofchallenge, int i, qmc qmcVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = y85Var;
        this.f = proofchallenge;
        this.b = i;
        this.h = qmcVar;
    }
}

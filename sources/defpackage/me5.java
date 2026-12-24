package defpackage;

import android.app.Activity;
import android.net.Uri;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class me5 implements Runnable {
    public final byte a;
    public final int b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public me5(gq8 gq8Var, String str, int i, TLObject tLObject, boolean z, TLRPC.User user) {
        this.a = (byte) 1;
        this.d = gq8Var;
        this.e = str;
        this.b = i;
        this.f = tLObject;
        this.c = z;
        this.h = user;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me5.run():void");
    }

    public me5(b0a b0aVar, Uri uri, boolean z, String str, int i, nn0 nn0Var) {
        this.a = (byte) 2;
        this.d = b0aVar;
        this.e = uri;
        this.c = z;
        this.f = str;
        this.b = i;
        this.h = nn0Var;
    }

    public me5(Activity activity, int i, TLRPC.InputGroupCall inputGroupCall, boolean z, TLRPC.GroupCall groupCall, HashSet hashSet) {
        this.a = (byte) 5;
        this.d = activity;
        this.b = i;
        this.e = inputGroupCall;
        this.c = z;
        this.f = groupCall;
        this.h = hashSet;
    }

    public me5(Object obj, TLObject tLObject, int i, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.b = i;
        this.f = obj2;
        this.h = obj3;
        this.c = z;
    }

    public me5(c cVar, boolean z, ye5 ye5Var, TL_wallet.proofChallenge proofchallenge, int i, dyc dycVar) {
        this.a = (byte) 0;
        this.d = cVar;
        this.c = z;
        this.e = ye5Var;
        this.f = proofchallenge;
        this.b = i;
        this.h = dycVar;
    }
}

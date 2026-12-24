package defpackage;

import android.content.Context;
import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class it0 implements Runnable {
    public final byte a = 3;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public it0(de deVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, k0c k0cVar, gv0 gv0Var, p pVar) {
        this.d = deVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = k0cVar;
        this.r = gv0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.it0.run():void");
    }

    public it0(de deVar, TLObject tLObject, k5 k5Var, z26 z26Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = deVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = z26Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public it0(pb5 pb5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, j95 j95Var, String str, byte[] bArr, xg2 xg2Var, long j, int i) {
        this.d = pb5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = j95Var;
        this.n = str;
        this.r = bArr;
        this.s = xg2Var;
        this.b = j;
        this.c = i;
    }

    public it0(cqc cqcVar, TLObject tLObject, int i, Context context, k0c k0cVar, j41 j41Var, Boolean bool, long j, d38 d38Var) {
        this.d = cqcVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = k0cVar;
        this.h = j41Var;
        this.r = bool;
        this.b = j;
        this.s = d38Var;
    }
}

package defpackage;

import android.content.Context;
import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class au0 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object h;
    public final Object n;
    public final Object r;
    public final Object s;

    public au0(ee eeVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, f6c f6cVar, yv0 yv0Var, o oVar) {
        this.d = eeVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = f6cVar;
        this.r = yv0Var;
        this.s = oVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au0.run():void");
    }

    public au0(ee eeVar, TLObject tLObject, k5 k5Var, t76 t76Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = eeVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = t76Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public au0(wf5 wf5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, pd5 pd5Var, String str, byte[] bArr, ai2 ai2Var, long j, int i) {
        this.d = wf5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = pd5Var;
        this.n = str;
        this.r = bArr;
        this.s = ai2Var;
        this.b = j;
        this.c = i;
    }

    public au0(yvc yvcVar, TLObject tLObject, int i, Context context, f6c f6cVar, d51 d51Var, Boolean bool, long j, a88 a88Var) {
        this.d = yvcVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = f6cVar;
        this.h = d51Var;
        this.r = bool;
        this.b = j;
        this.s = a88Var;
    }
}

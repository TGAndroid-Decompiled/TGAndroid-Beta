package defpackage;

import android.content.Context;
import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class av0 implements Runnable {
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

    public av0(ef efVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, h8c h8cVar, xw0 xw0Var, o oVar) {
        this.d = efVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = h8cVar;
        this.r = xw0Var;
        this.s = oVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av0.run():void");
    }

    public av0(ef efVar, TLObject tLObject, k5 k5Var, b96 b96Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = efVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = b96Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public av0(fh5 fh5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, ye5 ye5Var, String str, byte[] bArr, ej2 ej2Var, long j, int i) {
        this.d = fh5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = ye5Var;
        this.n = str;
        this.r = bArr;
        this.s = ej2Var;
        this.b = j;
        this.c = i;
    }

    public av0(kyc kycVar, TLObject tLObject, int i, Context context, h8c h8cVar, d61 d61Var, Boolean bool, long j, q98 q98Var) {
        this.d = kycVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = h8cVar;
        this.h = d61Var;
        this.r = bool;
        this.b = j;
        this.s = q98Var;
    }
}

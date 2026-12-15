package defpackage;

import android.content.Context;
import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class mt0 implements Runnable {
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

    public mt0(de deVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, cyb cybVar, kv0 kv0Var, p pVar) {
        this.d = deVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = cybVar;
        this.r = kv0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mt0.run():void");
    }

    public mt0(de deVar, TLObject tLObject, k5 k5Var, o26 o26Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = deVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = o26Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public mt0(ib5 ib5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, b95 b95Var, String str, byte[] bArr, xg2 xg2Var, long j, int i) {
        this.d = ib5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = b95Var;
        this.n = str;
        this.r = bArr;
        this.s = xg2Var;
        this.b = j;
        this.c = i;
    }

    public mt0(cnc cncVar, TLObject tLObject, int i, Context context, cyb cybVar, m41 m41Var, Boolean bool, long j, p18 p18Var) {
        this.d = cncVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = cybVar;
        this.h = m41Var;
        this.r = bool;
        this.b = j;
        this.s = p18Var;
    }
}

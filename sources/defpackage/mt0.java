package defpackage;

import android.content.Context;
import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class mt0 implements Runnable {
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

    public mt0(ce ceVar, Context context, int i, long j, TLRPC.TL_messages_preparedInlineMessage tL_messages_preparedInlineMessage, File[] fileArr, ewb ewbVar, kv0 kv0Var, p pVar) {
        this.d = ceVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = tL_messages_preparedInlineMessage;
        this.h = fileArr;
        this.n = ewbVar;
        this.r = kv0Var;
        this.s = pVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mt0.run():void");
    }

    public mt0(ce ceVar, TLObject tLObject, k5 k5Var, n16 n16Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = ceVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = n16Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public mt0(la5 la5Var, TL_wallet.tonConnectPending tonconnectpending, TL_wallet.tonConnectRequest tonconnectrequest, g85 g85Var, String str, byte[] bArr, og2 og2Var, long j, int i) {
        this.d = la5Var;
        this.e = tonconnectpending;
        this.f = tonconnectrequest;
        this.h = g85Var;
        this.n = str;
        this.r = bArr;
        this.s = og2Var;
        this.b = j;
        this.c = i;
    }

    public mt0(zza zzaVar, TLObject tLObject, int i, Context context, ewb ewbVar, m41 m41Var, Boolean bool, long j, e08 e08Var) {
        this.d = zzaVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = ewbVar;
        this.h = m41Var;
        this.r = bool;
        this.b = j;
        this.s = e08Var;
    }
}

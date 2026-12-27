package defpackage;

import android.content.Context;
import java.io.File;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
public final class uu0 implements Runnable {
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

    public uu0(df dfVar, Context context, int i, long j, pmc pmcVar, File[] fileArr, krd krdVar, sw0 sw0Var, o oVar) {
        this.d = dfVar;
        this.e = context;
        this.c = i;
        this.b = j;
        this.f = pmcVar;
        this.h = fileArr;
        this.n = krdVar;
        this.r = sw0Var;
        this.s = oVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu0.run():void");
    }

    public uu0(df dfVar, TLObject tLObject, k5 k5Var, t86 t86Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.d = dfVar;
        this.f = tLObject;
        this.h = k5Var;
        this.n = t86Var;
        this.b = j;
        this.e = context;
        this.r = eVar;
        this.c = i;
        this.s = peer;
    }

    public uu0(wg5 wg5Var, arc arcVar, TL_wallet.tonConnectRequest tonconnectrequest, re5 re5Var, String str, byte[] bArr, vi2 vi2Var, long j, int i) {
        this.d = wg5Var;
        this.e = arcVar;
        this.f = tonconnectrequest;
        this.h = re5Var;
        this.n = str;
        this.r = bArr;
        this.s = vi2Var;
        this.b = j;
        this.c = i;
    }

    public uu0(qhe qheVar, TLObject tLObject, int i, Context context, krd krdVar, x51 x51Var, Boolean bool, long j, l98 l98Var) {
        this.d = qheVar;
        this.f = tLObject;
        this.c = i;
        this.e = context;
        this.n = krdVar;
        this.h = x51Var;
        this.r = bool;
        this.b = j;
        this.s = l98Var;
    }
}

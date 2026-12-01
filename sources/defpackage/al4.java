package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class al4 implements lhc {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public al4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, TL_wallet.sendTransfer sendtransfer, l85 l85Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = sendtransfer;
        this.h = l85Var;
    }

    @Override
    public final void a(java.lang.Object r28, java.lang.Object r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.al4.a(java.lang.Object, java.lang.Object):void");
    }

    public al4(shc shcVar, Context context, int i, ysb ysbVar, p31 p31Var, Boolean bool, lhc lhcVar) {
        this.c = shcVar;
        this.g = context;
        this.b = i;
        this.d = ysbVar;
        this.e = p31Var;
        this.f = bool;
        this.h = lhcVar;
    }

    public al4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, m33 m33Var, Context context, d96 d96Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = m33Var;
        this.g = context;
        this.h = d96Var;
        this.b = i;
    }
}

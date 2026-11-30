package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class ek4 implements ggc {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ek4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, TL_wallet.sendTransfer sendtransfer, n75 n75Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = sendtransfer;
        this.h = n75Var;
    }

    @Override
    public final void a(java.lang.Object r28, java.lang.Object r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek4.a(java.lang.Object, java.lang.Object):void");
    }

    public ek4(ngc ngcVar, Context context, int i, trb trbVar, e31 e31Var, Boolean bool, ggc ggcVar) {
        this.c = ngcVar;
        this.g = context;
        this.b = i;
        this.d = trbVar;
        this.e = e31Var;
        this.f = bool;
        this.h = ggcVar;
    }

    public ek4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, vj0 vj0Var, Context context, f66 f66Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = vj0Var;
        this.g = context;
        this.h = f66Var;
        this.b = i;
    }
}

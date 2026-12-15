package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class an4 implements qmc {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public an4(int i, c cVar, String str, byte[] bArr, byte[] bArr2, TL_wallet.sendTransfer sendtransfer, sb5 sb5Var) {
        this.b = i;
        this.c = cVar;
        this.d = str;
        this.e = bArr;
        this.f = bArr2;
        this.g = sendtransfer;
        this.h = sb5Var;
    }

    @Override
    public final void a(java.lang.Object r26, java.lang.Object r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.an4.a(java.lang.Object, java.lang.Object):void");
    }

    public an4(CancellationToken cancellationToken, TaskCompletionSource taskCompletionSource, Runnable[] runnableArr, b53 b53Var, Context context, z76 z76Var, int i) {
        this.c = cancellationToken;
        this.d = taskCompletionSource;
        this.e = runnableArr;
        this.f = b53Var;
        this.g = context;
        this.h = z76Var;
        this.b = i;
    }
}

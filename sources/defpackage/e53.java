package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class e53 implements DialogInterface.OnDismissListener {
    public final byte a = 0;
    public final boolean[] b;
    public final boolean[] c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;

    public e53(boolean[] zArr, n27 n27Var, boolean[] zArr2, qhe qheVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = n27Var;
        this.c = zArr2;
        this.f = qheVar;
        this.h = iArr;
        this.d = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        int i = this.d;
        Object obj3 = this.e;
        boolean[] zArr = this.c;
        boolean[] zArr2 = this.b;
        switch (b) {
            case 0:
                qhe qheVar = (qhe) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((n27) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    qheVar.a(null);
                }
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                    return;
                }
                return;
            default:
                Context context = (Context) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                pw0 pw0Var = (pw0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    eva.e(context, i, user.id);
                    pw0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                return;
        }
    }

    public e53(boolean[] zArr, boolean[] zArr2, Context context, int i, TLRPC.User user, pw0 pw0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = user;
        this.h = pw0Var;
    }
}

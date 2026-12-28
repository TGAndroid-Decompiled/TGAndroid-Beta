package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
public final class j23 implements DialogInterface.OnDismissListener {
    public final byte a = 0;
    public final boolean[] b;
    public final boolean[] c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;

    public j23(boolean[] zArr, qv6 qv6Var, boolean[] zArr2, d8f d8fVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = qv6Var;
        this.c = zArr2;
        this.f = d8fVar;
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
                d8f d8fVar = (d8f) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((qv6) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    d8fVar.a(null);
                }
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                    return;
                }
                return;
            default:
                Context context = (Context) obj3;
                qzc qzcVar = (qzc) obj2;
                pv0 pv0Var = (pv0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    uka.e(context, i, qzcVar.id);
                    pv0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                return;
        }
    }

    public j23(boolean[] zArr, boolean[] zArr2, Context context, int i, qzc qzcVar, pv0 pv0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = qzcVar;
        this.h = pv0Var;
    }
}

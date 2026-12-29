package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
public final class k23 implements DialogInterface.OnDismissListener {
    public final byte a = 0;
    public final boolean[] b;
    public final boolean[] c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;

    public k23(boolean[] zArr, ww6 ww6Var, boolean[] zArr2, ubf ubfVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = ww6Var;
        this.c = zArr2;
        this.f = ubfVar;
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
                ubf ubfVar = (ubf) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((ww6) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    ubfVar.a(null);
                }
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                    return;
                }
                return;
            default:
                Context context = (Context) obj3;
                k2d k2dVar = (k2d) obj2;
                pv0 pv0Var = (pv0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    pma.e(context, i, k2dVar.id);
                    pv0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                return;
        }
    }

    public k23(boolean[] zArr, boolean[] zArr2, Context context, int i, k2d k2dVar, pv0 pv0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = k2dVar;
        this.h = pv0Var;
    }
}

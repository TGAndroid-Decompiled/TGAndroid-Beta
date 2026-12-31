package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import org.telegram.tgnet.ConnectionsManager;
public final class v03 implements DialogInterface.OnDismissListener {
    public final byte a = 0;
    public final boolean[] b;
    public final boolean[] c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;

    public v03(boolean[] zArr, jt6 jt6Var, boolean[] zArr2, yjf yjfVar, int[] iArr, int i) {
        this.b = zArr;
        this.e = jt6Var;
        this.c = zArr2;
        this.f = yjfVar;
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
                yjf yjfVar = (yjf) obj2;
                int[] iArr = (int[]) obj;
                zArr2[0] = true;
                ((jt6) obj3).run();
                if (!zArr[0]) {
                    zArr[0] = true;
                    yjfVar.a(null);
                }
                if (iArr[0] >= 0) {
                    ConnectionsManager.getInstance(i).cancelRequest(iArr[0], true);
                    iArr[0] = -1;
                    return;
                }
                return;
            default:
                Context context = (Context) obj3;
                s8d s8dVar = (s8d) obj2;
                ev0 ev0Var = (ev0) obj;
                if (!zArr2[0] && !zArr[0]) {
                    zArr[0] = true;
                    ega.e(context, i, s8dVar.id);
                    ev0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                return;
        }
    }

    public v03(boolean[] zArr, boolean[] zArr2, Context context, int i, s8d s8dVar, ev0 ev0Var) {
        this.b = zArr;
        this.c = zArr2;
        this.e = context;
        this.d = i;
        this.f = s8dVar;
        this.h = ev0Var;
    }
}

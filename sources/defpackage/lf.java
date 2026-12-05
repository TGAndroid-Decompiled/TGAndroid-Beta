package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class lf implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public lf(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e eVar = (e) obj2;
                Activity activity = (Activity) obj;
                pl.v1((qj) obj3);
                if (eVar != null) {
                    pl.X2(activity, eVar.getClassGuid());
                    return;
                }
                return;
            case 1:
                ((fkc) obj3).a(Integer.valueOf(((ji) obj).getValue() + (((hi) obj2).getValue() * 60)));
                return;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                pl.v1((pz) obj3);
                if (eVar2 != null) {
                    pl.X2(activity2, eVar2.getClassGuid());
                    return;
                }
                return;
            case 3:
                rr0 rr0Var = (rr0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                xu0 xu0Var = (xu0) obj;
                rr0Var.getClass();
                if (!zArr[0]) {
                    rr0Var.d = true;
                    rr0Var.e = false;
                    rr0Var.j();
                    Iterator it = rr0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    xu0Var.a(Boolean.TRUE, Boolean.FALSE);
                    return;
                }
                return;
            case 4:
                pw0 pw0Var = (pw0) obj3;
                nw0 nw0Var = (nw0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    pw0Var.u(nw0Var, "popup_closed", new JSONObject());
                }
                pw0Var.d0 = null;
                pw0Var.f0 = System.currentTimeMillis();
                return;
            case 5:
                int i = ChatActivityEnterView.Y7;
                ((lc) obj2).Q.remove((c02) obj);
                ((ChatActivityEnterView) obj3).M0 = null;
                return;
            case 6:
                cm6 cm6Var = (cm6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (cm6Var.d0 == ((qd) obj2)) {
                    cm6Var.d0 = null;
                }
                if (!zArr2[0] && cm6Var.o()) {
                    cm6Var.t(false);
                    return;
                }
                return;
            case 7:
                pl.v1((h09) obj2);
                pl.X2((Activity) obj, ((w09) obj3).a.getClassGuid());
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                fkc fkcVar = (fkc) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    fkcVar.a("USER_DECLINED");
                    return;
                }
                return;
        }
    }
}

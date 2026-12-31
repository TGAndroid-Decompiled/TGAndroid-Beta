package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vg implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public vg(Object obj, Object obj2, Object obj3, byte b) {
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
                pm.x1((rk) obj3);
                if (eVar != null) {
                    pm.a3(activity, eVar.getClassGuid());
                    return;
                }
                return;
            case 1:
                ((yjf) obj3).a(Integer.valueOf(((oj) obj).getValue() + (((mj) obj2).getValue() * 60)));
                return;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                pm.x1((l00) obj3);
                if (eVar2 != null) {
                    pm.a3(activity2, eVar2.getClassGuid());
                    return;
                }
                return;
            case 3:
                gs0 gs0Var = (gs0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ev0 ev0Var = (ev0) obj;
                gs0Var.getClass();
                if (!zArr[0]) {
                    gs0Var.d = true;
                    gs0Var.e = false;
                    gs0Var.j();
                    Iterator it = gs0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    ev0Var.a(Boolean.TRUE, Boolean.FALSE);
                    return;
                }
                return;
            case 4:
                ww0 ww0Var = (ww0) obj3;
                uw0 uw0Var = (uw0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    ww0Var.u(uw0Var, "popup_closed", new JSONObject());
                }
                ww0Var.g0 = null;
                ww0Var.i0 = System.currentTimeMillis();
                return;
            case 5:
                float f = ChatActivityEnterView.s9;
                ((od) obj2).Q.remove((bz1) obj);
                ((ChatActivityEnterView) obj3).P0 = null;
                return;
            case 6:
                sl6 sl6Var = (sl6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (sl6Var.j0 == ((bf) obj2)) {
                    sl6Var.j0 = null;
                }
                if (!zArr2[0] && sl6Var.o()) {
                    sl6Var.t(false);
                    return;
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                yjf yjfVar = (yjf) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    yjfVar.a("USER_DECLINED");
                    return;
                }
                return;
        }
    }
}

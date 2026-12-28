package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class ug implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ug(Object obj, Object obj2, Object obj3, byte b) {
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
                nm.x1((pk) obj3);
                if (eVar != null) {
                    nm.a3(activity, eVar.getClassGuid());
                    return;
                }
                return;
            case 1:
                ((d8f) obj3).a(Integer.valueOf(((mj) obj).getValue() + (((kj) obj2).getValue() * 60)));
                return;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                nm.x1((p00) obj3);
                if (eVar2 != null) {
                    nm.a3(activity2, eVar2.getClassGuid());
                    return;
                }
                return;
            case 3:
                ps0 ps0Var = (ps0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                pv0 pv0Var = (pv0) obj;
                ps0Var.getClass();
                if (!zArr[0]) {
                    ps0Var.d = true;
                    ps0Var.e = false;
                    ps0Var.j();
                    Iterator it = ps0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    pv0Var.a(Boolean.TRUE, Boolean.FALSE);
                    return;
                }
                return;
            case 4:
                hx0 hx0Var = (hx0) obj3;
                ex0 ex0Var = (ex0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    hx0Var.u(ex0Var, "popup_closed", new JSONObject());
                }
                hx0Var.g0 = null;
                hx0Var.i0 = System.currentTimeMillis();
                return;
            case 5:
                float f = ChatActivityEnterView.s9;
                ((md) obj2).Q.remove((e02) obj);
                ((ChatActivityEnterView) obj3).P0 = null;
                return;
            case 6:
                oo6 oo6Var = (oo6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (oo6Var.i0 == ((ze) obj2)) {
                    oo6Var.i0 = null;
                }
                if (!zArr2[0] && oo6Var.o()) {
                    oo6Var.u(false);
                    return;
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                d8f d8fVar = (d8f) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    d8fVar.a("USER_DECLINED");
                    return;
                }
                return;
        }
    }
}

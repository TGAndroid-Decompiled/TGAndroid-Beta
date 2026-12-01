package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class bf implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bf(Object obj, Object obj2, Object obj3, byte b) {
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
                gl.u1((hj) obj3);
                if (eVar != null) {
                    gl.W2(activity, eVar.getClassGuid());
                    return;
                }
                return;
            case 1:
                ((phc) obj3).a(Integer.valueOf(((ai) obj).getValue() + (((yh) obj2).getValue() * 60)));
                return;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                gl.u1((bz) obj3);
                if (eVar2 != null) {
                    gl.W2(activity2, eVar2.getClassGuid());
                    return;
                }
                return;
            case 3:
                er0 er0Var = (er0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                ku0 ku0Var = (ku0) obj;
                er0Var.getClass();
                if (!zArr[0]) {
                    er0Var.d = true;
                    er0Var.e = false;
                    er0Var.j();
                    Iterator it = er0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    ku0Var.a(Boolean.TRUE, Boolean.FALSE);
                    return;
                }
                return;
            case 4:
                cw0 cw0Var = (cw0) obj3;
                aw0 aw0Var = (aw0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    cw0Var.u(aw0Var, "popup_closed", new JSONObject());
                }
                cw0Var.d0 = null;
                cw0Var.f0 = System.currentTimeMillis();
                return;
            case 5:
                int i = ChatActivityEnterView.X7;
                ((cc) obj2).Q.remove((pz1) obj);
                ((ChatActivityEnterView) obj3).M0 = null;
                return;
            case 6:
                wk6 wk6Var = (wk6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (wk6Var.d0 == ((hd) obj2)) {
                    wk6Var.d0 = null;
                }
                if (!zArr2[0] && wk6Var.o()) {
                    wk6Var.t(false);
                    return;
                }
                return;
            case 7:
                gl.u1((ey8) obj2);
                gl.W2((Activity) obj, ((ty8) obj3).a.getClassGuid());
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                phc phcVar = (phc) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    phcVar.a("USER_DECLINED");
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class dg implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public dg(Object obj, Object obj2, Object obj3, byte b) {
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
                hm.t1((ik) obj3);
                if (eVar != null) {
                    hm.V2(activity, eVar.getClassGuid());
                    return;
                }
                return;
            case 1:
                ((rfc) obj3).a(Integer.valueOf(((bj) obj).getValue() + (((zi) obj2).getValue() * 60)));
                return;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                hm.t1((pz) obj3);
                if (eVar2 != null) {
                    hm.V2(activity2, eVar2.getClassGuid());
                    return;
                }
                return;
            case 3:
                tr0 tr0Var = (tr0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                yu0 yu0Var = (yu0) obj;
                tr0Var.getClass();
                if (!zArr[0]) {
                    tr0Var.d = true;
                    tr0Var.e = false;
                    tr0Var.j();
                    Iterator it = tr0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    yu0Var.a(Boolean.TRUE, Boolean.FALSE);
                    return;
                }
                return;
            case 4:
                qw0 qw0Var = (qw0) obj3;
                ow0 ow0Var = (ow0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    qw0Var.u(ow0Var, "popup_closed", new JSONObject());
                }
                qw0Var.d0 = null;
                qw0Var.f0 = System.currentTimeMillis();
                return;
            case 5:
                int i = ChatActivityEnterView.f8;
                ((ed) obj2).Q.remove((a02) obj);
                ((ChatActivityEnterView) obj3).M0 = null;
                return;
            case 6:
                qj6 qj6Var = (qj6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (qj6Var.d0 == ((ie) obj2)) {
                    qj6Var.d0 = null;
                }
                if (!zArr2[0] && qj6Var.o()) {
                    qj6Var.t(false);
                    return;
                }
                return;
            case 7:
                hm.t1((ew8) obj2);
                hm.V2((Activity) obj, ((uw8) obj3).a.getClassGuid());
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                rfc rfcVar = (rfc) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    rfcVar.a("USER_DECLINED");
                    return;
                }
                return;
        }
    }
}

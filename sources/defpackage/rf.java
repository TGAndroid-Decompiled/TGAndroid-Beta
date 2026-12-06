package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class rf implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public rf(Object obj, Object obj2, Object obj3, byte b) {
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
                ul.v1((wj) obj3);
                if (eVar != null) {
                    ul.X2(activity, eVar.getClassGuid());
                    return;
                }
                return;
            case 1:
                ((mkc) obj3).a(Integer.valueOf(((pi) obj).getValue() + (((ni) obj2).getValue() * 60)));
                return;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                ul.v1((uz) obj3);
                if (eVar2 != null) {
                    ul.X2(activity2, eVar2.getClassGuid());
                    return;
                }
                return;
            case 3:
                wr0 wr0Var = (wr0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                cv0 cv0Var = (cv0) obj;
                wr0Var.getClass();
                if (!zArr[0]) {
                    wr0Var.d = true;
                    wr0Var.e = false;
                    wr0Var.j();
                    Iterator it = wr0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    cv0Var.a(Boolean.TRUE, Boolean.FALSE);
                    return;
                }
                return;
            case 4:
                uw0 uw0Var = (uw0) obj3;
                sw0 sw0Var = (sw0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    uw0Var.u(sw0Var, "popup_closed", new JSONObject());
                }
                uw0Var.d0 = null;
                uw0Var.f0 = System.currentTimeMillis();
                return;
            case 5:
                int i = ChatActivityEnterView.W7;
                ((nc) obj2).Q.remove((h02) obj);
                ((ChatActivityEnterView) obj3).M0 = null;
                return;
            case 6:
                hm6 hm6Var = (hm6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (hm6Var.d0 == ((wd) obj2)) {
                    hm6Var.d0 = null;
                }
                if (!zArr2[0] && hm6Var.o()) {
                    hm6Var.t(false);
                    return;
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                mkc mkcVar = (mkc) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    mkcVar.a("USER_DECLINED");
                    return;
                }
                return;
        }
    }
}

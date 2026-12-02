package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class kf implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public kf(Object obj, Object obj2, Object obj3, byte b) {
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
                ol.u1((pj) obj3);
                if (eVar != null) {
                    ol.W2(activity, eVar.getClassGuid());
                    return;
                }
                return;
            case 1:
                ((qic) obj3).a(Integer.valueOf(((ii) obj).getValue() + (((gi) obj2).getValue() * 60)));
                return;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                ol.u1((oz) obj3);
                if (eVar2 != null) {
                    ol.W2(activity2, eVar2.getClassGuid());
                    return;
                }
                return;
            case 3:
                qr0 qr0Var = (qr0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                wu0 wu0Var = (wu0) obj;
                qr0Var.getClass();
                if (!zArr[0]) {
                    qr0Var.d = true;
                    qr0Var.e = false;
                    qr0Var.j();
                    Iterator it = qr0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    wu0Var.a(Boolean.TRUE, Boolean.FALSE);
                    return;
                }
                return;
            case 4:
                ow0 ow0Var = (ow0) obj3;
                mw0 mw0Var = (mw0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    ow0Var.u(mw0Var, "popup_closed", new JSONObject());
                }
                ow0Var.d0 = null;
                ow0Var.f0 = System.currentTimeMillis();
                return;
            case 5:
                int i = ChatActivityEnterView.Y7;
                ((kc) obj2).Q.remove((c02) obj);
                ((ChatActivityEnterView) obj3).M0 = null;
                return;
            case 6:
                rl6 rl6Var = (rl6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (rl6Var.d0 == ((pd) obj2)) {
                    rl6Var.d0 = null;
                }
                if (!zArr2[0] && rl6Var.o()) {
                    rl6Var.t(false);
                    return;
                }
                return;
            case 7:
                ol.u1((zy8) obj2);
                ol.W2((Activity) obj, ((oz8) obj3).a.getClassGuid());
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                qic qicVar = (qic) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    qicVar.a("USER_DECLINED");
                    return;
                }
                return;
        }
    }
}

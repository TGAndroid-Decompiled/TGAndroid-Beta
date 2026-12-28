package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class ui implements re, v69, bk0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ui(ck0 ck0Var, Activity activity, j5 j5Var, m8c m8cVar, List list, thg thgVar) {
        this.a = (byte) 1;
        this.c = ck0Var;
        this.d = activity;
        this.b = j5Var;
        this.e = m8cVar;
        this.f = list;
        this.h = thgVar;
    }

    @Override
    public final void a(defpackage.fk0 r14, java.util.List r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui.a(fk0, java.util.List):void");
    }

    @Override
    public final void e(fk0 fk0Var, List list) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 2:
                q8c q8cVar = (q8c) obj6;
                fx8 a = ((ix8) list.get(0)).a();
                q8cVar.currency = a.c;
                q8cVar.amount = (long) (Math.pow(10.0d, ck0.h().g(((ckc) obj5).currency)) * (a.b / 1000000.0d));
                ?? tLMethod = new TLMethod();
                tLMethod.purpose = q8cVar;
                ((ConnectionsManager) obj4).sendRequest(tLMethod, new ip0((rp0) obj3, list, fk0Var, (rp0) obj2, (e) obj, q8cVar, (byte) 0));
                return;
            default:
                p8c p8cVar = (p8c) obj6;
                fx8 a2 = ((ix8) list.get(0)).a();
                p8cVar.currency = a2.c;
                p8cVar.amount = (long) (Math.pow(10.0d, ck0.h().g(((ckc) obj5).currency)) * (a2.b / 1000000.0d));
                ?? tLMethod2 = new TLMethod();
                tLMethod2.purpose = p8cVar;
                ((ConnectionsManager) obj4).sendRequest(tLMethod2, new ip0((d8f) obj3, list, fk0Var, (d8f) obj2, (e) obj, p8cVar, (byte) 1));
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                qzc qzcVar = (qzc) obj6;
                j5 j5Var = (j5) obj5;
                yv1 yv1Var = (yv1) obj4;
                tub tubVar = (tub) obj3;
                xa7 xa7Var = (xa7) obj2;
                ni2[] ni2VarArr = (ni2[]) obj;
                if (qzcVar != null) {
                    xl7 b0 = xl7.b0(j5Var.a);
                    b0.a.b(new xj7(b0, yv1Var.a(), qzcVar.id, (byte) 3));
                } else {
                    xl7 b02 = xl7.b0(j5Var.a);
                    b02.a.b(new xj7(b02, yv1Var.a(), -tubVar.id, (byte) 3));
                }
                ?? tLMethod = new TLMethod();
                tLMethod.msg_id = xa7Var.j1();
                tLMethod.delete_message = true;
                tLMethod.delete_history = true;
                if (ni2VarArr[0].b()) {
                    tLMethod.report_spam = true;
                    if (yv1Var.getParentActivity() != null) {
                        yv1Var.o6();
                        UndoView undoView = yv1Var.R3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(j5Var.a).sendRequest(tLMethod, new fg(j5Var, (byte) 0));
                return;
            default:
                g98 g98Var = (g98) obj6;
                u98 u98Var = g98Var.a;
                u98Var.c0[0].setText((String) obj5);
                u98Var.c0[1].setText((String) obj4);
                u98Var.c0[2].setText((String) obj3);
                u98Var.Y1(true, true);
                g98Var.c((su7) obj2, (jf4) obj);
                return;
        }
    }

    public ui(qzc qzcVar, j5 j5Var, yv1 yv1Var, tub tubVar, xa7 xa7Var, ni2[] ni2VarArr, wie wieVar) {
        this.a = (byte) 0;
        this.c = qzcVar;
        this.b = j5Var;
        this.d = yv1Var;
        this.e = tubVar;
        this.f = xa7Var;
        this.h = ni2VarArr;
    }

    public ui(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}

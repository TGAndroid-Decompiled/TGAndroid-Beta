package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class ui implements re, o89, bk0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ui(ck0 ck0Var, Activity activity, j5 j5Var, dbc dbcVar, List list, nlg nlgVar) {
        this.a = (byte) 1;
        this.c = ck0Var;
        this.d = activity;
        this.b = j5Var;
        this.e = dbcVar;
        this.f = list;
        this.h = nlgVar;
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
                hbc hbcVar = (hbc) obj6;
                wy8 a = ((zy8) list.get(0)).a();
                hbcVar.currency = a.c;
                hbcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(((umc) obj5).currency)) * (a.b / 1000000.0d));
                ?? tLMethod = new TLMethod();
                tLMethod.purpose = hbcVar;
                ((ConnectionsManager) obj4).sendRequest(tLMethod, new ip0((rp0) obj3, list, fk0Var, (rp0) obj2, (e) obj, hbcVar, (byte) 0));
                return;
            default:
                gbc gbcVar = (gbc) obj6;
                wy8 a2 = ((zy8) list.get(0)).a();
                gbcVar.currency = a2.c;
                gbcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(((umc) obj5).currency)) * (a2.b / 1000000.0d));
                ?? tLMethod2 = new TLMethod();
                tLMethod2.purpose = gbcVar;
                ((ConnectionsManager) obj4).sendRequest(tLMethod2, new ip0((ubf) obj3, list, fk0Var, (ubf) obj2, (e) obj, gbcVar, (byte) 1));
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
                k2d k2dVar = (k2d) obj6;
                j5 j5Var = (j5) obj5;
                yv1 yv1Var = (yv1) obj4;
                bxb bxbVar = (bxb) obj3;
                dc7 dc7Var = (dc7) obj2;
                oi2[] oi2VarArr = (oi2[]) obj;
                if (k2dVar != null) {
                    cn7 c0 = cn7.c0(j5Var.a);
                    c0.a.b(new dl7(c0, yv1Var.a(), k2dVar.id, (byte) 3));
                } else {
                    cn7 c02 = cn7.c0(j5Var.a);
                    c02.a.b(new dl7(c02, yv1Var.a(), -bxbVar.id, (byte) 3));
                }
                ?? tLMethod = new TLMethod();
                tLMethod.msg_id = dc7Var.j1();
                tLMethod.delete_message = true;
                tLMethod.delete_history = true;
                if (oi2VarArr[0].b()) {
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
                ya8 ya8Var = (ya8) obj6;
                mb8 mb8Var = ya8Var.a;
                mb8Var.c0[0].setText((String) obj5);
                mb8Var.c0[1].setText((String) obj4);
                mb8Var.c0[2].setText((String) obj3);
                mb8Var.Y1(true, true);
                ya8Var.c((kv7) obj2, (kf4) obj);
                return;
        }
    }

    public ui(k2d k2dVar, j5 j5Var, yv1 yv1Var, bxb bxbVar, dc7 dc7Var, oi2[] oi2VarArr, ule uleVar) {
        this.a = (byte) 0;
        this.c = k2dVar;
        this.b = j5Var;
        this.d = yv1Var;
        this.e = bxbVar;
        this.f = dc7Var;
        this.h = oi2VarArr;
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

package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jla extends be9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final qm6 e = new qm6();
    public final qla f;

    public jla(qla qlaVar, Context context) {
        this.f = qlaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        qm6 qm6Var = this.e;
        qm6Var.b();
        qla qlaVar = this.f;
        long j = uic.h(qlaVar.a).n;
        if (qlaVar.Q1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            qm6Var.k(dialog.id, dialog);
        }
        if (!qh7.s1(qlaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) qh7.s1(qlaVar.a).E.get(0);
            arrayList.add(dialog2);
            qm6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = qh7.s1(qlaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !ai3.B(j2)) {
                    if (ai3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        qm6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat M0 = qh7.s1(qlaVar.a).M0(Long.valueOf(-dialog3.id));
                        if (M0 != null && !se2.r0(M0) && ((!M0.gigagroup || se2.N(M0)) && (!se2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            qm6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        gw1 gw1Var = qlaVar.W1;
        if (gw1Var != null) {
            int i2 = gw1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) f10.g(1, arrayList));
                    }
                }
            } else {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            }
        }
        f();
    }

    @Override
    public final int b() {
        int size = this.d.size();
        if (size != 0) {
            return size + 1;
        }
        return size;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.ef9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jla.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        qla qlaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (qlaVar.Y1 && qlaVar.f2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new qe9(-1, ul.M(f)));
        } else {
            hla hlaVar = new hla(this, context, qlaVar.H0);
            hlaVar.setLayoutParams(new qe9(-1, ul.M(100.0f)));
            view = hlaVar;
        }
        return new ef9(view);
    }
}

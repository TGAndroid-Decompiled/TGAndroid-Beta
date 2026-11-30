package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class qga extends k99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final ej6 e = new ej6();
    public final xga f;

    public qga(xga xgaVar, Context context) {
        this.f = xgaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(na9 na9Var) {
        if (na9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        ej6 ej6Var = this.e;
        ej6Var.b();
        xga xgaVar = this.f;
        long j = pdc.h(xgaVar.a).n;
        if (xgaVar.U1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            ej6Var.k(dialog.id, dialog);
        }
        if (!ce7.s1(xgaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) ce7.s1(xgaVar.a).E.get(0);
            arrayList.add(dialog2);
            ej6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = ce7.s1(xgaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !fg3.B(j2)) {
                    if (fg3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        ej6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat M0 = ce7.s1(xgaVar.a).M0(Long.valueOf(-dialog3.id));
                        if (M0 != null && !fd2.r0(M0) && ((!M0.gigagroup || fd2.N(M0)) && (!fd2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            ej6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        cv1 cv1Var = xgaVar.a2;
        if (cv1Var != null) {
            int i2 = cv1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) b00.g(1, arrayList));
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
    public final void t(defpackage.na9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qga.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        xga xgaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (xgaVar.c2 && xgaVar.j2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new z99(-1, gl.M(f)));
        } else {
            oga ogaVar = new oga(this, context, xgaVar.J0);
            ogaVar.setLayoutParams(new z99(-1, gl.M(100.0f)));
            view = ogaVar;
        }
        return new na9(view);
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mva extends an9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final cu6 e = new cu6();
    public final tva f;

    public mva(tva tvaVar, Context context) {
        this.f = tvaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(co9 co9Var) {
        if (co9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        cu6 cu6Var = this.e;
        cu6Var.b();
        tva tvaVar = this.f;
        long j = ztc.h(tvaVar.a).n;
        if (tvaVar.T1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            cu6Var.k(dialog.id, dialog);
        }
        if (!ep7.s1(tvaVar.a).H.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) ep7.s1(tvaVar.a).H.get(0);
            arrayList.add(dialog2);
            cu6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = ep7.s1(tvaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !gl3.B(j2)) {
                    if (gl3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        cu6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat M0 = ep7.s1(tvaVar.a).M0(Long.valueOf(-dialog3.id));
                        if (M0 != null && !dg2.r0(M0) && ((!M0.gigagroup || dg2.N(M0)) && (!dg2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            cu6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        zw1 zw1Var = tvaVar.Z1;
        if (zw1Var != null) {
            int i2 = zw1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) y40.g(1, arrayList));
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
    public final void t(defpackage.co9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mva.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        tva tvaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (tvaVar.b2 && tvaVar.i2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new on9(-1, cm.M(f)));
        } else {
            kva kvaVar = new kva(this, context, tvaVar.K0);
            kvaVar.setLayoutParams(new on9(-1, cm.M(100.0f)));
            view = kvaVar;
        }
        return new co9(view);
    }
}

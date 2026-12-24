package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class mpa extends ai9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final kp6 e = new kp6();
    public final tpa f;

    public mpa(tpa tpaVar, Context context) {
        this.f = tpaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        if (cj9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        kp6 kp6Var = this.e;
        kp6Var.b();
        tpa tpaVar = this.f;
        long j = znc.h(tpaVar.a).n;
        if (tpaVar.Q1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            kp6Var.k(dialog.id, dialog);
        }
        if (!pk7.u1(tpaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) pk7.u1(tpaVar.a).E.get(0);
            arrayList.add(dialog2);
            kp6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = pk7.u1(tpaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !qi3.B(j2)) {
                    if (qi3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        kp6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat M0 = pk7.u1(tpaVar.a).M0(Long.valueOf(-dialog3.id));
                        if (M0 != null && !bf2.r0(M0) && ((!M0.gigagroup || bf2.N(M0)) && (!bf2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            kp6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        zv1 zv1Var = tpaVar.W1;
        if (zv1Var != null) {
            int i2 = zv1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) o40.h(1, arrayList));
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
    public final void t(defpackage.cj9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mpa.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        tpa tpaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (tpaVar.Y1 && tpaVar.f2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new oi9(-1, bm.M(f)));
        } else {
            kpa kpaVar = new kpa(this, context, tpaVar.H0);
            kpaVar.setLayoutParams(new oi9(-1, bm.M(100.0f)));
            view = kpaVar;
        }
        return new cj9(view);
    }
}

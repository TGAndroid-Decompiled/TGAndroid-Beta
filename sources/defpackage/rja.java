package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class rja extends kc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final zl6 e = new zl6();
    public final yja f;

    public rja(yja yjaVar, Context context) {
        this.f = yjaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        zl6 zl6Var = this.e;
        zl6Var.b();
        yja yjaVar = this.f;
        long j = xgc.h(yjaVar.a).n;
        if (yjaVar.Q1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            zl6Var.k(dialog.id, dialog);
        }
        if (!yg7.s1(yjaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) yg7.s1(yjaVar.a).E.get(0);
            arrayList.add(dialog2);
            zl6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = yg7.s1(yjaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !uh3.B(j2)) {
                    if (uh3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        zl6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat M0 = yg7.s1(yjaVar.a).M0(Long.valueOf(-dialog3.id));
                        if (M0 != null && !ne2.r0(M0) && ((!M0.gigagroup || ne2.N(M0)) && (!ne2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            zl6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        bw1 bw1Var = yjaVar.W1;
        if (bw1Var != null) {
            int i2 = bw1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) z00.g(1, arrayList));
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
    public final void t(defpackage.od9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rja.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        yja yjaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (yjaVar.Y1 && yjaVar.f2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new ad9(-1, ol.M(f)));
        } else {
            pja pjaVar = new pja(this, context, yjaVar.H0);
            pjaVar.setLayoutParams(new ad9(-1, ol.M(100.0f)));
            view = pjaVar;
        }
        return new od9(view);
    }
}

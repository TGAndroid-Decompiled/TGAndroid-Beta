package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class sja extends lc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final bm6 e = new bm6();
    public final zja f;

    public sja(zja zjaVar, Context context) {
        this.f = zjaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        if (pd9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        bm6 bm6Var = this.e;
        bm6Var.b();
        zja zjaVar = this.f;
        long j = ygc.h(zjaVar.a).n;
        if (zjaVar.Q1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            bm6Var.k(dialog.id, dialog);
        }
        if (!ah7.s1(zjaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) ah7.s1(zjaVar.a).E.get(0);
            arrayList.add(dialog2);
            bm6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = ah7.s1(zjaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !vh3.B(j2)) {
                    if (vh3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        bm6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat M0 = ah7.s1(zjaVar.a).M0(Long.valueOf(-dialog3.id));
                        if (M0 != null && !oe2.r0(M0) && ((!M0.gigagroup || oe2.N(M0)) && (!oe2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            bm6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        cw1 cw1Var = zjaVar.W1;
        if (cw1Var != null) {
            int i2 = cw1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) a10.g(1, arrayList));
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
    public final void t(defpackage.pd9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sja.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        zja zjaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (zjaVar.Y1 && zjaVar.f2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new bd9(-1, pl.M(f)));
        } else {
            qja qjaVar = new qja(this, context, zjaVar.H0);
            qjaVar.setLayoutParams(new bd9(-1, pl.M(100.0f)));
            view = qjaVar;
        }
        return new pd9(view);
    }
}

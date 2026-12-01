package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class bja extends sb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final gl6 e = new gl6();
    public final ija f;

    public bja(ija ijaVar, Context context) {
        this.f = ijaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        if (yc9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        gl6 gl6Var = this.e;
        gl6Var.b();
        ija ijaVar = this.f;
        long j = bgc.h(ijaVar.a).n;
        if (ijaVar.Q1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            gl6Var.k(dialog.id, dialog);
        }
        if (!fg7.s1(ijaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) fg7.s1(ijaVar.a).E.get(0);
            arrayList.add(dialog2);
            gl6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = fg7.s1(ijaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !bh3.B(j2)) {
                    if (bh3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        gl6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat M0 = fg7.s1(ijaVar.a).M0(Long.valueOf(-dialog3.id));
                        if (M0 != null && !ae2.r0(M0) && ((!M0.gigagroup || ae2.N(M0)) && (!ae2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            gl6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        ov1 ov1Var = ijaVar.W1;
        if (ov1Var != null) {
            int i2 = ov1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) m00.g(1, arrayList));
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
    public final void t(defpackage.yc9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bja.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        ija ijaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (ijaVar.Y1 && ijaVar.f2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new kc9(-1, gl.M(f)));
        } else {
            zia ziaVar = new zia(this, context, ijaVar.H0);
            ziaVar.setLayoutParams(new kc9(-1, gl.M(100.0f)));
            view = ziaVar;
        }
        return new yc9(view);
    }
}

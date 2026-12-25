package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cwa extends tn9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final jv6 e = new jv6();
    public final jwa f;

    public cwa(jwa jwaVar, Context context) {
        this.f = jwaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        jv6 jv6Var = this.e;
        jv6Var.b();
        jwa jwaVar = this.f;
        long j = yuc.h(jwaVar.a).n;
        if (jwaVar.T1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            jv6Var.k(dialog.id, dialog);
        }
        if (!cq7.w1(jwaVar.a).H.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) cq7.w1(jwaVar.a).H.get(0);
            arrayList.add(dialog2);
            jv6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = cq7.w1(jwaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !im3.B(j2)) {
                    if (im3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        jv6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat O0 = cq7.w1(jwaVar.a).O0(Long.valueOf(-dialog3.id));
                        if (O0 != null && !fh2.r0(O0) && ((!O0.gigagroup || fh2.N(O0)) && (!fh2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            jv6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        wx1 wx1Var = jwaVar.Z1;
        if (wx1Var != null) {
            int i2 = wx1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) y50.g(1, arrayList));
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
    public final void t(defpackage.vo9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cwa.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        jwa jwaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (jwaVar.b2 && jwaVar.i2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new ho9(-1, cn.M(f)));
        } else {
            awa awaVar = new awa(this, context, jwaVar.K0);
            awaVar.setLayoutParams(new ho9(-1, cn.M(100.0f)));
            view = awaVar;
        }
        return new vo9(view);
    }
}

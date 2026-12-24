package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class cxa extends to9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final mv6 e = new mv6();
    public final jxa f;

    public cxa(jxa jxaVar, Context context) {
        this.f = jxaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        mv6 mv6Var = this.e;
        mv6Var.b();
        jxa jxaVar = this.f;
        long j = hwc.h(jxaVar.a).n;
        if (jxaVar.T1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            mv6Var.k(dialog.id, dialog);
        }
        if (!pq7.v1(jxaVar.a).H.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) pq7.v1(jxaVar.a).H.get(0);
            arrayList.add(dialog2);
            mv6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = pq7.v1(jxaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !km3.B(j2)) {
                    if (km3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        mv6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat N0 = pq7.v1(jxaVar.a).N0(Long.valueOf(-dialog3.id));
                        if (N0 != null && !hh2.r0(N0) && ((!N0.gigagroup || hh2.N(N0)) && (!hh2.T(N0) || N0.creator || (((tL_chatAdminRights = N0.admin_rights) != null && tL_chatAdminRights.post_messages) || N0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            mv6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        yx1 yx1Var = jxaVar.Z1;
        if (yx1Var != null) {
            int i2 = yx1Var.a;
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
    public final void t(defpackage.vp9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cxa.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        jxa jxaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (jxaVar.b2 && jxaVar.i2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new hp9(-1, cn.M(f)));
        } else {
            axa axaVar = new axa(this, context, jxaVar.K0);
            axaVar.setLayoutParams(new hp9(-1, cn.M(100.0f)));
            view = axaVar;
        }
        return new vp9(view);
    }
}

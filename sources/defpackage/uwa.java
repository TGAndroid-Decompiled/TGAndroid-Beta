package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class uwa extends no9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final fv6 e = new fv6();
    public final bxa f;

    public uwa(bxa bxaVar, Context context) {
        this.f = bxaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        if (pp9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        fv6 fv6Var = this.e;
        fv6Var.b();
        bxa bxaVar = this.f;
        long j = mfe.h(bxaVar.a).n;
        if (bxaVar.T1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            fv6Var.k(dialog.id, dialog);
        }
        if (!kq7.w1(bxaVar.a).H.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) kq7.w1(bxaVar.a).H.get(0);
            arrayList.add(dialog2);
            fv6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = kq7.w1(bxaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !dm3.B(j2)) {
                    if (dm3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        fv6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat O0 = kq7.w1(bxaVar.a).O0(Long.valueOf(-dialog3.id));
                        if (O0 != null && !yg2.r0(O0) && ((!O0.gigagroup || yg2.N(O0)) && (!yg2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            fv6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        rx1 rx1Var = bxaVar.Z1;
        if (rx1Var != null) {
            int i2 = rx1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) w50.g(1, arrayList));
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
    public final void t(defpackage.pp9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uwa.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        bxa bxaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (bxaVar.b2 && bxaVar.i2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new bp9(-1, an.M(f)));
        } else {
            swa swaVar = new swa(this, context, bxaVar.K0);
            swaVar.setLayoutParams(new bp9(-1, an.M(100.0f)));
            view = swaVar;
        }
        return new pp9(view);
    }
}

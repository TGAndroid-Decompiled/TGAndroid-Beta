package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ina extends zf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final ro6 e = new ro6();
    public final qna f;

    public ina(qna qnaVar, Context context) {
        this.f = qnaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        if (bh9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        ro6 ro6Var = this.e;
        ro6Var.b();
        qna qnaVar = this.f;
        long j = wkc.h(qnaVar.a).n;
        if (qnaVar.Q1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            ro6Var.k(dialog.id, dialog);
        }
        if (!ij7.s1(qnaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) ij7.s1(qnaVar.a).E.get(0);
            arrayList.add(dialog2);
            ro6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = ij7.s1(qnaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !ri3.B(j2)) {
                    if (ri3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        ro6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat M0 = ij7.s1(qnaVar.a).M0(Long.valueOf(-dialog3.id));
                        if (M0 != null && !bf2.r0(M0) && ((!M0.gigagroup || bf2.N(M0)) && (!bf2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            ro6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        gw1 gw1Var = qnaVar.W1;
        if (gw1Var != null) {
            int i2 = gw1Var.a;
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
    public final void t(defpackage.bh9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ina.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        qna qnaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (qnaVar.Y1 && qnaVar.f2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new ng9(-1, bm.M(f)));
        } else {
            gna gnaVar = new gna(this, context, qnaVar.H0);
            gnaVar.setLayoutParams(new ng9(-1, bm.M(100.0f)));
            view = gnaVar;
        }
        return new bh9(view);
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class fma extends gf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final wn6 e = new wn6();
    public final nma f;

    public fma(nma nmaVar, Context context) {
        this.f = nmaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        wn6 wn6Var = this.e;
        wn6Var.b();
        nma nmaVar = this.f;
        long j = njc.h(nmaVar.a).n;
        if (nmaVar.Q1) {
            TLRPC.Dialog dialog = new TLRPC.Dialog();
            dialog.id = Long.MAX_VALUE;
            arrayList.add(dialog);
            wn6Var.k(dialog.id, dialog);
        }
        if (!xi7.s1(nmaVar.a).E.isEmpty()) {
            TLRPC.Dialog dialog2 = (TLRPC.Dialog) xi7.s1(nmaVar.a).E.get(0);
            arrayList.add(dialog2);
            wn6Var.k(dialog2.id, dialog2);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = xi7.s1(nmaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            TLRPC.Dialog dialog3 = (TLRPC.Dialog) arrayList3.get(i);
            if (dialog3 instanceof TLRPC.TL_dialog) {
                long j2 = dialog3.id;
                if (j2 != j && !gi3.B(j2)) {
                    if (gi3.D(dialog3.id)) {
                        if (dialog3.folder_id == 1) {
                            arrayList2.add(dialog3);
                        } else {
                            arrayList.add(dialog3);
                        }
                        wn6Var.k(dialog3.id, dialog3);
                    } else {
                        TLRPC.Chat M0 = xi7.s1(nmaVar.a).M0(Long.valueOf(-dialog3.id));
                        if (M0 != null && !we2.r0(M0) && ((!M0.gigagroup || we2.N(M0)) && (!we2.T(M0) || M0.creator || (((tL_chatAdminRights = M0.admin_rights) != null && tL_chatAdminRights.post_messages) || M0.megagroup)))) {
                            if (dialog3.folder_id == 1) {
                                arrayList2.add(dialog3);
                            } else {
                                arrayList.add(dialog3);
                            }
                            wn6Var.k(dialog3.id, dialog3);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        kw1 kw1Var = nmaVar.W1;
        if (kw1Var != null) {
            int i2 = kw1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((TLRPC.Dialog) k10.g(1, arrayList));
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
    public final void t(defpackage.ig9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fma.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        nma nmaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (nmaVar.Y1 && nmaVar.f2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new uf9(-1, bm.M(f)));
        } else {
            dma dmaVar = new dma(this, context, nmaVar.H0);
            dmaVar.setLayoutParams(new uf9(-1, bm.M(100.0f)));
            view = dmaVar;
        }
        return new ig9(view);
    }
}

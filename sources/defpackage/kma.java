package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kma extends jf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public final xo6 e = new xo6();
    public final rma f;

    public kma(rma rmaVar, Context context) {
        this.f = rmaVar;
        this.c = context;
        E();
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (kg9Var.f != 1) {
            return true;
        }
        return false;
    }

    public final void E() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        ArrayList arrayList = this.d;
        arrayList.clear();
        xo6 xo6Var = this.e;
        xo6Var.b();
        rma rmaVar = this.f;
        long j = b6f.h(rmaVar.a).n;
        if (rmaVar.T1) {
            ?? tLObject = new TLObject();
            tLObject.id = Long.MAX_VALUE;
            arrayList.add(tLObject);
            xo6Var.k(tLObject.id, tLObject);
        }
        if (!gj7.w1(rmaVar.a).H.isEmpty()) {
            yxb yxbVar = (yxb) gj7.w1(rmaVar.a).H.get(0);
            arrayList.add(yxbVar);
            xo6Var.k(yxbVar.id, yxbVar);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = gj7.w1(rmaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            yxb yxbVar2 = (yxb) arrayList3.get(i);
            if (yxbVar2 instanceof iyb) {
                long j2 = yxbVar2.id;
                if (j2 != j && !fj3.B(j2)) {
                    if (fj3.D(yxbVar2.id)) {
                        if (yxbVar2.folder_id == 1) {
                            arrayList2.add(yxbVar2);
                        } else {
                            arrayList.add(yxbVar2);
                        }
                        xo6Var.k(yxbVar2.id, yxbVar2);
                    } else {
                        tub O0 = gj7.w1(rmaVar.a).O0(Long.valueOf(-yxbVar2.id));
                        if (O0 != null && !pe2.r0(O0) && ((!O0.gigagroup || pe2.N(O0)) && (!pe2.T(O0) || O0.creator || (((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_messages) || O0.megagroup)))) {
                            if (yxbVar2.folder_id == 1) {
                                arrayList2.add(yxbVar2);
                            } else {
                                arrayList.add(yxbVar2);
                            }
                            xo6Var.k(yxbVar2.id, yxbVar2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        yv1 yv1Var = rmaVar.Z1;
        if (yv1Var != null) {
            int i2 = yv1Var.a;
            if (i2 != 1) {
                if (i2 == 2) {
                    while (!arrayList.isEmpty() && arrayList.size() < 80) {
                        arrayList.add((yxb) h50.g(1, arrayList));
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
    public final void t(defpackage.kg9 r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kma.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        float f;
        rma rmaVar = this.f;
        Context context = this.c;
        if (i != 0) {
            view = new View(context);
            if (rmaVar.b2 && rmaVar.i2[1] != null) {
                f = 109.0f;
            } else {
                f = 56.0f;
            }
            view.setLayoutParams(new wf9(-1, nm.M(f)));
        } else {
            ima imaVar = new ima(this, context, rmaVar.K0);
            imaVar.setLayoutParams(new wf9(-1, nm.M(100.0f)));
            view = imaVar;
        }
        return new kg9(view);
    }
}

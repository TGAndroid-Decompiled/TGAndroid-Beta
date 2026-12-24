package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class eq3 extends j76 {
    public vp9 e;
    public boolean f;
    public boolean g;
    public final fq3 h;
    public final gq3 i;

    public eq3(gq3 gq3Var, fq3 fq3Var) {
        this.i = gq3Var;
        this.h = fq3Var;
    }

    @Override
    public final int b(int i, int i2) {
        if (this.g) {
            return 0;
        }
        return super.b(i, i2);
    }

    @Override
    public final long d(RecyclerView recyclerView, int i, float f, float f2) {
        gq3 gq3Var;
        cm3 cm3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (cm3Var = (gq3Var = this.i).c1) != null) {
            cn.h3(new he(cm3Var, (byte) 1), this.h.y.e);
            gq3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.vp9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq3.f(androidx.recyclerview.widget.RecyclerView, vp9):int");
    }

    @Override
    public final float g(float f) {
        return 3500.0f;
    }

    @Override
    public final float h() {
        return 0.45f;
    }

    @Override
    public final float i(float f) {
        return Float.MAX_VALUE;
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vp9 vp9Var, vp9 vp9Var2) {
        char c;
        gq3 gq3Var = this.i;
        ArrayList arrayList = gq3Var.f1;
        View view = vp9Var2.a;
        char c2 = 0;
        if (view instanceof cm3) {
            long dialogId = ((cm3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) gq3Var.getMessagesController().W.f(dialogId);
            if (dialog != null && gq3Var.P3(dialog) && !km3.C(dialogId)) {
                int b = vp9Var.b();
                int b2 = vp9Var2.b();
                fq3 fq3Var = this.h;
                if (fq3Var.a.getItemAnimator() == null) {
                    fq3Var.a.setItemAnimator(fq3Var.y);
                }
                lo3 lo3Var = fq3Var.d;
                gq3 gq3Var2 = lo3Var.V;
                int i = lo3Var.J;
                ArrayList v3 = gq3Var2.v3(i, lo3Var.h, lo3Var.r, false);
                int H = lo3Var.H(b);
                int H2 = lo3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) v3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) v3.get(H2);
                int i2 = lo3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    vp7[] vp7VarArr = pq7.v1(i).Q;
                    if (lo3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = vp7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(v3, H, H2);
                lo3Var.S(null);
                int i5 = gq3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    gq3Var.e1 = true;
                    return true;
                }
                vp7[] vp7VarArr2 = gq3Var.getMessagesController().Q;
                if (gq3Var.i0[0].s == 8) {
                    c2 = 1;
                }
                vp7 vp7Var = vp7VarArr2[c2];
                if (!arrayList.contains(vp7Var)) {
                    arrayList.add(vp7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(vp9 vp9Var, int i) {
        if (vp9Var != null) {
            this.h.a.j1(false);
        }
        this.e = vp9Var;
        if (vp9Var != null) {
            View view = vp9Var.a;
            if (view instanceof cm3) {
                ((cm3) view).w = false;
            }
        }
    }

    @Override
    public final void r(vp9 vp9Var) {
        int i;
        gq3 gq3Var = this.i;
        if (vp9Var != null) {
            cm3 cm3Var = (cm3) vp9Var.a;
            long dialogId = cm3Var.getDialogId();
            boolean C = km3.C(dialogId);
            int i2 = 0;
            fq3 fq3Var = this.h;
            if (C) {
                cq3 cq3Var = fq3Var.a;
                int i3 = cq3.F3;
                cq3Var.K1(false, cm3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) gq3Var.getMessagesController().W.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!gq3Var.getMessagesController().J2(dialogId, false) && gq3Var.b3 == 0) {
                i = ((e) gq3Var).currentAccount;
                if (yxa.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    gq3Var.S2 = i2;
                    gq3Var.S4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (hh2.Y(gq3Var.getMessagesController().N0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                gq3Var.S4(arrayList2, 111, true, false, null);
                return;
            }
            gq3Var.b1 = cm3Var;
            at1 at1Var = new at1(this, dialog, fq3Var.d.b(), vp9Var.b(), (byte) 4);
            gq3Var.c5(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                kb8 kb8Var = gq3Var.a1;
                kb8 kb8Var2 = kb8Var;
                if (kb8Var == null) {
                    cq3 cq3Var2 = fq3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(cn.M(2.0f));
                    obj.c = cq3Var2;
                    gq3Var.a1 = obj;
                    kb8Var2 = obj;
                }
                kb8Var2.d = at1Var;
                kb8Var2.h = 0.0f;
                kb8Var2.g = 0.0f;
                kb8Var2.e = System.currentTimeMillis();
                kb8Var2.c.invalidate();
                return;
            }
            at1Var.run();
            return;
        }
        gq3Var.b1 = null;
    }
}

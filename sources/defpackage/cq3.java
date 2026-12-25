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
public final class cq3 extends g76 {
    public vo9 e;
    public boolean f;
    public boolean g;
    public final dq3 h;
    public final eq3 i;

    public cq3(eq3 eq3Var, dq3 dq3Var) {
        this.i = eq3Var;
        this.h = dq3Var;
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
        eq3 eq3Var;
        am3 am3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (am3Var = (eq3Var = this.i).c1) != null) {
            cn.h3(new he(am3Var, (byte) 1), this.h.y.e);
            eq3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.vo9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cq3.f(androidx.recyclerview.widget.RecyclerView, vo9):int");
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
    public final boolean o(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2) {
        char c;
        eq3 eq3Var = this.i;
        ArrayList arrayList = eq3Var.f1;
        View view = vo9Var2.a;
        char c2 = 0;
        if (view instanceof am3) {
            long dialogId = ((am3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) eq3Var.getMessagesController().W.f(dialogId);
            if (dialog != null && eq3Var.P3(dialog) && !im3.C(dialogId)) {
                int b = vo9Var.b();
                int b2 = vo9Var2.b();
                dq3 dq3Var = this.h;
                if (dq3Var.a.getItemAnimator() == null) {
                    dq3Var.a.setItemAnimator(dq3Var.y);
                }
                jo3 jo3Var = dq3Var.d;
                eq3 eq3Var2 = jo3Var.V;
                int i = jo3Var.J;
                ArrayList v3 = eq3Var2.v3(i, jo3Var.h, jo3Var.r, false);
                int H = jo3Var.H(b);
                int H2 = jo3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) v3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) v3.get(H2);
                int i2 = jo3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    ip7[] ip7VarArr = cq7.w1(i).Q;
                    if (jo3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = ip7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(v3, H, H2);
                jo3Var.S(null);
                int i5 = eq3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    eq3Var.e1 = true;
                    return true;
                }
                ip7[] ip7VarArr2 = eq3Var.getMessagesController().Q;
                if (eq3Var.i0[0].s == 8) {
                    c2 = 1;
                }
                ip7 ip7Var = ip7VarArr2[c2];
                if (!arrayList.contains(ip7Var)) {
                    arrayList.add(ip7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(vo9 vo9Var, int i) {
        if (vo9Var != null) {
            this.h.a.j1(false);
        }
        this.e = vo9Var;
        if (vo9Var != null) {
            View view = vo9Var.a;
            if (view instanceof am3) {
                ((am3) view).w = false;
            }
        }
    }

    @Override
    public final void r(vo9 vo9Var) {
        int i;
        eq3 eq3Var = this.i;
        if (vo9Var != null) {
            am3 am3Var = (am3) vo9Var.a;
            long dialogId = am3Var.getDialogId();
            boolean C = im3.C(dialogId);
            int i2 = 0;
            dq3 dq3Var = this.h;
            if (C) {
                aq3 aq3Var = dq3Var.a;
                int i3 = aq3.F3;
                aq3Var.L1(false, am3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) eq3Var.getMessagesController().W.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!eq3Var.getMessagesController().K2(dialogId, false) && eq3Var.b3 == 0) {
                i = ((e) eq3Var).currentAccount;
                if (xwa.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    eq3Var.S2 = i2;
                    eq3Var.S4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (fh2.Y(eq3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                eq3Var.S4(arrayList2, 111, true, false, null);
                return;
            }
            eq3Var.b1 = am3Var;
            ys1 ys1Var = new ys1(this, dialog, dq3Var.d.b(), vo9Var.b(), (byte) 4);
            eq3Var.c5(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                la8 la8Var = eq3Var.a1;
                la8 la8Var2 = la8Var;
                if (la8Var == null) {
                    aq3 aq3Var2 = dq3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(cn.M(2.0f));
                    obj.c = aq3Var2;
                    eq3Var.a1 = obj;
                    la8Var2 = obj;
                }
                la8Var2.d = ys1Var;
                la8Var2.h = 0.0f;
                la8Var2.g = 0.0f;
                la8Var2.e = System.currentTimeMillis();
                la8Var2.c.invalidate();
                return;
            }
            ys1Var.run();
            return;
        }
        eq3Var.b1 = null;
    }
}

package defpackage;

import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class hl3 extends zx5 {
    public rc9 e;
    public boolean f;
    public boolean g;
    public final il3 h;
    public final jl3 i;

    public hl3(jl3 jl3Var, il3 il3Var) {
        this.i = jl3Var;
        this.h = il3Var;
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
        jl3 jl3Var;
        hh3 hh3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (hh3Var = (jl3Var = this.i).c1) != null) {
            pm.i3(new fe(hh3Var, (byte) 1), this.h.y.e);
            jl3Var.c1 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.rc9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl3.f(androidx.recyclerview.widget.RecyclerView, rc9):int");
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
    public final boolean o(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2) {
        char c;
        jl3 jl3Var = this.i;
        ArrayList arrayList = jl3Var.f1;
        View view = rc9Var2.a;
        char c2 = 0;
        if (view instanceof hh3) {
            long dialogId = ((hh3) view).getDialogId();
            qub qubVar = (qub) jl3Var.getMessagesController().W.f(dialogId);
            if (qubVar != null && jl3Var.P3(qubVar) && !nth.C(dialogId)) {
                int b = rc9Var.b();
                int b2 = rc9Var2.b();
                il3 il3Var = this.h;
                if (il3Var.a.getItemAnimator() == null) {
                    il3Var.a.setItemAnimator(il3Var.y);
                }
                rj3 rj3Var = il3Var.d;
                jl3 jl3Var2 = rj3Var.V;
                int i = rj3Var.J;
                ArrayList v3 = jl3Var2.v3(i, rj3Var.h, rj3Var.r, false);
                int H = rj3Var.H(b);
                int H2 = rj3Var.H(b2);
                qub qubVar2 = (qub) v3.get(H);
                qub qubVar3 = (qub) v3.get(H2);
                int i2 = rj3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = qubVar2.pinnedNum;
                    qubVar2.pinnedNum = qubVar3.pinnedNum;
                    qubVar3.pinnedNum = i3;
                } else {
                    mf7[] mf7VarArr = gg7.w1(i).Q;
                    if (rj3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = mf7VarArr[c].j;
                    int i4 = longSparseIntArray.get(qubVar2.id);
                    longSparseIntArray.put(qubVar2.id, longSparseIntArray.get(qubVar3.id));
                    longSparseIntArray.put(qubVar3.id, i4);
                }
                Collections.swap(v3, H, H2);
                rj3Var.S(null);
                int i5 = jl3Var.i0[0].s;
                if (i5 != 7 && i5 != 8) {
                    jl3Var.e1 = true;
                    return true;
                }
                mf7[] mf7VarArr2 = jl3Var.getMessagesController().Q;
                if (jl3Var.i0[0].s == 8) {
                    c2 = 1;
                }
                mf7 mf7Var = mf7VarArr2[c2];
                if (!arrayList.contains(mf7Var)) {
                    arrayList.add(mf7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(rc9 rc9Var, int i) {
        if (rc9Var != null) {
            this.h.a.j1(false);
        }
        this.e = rc9Var;
        if (rc9Var != null) {
            View view = rc9Var.a;
            if (view instanceof hh3) {
                ((hh3) view).w = false;
            }
        }
    }

    @Override
    public final void r(rc9 rc9Var) {
        int i;
        jl3 jl3Var = this.i;
        if (rc9Var != null) {
            hh3 hh3Var = (hh3) rc9Var.a;
            long dialogId = hh3Var.getDialogId();
            boolean C = nth.C(dialogId);
            int i2 = 0;
            il3 il3Var = this.h;
            if (C) {
                fl3 fl3Var = il3Var.a;
                int i3 = fl3.F3;
                fl3Var.L1(false, hh3Var);
                return;
            }
            qub qubVar = (qub) jl3Var.getMessagesController().W.f(dialogId);
            if (qubVar == null) {
                return;
            }
            if (!jl3Var.getMessagesController().K2(dialogId, false) && jl3Var.b3 == 0) {
                i = ((e) jl3Var).currentAccount;
                if (oia.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (qubVar.unread_count > 0 || qubVar.unread_mark) {
                        i2 = 1;
                    }
                    jl3Var.S2 = i2;
                    jl3Var.S4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (gd2.Y(jl3Var.getMessagesController().O0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                jl3Var.S4(arrayList2, 111, true, false, null);
                return;
            }
            jl3Var.b1 = hh3Var;
            rq1 rq1Var = new rq1(this, qubVar, il3Var.d.b(), rc9Var.b(), (byte) 4);
            jl3Var.c5(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                w08 w08Var = jl3Var.a1;
                w08 w08Var2 = w08Var;
                if (w08Var == null) {
                    fl3 fl3Var2 = il3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(pm.M(2.0f));
                    obj.c = fl3Var2;
                    jl3Var.a1 = obj;
                    w08Var2 = obj;
                }
                w08Var2.d = rq1Var;
                w08Var2.h = 0.0f;
                w08Var2.g = 0.0f;
                w08Var2.e = System.currentTimeMillis();
                w08Var2.c.invalidate();
                return;
            }
            rq1Var.run();
            return;
        }
        jl3Var.b1 = null;
    }
}

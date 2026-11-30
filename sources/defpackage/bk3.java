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
public final class bk3 extends jv5 {
    public na9 e;
    public boolean f;
    public boolean g;
    public final ck3 h;
    public final dk3 i;

    public bk3(dk3 dk3Var, ck3 ck3Var) {
        this.i = dk3Var;
        this.h = ck3Var;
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
        dk3 dk3Var;
        xf3 xf3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (xf3Var = (dk3Var = this.i).Z0) != null) {
            gl.e3(new uc(xf3Var, (byte) 1), this.h.y.e);
            dk3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.na9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk3.f(androidx.recyclerview.widget.RecyclerView, na9):int");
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
    public final boolean o(RecyclerView recyclerView, na9 na9Var, na9 na9Var2) {
        char c;
        dk3 dk3Var = this.i;
        ArrayList arrayList = dk3Var.c1;
        View view = na9Var2.a;
        char c2 = 0;
        if (view instanceof xf3) {
            long dialogId = ((xf3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) dk3Var.getMessagesController().R.f(dialogId);
            if (dialog != null && dk3Var.G3(dialog) && !fg3.C(dialogId)) {
                int b = na9Var.b();
                int b2 = na9Var2.b();
                ck3 ck3Var = this.h;
                if (ck3Var.a.getItemAnimator() == null) {
                    ck3Var.a.setItemAnimator(ck3Var.y);
                }
                hi3 hi3Var = ck3Var.d;
                dk3 dk3Var2 = hi3Var.S;
                int i = hi3Var.G;
                ArrayList n3 = dk3Var2.n3(i, hi3Var.h, hi3Var.r, false);
                int H = hi3Var.H(b);
                int H2 = hi3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) n3.get(H2);
                int i2 = hi3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    id7[] id7VarArr = ce7.s1(i).N;
                    if (hi3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = id7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(n3, H, H2);
                hi3Var.S(null);
                int i5 = dk3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    dk3Var.b1 = true;
                    return true;
                }
                id7[] id7VarArr2 = dk3Var.getMessagesController().N;
                if (dk3Var.f0[0].s == 8) {
                    c2 = 1;
                }
                id7 id7Var = id7VarArr2[c2];
                if (!arrayList.contains(id7Var)) {
                    arrayList.add(id7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(na9 na9Var, int i) {
        if (na9Var != null) {
            this.h.a.h1(false);
        }
        this.e = na9Var;
        if (na9Var != null) {
            View view = na9Var.a;
            if (view instanceof xf3) {
                ((xf3) view).x = false;
            }
        }
    }

    @Override
    public final void r(na9 na9Var) {
        int i;
        dk3 dk3Var = this.i;
        if (na9Var != null) {
            xf3 xf3Var = (xf3) na9Var.a;
            long dialogId = xf3Var.getDialogId();
            boolean C = fg3.C(dialogId);
            int i2 = 0;
            ck3 ck3Var = this.h;
            if (C) {
                zj3 zj3Var = ck3Var.a;
                int i3 = zj3.C3;
                zj3Var.F1(false, xf3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) dk3Var.getMessagesController().R.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!dk3Var.getMessagesController().G2(dialogId, false) && dk3Var.Y2 == 0) {
                i = ((e) dk3Var).currentAccount;
                if (kha.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    dk3Var.P2 = i2;
                    dk3Var.J4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (fd2.Y(dk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                dk3Var.J4(arrayList2, 111, true, false, null);
                return;
            }
            dk3Var.Y0 = xf3Var;
            cq1 cq1Var = new cq1(this, dialog, ck3Var.d.b(), na9Var.b(), (byte) 4);
            dk3Var.T4(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                ow7 ow7Var = dk3Var.X0;
                ow7 ow7Var2 = ow7Var;
                if (ow7Var == null) {
                    zj3 zj3Var2 = ck3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(gl.M(2.0f));
                    obj.c = zj3Var2;
                    dk3Var.X0 = obj;
                    ow7Var2 = obj;
                }
                ow7Var2.d = cq1Var;
                ow7Var2.h = 0.0f;
                ow7Var2.g = 0.0f;
                ow7Var2.e = System.currentTimeMillis();
                ow7Var2.c.invalidate();
                return;
            }
            cq1Var.run();
            return;
        }
        dk3Var.Y0 = null;
    }
}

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
public final class ek3 extends mw5 {
    public ub9 e;
    public boolean f;
    public boolean g;
    public final fk3 h;
    public final gk3 i;

    public ek3(gk3 gk3Var, fk3 fk3Var) {
        this.i = gk3Var;
        this.h = fk3Var;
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
        gk3 gk3Var;
        ag3 ag3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (ag3Var = (gk3Var = this.i).Z0) != null) {
            hl.e3(new vc(ag3Var, (byte) 1), this.h.y.e);
            gk3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.ub9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek3.f(androidx.recyclerview.widget.RecyclerView, ub9):int");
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
    public final boolean o(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2) {
        char c;
        gk3 gk3Var = this.i;
        ArrayList arrayList = gk3Var.c1;
        View view = ub9Var2.a;
        char c2 = 0;
        if (view instanceof ag3) {
            long dialogId = ((ag3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) gk3Var.getMessagesController().R.f(dialogId);
            if (dialog != null && gk3Var.G3(dialog) && !ig3.C(dialogId)) {
                int b = ub9Var.b();
                int b2 = ub9Var2.b();
                fk3 fk3Var = this.h;
                if (fk3Var.a.getItemAnimator() == null) {
                    fk3Var.a.setItemAnimator(fk3Var.y);
                }
                ki3 ki3Var = fk3Var.d;
                gk3 gk3Var2 = ki3Var.S;
                int i = ki3Var.G;
                ArrayList n3 = gk3Var2.n3(i, ki3Var.h, ki3Var.r, false);
                int H = ki3Var.H(b);
                int H2 = ki3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) n3.get(H2);
                int i2 = ki3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    ke7[] ke7VarArr = ef7.s1(i).N;
                    if (ki3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = ke7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(n3, H, H2);
                ki3Var.S(null);
                int i5 = gk3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    gk3Var.b1 = true;
                    return true;
                }
                ke7[] ke7VarArr2 = gk3Var.getMessagesController().N;
                if (gk3Var.f0[0].s == 8) {
                    c2 = 1;
                }
                ke7 ke7Var = ke7VarArr2[c2];
                if (!arrayList.contains(ke7Var)) {
                    arrayList.add(ke7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(ub9 ub9Var, int i) {
        if (ub9Var != null) {
            this.h.a.h1(false);
        }
        this.e = ub9Var;
        if (ub9Var != null) {
            View view = ub9Var.a;
            if (view instanceof ag3) {
                ((ag3) view).x = false;
            }
        }
    }

    @Override
    public final void r(ub9 ub9Var) {
        int i;
        gk3 gk3Var = this.i;
        if (ub9Var != null) {
            ag3 ag3Var = (ag3) ub9Var.a;
            long dialogId = ag3Var.getDialogId();
            boolean C = ig3.C(dialogId);
            int i2 = 0;
            fk3 fk3Var = this.h;
            if (C) {
                ck3 ck3Var = fk3Var.a;
                int i3 = ck3.C3;
                ck3Var.F1(false, ag3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) gk3Var.getMessagesController().R.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!gk3Var.getMessagesController().G2(dialogId, false) && gk3Var.Y2 == 0) {
                i = ((e) gk3Var).currentAccount;
                if (qia.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    gk3Var.P2 = i2;
                    gk3Var.J4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (gd2.Y(gk3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                gk3Var.J4(arrayList2, 111, true, false, null);
                return;
            }
            gk3Var.Y0 = ag3Var;
            cq1 cq1Var = new cq1(this, dialog, fk3Var.d.b(), ub9Var.b(), (byte) 4);
            gk3Var.T4(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                vx7 vx7Var = gk3Var.X0;
                vx7 vx7Var2 = vx7Var;
                if (vx7Var == null) {
                    ck3 ck3Var2 = fk3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(hl.M(2.0f));
                    obj.c = ck3Var2;
                    gk3Var.X0 = obj;
                    vx7Var2 = obj;
                }
                vx7Var2.d = cq1Var;
                vx7Var2.h = 0.0f;
                vx7Var2.g = 0.0f;
                vx7Var2.e = System.currentTimeMillis();
                vx7Var2.c.invalidate();
                return;
            }
            cq1Var.run();
            return;
        }
        gk3Var.Y0 = null;
    }
}

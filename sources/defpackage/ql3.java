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
public final class ql3 extends gy5 {
    public pd9 e;
    public boolean f;
    public boolean g;
    public final rl3 h;
    public final sl3 i;

    public ql3(sl3 sl3Var, rl3 rl3Var) {
        this.i = sl3Var;
        this.h = rl3Var;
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
        sl3 sl3Var;
        nh3 nh3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (nh3Var = (sl3Var = this.i).Z0) != null) {
            pl.f3(new dd(nh3Var, (byte) 1), this.h.y.e);
            sl3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.pd9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ql3.f(androidx.recyclerview.widget.RecyclerView, pd9):int");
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
    public final boolean o(RecyclerView recyclerView, pd9 pd9Var, pd9 pd9Var2) {
        char c;
        sl3 sl3Var = this.i;
        ArrayList arrayList = sl3Var.c1;
        View view = pd9Var2.a;
        char c2 = 0;
        if (view instanceof nh3) {
            long dialogId = ((nh3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) sl3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && sl3Var.H3(dialog) && !vh3.C(dialogId)) {
                int b = pd9Var.b();
                int b2 = pd9Var2.b();
                rl3 rl3Var = this.h;
                if (rl3Var.a.getItemAnimator() == null) {
                    rl3Var.a.setItemAnimator(rl3Var.y);
                }
                xj3 xj3Var = rl3Var.d;
                sl3 sl3Var2 = xj3Var.S;
                int i = xj3Var.G;
                ArrayList o3 = sl3Var2.o3(i, xj3Var.h, xj3Var.r, false);
                int H = xj3Var.H(b);
                int H2 = xj3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = xj3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    gg7[] gg7VarArr = ah7.s1(i).N;
                    if (xj3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = gg7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(o3, H, H2);
                xj3Var.S(null);
                int i5 = sl3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    sl3Var.b1 = true;
                    return true;
                }
                gg7[] gg7VarArr2 = sl3Var.getMessagesController().N;
                if (sl3Var.f0[0].s == 8) {
                    c2 = 1;
                }
                gg7 gg7Var = gg7VarArr2[c2];
                if (!arrayList.contains(gg7Var)) {
                    arrayList.add(gg7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(pd9 pd9Var, int i) {
        if (pd9Var != null) {
            this.h.a.i1(false);
        }
        this.e = pd9Var;
        if (pd9Var != null) {
            View view = pd9Var.a;
            if (view instanceof nh3) {
                ((nh3) view).x = false;
            }
        }
    }

    @Override
    public final void r(pd9 pd9Var) {
        int i;
        sl3 sl3Var = this.i;
        if (pd9Var != null) {
            nh3 nh3Var = (nh3) pd9Var.a;
            long dialogId = nh3Var.getDialogId();
            boolean C = vh3.C(dialogId);
            int i2 = 0;
            rl3 rl3Var = this.h;
            if (C) {
                ol3 ol3Var = rl3Var.a;
                int i3 = ol3.C3;
                ol3Var.J1(false, nh3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) sl3Var.getMessagesController().T.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!sl3Var.getMessagesController().G2(dialogId, false) && sl3Var.Y2 == 0) {
                i = ((e) sl3Var).currentAccount;
                if (mka.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    sl3Var.P2 = i2;
                    sl3Var.K4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (oe2.Y(sl3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                sl3Var.K4(arrayList2, 111, true, false, null);
                return;
            }
            sl3Var.Y0 = nh3Var;
            cr1 cr1Var = new cr1(this, dialog, rl3Var.d.b(), pd9Var.b(), (byte) 4);
            sl3Var.U4(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                qz7 qz7Var = sl3Var.X0;
                qz7 qz7Var2 = qz7Var;
                if (qz7Var == null) {
                    ol3 ol3Var2 = rl3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(pl.M(2.0f));
                    obj.c = ol3Var2;
                    sl3Var.X0 = obj;
                    qz7Var2 = obj;
                }
                qz7Var2.d = cr1Var;
                qz7Var2.h = 0.0f;
                qz7Var2.g = 0.0f;
                qz7Var2.e = System.currentTimeMillis();
                qz7Var2.c.invalidate();
                return;
            }
            cr1Var.run();
            return;
        }
        sl3Var.Y0 = null;
    }
}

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
public final class pl3 extends ey5 {
    public od9 e;
    public boolean f;
    public boolean g;
    public final ql3 h;
    public final rl3 i;

    public pl3(rl3 rl3Var, ql3 ql3Var) {
        this.i = rl3Var;
        this.h = ql3Var;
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
        rl3 rl3Var;
        mh3 mh3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (mh3Var = (rl3Var = this.i).Z0) != null) {
            ol.e3(new cd(mh3Var, (byte) 1), this.h.y.e);
            rl3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.od9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pl3.f(androidx.recyclerview.widget.RecyclerView, od9):int");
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
    public final boolean o(RecyclerView recyclerView, od9 od9Var, od9 od9Var2) {
        char c;
        rl3 rl3Var = this.i;
        ArrayList arrayList = rl3Var.c1;
        View view = od9Var2.a;
        char c2 = 0;
        if (view instanceof mh3) {
            long dialogId = ((mh3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) rl3Var.getMessagesController().R.f(dialogId);
            if (dialog != null && rl3Var.H3(dialog) && !uh3.C(dialogId)) {
                int b = od9Var.b();
                int b2 = od9Var2.b();
                ql3 ql3Var = this.h;
                if (ql3Var.a.getItemAnimator() == null) {
                    ql3Var.a.setItemAnimator(ql3Var.y);
                }
                wj3 wj3Var = ql3Var.d;
                rl3 rl3Var2 = wj3Var.S;
                int i = wj3Var.G;
                ArrayList o3 = rl3Var2.o3(i, wj3Var.h, wj3Var.r, false);
                int H = wj3Var.H(b);
                int H2 = wj3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = wj3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    eg7[] eg7VarArr = yg7.s1(i).N;
                    if (wj3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = eg7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(o3, H, H2);
                wj3Var.S(null);
                int i5 = rl3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    rl3Var.b1 = true;
                    return true;
                }
                eg7[] eg7VarArr2 = rl3Var.getMessagesController().N;
                if (rl3Var.f0[0].s == 8) {
                    c2 = 1;
                }
                eg7 eg7Var = eg7VarArr2[c2];
                if (!arrayList.contains(eg7Var)) {
                    arrayList.add(eg7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(od9 od9Var, int i) {
        if (od9Var != null) {
            this.h.a.i1(false);
        }
        this.e = od9Var;
        if (od9Var != null) {
            View view = od9Var.a;
            if (view instanceof mh3) {
                ((mh3) view).x = false;
            }
        }
    }

    @Override
    public final void r(od9 od9Var) {
        int i;
        rl3 rl3Var = this.i;
        if (od9Var != null) {
            mh3 mh3Var = (mh3) od9Var.a;
            long dialogId = mh3Var.getDialogId();
            boolean C = uh3.C(dialogId);
            int i2 = 0;
            ql3 ql3Var = this.h;
            if (C) {
                nl3 nl3Var = ql3Var.a;
                int i3 = nl3.C3;
                nl3Var.J1(false, mh3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) rl3Var.getMessagesController().R.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!rl3Var.getMessagesController().F2(dialogId, false) && rl3Var.Y2 == 0) {
                i = ((e) rl3Var).currentAccount;
                if (lka.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    rl3Var.P2 = i2;
                    rl3Var.K4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (ne2.Y(rl3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                rl3Var.K4(arrayList2, 111, true, false, null);
                return;
            }
            rl3Var.Y0 = mh3Var;
            br1 br1Var = new br1(this, dialog, ql3Var.d.b(), od9Var.b(), (byte) 4);
            rl3Var.U4(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                pz7 pz7Var = rl3Var.X0;
                pz7 pz7Var2 = pz7Var;
                if (pz7Var == null) {
                    nl3 nl3Var2 = ql3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(ol.M(2.0f));
                    obj.c = nl3Var2;
                    rl3Var.X0 = obj;
                    pz7Var2 = obj;
                }
                pz7Var2.d = br1Var;
                pz7Var2.h = 0.0f;
                pz7Var2.g = 0.0f;
                pz7Var2.e = System.currentTimeMillis();
                pz7Var2.c.invalidate();
                return;
            }
            br1Var.run();
            return;
        }
        rl3Var.Y0 = null;
    }
}

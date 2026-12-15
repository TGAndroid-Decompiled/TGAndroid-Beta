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
public final class mm3 extends y06 {
    public hh9 e;
    public boolean f;
    public boolean g;
    public final nm3 h;
    public final om3 i;

    public mm3(om3 om3Var, nm3 nm3Var) {
        this.i = om3Var;
        this.h = nm3Var;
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
        om3 om3Var;
        ki3 ki3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (ki3Var = (om3Var = this.i).Z0) != null) {
            bm.g3(new gd(ki3Var, (byte) 1), this.h.y.e);
            om3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.hh9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm3.f(androidx.recyclerview.widget.RecyclerView, hh9):int");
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
    public final boolean o(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2) {
        char c;
        om3 om3Var = this.i;
        ArrayList arrayList = om3Var.c1;
        View view = hh9Var2.a;
        char c2 = 0;
        if (view instanceof ki3) {
            long dialogId = ((ki3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && om3Var.I3(dialog) && !si3.C(dialogId)) {
                int b = hh9Var.b();
                int b2 = hh9Var2.b();
                nm3 nm3Var = this.h;
                if (nm3Var.a.getItemAnimator() == null) {
                    nm3Var.a.setItemAnimator(nm3Var.y);
                }
                tk3 tk3Var = nm3Var.d;
                om3 om3Var2 = tk3Var.S;
                int i = tk3Var.G;
                ArrayList o3 = om3Var2.o3(i, tk3Var.h, tk3Var.r, false);
                int H = tk3Var.H(b);
                int H2 = tk3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = tk3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    ti7[] ti7VarArr = oj7.s1(i).N;
                    if (tk3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = ti7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(o3, H, H2);
                tk3Var.S(null);
                int i5 = om3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    om3Var.b1 = true;
                    return true;
                }
                ti7[] ti7VarArr2 = om3Var.getMessagesController().N;
                if (om3Var.f0[0].s == 8) {
                    c2 = 1;
                }
                ti7 ti7Var = ti7VarArr2[c2];
                if (!arrayList.contains(ti7Var)) {
                    arrayList.add(ti7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(hh9 hh9Var, int i) {
        if (hh9Var != null) {
            this.h.a.i1(false);
        }
        this.e = hh9Var;
        if (hh9Var != null) {
            View view = hh9Var.a;
            if (view instanceof ki3) {
                ((ki3) view).w = false;
            }
        }
    }

    @Override
    public final void r(hh9 hh9Var) {
        int i;
        om3 om3Var = this.i;
        if (hh9Var != null) {
            ki3 ki3Var = (ki3) hh9Var.a;
            long dialogId = ki3Var.getDialogId();
            boolean C = si3.C(dialogId);
            int i2 = 0;
            nm3 nm3Var = this.h;
            if (C) {
                km3 km3Var = nm3Var.a;
                int i3 = km3.D3;
                km3Var.J1(false, ki3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!om3Var.getMessagesController().G2(dialogId, false) && om3Var.Y2 == 0) {
                i = ((e) om3Var).currentAccount;
                if (joa.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    om3Var.P2 = i2;
                    om3Var.L4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (bf2.Y(om3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                om3Var.L4(arrayList2, 111, true, false, null);
                return;
            }
            om3Var.Y0 = ki3Var;
            ir1 ir1Var = new ir1(this, dialog, nm3Var.d.b(), hh9Var.b(), (byte) 4);
            om3Var.V4(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                i38 i38Var = om3Var.X0;
                i38 i38Var2 = i38Var;
                if (i38Var == null) {
                    km3 km3Var2 = nm3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(bm.M(2.0f));
                    obj.c = km3Var2;
                    om3Var.X0 = obj;
                    i38Var2 = obj;
                }
                i38Var2.d = ir1Var;
                i38Var2.h = 0.0f;
                i38Var2.g = 0.0f;
                i38Var2.e = System.currentTimeMillis();
                i38Var2.c.invalidate();
                return;
            }
            ir1Var.run();
            return;
        }
        om3Var.Y0 = null;
    }
}

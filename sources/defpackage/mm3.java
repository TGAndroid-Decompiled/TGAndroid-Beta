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
public final class mm3 extends j16 {
    public cj9 e;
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
        ii3 ii3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (ii3Var = (om3Var = this.i).Z0) != null) {
            bm.h3(new gd(ii3Var, (byte) 1), this.h.y.e);
            om3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.cj9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm3.f(androidx.recyclerview.widget.RecyclerView, cj9):int");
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
    public final boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2) {
        char c;
        om3 om3Var = this.i;
        ArrayList arrayList = om3Var.c1;
        View view = cj9Var2.a;
        char c2 = 0;
        if (view instanceof ii3) {
            long dialogId = ((ii3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && om3Var.I3(dialog) && !qi3.C(dialogId)) {
                int b = cj9Var.b();
                int b2 = cj9Var2.b();
                nm3 nm3Var = this.h;
                if (nm3Var.a.getItemAnimator() == null) {
                    nm3Var.a.setItemAnimator(nm3Var.y);
                }
                sk3 sk3Var = nm3Var.d;
                om3 om3Var2 = sk3Var.S;
                int i = sk3Var.G;
                ArrayList o3 = om3Var2.o3(i, sk3Var.h, sk3Var.r, false);
                int H = sk3Var.H(b);
                int H2 = sk3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) o3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) o3.get(H2);
                int i2 = sk3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    vj7[] vj7VarArr = pk7.u1(i).N;
                    if (sk3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = vj7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(o3, H, H2);
                sk3Var.S(null);
                int i5 = om3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    om3Var.b1 = true;
                    return true;
                }
                vj7[] vj7VarArr2 = om3Var.getMessagesController().N;
                if (om3Var.f0[0].s == 8) {
                    c2 = 1;
                }
                vj7 vj7Var = vj7VarArr2[c2];
                if (!arrayList.contains(vj7Var)) {
                    arrayList.add(vj7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(cj9 cj9Var, int i) {
        if (cj9Var != null) {
            this.h.a.j1(false);
        }
        this.e = cj9Var;
        if (cj9Var != null) {
            View view = cj9Var.a;
            if (view instanceof ii3) {
                ((ii3) view).w = false;
            }
        }
    }

    @Override
    public final void r(cj9 cj9Var) {
        int i;
        om3 om3Var = this.i;
        if (cj9Var != null) {
            ii3 ii3Var = (ii3) cj9Var.a;
            long dialogId = ii3Var.getDialogId();
            boolean C = qi3.C(dialogId);
            int i2 = 0;
            nm3 nm3Var = this.h;
            if (C) {
                km3 km3Var = nm3Var.a;
                int i3 = km3.C3;
                km3Var.K1(false, ii3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var.getMessagesController().T.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!om3Var.getMessagesController().H2(dialogId, false) && om3Var.Y2 == 0) {
                i = ((e) om3Var).currentAccount;
                if (hqa.m(i) == 1) {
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
            om3Var.Y0 = ii3Var;
            cr1 cr1Var = new cr1(this, dialog, nm3Var.d.b(), cj9Var.b(), (byte) 4);
            om3Var.V4(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                w48 w48Var = om3Var.X0;
                w48 w48Var2 = w48Var;
                if (w48Var == null) {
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
                    w48Var2 = obj;
                }
                w48Var2.d = cr1Var;
                w48Var2.h = 0.0f;
                w48Var2.g = 0.0f;
                w48Var2.e = System.currentTimeMillis();
                w48Var2.c.invalidate();
                return;
            }
            cr1Var.run();
            return;
        }
        om3Var.Y0 = null;
    }
}

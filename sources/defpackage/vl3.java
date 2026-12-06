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
public final class vl3 extends vy5 {
    public ef9 e;
    public boolean f;
    public boolean g;
    public final wl3 h;
    public final xl3 i;

    public vl3(xl3 xl3Var, wl3 wl3Var) {
        this.i = xl3Var;
        this.h = wl3Var;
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
        xl3 xl3Var;
        sh3 sh3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (sh3Var = (xl3Var = this.i).Z0) != null) {
            ul.f3(new gd(sh3Var, (byte) 1), this.h.y.e);
            xl3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.ef9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl3.f(androidx.recyclerview.widget.RecyclerView, ef9):int");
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
    public final boolean o(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2) {
        char c;
        xl3 xl3Var = this.i;
        ArrayList arrayList = xl3Var.c1;
        View view = ef9Var2.a;
        char c2 = 0;
        if (view instanceof sh3) {
            long dialogId = ((sh3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) xl3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && xl3Var.H3(dialog) && !ai3.C(dialogId)) {
                int b = ef9Var.b();
                int b2 = ef9Var2.b();
                wl3 wl3Var = this.h;
                if (wl3Var.a.getItemAnimator() == null) {
                    wl3Var.a.setItemAnimator(wl3Var.y);
                }
                ck3 ck3Var = wl3Var.d;
                xl3 xl3Var2 = ck3Var.S;
                int i = ck3Var.G;
                ArrayList n3 = xl3Var2.n3(i, ck3Var.h, ck3Var.r, false);
                int H = ck3Var.H(b);
                int H2 = ck3Var.H(b2);
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) n3.get(H);
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) n3.get(H2);
                int i2 = ck3Var.h;
                if (i2 != 7 && i2 != 8) {
                    int i3 = dialog2.pinnedNum;
                    dialog2.pinnedNum = dialog3.pinnedNum;
                    dialog3.pinnedNum = i3;
                } else {
                    wg7[] wg7VarArr = qh7.s1(i).N;
                    if (ck3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = wg7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(n3, H, H2);
                ck3Var.S(null);
                int i5 = xl3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    xl3Var.b1 = true;
                    return true;
                }
                wg7[] wg7VarArr2 = xl3Var.getMessagesController().N;
                if (xl3Var.f0[0].s == 8) {
                    c2 = 1;
                }
                wg7 wg7Var = wg7VarArr2[c2];
                if (!arrayList.contains(wg7Var)) {
                    arrayList.add(wg7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(ef9 ef9Var, int i) {
        if (ef9Var != null) {
            this.h.a.i1(false);
        }
        this.e = ef9Var;
        if (ef9Var != null) {
            View view = ef9Var.a;
            if (view instanceof sh3) {
                ((sh3) view).w = false;
            }
        }
    }

    @Override
    public final void r(ef9 ef9Var) {
        int i;
        xl3 xl3Var = this.i;
        if (ef9Var != null) {
            sh3 sh3Var = (sh3) ef9Var.a;
            long dialogId = sh3Var.getDialogId();
            boolean C = ai3.C(dialogId);
            int i2 = 0;
            wl3 wl3Var = this.h;
            if (C) {
                tl3 tl3Var = wl3Var.a;
                int i3 = tl3.D3;
                tl3Var.J1(false, sh3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) xl3Var.getMessagesController().T.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!xl3Var.getMessagesController().G2(dialogId, false) && xl3Var.Y2 == 0) {
                i = ((e) xl3Var).currentAccount;
                if (fma.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    xl3Var.P2 = i2;
                    xl3Var.K4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (se2.Y(xl3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                xl3Var.K4(arrayList2, 111, true, false, null);
                return;
            }
            xl3Var.Y0 = sh3Var;
            hr1 hr1Var = new hr1(this, dialog, wl3Var.d.b(), ef9Var.b(), (byte) 4);
            xl3Var.U4(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                e18 e18Var = xl3Var.X0;
                e18 e18Var2 = e18Var;
                if (e18Var == null) {
                    tl3 tl3Var2 = wl3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(ul.M(2.0f));
                    obj.c = tl3Var2;
                    xl3Var.X0 = obj;
                    e18Var2 = obj;
                }
                e18Var2.d = hr1Var;
                e18Var2.h = 0.0f;
                e18Var2.g = 0.0f;
                e18Var2.e = System.currentTimeMillis();
                e18Var2.c.invalidate();
                return;
            }
            hr1Var.run();
            return;
        }
        xl3Var.Y0 = null;
    }
}

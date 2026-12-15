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
public final class lm3 extends t06 {
    public bh9 e;
    public boolean f;
    public boolean g;
    public final mm3 h;
    public final nm3 i;

    public lm3(nm3 nm3Var, mm3 mm3Var) {
        this.i = nm3Var;
        this.h = mm3Var;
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
        nm3 nm3Var;
        ji3 ji3Var;
        if (i == 4) {
            return 200L;
        }
        if (i == 8 && (ji3Var = (nm3Var = this.i).Z0) != null) {
            bm.g3(new gd(ji3Var, (byte) 1), this.h.y.e);
            nm3Var.Z0 = null;
        }
        return super.d(recyclerView, i, f, f2);
    }

    @Override
    public final int f(androidx.recyclerview.widget.RecyclerView r13, defpackage.bh9 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm3.f(androidx.recyclerview.widget.RecyclerView, bh9):int");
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
    public final boolean o(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2) {
        char c;
        nm3 nm3Var = this.i;
        ArrayList arrayList = nm3Var.c1;
        View view = bh9Var2.a;
        char c2 = 0;
        if (view instanceof ji3) {
            long dialogId = ((ji3) view).getDialogId();
            TLRPC.Dialog dialog = (TLRPC.Dialog) nm3Var.getMessagesController().T.f(dialogId);
            if (dialog != null && nm3Var.I3(dialog) && !ri3.C(dialogId)) {
                int b = bh9Var.b();
                int b2 = bh9Var2.b();
                mm3 mm3Var = this.h;
                if (mm3Var.a.getItemAnimator() == null) {
                    mm3Var.a.setItemAnimator(mm3Var.y);
                }
                sk3 sk3Var = mm3Var.d;
                nm3 nm3Var2 = sk3Var.S;
                int i = sk3Var.G;
                ArrayList o3 = nm3Var2.o3(i, sk3Var.h, sk3Var.r, false);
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
                    ni7[] ni7VarArr = ij7.s1(i).N;
                    if (sk3Var.h == 8) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    LongSparseIntArray longSparseIntArray = ni7VarArr[c].j;
                    int i4 = longSparseIntArray.get(dialog2.id);
                    longSparseIntArray.put(dialog2.id, longSparseIntArray.get(dialog3.id));
                    longSparseIntArray.put(dialog3.id, i4);
                }
                Collections.swap(o3, H, H2);
                sk3Var.S(null);
                int i5 = nm3Var.f0[0].s;
                if (i5 != 7 && i5 != 8) {
                    nm3Var.b1 = true;
                    return true;
                }
                ni7[] ni7VarArr2 = nm3Var.getMessagesController().N;
                if (nm3Var.f0[0].s == 8) {
                    c2 = 1;
                }
                ni7 ni7Var = ni7VarArr2[c2];
                if (!arrayList.contains(ni7Var)) {
                    arrayList.add(ni7Var);
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(bh9 bh9Var, int i) {
        if (bh9Var != null) {
            this.h.a.i1(false);
        }
        this.e = bh9Var;
        if (bh9Var != null) {
            View view = bh9Var.a;
            if (view instanceof ji3) {
                ((ji3) view).w = false;
            }
        }
    }

    @Override
    public final void r(bh9 bh9Var) {
        int i;
        nm3 nm3Var = this.i;
        if (bh9Var != null) {
            ji3 ji3Var = (ji3) bh9Var.a;
            long dialogId = ji3Var.getDialogId();
            boolean C = ri3.C(dialogId);
            int i2 = 0;
            mm3 mm3Var = this.h;
            if (C) {
                jm3 jm3Var = mm3Var.a;
                int i3 = jm3.D3;
                jm3Var.J1(false, ji3Var);
                return;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) nm3Var.getMessagesController().T.f(dialogId);
            if (dialog == null) {
                return;
            }
            if (!nm3Var.getMessagesController().G2(dialogId, false) && nm3Var.Y2 == 0) {
                i = ((e) nm3Var).currentAccount;
                if (doa.m(i) == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(dialogId));
                    if (dialog.unread_count > 0 || dialog.unread_mark) {
                        i2 = 1;
                    }
                    nm3Var.P2 = i2;
                    nm3Var.L4(arrayList, 101, true, false, null);
                    return;
                }
            }
            if (bf2.Y(nm3Var.getMessagesController().M0(Long.valueOf(-dialogId)))) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(dialogId));
                nm3Var.L4(arrayList2, 111, true, false, null);
                return;
            }
            nm3Var.Y0 = ji3Var;
            ir1 ir1Var = new ir1(this, dialog, mm3Var.d.b(), bh9Var.b(), (byte) 4);
            nm3Var.V4(true, true);
            if (Utilities.b.nextInt(1000) == 1) {
                a38 a38Var = nm3Var.X0;
                a38 a38Var2 = a38Var;
                if (a38Var == null) {
                    jm3 jm3Var2 = mm3Var.a;
                    ?? obj = new Object();
                    obj.a = new Paint(1);
                    Paint paint = new Paint(1);
                    obj.b = paint;
                    obj.e = 0L;
                    obj.f = new RectF();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(bm.M(2.0f));
                    obj.c = jm3Var2;
                    nm3Var.X0 = obj;
                    a38Var2 = obj;
                }
                a38Var2.d = ir1Var;
                a38Var2.h = 0.0f;
                a38Var2.g = 0.0f;
                a38Var2.e = System.currentTimeMillis();
                a38Var2.c.invalidate();
                return;
            }
            ir1Var.run();
            return;
        }
        nm3Var.Y0 = null;
    }
}

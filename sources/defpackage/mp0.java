package defpackage;

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class mp0 implements a68, bl9, ve {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mp0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, qhe qheVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = qheVar;
    }

    @Override
    public final void f(c68 c68Var, int i) {
        ek ekVar = (ek) this.c;
        rp0 rp0Var = (rp0) this.d;
        sp0 sp0Var = (sp0) this.e;
        c68 c68Var2 = (c68) this.f;
        try {
            ekVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (c68Var.getTag() != null && c68Var.getTag().equals("DAY")) {
            if (c68Var.getValue() == c68Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        c68Var.setMinValue(c68Var.getMinValue() + 1);
                        rp0Var.setMinValue(0);
                    } else {
                        rp0Var.setMinValue(i2 + 1);
                    }
                    sp0Var.setMinValue(0);
                } else {
                    rp0Var.setMinValue(i2);
                    sp0Var.setMinValue(i3);
                }
            } else if (c68Var.getValue() == c68Var.getMaxValue()) {
                rp0Var.setMaxValue(this.a);
                sp0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                rp0Var.setMinValue(0);
                sp0Var.setMinValue(0);
                rp0Var.setMaxValue(23);
                sp0Var.setMaxValue(11);
            }
        }
        if (c68Var.getTag() != null && c68Var.getTag().equals("HOUR") && c68Var2.getValue() == c68Var2.getMinValue()) {
            if (c68Var.getValue() == c68Var.getMinValue()) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(System.currentTimeMillis());
                int i4 = (calendar2.get(12) / 5) + 1;
                if (i4 > 11) {
                    sp0Var.setMinValue(0);
                    return;
                } else {
                    sp0Var.setMinValue(i4);
                    return;
                }
            }
            sp0Var.setMinValue(0);
            sp0Var.setMaxValue(11);
        }
    }

    @Override
    public final void i(dl9 dl9Var, int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        ((SparseIntArray) this.c).put(i3, i2);
        if (((poe) this.d).getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override
    public final void o(df dfVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        qhe qheVar = (qhe) this.f;
        int i2 = this.a;
        if (!mfe.h(i2).p()) {
            new w19(new e(null), 12, false).show();
            return;
        }
        zArr[0] = true;
        ?? tLMethod = new TLMethod();
        TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
        tL_emojiStatus.document_id = document.id;
        int i3 = this.b;
        if (i3 > 0) {
            tL_emojiStatus.flags |= 1;
            tL_emojiStatus.until = ConnectionsManager.getInstance(i2).getCurrentTime() + i3;
        }
        tLMethod.emoji_status = tL_emojiStatus;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new fj(zArr2, qheVar, i2, (Object) tLMethod, (byte) 8));
    }

    public mp0(ek ekVar, rp0 rp0Var, sp0 sp0Var, int i, int i2, c68 c68Var) {
        this.c = ekVar;
        this.d = rp0Var;
        this.e = sp0Var;
        this.a = i;
        this.b = i2;
        this.f = c68Var;
    }

    public mp0(SparseIntArray sparseIntArray, int i, int i2, poe poeVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = poeVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}

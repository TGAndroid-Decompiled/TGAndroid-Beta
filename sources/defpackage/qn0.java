package defpackage;

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class qn0 implements ls7, c69, fe {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qn0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, rfc rfcVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = rfcVar;
    }

    @Override
    public final void e(ns7 ns7Var, int i) {
        kj kjVar = (kj) this.c;
        wn0 wn0Var = (wn0) this.d;
        xn0 xn0Var = (xn0) this.e;
        ns7 ns7Var2 = (ns7) this.f;
        try {
            kjVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (ns7Var.getTag() != null && ns7Var.getTag().equals("DAY")) {
            if (ns7Var.getValue() == ns7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        ns7Var.setMinValue(ns7Var.getMinValue() + 1);
                        wn0Var.setMinValue(0);
                    } else {
                        wn0Var.setMinValue(i2 + 1);
                    }
                    xn0Var.setMinValue(0);
                } else {
                    wn0Var.setMinValue(i2);
                    xn0Var.setMinValue(i3);
                }
            } else if (ns7Var.getValue() == ns7Var.getMaxValue()) {
                wn0Var.setMaxValue(this.a);
                xn0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                wn0Var.setMinValue(0);
                xn0Var.setMinValue(0);
                wn0Var.setMaxValue(23);
                xn0Var.setMaxValue(11);
            }
        }
        if (ns7Var.getTag() != null && ns7Var.getTag().equals("HOUR") && ns7Var2.getValue() == ns7Var2.getMinValue()) {
            if (ns7Var.getValue() == ns7Var.getMinValue()) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(System.currentTimeMillis());
                int i4 = (calendar2.get(12) / 5) + 1;
                if (i4 > 11) {
                    xn0Var.setMinValue(0);
                    return;
                } else {
                    xn0Var.setMinValue(i4);
                    return;
                }
            }
            xn0Var.setMinValue(0);
            xn0Var.setMaxValue(11);
        }
    }

    @Override
    public final void f(e69 e69Var, int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        ((SparseIntArray) this.c).put(i3, i2);
        if (((hlc) this.d).getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        rfc rfcVar = (rfc) this.f;
        int i2 = this.a;
        if (!aec.h(i2).p()) {
            new jn8(new e(null), 12, false).show();
            return;
        }
        zArr[0] = true;
        TL_account.updateEmojiStatus updateemojistatus = new TL_account.updateEmojiStatus();
        TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
        tL_emojiStatus.document_id = document.id;
        int i3 = this.b;
        if (i3 > 0) {
            tL_emojiStatus.flags |= 1;
            tL_emojiStatus.until = ConnectionsManager.getInstance(i2).getCurrentTime() + i3;
        }
        updateemojistatus.emoji_status = tL_emojiStatus;
        ConnectionsManager.getInstance(i2).sendRequest(updateemojistatus, new li(zArr2, rfcVar, i2, updateemojistatus, (byte) 8));
    }

    public qn0(kj kjVar, wn0 wn0Var, xn0 xn0Var, int i, int i2, ns7 ns7Var) {
        this.c = kjVar;
        this.d = wn0Var;
        this.e = xn0Var;
        this.a = i;
        this.b = i2;
        this.f = ns7Var;
    }

    public qn0(SparseIntArray sparseIntArray, int i, int i2, hlc hlcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = hlcVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}

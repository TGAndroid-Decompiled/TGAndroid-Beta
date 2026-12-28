package defpackage;

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class qo0 implements uy7, bc9, re {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qo0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, d8f d8fVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = d8fVar;
    }

    @Override
    public final void f(wy7 wy7Var, int i) {
        uj ujVar = (uj) this.c;
        vo0 vo0Var = (vo0) this.d;
        wo0 wo0Var = (wo0) this.e;
        wy7 wy7Var2 = (wy7) this.f;
        try {
            ujVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (wy7Var.getTag() != null && wy7Var.getTag().equals("DAY")) {
            if (wy7Var.getValue() == wy7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        wy7Var.setMinValue(wy7Var.getMinValue() + 1);
                        vo0Var.setMinValue(0);
                    } else {
                        vo0Var.setMinValue(i2 + 1);
                    }
                    wo0Var.setMinValue(0);
                } else {
                    vo0Var.setMinValue(i2);
                    wo0Var.setMinValue(i3);
                }
            } else if (wy7Var.getValue() == wy7Var.getMaxValue()) {
                vo0Var.setMaxValue(this.a);
                wo0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                vo0Var.setMinValue(0);
                wo0Var.setMinValue(0);
                vo0Var.setMaxValue(23);
                wo0Var.setMaxValue(11);
            }
        }
        if (wy7Var.getTag() != null && wy7Var.getTag().equals("HOUR") && wy7Var2.getValue() == wy7Var2.getMinValue()) {
            if (wy7Var.getValue() == wy7Var.getMinValue()) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(System.currentTimeMillis());
                int i4 = (calendar2.get(12) / 5) + 1;
                if (i4 > 11) {
                    wo0Var.setMinValue(0);
                    return;
                } else {
                    wo0Var.setMinValue(i4);
                    return;
                }
            }
            wo0Var.setMinValue(0);
            wo0Var.setMaxValue(11);
        }
    }

    @Override
    public final void i(dc9 dc9Var, int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        ((SparseIntArray) this.c).put(i3, i2);
        if (((dff) this.d).getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        d8f d8fVar = (d8f) this.f;
        int i2 = this.a;
        if (!b6f.h(i2).p()) {
            new lt8(new e(null), 12, false).show();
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
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new vi(zArr2, d8fVar, i2, (Object) tLMethod, (byte) 8));
    }

    public qo0(uj ujVar, vo0 vo0Var, wo0 wo0Var, int i, int i2, wy7 wy7Var) {
        this.c = ujVar;
        this.d = vo0Var;
        this.e = wo0Var;
        this.a = i;
        this.b = i2;
        this.f = wy7Var;
    }

    public qo0(SparseIntArray sparseIntArray, int i, int i2, dff dffVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = dffVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}

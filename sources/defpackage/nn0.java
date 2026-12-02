package defpackage;

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class nn0 implements dv7, w89, md {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public nn0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, qic qicVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = qicVar;
    }

    @Override
    public final void e(fv7 fv7Var, int i) {
        ri riVar = (ri) this.c;
        tn0 tn0Var = (tn0) this.d;
        un0 un0Var = (un0) this.e;
        fv7 fv7Var2 = (fv7) this.f;
        try {
            riVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (fv7Var.getTag() != null && fv7Var.getTag().equals("DAY")) {
            if (fv7Var.getValue() == fv7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        fv7Var.setMinValue(fv7Var.getMinValue() + 1);
                        tn0Var.setMinValue(0);
                    } else {
                        tn0Var.setMinValue(i2 + 1);
                    }
                    un0Var.setMinValue(0);
                } else {
                    tn0Var.setMinValue(i2);
                    un0Var.setMinValue(i3);
                }
            } else if (fv7Var.getValue() == fv7Var.getMaxValue()) {
                tn0Var.setMaxValue(this.a);
                un0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                tn0Var.setMinValue(0);
                un0Var.setMinValue(0);
                tn0Var.setMaxValue(23);
                un0Var.setMaxValue(11);
            }
        }
        if (fv7Var.getTag() != null && fv7Var.getTag().equals("HOUR") && fv7Var2.getValue() == fv7Var2.getMinValue()) {
            if (fv7Var.getValue() == fv7Var.getMinValue()) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(System.currentTimeMillis());
                int i4 = (calendar2.get(12) / 5) + 1;
                if (i4 > 11) {
                    un0Var.setMinValue(0);
                    return;
                } else {
                    un0Var.setMinValue(i4);
                    return;
                }
            }
            un0Var.setMinValue(0);
            un0Var.setMaxValue(11);
        }
    }

    @Override
    public final void f(y89 y89Var, int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        ((SparseIntArray) this.c).put(i3, i2);
        if (((goc) this.d).getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        qic qicVar = (qic) this.f;
        int i2 = this.a;
        if (!ygc.h(i2).p()) {
            new dq8(new e(null), 12, false).show();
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
        ConnectionsManager.getInstance(i2).sendRequest(updateemojistatus, new sh(zArr2, qicVar, i2, updateemojistatus, (byte) 8));
    }

    public nn0(ri riVar, tn0 tn0Var, un0 un0Var, int i, int i2, fv7 fv7Var) {
        this.c = riVar;
        this.d = tn0Var;
        this.e = un0Var;
        this.a = i;
        this.b = i2;
        this.f = fv7Var;
    }

    public nn0(SparseIntArray sparseIntArray, int i, int i2, goc gocVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = gocVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}

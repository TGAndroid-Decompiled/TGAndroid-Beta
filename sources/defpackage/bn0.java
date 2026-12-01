package defpackage;

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class bn0 implements mu7, d89, ed {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public bn0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, shc shcVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = shcVar;
    }

    @Override
    public final void e(ou7 ou7Var, int i) {
        ji jiVar = (ji) this.c;
        hn0 hn0Var = (hn0) this.d;
        in0 in0Var = (in0) this.e;
        ou7 ou7Var2 = (ou7) this.f;
        try {
            jiVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (ou7Var.getTag() != null && ou7Var.getTag().equals("DAY")) {
            if (ou7Var.getValue() == ou7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        ou7Var.setMinValue(ou7Var.getMinValue() + 1);
                        hn0Var.setMinValue(0);
                    } else {
                        hn0Var.setMinValue(i2 + 1);
                    }
                    in0Var.setMinValue(0);
                } else {
                    hn0Var.setMinValue(i2);
                    in0Var.setMinValue(i3);
                }
            } else if (ou7Var.getValue() == ou7Var.getMaxValue()) {
                hn0Var.setMaxValue(this.a);
                in0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                hn0Var.setMinValue(0);
                in0Var.setMinValue(0);
                hn0Var.setMaxValue(23);
                in0Var.setMaxValue(11);
            }
        }
        if (ou7Var.getTag() != null && ou7Var.getTag().equals("HOUR") && ou7Var2.getValue() == ou7Var2.getMinValue()) {
            if (ou7Var.getValue() == ou7Var.getMinValue()) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(System.currentTimeMillis());
                int i4 = (calendar2.get(12) / 5) + 1;
                if (i4 > 11) {
                    in0Var.setMinValue(0);
                    return;
                } else {
                    in0Var.setMinValue(i4);
                    return;
                }
            }
            in0Var.setMinValue(0);
            in0Var.setMaxValue(11);
        }
    }

    @Override
    public final void f(f89 f89Var, int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        ((SparseIntArray) this.c).put(i3, i2);
        if (((hnc) this.d).getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        shc shcVar = (shc) this.f;
        int i2 = this.a;
        if (!bgc.h(i2).p()) {
            new np8(new e(null), 12, false).show();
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
        ConnectionsManager.getInstance(i2).sendRequest(updateemojistatus, new kh(zArr2, shcVar, i2, updateemojistatus, (byte) 8));
    }

    public bn0(ji jiVar, hn0 hn0Var, in0 in0Var, int i, int i2, ou7 ou7Var) {
        this.c = jiVar;
        this.d = hn0Var;
        this.e = in0Var;
        this.a = i;
        this.b = i2;
        this.f = ou7Var;
    }

    public bn0(SparseIntArray sparseIntArray, int i, int i2, hnc hncVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = hncVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}

package defpackage;

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class on0 implements nw7, ea9, nd {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public on0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, fkc fkcVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = fkcVar;
    }

    @Override
    public final void e(ga9 ga9Var, int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        ((SparseIntArray) this.c).put(i3, i2);
        if (((vpc) this.d).getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override
    public final void i(pw7 pw7Var, int i) {
        si siVar = (si) this.c;
        un0 un0Var = (un0) this.d;
        vn0 vn0Var = (vn0) this.e;
        pw7 pw7Var2 = (pw7) this.f;
        try {
            siVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (pw7Var.getTag() != null && pw7Var.getTag().equals("DAY")) {
            if (pw7Var.getValue() == pw7Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        pw7Var.setMinValue(pw7Var.getMinValue() + 1);
                        un0Var.setMinValue(0);
                    } else {
                        un0Var.setMinValue(i2 + 1);
                    }
                    vn0Var.setMinValue(0);
                } else {
                    un0Var.setMinValue(i2);
                    vn0Var.setMinValue(i3);
                }
            } else if (pw7Var.getValue() == pw7Var.getMaxValue()) {
                un0Var.setMaxValue(this.a);
                vn0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                un0Var.setMinValue(0);
                vn0Var.setMinValue(0);
                un0Var.setMaxValue(23);
                vn0Var.setMaxValue(11);
            }
        }
        if (pw7Var.getTag() != null && pw7Var.getTag().equals("HOUR") && pw7Var2.getValue() == pw7Var2.getMinValue()) {
            if (pw7Var.getValue() == pw7Var.getMinValue()) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(System.currentTimeMillis());
                int i4 = (calendar2.get(12) / 5) + 1;
                if (i4 > 11) {
                    vn0Var.setMinValue(0);
                    return;
                } else {
                    vn0Var.setMinValue(i4);
                    return;
                }
            }
            vn0Var.setMinValue(0);
            vn0Var.setMaxValue(11);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        fkc fkcVar = (fkc) this.f;
        int i2 = this.a;
        if (!nic.h(i2).p()) {
            new mr8(new e(null), 12, false).show();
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
        ConnectionsManager.getInstance(i2).sendRequest(updateemojistatus, new th(zArr2, fkcVar, i2, updateemojistatus, (byte) 8));
    }

    public on0(si siVar, un0 un0Var, vn0 vn0Var, int i, int i2, pw7 pw7Var) {
        this.c = siVar;
        this.d = un0Var;
        this.e = vn0Var;
        this.a = i;
        this.b = i2;
        this.f = pw7Var;
    }

    public on0(SparseIntArray sparseIntArray, int i, int i2, vpc vpcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = vpcVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}

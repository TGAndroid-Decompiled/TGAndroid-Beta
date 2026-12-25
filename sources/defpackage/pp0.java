package defpackage;

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateEmojiStatus;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class pp0 implements r58, hk9, we {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pp0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, cxc cxcVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = cxcVar;
    }

    @Override
    public final void g(t58 t58Var, int i) {
        fk fkVar = (fk) this.c;
        up0 up0Var = (up0) this.d;
        vp0 vp0Var = (vp0) this.e;
        t58 t58Var2 = (t58) this.f;
        try {
            fkVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (t58Var.getTag() != null && t58Var.getTag().equals("DAY")) {
            if (t58Var.getValue() == t58Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        t58Var.setMinValue(t58Var.getMinValue() + 1);
                        up0Var.setMinValue(0);
                    } else {
                        up0Var.setMinValue(i2 + 1);
                    }
                    vp0Var.setMinValue(0);
                } else {
                    up0Var.setMinValue(i2);
                    vp0Var.setMinValue(i3);
                }
            } else if (t58Var.getValue() == t58Var.getMaxValue()) {
                up0Var.setMaxValue(this.a);
                vp0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                up0Var.setMinValue(0);
                vp0Var.setMinValue(0);
                up0Var.setMaxValue(23);
                vp0Var.setMaxValue(11);
            }
        }
        if (t58Var.getTag() != null && t58Var.getTag().equals("HOUR") && t58Var2.getValue() == t58Var2.getMinValue()) {
            if (t58Var.getValue() == t58Var.getMinValue()) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(System.currentTimeMillis());
                int i4 = (calendar2.get(12) / 5) + 1;
                if (i4 > 11) {
                    vp0Var.setMinValue(0);
                    return;
                } else {
                    vp0Var.setMinValue(i4);
                    return;
                }
            }
            vp0Var.setMinValue(0);
            vp0Var.setMaxValue(11);
        }
    }

    @Override
    public final void k(jk9 jk9Var, int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        ((SparseIntArray) this.c).put(i3, i2);
        if (((y3d) this.d).getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        cxc cxcVar = (cxc) this.f;
        int i2 = this.a;
        if (!yuc.h(i2).p()) {
            new a19(new e(null), 12, false).show();
            return;
        }
        zArr[0] = true;
        TLMethod_account_updateEmojiStatus tLMethod_account_updateEmojiStatus = new TLMethod_account_updateEmojiStatus();
        TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
        tL_emojiStatus.document_id = document.id;
        int i3 = this.b;
        if (i3 > 0) {
            tL_emojiStatus.flags |= 1;
            tL_emojiStatus.until = ConnectionsManager.getInstance(i2).getCurrentTime() + i3;
        }
        tLMethod_account_updateEmojiStatus.emoji_status = tL_emojiStatus;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_updateEmojiStatus, new gj(zArr2, cxcVar, i2, tLMethod_account_updateEmojiStatus, (byte) 8));
    }

    public pp0(fk fkVar, up0 up0Var, vp0 vp0Var, int i, int i2, t58 t58Var) {
        this.c = fkVar;
        this.d = up0Var;
        this.e = vp0Var;
        this.a = i;
        this.b = i2;
        this.f = t58Var;
    }

    public pp0(SparseIntArray sparseIntArray, int i, int i2, y3d y3dVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = y3dVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}

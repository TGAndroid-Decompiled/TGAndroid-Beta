package defpackage;

import android.util.SparseIntArray;
import java.util.Calendar;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_updateEmojiStatus;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public final class qp0 implements f68, hl9, we {
    public final int a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qp0(int i, boolean[] zArr, TLRPC.Document document, int i2, boolean[] zArr2, kyc kycVar) {
        this.a = i;
        this.c = zArr;
        this.d = document;
        this.b = i2;
        this.e = zArr2;
        this.f = kycVar;
    }

    @Override
    public final void g(h68 h68Var, int i) {
        fk fkVar = (fk) this.c;
        vp0 vp0Var = (vp0) this.d;
        wp0 wp0Var = (wp0) this.e;
        h68 h68Var2 = (h68) this.f;
        try {
            fkVar.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (h68Var.getTag() != null && h68Var.getTag().equals("DAY")) {
            if (h68Var.getValue() == h68Var.getMinValue()) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(System.currentTimeMillis());
                int i2 = calendar.get(11);
                int i3 = (calendar.get(12) / 5) + 1;
                if (i3 > 11) {
                    if (i2 == 23) {
                        h68Var.setMinValue(h68Var.getMinValue() + 1);
                        vp0Var.setMinValue(0);
                    } else {
                        vp0Var.setMinValue(i2 + 1);
                    }
                    wp0Var.setMinValue(0);
                } else {
                    vp0Var.setMinValue(i2);
                    wp0Var.setMinValue(i3);
                }
            } else if (h68Var.getValue() == h68Var.getMaxValue()) {
                vp0Var.setMaxValue(this.a);
                wp0Var.setMaxValue(Math.min(this.b / 5, 11));
            } else {
                vp0Var.setMinValue(0);
                wp0Var.setMinValue(0);
                vp0Var.setMaxValue(23);
                wp0Var.setMaxValue(11);
            }
        }
        if (h68Var.getTag() != null && h68Var.getTag().equals("HOUR") && h68Var2.getValue() == h68Var2.getMinValue()) {
            if (h68Var.getValue() == h68Var.getMinValue()) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTimeInMillis(System.currentTimeMillis());
                int i4 = (calendar2.get(12) / 5) + 1;
                if (i4 > 11) {
                    wp0Var.setMinValue(0);
                    return;
                } else {
                    wp0Var.setMinValue(i4);
                    return;
                }
            }
            wp0Var.setMinValue(0);
            wp0Var.setMaxValue(11);
        }
    }

    @Override
    public final void k(jl9 jl9Var, int i) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.e;
        int[] iArr = (int[]) this.f;
        int i2 = this.b + i;
        int i3 = this.a;
        ((SparseIntArray) this.c).put(i3, i2);
        if (((j5d) this.d).getCurrentItem() == i3) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().f(iArr[0], i2, true);
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        boolean[] zArr = (boolean[]) this.c;
        TLRPC.Document document = (TLRPC.Document) this.d;
        boolean[] zArr2 = (boolean[]) this.e;
        kyc kycVar = (kyc) this.f;
        int i2 = this.a;
        if (!hwc.h(i2).p()) {
            new z19(new e(null), 12, false).show();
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
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_updateEmojiStatus, new gj(zArr2, kycVar, i2, tLMethod_account_updateEmojiStatus, (byte) 8));
    }

    public qp0(fk fkVar, vp0 vp0Var, wp0 wp0Var, int i, int i2, h68 h68Var) {
        this.c = fkVar;
        this.d = vp0Var;
        this.e = wp0Var;
        this.a = i;
        this.b = i2;
        this.f = h68Var;
    }

    public qp0(SparseIntArray sparseIntArray, int i, int i2, j5d j5dVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr) {
        this.c = sparseIntArray;
        this.a = i;
        this.b = i2;
        this.d = j5dVar;
        this.e = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.f = iArr;
    }
}

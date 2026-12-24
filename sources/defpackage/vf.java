package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class vf implements TextView.OnEditorActionListener {
    public final byte a;
    public final int b;
    public final de[] c;
    public final View d;
    public final EditTextBoldCursor e;
    public final Object f;

    public vf(EditTextBoldCursor editTextBoldCursor, int i, Object obj, de[] deVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = deVarArr;
        this.d = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        de[] deVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                ck ckVar = (ck) editTextBoldCursor;
                cn7 cn7Var = (cn7) obj;
                if (i != 6) {
                    return false;
                }
                String obj2 = ckVar.getText().toString();
                if (obj2.length() > i2) {
                    bm.D3(ckVar);
                } else {
                    cn7Var.a(obj2);
                    de deVar = deVarArr[0];
                    if (deVar != null) {
                        deVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
            default:
                q51 q51Var = (q51) editTextBoldCursor;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                if (i != 6) {
                    return false;
                }
                String obj3 = q51Var.getText().toString();
                if (obj3.length() > 32) {
                    bm.D3(q51Var);
                } else {
                    x51 d = x51.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    de deVar2 = deVarArr[0];
                    if (deVar2 != null) {
                        deVar2.dismiss();
                    }
                    if (deVarArr[0] == t51.e) {
                        t51.e = null;
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
        }
    }
}

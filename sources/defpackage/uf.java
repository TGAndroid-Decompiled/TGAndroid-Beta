package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class uf implements TextView.OnEditorActionListener {
    public final byte a;
    public final int b;
    public final ce[] c;
    public final View d;
    public final EditTextBoldCursor e;
    public final Object f;

    public uf(EditTextBoldCursor editTextBoldCursor, int i, Object obj, ce[] ceVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = ceVarArr;
        this.d = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        ce[] ceVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                bk bkVar = (bk) editTextBoldCursor;
                xk7 xk7Var = (xk7) obj;
                if (i != 6) {
                    return false;
                }
                String obj2 = bkVar.getText().toString();
                if (obj2.length() > i2) {
                    am.C3(bkVar);
                } else {
                    xk7Var.a(obj2);
                    ce ceVar = ceVarArr[0];
                    if (ceVar != null) {
                        ceVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
            default:
                t51 t51Var = (t51) editTextBoldCursor;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                if (i != 6) {
                    return false;
                }
                String obj3 = t51Var.getText().toString();
                if (obj3.length() > 32) {
                    am.C3(t51Var);
                } else {
                    a61 d = a61.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    ce ceVar2 = ceVarArr[0];
                    if (ceVar2 != null) {
                        ceVar2.dismiss();
                    }
                    if (ceVarArr[0] == w51.e) {
                        w51.e = null;
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
        }
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hf implements TextView.OnEditorActionListener {
    public final byte a;
    public final int b;
    public final pd[] c;
    public final View d;
    public final EditTextBoldCursor e;
    public final Object f;

    public hf(EditTextBoldCursor editTextBoldCursor, int i, Object obj, pd[] pdVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = pdVarArr;
        this.d = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        pd[] pdVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                pj pjVar = (pj) editTextBoldCursor;
                mj7 mj7Var = (mj7) obj;
                if (i != 6) {
                    return false;
                }
                String obj2 = pjVar.getText().toString();
                if (obj2.length() > i2) {
                    ol.A3(pjVar);
                } else {
                    mj7Var.a(obj2);
                    pd pdVar = pdVarArr[0];
                    if (pdVar != null) {
                        pdVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
            default:
                i51 i51Var = (i51) editTextBoldCursor;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                if (i != 6) {
                    return false;
                }
                String obj3 = i51Var.getText().toString();
                if (obj3.length() > 32) {
                    ol.A3(i51Var);
                } else {
                    p51 d = p51.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    pd pdVar2 = pdVarArr[0];
                    if (pdVar2 != null) {
                        pdVar2.dismiss();
                    }
                    if (pdVarArr[0] == l51.e) {
                        l51.e = null;
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
        }
    }
}

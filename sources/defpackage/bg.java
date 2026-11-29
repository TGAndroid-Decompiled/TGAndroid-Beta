package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class bg implements TextView.OnEditorActionListener {
    public final byte a;
    public final int b;
    public final ie[] c;
    public final View d;
    public final EditTextBoldCursor e;
    public final Object f;

    public bg(EditTextBoldCursor editTextBoldCursor, int i, Object obj, ie[] ieVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = ieVarArr;
        this.d = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        ie[] ieVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                ik ikVar = (ik) editTextBoldCursor;
                lh7 lh7Var = (lh7) obj;
                if (i != 6) {
                    return false;
                }
                String obj2 = ikVar.getText().toString();
                if (obj2.length() > i2) {
                    hm.z3(ikVar);
                } else {
                    lh7Var.a(obj2);
                    ie ieVar = ieVarArr[0];
                    if (ieVar != null) {
                        ieVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
            default:
                k51 k51Var = (k51) editTextBoldCursor;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                if (i != 6) {
                    return false;
                }
                String obj3 = k51Var.getText().toString();
                if (obj3.length() > 32) {
                    hm.z3(k51Var);
                } else {
                    r51 d = r51.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    ie ieVar2 = ieVarArr[0];
                    if (ieVar2 != null) {
                        ieVar2.dismiss();
                    }
                    if (ieVarArr[0] == n51.e) {
                        n51.e = null;
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
        }
    }
}

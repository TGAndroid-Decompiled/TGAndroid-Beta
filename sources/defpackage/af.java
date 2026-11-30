package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class af implements TextView.OnEditorActionListener {
    public final byte a;
    public final int b;
    public final id[] c;
    public final View d;
    public final EditTextBoldCursor e;
    public final Object f;

    public af(EditTextBoldCursor editTextBoldCursor, int i, Object obj, id[] idVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = idVarArr;
        this.d = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        id[] idVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                ij ijVar = (ij) editTextBoldCursor;
                sh7 sh7Var = (sh7) obj;
                if (i != 6) {
                    return false;
                }
                String obj2 = ijVar.getText().toString();
                if (obj2.length() > i2) {
                    hl.A3(ijVar);
                } else {
                    sh7Var.a(obj2);
                    id idVar = idVarArr[0];
                    if (idVar != null) {
                        idVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
            default:
                l41 l41Var = (l41) editTextBoldCursor;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                if (i != 6) {
                    return false;
                }
                String obj3 = l41Var.getText().toString();
                if (obj3.length() > 32) {
                    hl.A3(l41Var);
                } else {
                    s41 d = s41.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    id idVar2 = idVarArr[0];
                    if (idVar2 != null) {
                        idVar2.dismiss();
                    }
                    if (idVarArr[0] == o41.e) {
                        o41.e = null;
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
        }
    }
}

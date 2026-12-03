package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jf implements TextView.OnEditorActionListener {
    public final byte a;
    public final int b;
    public final qd[] c;
    public final View d;
    public final EditTextBoldCursor e;
    public final Object f;

    public jf(EditTextBoldCursor editTextBoldCursor, int i, Object obj, qd[] qdVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = qdVarArr;
        this.d = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        qd[] qdVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                qj qjVar = (qj) editTextBoldCursor;
                nj7 nj7Var = (nj7) obj;
                if (i != 6) {
                    return false;
                }
                String obj2 = qjVar.getText().toString();
                if (obj2.length() > i2) {
                    pl.B3(qjVar);
                } else {
                    nj7Var.a(obj2);
                    qd qdVar = qdVarArr[0];
                    if (qdVar != null) {
                        qdVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
            default:
                j51 j51Var = (j51) editTextBoldCursor;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                if (i != 6) {
                    return false;
                }
                String obj3 = j51Var.getText().toString();
                if (obj3.length() > 32) {
                    pl.B3(j51Var);
                } else {
                    q51 d = q51.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    qd qdVar2 = qdVarArr[0];
                    if (qdVar2 != null) {
                        qdVar2.dismiss();
                    }
                    if (qdVarArr[0] == m51.e) {
                        m51.e = null;
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
        }
    }
}

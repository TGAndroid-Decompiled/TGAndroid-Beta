package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class vg implements TextView.OnEditorActionListener {
    public final byte a;
    public final int b;
    public final df[] c;
    public final View d;
    public final EditTextBoldCursor e;
    public final Object f;

    public vg(EditTextBoldCursor editTextBoldCursor, int i, Object obj, df[] dfVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = dfVarArr;
        this.d = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        df[] dfVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                cl clVar = (cl) editTextBoldCursor;
                ys7 ys7Var = (ys7) obj;
                if (i != 6) {
                    return false;
                }
                String obj2 = clVar.getText().toString();
                if (obj2.length() > i2) {
                    an.E3(clVar);
                } else {
                    ys7Var.a(obj2);
                    df dfVar = dfVarArr[0];
                    if (dfVar != null) {
                        dfVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
            default:
                e71 e71Var = (e71) editTextBoldCursor;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                if (i != 6) {
                    return false;
                }
                String obj3 = e71Var.getText().toString();
                if (obj3.length() > 32) {
                    an.E3(e71Var);
                } else {
                    l71 d = l71.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    df dfVar2 = dfVarArr[0];
                    if (dfVar2 != null) {
                        dfVar2.dismiss();
                    }
                    if (dfVarArr[0] == h71.e) {
                        h71.e = null;
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
        }
    }
}

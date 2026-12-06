package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pf implements TextView.OnEditorActionListener {
    public final byte a;
    public final int b;
    public final wd[] c;
    public final View d;
    public final EditTextBoldCursor e;
    public final Object f;

    public pf(EditTextBoldCursor editTextBoldCursor, int i, Object obj, wd[] wdVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = wdVarArr;
        this.d = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        wd[] wdVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                wj wjVar = (wj) editTextBoldCursor;
                ek7 ek7Var = (ek7) obj;
                if (i != 6) {
                    return false;
                }
                String obj2 = wjVar.getText().toString();
                if (obj2.length() > i2) {
                    ul.B3(wjVar);
                } else {
                    ek7Var.a(obj2);
                    wd wdVar = wdVarArr[0];
                    if (wdVar != null) {
                        wdVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
            default:
                o51 o51Var = (o51) editTextBoldCursor;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj;
                if (i != 6) {
                    return false;
                }
                String obj3 = o51Var.getText().toString();
                if (obj3.length() > 32) {
                    ul.B3(o51Var);
                } else {
                    v51 d = v51.d(i2);
                    TL_account.TL_businessChatLink c = d.c(tL_businessChatLink.link);
                    if (c != null) {
                        TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                        tL_inputBusinessChatLink.message = c.message;
                        tL_inputBusinessChatLink.entities = c.entities;
                        tL_inputBusinessChatLink.title = obj3;
                        d.b(c, tL_inputBusinessChatLink, null);
                    }
                    wd wdVar2 = wdVarArr[0];
                    if (wdVar2 != null) {
                        wdVar2.dismiss();
                    }
                    if (wdVarArr[0] == r51.e) {
                        r51.e = null;
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
        }
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class tg implements TextView.OnEditorActionListener {
    public final byte a;
    public final int b;
    public final bf[] c;
    public final View d;
    public final EditTextBoldCursor e;
    public final Object f;

    public tg(EditTextBoldCursor editTextBoldCursor, int i, Object obj, bf[] bfVarArr, View view, byte b) {
        this.a = b;
        this.e = editTextBoldCursor;
        this.b = i;
        this.f = obj;
        this.c = bfVarArr;
        this.d = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        View view = this.d;
        bf[] bfVarArr = this.c;
        Object obj = this.f;
        int i2 = this.b;
        EditTextBoldCursor editTextBoldCursor = this.e;
        switch (b) {
            case 0:
                rk rkVar = (rk) editTextBoldCursor;
                ui7 ui7Var = (ui7) obj;
                if (i != 6) {
                    return false;
                }
                String obj2 = rkVar.getText().toString();
                if (obj2.length() > i2) {
                    pm.E3(rkVar);
                } else {
                    ui7Var.a(obj2);
                    bf bfVar = bfVarArr[0];
                    if (bfVar != null) {
                        bfVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
            default:
                q51 q51Var = (q51) editTextBoldCursor;
                lnb lnbVar = (lnb) obj;
                if (i != 6) {
                    return false;
                }
                String obj3 = q51Var.getText().toString();
                if (obj3.length() > 32) {
                    pm.E3(q51Var);
                } else {
                    x51 d = x51.d(i2);
                    lnb c = d.c(lnbVar.link);
                    if (c != null) {
                        yzb yzbVar = new yzb();
                        yzbVar.message = c.message;
                        yzbVar.entities = c.entities;
                        yzbVar.title = obj3;
                        d.b(c, yzbVar, null);
                    }
                    bf bfVar2 = bfVarArr[0];
                    if (bfVar2 != null) {
                        bfVar2.dismiss();
                    }
                    if (bfVarArr[0] == t51.f) {
                        t51.f = null;
                    }
                    if (view != null) {
                        view.requestFocus();
                    }
                }
                return true;
        }
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class ii9 implements TextView.OnEditorActionListener {
    public final k72 a;
    public final int b;
    public final oi9 c;
    public final TextView d;
    public final bx0 e;
    public final qhe f;
    public final df[] g;
    public final View h;

    public ii9(k72 k72Var, int i, oi9 oi9Var, TextView textView, bx0 bx0Var, qhe qheVar, df[] dfVarArr, View view) {
        this.a = k72Var;
        this.b = i;
        this.c = oi9Var;
        this.d = textView;
        this.e = bx0Var;
        this.f = qheVar;
        this.g = dfVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        k72 k72Var = this.a;
        String obj = k72Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            pi9 f = pi9.f(this.b);
            oi9 oi9Var = this.c;
            if (oi9Var == null) {
                i2 = -1;
            } else {
                i2 = oi9Var.a;
            }
            oi9 d = f.d(obj);
            if (d != null && d.a != i2) {
                an.E3(k72Var);
                this.d.setText(qo6.M0(2131752605, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            df[] dfVarArr = this.g;
            df dfVar = dfVarArr[0];
            if (dfVar != null) {
                dfVar.dismiss();
            }
            if (dfVarArr[0] == li9.f) {
                li9.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        an.E3(k72Var);
        return true;
    }
}

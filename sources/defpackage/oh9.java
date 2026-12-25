package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class oh9 implements TextView.OnEditorActionListener {
    public final p72 a;
    public final int b;
    public final uh9 c;
    public final TextView d;
    public final fx0 e;
    public final cxc f;
    public final ef[] g;
    public final View h;

    public oh9(p72 p72Var, int i, uh9 uh9Var, TextView textView, fx0 fx0Var, cxc cxcVar, ef[] efVarArr, View view) {
        this.a = p72Var;
        this.b = i;
        this.c = uh9Var;
        this.d = textView;
        this.e = fx0Var;
        this.f = cxcVar;
        this.g = efVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        p72 p72Var = this.a;
        String obj = p72Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            vh9 f = vh9.f(this.b);
            uh9 uh9Var = this.c;
            if (uh9Var == null) {
                i2 = -1;
            } else {
                i2 = uh9Var.a;
            }
            uh9 d = f.d(obj);
            if (d != null && d.a != i2) {
                cn.D3(p72Var);
                this.d.setText(uo6.M0(2131752605, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            ef[] efVarArr = this.g;
            ef efVar = efVarArr[0];
            if (efVar != null) {
                efVar.dismiss();
            }
            if (efVarArr[0] == rh9.f) {
                rh9.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        cn.D3(p72Var);
        return true;
    }
}

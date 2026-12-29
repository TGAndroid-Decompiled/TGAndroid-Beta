package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class cb9 implements TextView.OnEditorActionListener {
    public final c61 a;
    public final int b;
    public final ib9 c;
    public final TextView d;
    public final bw0 e;
    public final ubf f;
    public final ze[] g;
    public final View h;

    public cb9(c61 c61Var, int i, ib9 ib9Var, TextView textView, bw0 bw0Var, ubf ubfVar, ze[] zeVarArr, View view) {
        this.a = c61Var;
        this.b = i;
        this.c = ib9Var;
        this.d = textView;
        this.e = bw0Var;
        this.f = ubfVar;
        this.g = zeVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        c61 c61Var = this.a;
        String obj = c61Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            jb9 f = jb9.f(this.b);
            ib9 ib9Var = this.c;
            if (ib9Var == null) {
                i2 = -1;
            } else {
                i2 = ib9Var.a;
            }
            ib9 d = f.d(obj);
            if (d != null && d.a != i2) {
                nm.E3(c61Var);
                this.d.setText(fj6.M0(2131752605, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            ze[] zeVarArr = this.g;
            ze zeVar = zeVarArr[0];
            if (zeVar != null) {
                zeVar.dismiss();
            }
            if (zeVarArr[0] == fb9.f) {
                fb9.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        nm.E3(c61Var);
        return true;
    }
}

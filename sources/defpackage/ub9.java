package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class ub9 implements TextView.OnEditorActionListener {
    public final m52 a;
    public final int b;
    public final ac9 c;
    public final TextView d;
    public final pv0 e;
    public final cqc f;
    public final de[] g;
    public final View h;

    public ub9(m52 m52Var, int i, ac9 ac9Var, TextView textView, pv0 pv0Var, cqc cqcVar, de[] deVarArr, View view) {
        this.a = m52Var;
        this.b = i;
        this.c = ac9Var;
        this.d = textView;
        this.e = pv0Var;
        this.f = cqcVar;
        this.g = deVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        m52 m52Var = this.a;
        String obj = m52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            bc9 f = bc9.f(this.b);
            ac9 ac9Var = this.c;
            if (ac9Var == null) {
                i2 = -1;
            } else {
                i2 = ac9Var.a;
            }
            ac9 d = f.d(obj);
            if (d != null && d.a != i2) {
                bm.D3(m52Var);
                this.d.setText(wi6.M0(2131752637, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            de[] deVarArr = this.g;
            de deVar = deVarArr[0];
            if (deVar != null) {
                deVar.dismiss();
            }
            if (deVarArr[0] == xb9.f) {
                xb9.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        bm.D3(m52Var);
        return true;
    }
}

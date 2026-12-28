package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class j99 implements TextView.OnEditorActionListener {
    public final b61 a;
    public final int b;
    public final p99 c;
    public final TextView d;
    public final bw0 e;
    public final d8f f;
    public final ze[] g;
    public final View h;

    public j99(b61 b61Var, int i, p99 p99Var, TextView textView, bw0 bw0Var, d8f d8fVar, ze[] zeVarArr, View view) {
        this.a = b61Var;
        this.b = i;
        this.c = p99Var;
        this.d = textView;
        this.e = bw0Var;
        this.f = d8fVar;
        this.g = zeVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        b61 b61Var = this.a;
        String obj = b61Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            q99 f = q99.f(this.b);
            p99 p99Var = this.c;
            if (p99Var == null) {
                i2 = -1;
            } else {
                i2 = p99Var.a;
            }
            p99 d = f.d(obj);
            if (d != null && d.a != i2) {
                nm.E3(b61Var);
                this.d.setText(ki6.M0(2131752605, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            ze[] zeVarArr = this.g;
            ze zeVar = zeVarArr[0];
            if (zeVar != null) {
                zeVar.dismiss();
            }
            if (zeVarArr[0] == m99.f) {
                m99.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        nm.E3(b61Var);
        return true;
    }
}

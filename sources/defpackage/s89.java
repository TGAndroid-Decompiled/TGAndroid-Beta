package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class s89 implements TextView.OnEditorActionListener {
    public final s52 a;
    public final int b;
    public final y89 c;
    public final TextView d;
    public final tv0 e;
    public final xkc f;
    public final ce[] g;
    public final View h;

    public s89(s52 s52Var, int i, y89 y89Var, TextView textView, tv0 tv0Var, xkc xkcVar, ce[] ceVarArr, View view) {
        this.a = s52Var;
        this.b = i;
        this.c = y89Var;
        this.d = textView;
        this.e = tv0Var;
        this.f = xkcVar;
        this.g = ceVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        s52 s52Var = this.a;
        String obj = s52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            z89 f = z89.f(this.b);
            y89 y89Var = this.c;
            if (y89Var == null) {
                i2 = -1;
            } else {
                i2 = y89Var.a;
            }
            y89 d = f.d(obj);
            if (d != null && d.a != i2) {
                am.C3(s52Var);
                this.d.setText(jh6.M0(2131752637, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            ce[] ceVarArr = this.g;
            ce ceVar = ceVarArr[0];
            if (ceVar != null) {
                ceVar.dismiss();
            }
            if (ceVarArr[0] == v89.f) {
                v89.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        am.C3(s52Var);
        return true;
    }
}

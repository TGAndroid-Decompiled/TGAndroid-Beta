package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class e69 implements TextView.OnEditorActionListener {
    public final n52 a;
    public final int b;
    public final k69 c;
    public final TextView d;
    public final iv0 e;
    public final qic f;
    public final pd[] g;
    public final View h;

    public e69(n52 n52Var, int i, k69 k69Var, TextView textView, iv0 iv0Var, qic qicVar, pd[] pdVarArr, View view) {
        this.a = n52Var;
        this.b = i;
        this.c = k69Var;
        this.d = textView;
        this.e = iv0Var;
        this.f = qicVar;
        this.g = pdVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        n52 n52Var = this.a;
        String obj = n52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            l69 f = l69.f(this.b);
            k69 k69Var = this.c;
            if (k69Var == null) {
                i2 = -1;
            } else {
                i2 = k69Var.a;
            }
            k69 d = f.d(obj);
            if (d != null && d.a != i2) {
                ol.A3(n52Var);
                this.d.setText(pf6.M0(2131752635, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            pd[] pdVarArr = this.g;
            pd pdVar = pdVarArr[0];
            if (pdVar != null) {
                pdVar.dismiss();
            }
            if (pdVarArr[0] == h69.f) {
                h69.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        ol.A3(n52Var);
        return true;
    }
}

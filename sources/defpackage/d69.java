package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class d69 implements TextView.OnEditorActionListener {
    public final n52 a;
    public final int b;
    public final j69 c;
    public final TextView d;
    public final iv0 e;
    public final pic f;
    public final pd[] g;
    public final View h;

    public d69(n52 n52Var, int i, j69 j69Var, TextView textView, iv0 iv0Var, pic picVar, pd[] pdVarArr, View view) {
        this.a = n52Var;
        this.b = i;
        this.c = j69Var;
        this.d = textView;
        this.e = iv0Var;
        this.f = picVar;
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
            k69 f = k69.f(this.b);
            j69 j69Var = this.c;
            if (j69Var == null) {
                i2 = -1;
            } else {
                i2 = j69Var.a;
            }
            j69 d = f.d(obj);
            if (d != null && d.a != i2) {
                ol.A3(n52Var);
                this.d.setText(of6.M0(2131752635, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            pd[] pdVarArr = this.g;
            pd pdVar = pdVarArr[0];
            if (pdVar != null) {
                pdVar.dismiss();
            }
            if (pdVarArr[0] == g69.f) {
                g69.f = null;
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

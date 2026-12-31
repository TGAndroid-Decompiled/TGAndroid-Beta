package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class v59 implements TextView.OnEditorActionListener {
    public final q51 a;
    public final int b;
    public final b69 c;
    public final TextView d;
    public final qv0 e;
    public final yjf f;
    public final bf[] g;
    public final View h;

    public v59(q51 q51Var, int i, b69 b69Var, TextView textView, qv0 qv0Var, yjf yjfVar, bf[] bfVarArr, View view) {
        this.a = q51Var;
        this.b = i;
        this.c = b69Var;
        this.d = textView;
        this.e = qv0Var;
        this.f = yjfVar;
        this.g = bfVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        q51 q51Var = this.a;
        String obj = q51Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            c69 f = c69.f(this.b);
            b69 b69Var = this.c;
            if (b69Var == null) {
                i2 = -1;
            } else {
                i2 = b69Var.a;
            }
            b69 d = f.d(obj);
            if (d != null && d.a != i2) {
                pm.E3(q51Var);
                this.d.setText(rf6.M0(2131752605, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            bf[] bfVarArr = this.g;
            bf bfVar = bfVarArr[0];
            if (bfVar != null) {
                bfVar.dismiss();
            }
            if (bfVarArr[0] == y59.f) {
                y59.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        pm.E3(q51Var);
        return true;
    }
}

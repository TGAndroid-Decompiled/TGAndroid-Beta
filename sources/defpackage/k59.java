package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class k59 implements TextView.OnEditorActionListener {
    public final a52 a;
    public final int b;
    public final q59 c;
    public final TextView d;
    public final wu0 e;
    public final shc f;
    public final hd[] g;
    public final View h;

    public k59(a52 a52Var, int i, q59 q59Var, TextView textView, wu0 wu0Var, shc shcVar, hd[] hdVarArr, View view) {
        this.a = a52Var;
        this.b = i;
        this.c = q59Var;
        this.d = textView;
        this.e = wu0Var;
        this.f = shcVar;
        this.g = hdVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        a52 a52Var = this.a;
        String obj = a52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            r59 f = r59.f(this.b);
            q59 q59Var = this.c;
            if (q59Var == null) {
                i2 = -1;
            } else {
                i2 = q59Var.a;
            }
            q59 d = f.d(obj);
            if (d != null && d.a != i2) {
                gl.A3(a52Var);
                this.d.setText(ve6.M0(2131752635, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            hd[] hdVarArr = this.g;
            hd hdVar = hdVarArr[0];
            if (hdVar != null) {
                hdVar.dismiss();
            }
            if (hdVarArr[0] == n59.f) {
                n59.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        gl.A3(a52Var);
        return true;
    }
}

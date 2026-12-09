package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class b99 implements TextView.OnEditorActionListener {
    public final w52 a;
    public final int b;
    public final h99 c;
    public final TextView d;
    public final tv0 e;
    public final glc f;
    public final de[] g;
    public final View h;

    public b99(w52 w52Var, int i, h99 h99Var, TextView textView, tv0 tv0Var, glc glcVar, de[] deVarArr, View view) {
        this.a = w52Var;
        this.b = i;
        this.c = h99Var;
        this.d = textView;
        this.e = tv0Var;
        this.f = glcVar;
        this.g = deVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        w52 w52Var = this.a;
        String obj = w52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            i99 f = i99.f(this.b);
            h99 h99Var = this.c;
            if (h99Var == null) {
                i2 = -1;
            } else {
                i2 = h99Var.a;
            }
            h99 d = f.d(obj);
            if (d != null && d.a != i2) {
                bm.C3(w52Var);
                this.d.setText(kh6.M0(2131752636, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            de[] deVarArr = this.g;
            de deVar = deVarArr[0];
            if (deVar != null) {
                deVar.dismiss();
            }
            if (deVarArr[0] == e99.f) {
                e99.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        bm.C3(w52Var);
        return true;
    }
}

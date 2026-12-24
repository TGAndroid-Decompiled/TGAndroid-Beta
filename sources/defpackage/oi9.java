package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class oi9 implements TextView.OnEditorActionListener {
    public final r72 a;
    public final int b;
    public final ui9 c;
    public final TextView d;
    public final gx0 e;
    public final kyc f;
    public final ef[] g;
    public final View h;

    public oi9(r72 r72Var, int i, ui9 ui9Var, TextView textView, gx0 gx0Var, kyc kycVar, ef[] efVarArr, View view) {
        this.a = r72Var;
        this.b = i;
        this.c = ui9Var;
        this.d = textView;
        this.e = gx0Var;
        this.f = kycVar;
        this.g = efVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        r72 r72Var = this.a;
        String obj = r72Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            vi9 f = vi9.f(this.b);
            ui9 ui9Var = this.c;
            if (ui9Var == null) {
                i2 = -1;
            } else {
                i2 = ui9Var.a;
            }
            ui9 d = f.d(obj);
            if (d != null && d.a != i2) {
                cn.D3(r72Var);
                this.d.setText(xo6.M0(2131752605, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            ef[] efVarArr = this.g;
            ef efVar = efVarArr[0];
            if (efVar != null) {
                efVar.dismiss();
            }
            if (efVarArr[0] == ri9.f) {
                ri9.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        cn.D3(r72Var);
        return true;
    }
}

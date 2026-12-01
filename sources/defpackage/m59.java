package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class m59 implements TextView.OnEditorActionListener {
    public final a52 a;
    public final int b;
    public final s59 c;
    public final TextView d;
    public final wu0 e;
    public final vhc f;
    public final hd[] g;
    public final View h;

    public m59(a52 a52Var, int i, s59 s59Var, TextView textView, wu0 wu0Var, vhc vhcVar, hd[] hdVarArr, View view) {
        this.a = a52Var;
        this.b = i;
        this.c = s59Var;
        this.d = textView;
        this.e = wu0Var;
        this.f = vhcVar;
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
            t59 f = t59.f(this.b);
            s59 s59Var = this.c;
            if (s59Var == null) {
                i2 = -1;
            } else {
                i2 = s59Var.a;
            }
            s59 d = f.d(obj);
            if (d != null && d.a != i2) {
                gl.A3(a52Var);
                this.d.setText(ue6.M0(2131752635, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            hd[] hdVarArr = this.g;
            hd hdVar = hdVarArr[0];
            if (hdVar != null) {
                hdVar.dismiss();
            }
            if (hdVarArr[0] == p59.f) {
                p59.f = null;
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

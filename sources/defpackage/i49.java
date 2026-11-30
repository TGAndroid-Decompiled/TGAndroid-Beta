package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class i49 implements TextView.OnEditorActionListener {
    public final k42 a;
    public final int b;
    public final o49 c;
    public final TextView d;
    public final ku0 e;
    public final ngc f;
    public final id[] g;
    public final View h;

    public i49(k42 k42Var, int i, o49 o49Var, TextView textView, ku0 ku0Var, ngc ngcVar, id[] idVarArr, View view) {
        this.a = k42Var;
        this.b = i;
        this.c = o49Var;
        this.d = textView;
        this.e = ku0Var;
        this.f = ngcVar;
        this.g = idVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        k42 k42Var = this.a;
        String obj = k42Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            p49 f = p49.f(this.b);
            o49 o49Var = this.c;
            if (o49Var == null) {
                i2 = -1;
            } else {
                i2 = o49Var.a;
            }
            o49 d = f.d(obj);
            if (d != null && d.a != i2) {
                hl.A3(k42Var);
                this.d.setText(xd6.M0(2131752635, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            id[] idVarArr = this.g;
            id idVar = idVarArr[0];
            if (idVar != null) {
                idVar.dismiss();
            }
            if (idVarArr[0] == l49.f) {
                l49.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        hl.A3(k42Var);
        return true;
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class ug9 implements TextView.OnEditorActionListener {
    public final u62 a;
    public final int b;
    public final ah9 c;
    public final TextView d;
    public final hw0 e;
    public final yvc f;
    public final ee[] g;
    public final View h;

    public ug9(u62 u62Var, int i, ah9 ah9Var, TextView textView, hw0 hw0Var, yvc yvcVar, ee[] eeVarArr, View view) {
        this.a = u62Var;
        this.b = i;
        this.c = ah9Var;
        this.d = textView;
        this.e = hw0Var;
        this.f = yvcVar;
        this.g = eeVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        u62 u62Var = this.a;
        String obj = u62Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            bh9 f = bh9.f(this.b);
            ah9 ah9Var = this.c;
            if (ah9Var == null) {
                i2 = -1;
            } else {
                i2 = ah9Var.a;
            }
            ah9 d = f.d(obj);
            if (d != null && d.a != i2) {
                cm.C3(u62Var);
                this.d.setText(on6.M0(2131752637, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            ee[] eeVarArr = this.g;
            ee eeVar = eeVarArr[0];
            if (eeVar != null) {
                eeVar.dismiss();
            }
            if (eeVarArr[0] == xg9.f) {
                xg9.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        cm.C3(u62Var);
        return true;
    }
}

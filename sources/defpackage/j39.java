package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class j39 implements TextView.OnEditorActionListener {
    public final g52 a;
    public final int b;
    public final p39 c;
    public final TextView d;
    public final kv0 e;
    public final rfc f;
    public final ie[] g;
    public final View h;

    public j39(g52 g52Var, int i, p39 p39Var, TextView textView, kv0 kv0Var, rfc rfcVar, ie[] ieVarArr, View view) {
        this.a = g52Var;
        this.b = i;
        this.c = p39Var;
        this.d = textView;
        this.e = kv0Var;
        this.f = rfcVar;
        this.g = ieVarArr;
        this.h = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        int i2;
        if (i != 6) {
            return false;
        }
        g52 g52Var = this.a;
        String obj = g52Var.getText().toString();
        if (obj.length() > 0 && obj.length() <= 32) {
            q39 f = q39.f(this.b);
            p39 p39Var = this.c;
            if (p39Var == null) {
                i2 = -1;
            } else {
                i2 = p39Var.a;
            }
            p39 d = f.d(obj);
            if (d != null && d.a != i2) {
                hm.z3(g52Var);
                this.d.setText(nd6.M0(2131752611, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            ie[] ieVarArr = this.g;
            ie ieVar = ieVarArr[0];
            if (ieVar != null) {
                ieVar.dismiss();
            }
            if (ieVarArr[0] == m39.f) {
                m39.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        hm.z3(g52Var);
        return true;
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
public final class c39 implements TextView.OnEditorActionListener {
    public final k42 a;
    public final int b;
    public final i39 c;
    public final TextView d;
    public final ku0 e;
    public final gfc f;
    public final hd[] g;
    public final View h;

    public c39(k42 k42Var, int i, i39 i39Var, TextView textView, ku0 ku0Var, gfc gfcVar, hd[] hdVarArr, View view) {
        this.a = k42Var;
        this.b = i;
        this.c = i39Var;
        this.d = textView;
        this.e = ku0Var;
        this.f = gfcVar;
        this.g = hdVarArr;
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
            j39 f = j39.f(this.b);
            i39 i39Var = this.c;
            if (i39Var == null) {
                i2 = -1;
            } else {
                i2 = i39Var.a;
            }
            i39 d = f.d(obj);
            if (d != null && d.a != i2) {
                gl.A3(k42Var);
                this.d.setText(sc6.M0(2131752635, null));
                this.e.a(Boolean.TRUE);
                return true;
            }
            this.f.a(obj);
            hd[] hdVarArr = this.g;
            hd hdVar = hdVarArr[0];
            if (hdVar != null) {
                hdVar.dismiss();
            }
            if (hdVarArr[0] == f39.f) {
                f39.f = null;
            }
            View view = this.h;
            if (view != null) {
                view.requestFocus();
            }
            return true;
        }
        gl.A3(k42Var);
        return true;
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class dz9 implements TextView.OnEditorActionListener {
    public final cz9 a;
    public final int b;
    public final TLRPC.Reaction c;
    public final ie[] d;
    public final View e;

    public dz9(cz9 cz9Var, int i, TLRPC.Reaction reaction, ie[] ieVarArr, View view) {
        this.a = cz9Var;
        this.b = i;
        this.c = reaction;
        this.d = ieVarArr;
        this.e = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        cz9 cz9Var = this.a;
        String obj = cz9Var.getText().toString();
        if (obj.length() > 12) {
            hm.z3(cz9Var);
            return true;
        }
        ye7.t1(this.b).x4(l79.d(this.c), obj);
        ie[] ieVarArr = this.d;
        ie ieVar = ieVarArr[0];
        if (ieVar != null) {
            ieVar.dismiss();
        }
        if (ieVarArr[0] == iz9.I) {
            iz9.I = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

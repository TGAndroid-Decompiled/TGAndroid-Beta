package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class fc4 implements TextView.OnEditorActionListener {
    public final ec4 a;
    public final int b;
    public final xa7 c;
    public final boolean d;
    public final ze[] e;
    public final View f;
    public final ic4 g;

    public fc4(ic4 ic4Var, ec4 ec4Var, int i, xa7 xa7Var, boolean z, ze[] zeVarArr, View view) {
        this.g = ic4Var;
        this.a = ec4Var;
        this.b = i;
        this.c = xa7Var;
        this.d = z;
        this.e = zeVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        ec4 ec4Var = this.a;
        if (ec4Var.getText().toString().length() > this.b) {
            nm.E3(ec4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ec4Var.getText()};
        ic4 ic4Var = this.g;
        tL_textWithEntities.entities = sy6.e0(ic4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        ic4Var.a(this.c, tL_textWithEntities, this.d);
        ze[] zeVarArr = this.e;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            zeVar.dismiss();
        }
        if (zeVarArr[0] == ic4.i) {
            ic4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

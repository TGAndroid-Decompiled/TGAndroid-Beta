package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class gc4 implements TextView.OnEditorActionListener {
    public final fc4 a;
    public final int b;
    public final dc7 c;
    public final boolean d;
    public final ze[] e;
    public final View f;
    public final jc4 g;

    public gc4(jc4 jc4Var, fc4 fc4Var, int i, dc7 dc7Var, boolean z, ze[] zeVarArr, View view) {
        this.g = jc4Var;
        this.a = fc4Var;
        this.b = i;
        this.c = dc7Var;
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
        fc4 fc4Var = this.a;
        if (fc4Var.getText().toString().length() > this.b) {
            nm.E3(fc4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {fc4Var.getText()};
        jc4 jc4Var = this.g;
        tL_textWithEntities.entities = zz6.e0(jc4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        jc4Var.a(this.c, tL_textWithEntities, this.d);
        ze[] zeVarArr = this.e;
        ze zeVar = zeVarArr[0];
        if (zeVar != null) {
            zeVar.dismiss();
        }
        if (zeVarArr[0] == jc4.i) {
            jc4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

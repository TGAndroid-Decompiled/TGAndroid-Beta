package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ua4 implements TextView.OnEditorActionListener {
    public final ta4 a;
    public final int b;
    public final ca7 c;
    public final boolean d;
    public final ce[] e;
    public final View f;
    public final xa4 g;

    public ua4(xa4 xa4Var, ta4 ta4Var, int i, ca7 ca7Var, boolean z, ce[] ceVarArr, View view) {
        this.g = xa4Var;
        this.a = ta4Var;
        this.b = i;
        this.c = ca7Var;
        this.d = z;
        this.e = ceVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        ta4 ta4Var = this.a;
        if (ta4Var.getText().toString().length() > this.b) {
            am.C3(ta4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ta4Var.getText()};
        xa4 xa4Var = this.g;
        tL_textWithEntities.entities = rx6.d0(xa4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        xa4Var.a(this.c, tL_textWithEntities, this.d);
        ce[] ceVarArr = this.e;
        ce ceVar = ceVarArr[0];
        if (ceVar != null) {
            ceVar.dismiss();
        }
        if (ceVarArr[0] == xa4.i) {
            xa4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

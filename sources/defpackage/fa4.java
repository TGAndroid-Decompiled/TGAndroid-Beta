package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class fa4 implements TextView.OnEditorActionListener {
    public final ea4 a;
    public final int b;
    public final z77 c;
    public final boolean d;
    public final bf[] e;
    public final View f;
    public final ia4 g;

    public fa4(ia4 ia4Var, ea4 ea4Var, int i, z77 z77Var, boolean z, bf[] bfVarArr, View view) {
        this.g = ia4Var;
        this.a = ea4Var;
        this.b = i;
        this.c = z77Var;
        this.d = z;
        this.e = bfVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        ea4 ea4Var = this.a;
        if (ea4Var.getText().toString().length() > this.b) {
            pm.E3(ea4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ea4Var.getText()};
        ia4 ia4Var = this.g;
        tL_textWithEntities.entities = cw6.e0(ia4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        ia4Var.a(this.c, tL_textWithEntities, this.d);
        bf[] bfVarArr = this.e;
        bf bfVar = bfVarArr[0];
        if (bfVar != null) {
            bfVar.dismiss();
        }
        if (bfVarArr[0] == ia4.i) {
            ia4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

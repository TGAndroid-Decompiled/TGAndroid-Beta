package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class cg4 implements TextView.OnEditorActionListener {
    public final bg4 a;
    public final int b;
    public final fi7 c;
    public final boolean d;
    public final ef[] e;
    public final View f;
    public final fg4 g;

    public cg4(fg4 fg4Var, bg4 bg4Var, int i, fi7 fi7Var, boolean z, ef[] efVarArr, View view) {
        this.g = fg4Var;
        this.a = bg4Var;
        this.b = i;
        this.c = fi7Var;
        this.d = z;
        this.e = efVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        bg4 bg4Var = this.a;
        if (bg4Var.getText().toString().length() > this.b) {
            cn.D3(bg4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {bg4Var.getText()};
        fg4 fg4Var = this.g;
        tL_textWithEntities.entities = x57.e0(fg4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        fg4Var.a(this.c, tL_textWithEntities, this.d);
        ef[] efVarArr = this.e;
        ef efVar = efVarArr[0];
        if (efVar != null) {
            efVar.dismiss();
        }
        if (efVarArr[0] == fg4.i) {
            fg4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

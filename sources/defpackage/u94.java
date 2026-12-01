package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class u94 implements TextView.OnEditorActionListener {
    public final t94 a;
    public final int b;
    public final a87 c;
    public final boolean d;
    public final hd[] e;
    public final View f;
    public final x94 g;

    public u94(x94 x94Var, t94 t94Var, int i, a87 a87Var, boolean z, hd[] hdVarArr, View view) {
        this.g = x94Var;
        this.a = t94Var;
        this.b = i;
        this.c = a87Var;
        this.d = z;
        this.e = hdVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        t94 t94Var = this.a;
        if (t94Var.getText().toString().length() > this.b) {
            gl.A3(t94Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {t94Var.getText()};
        x94 x94Var = this.g;
        tL_textWithEntities.entities = ov6.d0(x94Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        x94Var.a(this.c, tL_textWithEntities, this.d);
        hd[] hdVarArr = this.e;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
        }
        if (hdVarArr[0] == x94.i) {
            x94.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

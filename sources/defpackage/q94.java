package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class q94 implements TextView.OnEditorActionListener {
    public final p94 a;
    public final int b;
    public final s67 c;
    public final boolean d;
    public final ie[] e;
    public final View f;
    public final t94 g;

    public q94(t94 t94Var, p94 p94Var, int i, s67 s67Var, boolean z, ie[] ieVarArr, View view) {
        this.g = t94Var;
        this.a = p94Var;
        this.b = i;
        this.c = s67Var;
        this.d = z;
        this.e = ieVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        p94 p94Var = this.a;
        if (p94Var.getText().toString().length() > this.b) {
            hm.z3(p94Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {p94Var.getText()};
        t94 t94Var = this.g;
        tL_textWithEntities.entities = iu6.d0(t94Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        t94Var.a(this.c, tL_textWithEntities, this.d);
        ie[] ieVarArr = this.e;
        ie ieVar = ieVarArr[0];
        if (ieVar != null) {
            ieVar.dismiss();
        }
        if (ieVarArr[0] == t94.i) {
            t94.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

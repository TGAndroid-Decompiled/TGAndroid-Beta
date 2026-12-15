package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class kb4 implements TextView.OnEditorActionListener {
    public final jb4 a;
    public final int b;
    public final ab7 c;
    public final boolean d;
    public final de[] e;
    public final View f;
    public final nb4 g;

    public kb4(nb4 nb4Var, jb4 jb4Var, int i, ab7 ab7Var, boolean z, de[] deVarArr, View view) {
        this.g = nb4Var;
        this.a = jb4Var;
        this.b = i;
        this.c = ab7Var;
        this.d = z;
        this.e = deVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        jb4 jb4Var = this.a;
        if (jb4Var.getText().toString().length() > this.b) {
            bm.C3(jb4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {jb4Var.getText()};
        nb4 nb4Var = this.g;
        tL_textWithEntities.entities = py6.d0(nb4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        nb4Var.a(this.c, tL_textWithEntities, this.d);
        de[] deVarArr = this.e;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == nb4.i) {
            nb4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

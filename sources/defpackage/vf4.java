package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class vf4 implements TextView.OnEditorActionListener {
    public final uf4 a;
    public final int b;
    public final vh7 c;
    public final boolean d;
    public final df[] e;
    public final View f;
    public final yf4 g;

    public vf4(yf4 yf4Var, uf4 uf4Var, int i, vh7 vh7Var, boolean z, df[] dfVarArr, View view) {
        this.g = yf4Var;
        this.a = uf4Var;
        this.b = i;
        this.c = vh7Var;
        this.d = z;
        this.e = dfVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        uf4 uf4Var = this.a;
        if (uf4Var.getText().toString().length() > this.b) {
            an.E3(uf4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {uf4Var.getText()};
        yf4 yf4Var = this.g;
        tL_textWithEntities.entities = q57.e0(yf4Var.a).Z(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        yf4Var.a(this.c, tL_textWithEntities, this.d);
        df[] dfVarArr = this.e;
        df dfVar = dfVarArr[0];
        if (dfVar != null) {
            dfVar.dismiss();
        }
        if (dfVarArr[0] == yf4.i) {
            yf4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

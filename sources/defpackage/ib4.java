package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ib4 implements TextView.OnEditorActionListener {
    public final hb4 a;
    public final int b;
    public final xa7 c;
    public final boolean d;
    public final de[] e;
    public final View f;
    public final lb4 g;

    public ib4(lb4 lb4Var, hb4 hb4Var, int i, xa7 xa7Var, boolean z, de[] deVarArr, View view) {
        this.g = lb4Var;
        this.a = hb4Var;
        this.b = i;
        this.c = xa7Var;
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
        hb4 hb4Var = this.a;
        if (hb4Var.getText().toString().length() > this.b) {
            bm.C3(hb4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {hb4Var.getText()};
        lb4 lb4Var = this.g;
        tL_textWithEntities.entities = my6.d0(lb4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        lb4Var.a(this.c, tL_textWithEntities, this.d);
        de[] deVarArr = this.e;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == lb4.i) {
            lb4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

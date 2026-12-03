package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class na4 implements TextView.OnEditorActionListener {
    public final ma4 a;
    public final int b;
    public final s87 c;
    public final boolean d;
    public final pd[] e;
    public final View f;
    public final qa4 g;

    public na4(qa4 qa4Var, ma4 ma4Var, int i, s87 s87Var, boolean z, pd[] pdVarArr, View view) {
        this.g = qa4Var;
        this.a = ma4Var;
        this.b = i;
        this.c = s87Var;
        this.d = z;
        this.e = pdVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        ma4 ma4Var = this.a;
        if (ma4Var.getText().toString().length() > this.b) {
            ol.A3(ma4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {ma4Var.getText()};
        qa4 qa4Var = this.g;
        tL_textWithEntities.entities = gw6.d0(qa4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        qa4Var.a(this.c, tL_textWithEntities, this.d);
        pd[] pdVarArr = this.e;
        pd pdVar = pdVarArr[0];
        if (pdVar != null) {
            pdVar.dismiss();
        }
        if (pdVarArr[0] == qa4.i) {
            qa4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

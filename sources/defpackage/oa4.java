package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class oa4 implements TextView.OnEditorActionListener {
    public final na4 a;
    public final int b;
    public final t87 c;
    public final boolean d;
    public final pd[] e;
    public final View f;
    public final ra4 g;

    public oa4(ra4 ra4Var, na4 na4Var, int i, t87 t87Var, boolean z, pd[] pdVarArr, View view) {
        this.g = ra4Var;
        this.a = na4Var;
        this.b = i;
        this.c = t87Var;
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
        na4 na4Var = this.a;
        if (na4Var.getText().toString().length() > this.b) {
            ol.A3(na4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {na4Var.getText()};
        ra4 ra4Var = this.g;
        tL_textWithEntities.entities = hw6.d0(ra4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        ra4Var.a(this.c, tL_textWithEntities, this.d);
        pd[] pdVarArr = this.e;
        pd pdVar = pdVarArr[0];
        if (pdVar != null) {
            pdVar.dismiss();
        }
        if (pdVarArr[0] == ra4.i) {
            ra4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class ra4 implements TextView.OnEditorActionListener {
    public final qa4 a;
    public final int b;
    public final k97 c;
    public final boolean d;
    public final wd[] e;
    public final View f;
    public final ua4 g;

    public ra4(ua4 ua4Var, qa4 qa4Var, int i, k97 k97Var, boolean z, wd[] wdVarArr, View view) {
        this.g = ua4Var;
        this.a = qa4Var;
        this.b = i;
        this.c = k97Var;
        this.d = z;
        this.e = wdVarArr;
        this.f = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        String charSequence;
        if (i != 6) {
            return false;
        }
        qa4 qa4Var = this.a;
        if (qa4Var.getText().toString().length() > this.b) {
            ul.B3(qa4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {qa4Var.getText()};
        ua4 ua4Var = this.g;
        tL_textWithEntities.entities = yw6.d0(ua4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        ua4Var.a(this.c, tL_textWithEntities, this.d);
        wd[] wdVarArr = this.e;
        wd wdVar = wdVarArr[0];
        if (wdVar != null) {
            wdVar.dismiss();
        }
        if (wdVarArr[0] == ua4.i) {
            ua4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

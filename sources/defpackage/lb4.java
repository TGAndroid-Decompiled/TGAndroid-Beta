package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class lb4 implements TextView.OnEditorActionListener {
    public final kb4 a;
    public final int b;
    public final db7 c;
    public final boolean d;
    public final de[] e;
    public final View f;
    public final ob4 g;

    public lb4(ob4 ob4Var, kb4 kb4Var, int i, db7 db7Var, boolean z, de[] deVarArr, View view) {
        this.g = ob4Var;
        this.a = kb4Var;
        this.b = i;
        this.c = db7Var;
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
        kb4 kb4Var = this.a;
        if (kb4Var.getText().toString().length() > this.b) {
            bm.C3(kb4Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {kb4Var.getText()};
        ob4 ob4Var = this.g;
        tL_textWithEntities.entities = sy6.d0(ob4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        ob4Var.a(this.c, tL_textWithEntities, this.d);
        de[] deVarArr = this.e;
        de deVar = deVarArr[0];
        if (deVar != null) {
            deVar.dismiss();
        }
        if (deVarArr[0] == ob4.i) {
            ob4.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

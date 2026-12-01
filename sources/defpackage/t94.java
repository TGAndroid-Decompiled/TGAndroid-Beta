package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class t94 implements TextView.OnEditorActionListener {
    public final s94 a;
    public final int b;
    public final z77 c;
    public final boolean d;
    public final hd[] e;
    public final View f;
    public final w94 g;

    public t94(w94 w94Var, s94 s94Var, int i, z77 z77Var, boolean z, hd[] hdVarArr, View view) {
        this.g = w94Var;
        this.a = s94Var;
        this.b = i;
        this.c = z77Var;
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
        s94 s94Var = this.a;
        if (s94Var.getText().toString().length() > this.b) {
            gl.A3(s94Var);
            return true;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {s94Var.getText()};
        w94 w94Var = this.g;
        tL_textWithEntities.entities = nv6.d0(w94Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence2 = charSequenceArr[0];
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        w94Var.a(this.c, tL_textWithEntities, this.d);
        hd[] hdVarArr = this.e;
        hd hdVar = hdVarArr[0];
        if (hdVar != null) {
            hdVar.dismiss();
        }
        if (hdVarArr[0] == w94.i) {
            w94.i = null;
        }
        View view = this.f;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

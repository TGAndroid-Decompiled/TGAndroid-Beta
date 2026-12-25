package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class pda implements TextView.OnEditorActionListener {
    public final oda a;
    public final int b;
    public final TLRPC.Reaction c;
    public final ef[] d;
    public final View e;

    public pda(oda odaVar, int i, TLRPC.Reaction reaction, ef[] efVarArr, View view) {
        this.a = odaVar;
        this.b = i;
        this.c = reaction;
        this.d = efVarArr;
        this.e = view;
    }

    @Override
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        oda odaVar = this.a;
        String obj = odaVar.getText().toString();
        if (obj.length() > 12) {
            cn.D3(odaVar);
            return true;
        }
        cq7.w1(this.b).C4(pl9.d(this.c), obj);
        ef[] efVarArr = this.d;
        ef efVar = efVarArr[0];
        if (efVar != null) {
            efVar.dismiss();
        }
        if (efVarArr[0] == uda.L) {
            uda.L = null;
        }
        View view = this.e;
        if (view != null) {
            view.requestFocus();
        }
        return true;
    }
}

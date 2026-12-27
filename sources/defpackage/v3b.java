package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class v3b implements Runnable {
    public final byte a;
    public final w3b b;

    public v3b(w3b w3bVar, byte b) {
        this.a = b;
        this.b = w3bVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        w3b w3bVar = this.b;
        switch (b) {
            case 0:
                w3bVar.l0();
                return;
            case 1:
                w3bVar.presentFragment(new SessionsActivity(0));
                return;
            case 2:
                ArrayList j0 = w3bVar.j0();
                if (!j0.isEmpty() && w3bVar.getParentActivity() != null) {
                    int size = j0.size();
                    CharSequence[] charSequenceArr = new CharSequence[size];
                    for (int i = 0; i < size; i++) {
                        TLRPC.User f = mfe.h(((Integer) j0.get(i)).intValue()).f();
                        if (f != null) {
                            str = zfe.r(f);
                        } else {
                            str = "";
                        }
                        charSequenceArr[i] = str;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w3bVar.getParentActivity());
                    String M0 = qo6.M0(2131744855, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    alertDialog$Builder.e(charSequenceArr, new ij((Object) w3bVar, j0, (byte) 14));
                    w3bVar.showDialog(dfVar);
                    return;
                }
                return;
            case 3:
                if (w3bVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(w3bVar.getParentActivity());
                    String M02 = qo6.M0(2131748382, null);
                    df dfVar2 = alertDialog$Builder2.a;
                    dfVar2.V = M02;
                    dfVar2.X = qo6.M0(2131754035, null);
                    alertDialog$Builder2.j(qo6.M0(2131748382, null), new qha(w3bVar, (byte) 8));
                    alertDialog$Builder2.g(qo6.M0(2131752532, null), null);
                    w3bVar.showDialog(dfVar2);
                    TextView textView = (TextView) dfVar2.d(-1);
                    if (textView != null) {
                        textView.setTextColor(ord.v0(null, ord.k7, false));
                        return;
                    }
                    return;
                }
                return;
            default:
                w3bVar.h = false;
                z71 z71Var = w3bVar.d;
                if (z71Var != null) {
                    z71Var.setLoading(false);
                    return;
                }
                return;
        }
    }
}

package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class d3b implements Runnable {
    public final byte a;
    public final e3b b;

    public d3b(e3b e3bVar, byte b) {
        this.a = b;
        this.b = e3bVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        e3b e3bVar = this.b;
        switch (b) {
            case 0:
                e3bVar.k0();
                return;
            case 1:
                e3bVar.presentFragment(new SessionsActivity(0));
                return;
            case 2:
                ArrayList i0 = e3bVar.i0();
                if (!i0.isEmpty() && e3bVar.getParentActivity() != null) {
                    int size = i0.size();
                    CharSequence[] charSequenceArr = new CharSequence[size];
                    for (int i = 0; i < size; i++) {
                        TLRPC.User f = yuc.h(((Integer) i0.get(i)).intValue()).f();
                        if (f != null) {
                            str = lvc.r(f);
                        } else {
                            str = "";
                        }
                        charSequenceArr[i] = str;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(e3bVar.getParentActivity());
                    String M0 = uo6.M0(2131744855, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    alertDialog$Builder.e(charSequenceArr, new jj((Object) e3bVar, i0, (byte) 14));
                    e3bVar.showDialog(efVar);
                    return;
                }
                return;
            case 3:
                if (e3bVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(e3bVar.getParentActivity());
                    String M02 = uo6.M0(2131748382, null);
                    ef efVar2 = alertDialog$Builder2.a;
                    efVar2.V = M02;
                    efVar2.X = uo6.M0(2131754035, null);
                    alertDialog$Builder2.j(uo6.M0(2131748382, null), new cka(e3bVar, (byte) 6));
                    alertDialog$Builder2.g(uo6.M0(2131752532, null), null);
                    e3bVar.showDialog(efVar2);
                    TextView textView = (TextView) efVar2.d(-1);
                    if (textView != null) {
                        textView.setTextColor(d7c.v0(null, d7c.k7, false));
                        return;
                    }
                    return;
                }
                return;
            default:
                e3bVar.h = false;
                d81 d81Var = e3bVar.d;
                if (d81Var != null) {
                    d81Var.setLoading(false);
                    return;
                }
                return;
        }
    }
}

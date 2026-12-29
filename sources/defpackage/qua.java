package defpackage;

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class qua implements Runnable {
    public final byte a;
    public final rua b;

    public qua(rua ruaVar, byte b) {
        this.a = b;
        this.b = ruaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        rua ruaVar = this.b;
        switch (b) {
            case 0:
                ruaVar.l0();
                return;
            case 1:
                ruaVar.presentFragment(new SessionsActivity(0));
                return;
            case 2:
                ArrayList j0 = ruaVar.j0();
                if (!j0.isEmpty() && ruaVar.getParentActivity() != null) {
                    int size = j0.size();
                    CharSequence[] charSequenceArr = new CharSequence[size];
                    for (int i = 0; i < size; i++) {
                        k2d f = t9f.h(((Integer) j0.get(i)).intValue()).f();
                        if (f != null) {
                            str = faf.r(f);
                        } else {
                            str = "";
                        }
                        charSequenceArr[i] = str;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ruaVar.getParentActivity());
                    String M0 = fj6.M0(2131744822, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    alertDialog$Builder.e(charSequenceArr, new zi((Object) ruaVar, j0, (byte) 14));
                    ruaVar.showDialog(zeVar);
                    return;
                }
                return;
            case 3:
                if (ruaVar.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ruaVar.getParentActivity());
                    String M02 = fj6.M0(2131748349, null);
                    ze zeVar2 = alertDialog$Builder2.a;
                    zeVar2.V = M02;
                    zeVar2.X = fj6.M0(2131754035, null);
                    alertDialog$Builder2.j(fj6.M0(2131748349, null), new w6a(ruaVar, (byte) 10));
                    alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                    ruaVar.showDialog(zeVar2);
                    TextView textView = (TextView) zeVar2.d(-1);
                    if (textView != null) {
                        textView.setTextColor(yle.v0(null, yle.k7, false));
                        return;
                    }
                    return;
                }
                return;
            default:
                ruaVar.h = false;
                w61 w61Var = ruaVar.d;
                if (w61Var != null) {
                    w61Var.setLoading(false);
                    return;
                }
                return;
        }
    }
}

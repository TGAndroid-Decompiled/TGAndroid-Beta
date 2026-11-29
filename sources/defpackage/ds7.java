package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.util.SparseArray;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ds7 extends d6 {
    public final Context a;
    public final gs7 b;

    public ds7(gs7 gs7Var, Context context) {
        this.b = gs7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        eoa eoaVar;
        gs7 gs7Var = this.b;
        wqb wqbVar = gs7Var.f;
        SparseArray sparseArray = gs7Var.J;
        if (i == -1) {
            eoaVar = ((e) gs7Var).simpleActionBar;
            if (eoaVar.z()) {
                gs7Var.d0();
                return;
            } else {
                gs7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, gs7Var.getParentActivity());
            String G = nd6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = G;
            ieVar.U = hm.S2(nd6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(nd6.M0(2131752538, null), new c17((byte) 27));
            alertDialog$Builder.j(nd6.M0(2131751531, null), new lh6(this, (byte) 25));
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                asb.X(textView, brb.q7, wqbVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) gs7Var).currentAccount;
                Uri a = ((es7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) gs7Var).currentAccount;
                    Uri a2 = ((es7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            gs7Var.d0();
            gs7Var.i0();
            gs7Var.e.f();
        }
    }
}

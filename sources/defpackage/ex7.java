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
public final class ex7 extends d6 {
    public final Context a;
    public final hx7 b;

    public ex7(hx7 hx7Var, Context context) {
        this.b = hx7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        qta qtaVar;
        hx7 hx7Var = this.b;
        ewb ewbVar = hx7Var.f;
        SparseArray sparseArray = hx7Var.J;
        if (i == -1) {
            qtaVar = ((e) hx7Var).simpleActionBar;
            if (qtaVar.M()) {
                hx7Var.e0();
                return;
            } else {
                hx7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, hx7Var.getParentActivity());
            String G = jh6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = G;
            ceVar.U = am.V2(jh6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(jh6.M0(2131752564, null), new mt7((byte) 6));
            alertDialog$Builder.j(jh6.M0(2131751557, null), new cp6(this, (byte) 23));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, ewbVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) hx7Var).currentAccount;
                Uri a = ((fx7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) hx7Var).currentAccount;
                    Uri a2 = ((fx7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            hx7Var.e0();
            hx7Var.j0();
            hx7Var.e.f();
        }
    }
}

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
public final class fw7 extends d6 {
    public final Context a;
    public final iw7 b;

    public fw7(iw7 iw7Var, Context context) {
        this.b = iw7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        nsa nsaVar;
        iw7 iw7Var = this.b;
        hvb hvbVar = iw7Var.f;
        SparseArray sparseArray = iw7Var.J;
        if (i == -1) {
            nsaVar = ((e) iw7Var).simpleActionBar;
            if (nsaVar.M()) {
                iw7Var.d0();
                return;
            } else {
                iw7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, iw7Var.getParentActivity());
            String G = ag6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = G;
            qdVar.U = pl.U2(ag6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(ag6.M0(2131752562, null), new ms7((byte) 6));
            alertDialog$Builder.j(ag6.M0(2131751555, null), new mq6(this, (byte) 22));
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.q7, hvbVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) iw7Var).currentAccount;
                Uri a = ((gw7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) iw7Var).currentAccount;
                    Uri a2 = ((gw7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            iw7Var.d0();
            iw7Var.i0();
            iw7Var.e.f();
        }
    }
}

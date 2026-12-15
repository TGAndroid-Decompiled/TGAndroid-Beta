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
public final class by7 extends d6 {
    public final Context a;
    public final ey7 b;

    public by7(ey7 ey7Var, Context context) {
        this.b = ey7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        yua yuaVar;
        ey7 ey7Var = this.b;
        rxb rxbVar = ey7Var.f;
        SparseArray sparseArray = ey7Var.J;
        if (i == -1) {
            yuaVar = ((e) ey7Var).simpleActionBar;
            if (yuaVar.M()) {
                ey7Var.e0();
                return;
            } else {
                ey7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, ey7Var.getParentActivity());
            String G = fi6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            de deVar = alertDialog$Builder.a;
            deVar.S = G;
            deVar.U = bm.V2(fi6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(fi6.M0(2131752564, null), new ms7((byte) 7));
            alertDialog$Builder.j(fi6.M0(2131751557, null), new rs6(this, (byte) 22));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, rxbVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) ey7Var).currentAccount;
                Uri a = ((cy7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) ey7Var).currentAccount;
                    Uri a2 = ((cy7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            ey7Var.e0();
            ey7Var.j0();
            ey7Var.e.f();
        }
    }
}

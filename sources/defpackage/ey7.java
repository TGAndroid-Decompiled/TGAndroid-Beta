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
public final class ey7 extends d6 {
    public final Context a;
    public final hy7 b;

    public ey7(hy7 hy7Var, Context context) {
        this.b = hy7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        bva bvaVar;
        hy7 hy7Var = this.b;
        yxb yxbVar = hy7Var.f;
        SparseArray sparseArray = hy7Var.J;
        if (i == -1) {
            bvaVar = ((e) hy7Var).simpleActionBar;
            if (bvaVar.M()) {
                hy7Var.e0();
                return;
            } else {
                hy7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, hy7Var.getParentActivity());
            String G = hi6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            de deVar = alertDialog$Builder.a;
            deVar.S = G;
            deVar.U = bm.V2(hi6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(hi6.M0(2131752564, null), new ps7((byte) 7));
            alertDialog$Builder.j(hi6.M0(2131751557, null), new ts6(this, (byte) 22));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.k7, yxbVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) hy7Var).currentAccount;
                Uri a = ((fy7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) hy7Var).currentAccount;
                    Uri a2 = ((fy7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            hy7Var.e0();
            hy7Var.j0();
            hy7Var.e.f();
        }
    }
}

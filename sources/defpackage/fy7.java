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
public final class fy7 extends d6 {
    public final Context a;
    public final iy7 b;

    public fy7(iy7 iy7Var, Context context) {
        this.b = iy7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        cva cvaVar;
        iy7 iy7Var = this.b;
        ayb aybVar = iy7Var.f;
        SparseArray sparseArray = iy7Var.J;
        if (i == -1) {
            cvaVar = ((e) iy7Var).simpleActionBar;
            if (cvaVar.M()) {
                iy7Var.e0();
                return;
            } else {
                iy7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aybVar, iy7Var.getParentActivity());
            String G = ii6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            de deVar = alertDialog$Builder.a;
            deVar.S = G;
            deVar.U = bm.V2(ii6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(ii6.M0(2131752564, null), new qs7((byte) 7));
            alertDialog$Builder.j(ii6.M0(2131751557, null), new us6(this, (byte) 22));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                gzb.X(textView, eyb.k7, aybVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) iy7Var).currentAccount;
                Uri a = ((gy7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) iy7Var).currentAccount;
                    Uri a2 = ((gy7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            iy7Var.e0();
            iy7Var.j0();
            iy7Var.e.f();
        }
    }
}

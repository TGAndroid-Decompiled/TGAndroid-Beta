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
public final class at7 extends d6 {
    public final Context a;
    public final dt7 b;

    public at7(dt7 dt7Var, Context context) {
        this.b = dt7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        cpa cpaVar;
        dt7 dt7Var = this.b;
        trb trbVar = dt7Var.f;
        SparseArray sparseArray = dt7Var.J;
        if (i == -1) {
            cpaVar = ((e) dt7Var).simpleActionBar;
            if (cpaVar.y()) {
                dt7Var.c0();
                return;
            } else {
                dt7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, dt7Var.getParentActivity());
            String G = xd6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            id idVar = alertDialog$Builder.a;
            idVar.S = G;
            idVar.U = hl.T2(xd6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(xd6.M0(2131752562, null), new xr7((byte) 2));
            alertDialog$Builder.j(xd6.M0(2131751555, null), new fp6(this, (byte) 22));
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, trbVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) dt7Var).currentAccount;
                Uri a = ((bt7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) dt7Var).currentAccount;
                    Uri a2 = ((bt7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            dt7Var.c0();
            dt7Var.h0();
            dt7Var.e.f();
        }
    }
}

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
public final class uu7 extends d6 {
    public final Context a;
    public final xu7 b;

    public uu7(xu7 xu7Var, Context context) {
        this.b = xu7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        ara araVar;
        xu7 xu7Var = this.b;
        rtb rtbVar = xu7Var.f;
        SparseArray sparseArray = xu7Var.J;
        if (i == -1) {
            araVar = ((e) xu7Var).simpleActionBar;
            if (araVar.N()) {
                xu7Var.d0();
                return;
            } else {
                xu7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, xu7Var.getParentActivity());
            String G = of6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            pd pdVar = alertDialog$Builder.a;
            pdVar.S = G;
            pdVar.U = ol.T2(of6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(of6.M0(2131752562, null), new qt7((byte) 1));
            alertDialog$Builder.j(of6.M0(2131751555, null), new zp6(this, (byte) 22));
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, rtbVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) xu7Var).currentAccount;
                Uri a = ((vu7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) xu7Var).currentAccount;
                    Uri a2 = ((vu7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            xu7Var.d0();
            xu7Var.i0();
            xu7Var.e.f();
        }
    }
}

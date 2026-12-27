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
public final class s58 extends d6 {
    public final Context a;
    public final v58 b;

    public s58(v58 v58Var, Context context) {
        this.b = v58Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        n4b n4bVar;
        v58 v58Var = this.b;
        krd krdVar = v58Var.f;
        SparseArray sparseArray = v58Var.M;
        if (i == -1) {
            n4bVar = ((e) v58Var).simpleActionBar;
            if (n4bVar.M()) {
                v58Var.l0();
                return;
            } else {
                v58Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, v58Var.getParentActivity());
            String G = qo6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = G;
            dfVar.X = an.X2(qo6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(qo6.M0(2131752532, null), new bt7((byte) 12));
            alertDialog$Builder.j(qo6.M0(2131751521, null), new cs6(this, (byte) 27));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, krdVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) v58Var).currentAccount;
                Uri a = ((t58) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) v58Var).currentAccount;
                    Uri a2 = ((t58) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            v58Var.l0();
            v58Var.q0();
            v58Var.e.f();
        }
    }
}

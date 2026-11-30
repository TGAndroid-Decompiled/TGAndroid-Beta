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
public final class sr7 extends d6 {
    public final Context a;
    public final vr7 b;

    public sr7(vr7 vr7Var, Context context) {
        this.b = vr7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        vna vnaVar;
        vr7 vr7Var = this.b;
        kqb kqbVar = vr7Var.f;
        SparseArray sparseArray = vr7Var.J;
        if (i == -1) {
            vnaVar = ((e) vr7Var).simpleActionBar;
            if (vnaVar.z()) {
                vr7Var.b0();
                return;
            } else {
                vr7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, vr7Var.getParentActivity());
            String G = sc6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = G;
            hdVar.U = gl.T2(sc6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(sc6.M0(2131752562, null), new l07((byte) 22));
            alertDialog$Builder.j(sc6.M0(2131751555, null), new gn6(this, (byte) 23));
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, kqbVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) vr7Var).currentAccount;
                Uri a = ((tr7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) vr7Var).currentAccount;
                    Uri a2 = ((tr7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            vr7Var.b0();
            vr7Var.g0();
            vr7Var.e.f();
        }
    }
}

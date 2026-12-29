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
public final class sz7 extends c6 {
    public final Context a;
    public final vz7 b;

    public sz7(vz7 vz7Var, Context context) {
        this.b = vz7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        gva gvaVar;
        vz7 vz7Var = this.b;
        ule uleVar = vz7Var.f;
        SparseArray sparseArray = vz7Var.M;
        if (i == -1) {
            gvaVar = ((e) vz7Var).simpleActionBar;
            if (gvaVar.N()) {
                vz7Var.l0();
                return;
            } else {
                vz7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, vz7Var.getParentActivity());
            String G = fj6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = G;
            zeVar.X = nm.X2(fj6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(fj6.M0(2131752532, null), new dn7((byte) 11));
            alertDialog$Builder.j(fj6.M0(2131751521, null), new b96(this, (byte) 29));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, uleVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) vz7Var).currentAccount;
                Uri a = ((tz7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) vz7Var).currentAccount;
                    Uri a2 = ((tz7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            vz7Var.l0();
            vz7Var.q0();
            vz7Var.e.f();
        }
    }
}

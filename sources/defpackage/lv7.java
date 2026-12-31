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
public final class lv7 extends e6 {
    public final Context a;
    public final ov7 b;

    public lv7(ov7 ov7Var, Context context) {
        this.b = ov7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        poa poaVar;
        ov7 ov7Var = this.b;
        wue wueVar = ov7Var.f;
        SparseArray sparseArray = ov7Var.M;
        if (i == -1) {
            poaVar = ((e) ov7Var).simpleActionBar;
            if (poaVar.M()) {
                ov7Var.k0();
                return;
            } else {
                ov7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, ov7Var.getParentActivity());
            String G = rf6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = G;
            bfVar.X = pm.X2(rf6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(rf6.M0(2131752532, null), new xi7((byte) 11));
            alertDialog$Builder.j(rf6.M0(2131751521, null), new kv7(this, (byte) 1));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                bwe.X(textView, ave.k7, wueVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) ov7Var).currentAccount;
                Uri a = ((mv7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) ov7Var).currentAccount;
                    Uri a2 = ((mv7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            ov7Var.k0();
            ov7Var.p0();
            ov7Var.e.f();
        }
    }
}

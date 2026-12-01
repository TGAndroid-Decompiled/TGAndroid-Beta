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
public final class fu7 extends d6 {
    public final Context a;
    public final iu7 b;

    public fu7(iu7 iu7Var, Context context) {
        this.b = iu7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        lqa lqaVar;
        iu7 iu7Var = this.b;
        atb atbVar = iu7Var.f;
        SparseArray sparseArray = iu7Var.J;
        if (i == -1) {
            lqaVar = ((e) iu7Var).simpleActionBar;
            if (lqaVar.N()) {
                iu7Var.d0();
                return;
            } else {
                iu7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, iu7Var.getParentActivity());
            String G = ue6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = G;
            hdVar.U = gl.T2(ue6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(ue6.M0(2131752562, null), new bt7((byte) 2));
            alertDialog$Builder.j(ue6.M0(2131751555, null), new gp6(this, (byte) 22));
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                cub.X(textView, etb.q7, atbVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) iu7Var).currentAccount;
                Uri a = ((gu7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) iu7Var).currentAccount;
                    Uri a2 = ((gu7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            iu7Var.d0();
            iu7Var.i0();
            iu7Var.e.f();
        }
    }
}

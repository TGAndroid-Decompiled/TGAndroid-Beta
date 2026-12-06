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
public final class mw7 extends d6 {
    public final Context a;
    public final pw7 b;

    public mw7(pw7 pw7Var, Context context) {
        this.b = pw7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        ata ataVar;
        pw7 pw7Var = this.b;
        nvb nvbVar = pw7Var.f;
        SparseArray sparseArray = pw7Var.J;
        if (i == -1) {
            ataVar = ((e) pw7Var).simpleActionBar;
            if (ataVar.M()) {
                pw7Var.d0();
                return;
            } else {
                pw7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, pw7Var.getParentActivity());
            String G = fg6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = G;
            wdVar.U = ul.U2(fg6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(fg6.M0(2131752563, null), new ts7((byte) 6));
            alertDialog$Builder.j(fg6.M0(2131751556, null), new sq6(this, (byte) 22));
            TextView textView = (TextView) alertDialog$Builder.o().f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, nvbVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) pw7Var).currentAccount;
                Uri a = ((nw7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) pw7Var).currentAccount;
                    Uri a2 = ((nw7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            pw7Var.d0();
            pw7Var.i0();
            pw7Var.e.f();
        }
    }
}

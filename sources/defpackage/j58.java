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
public final class j58 extends d6 {
    public final Context a;
    public final m58 b;

    public j58(m58 m58Var, Context context) {
        this.b = m58Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        v3b v3bVar;
        m58 m58Var = this.b;
        z6c z6cVar = m58Var.f;
        SparseArray sparseArray = m58Var.M;
        if (i == -1) {
            v3bVar = ((e) m58Var).simpleActionBar;
            if (v3bVar.N()) {
                m58Var.k0();
                return;
            } else {
                m58Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, m58Var.getParentActivity());
            String G = uo6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            ef efVar = alertDialog$Builder.a;
            efVar.V = G;
            efVar.X = cn.W2(uo6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(uo6.M0(2131752532, null), new rs7((byte) 12));
            alertDialog$Builder.j(uo6.M0(2131751521, null), new gs6(this, (byte) 26));
            TextView textView = (TextView) alertDialog$Builder.o().d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, z6cVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) m58Var).currentAccount;
                Uri a = ((k58) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) m58Var).currentAccount;
                    Uri a2 = ((k58) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            m58Var.k0();
            m58Var.p0();
            m58Var.e.f();
        }
    }
}

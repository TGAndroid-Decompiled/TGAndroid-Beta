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
public final class eu7 extends d6 {
    public final Context a;
    public final hu7 b;

    public eu7(hu7 hu7Var, Context context) {
        this.b = hu7Var;
        this.a = context;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        kqa kqaVar;
        hu7 hu7Var = this.b;
        ysb ysbVar = hu7Var.f;
        SparseArray sparseArray = hu7Var.J;
        if (i == -1) {
            kqaVar = ((e) hu7Var).simpleActionBar;
            if (kqaVar.N()) {
                hu7Var.c0();
                return;
            } else {
                hu7Var.finishFragment();
                return;
            }
        }
        if (i == 1) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, hu7Var.getParentActivity());
            String G = ve6.G(sparseArray.size(), "DeleteTones", new Object[0]);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = G;
            hdVar.U = gl.T2(ve6.G(sparseArray.size(), "DeleteTonesMessage", new Object[0]));
            alertDialog$Builder.g(ve6.M0(2131752562, null), new at7((byte) 2));
            alertDialog$Builder.j(ve6.M0(2131751555, null), new hp6(this, (byte) 23));
            TextView textView = (TextView) alertDialog$Builder.o().c(-1);
            if (textView != null) {
                aub.X(textView, ctb.q7, ysbVar);
            }
        } else if (i == 2) {
            int size = sparseArray.size();
            Context context = this.a;
            if (size == 1) {
                Intent intent = new Intent(context, LaunchActivity.class);
                intent.setAction("android.intent.action.SEND");
                i3 = ((e) hu7Var).currentAccount;
                Uri a = ((fu7) sparseArray.valueAt(0)).a(i3);
                if (a != null) {
                    intent.putExtra("android.intent.extra.STREAM", a);
                    context.startActivity(intent);
                }
            } else {
                Intent intent2 = new Intent(context, LaunchActivity.class);
                intent2.setAction("android.intent.action.SEND_MULTIPLE");
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    i2 = ((e) hu7Var).currentAccount;
                    Uri a2 = ((fu7) sparseArray.valueAt(i4)).a(i2);
                    if (a2 != null) {
                        arrayList.add(a2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    context.startActivity(intent2);
                }
            }
            hu7Var.c0();
            hu7Var.h0();
            hu7Var.e.f();
        }
    }
}

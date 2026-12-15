package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class cac implements rf9 {
    public final fac a;

    public cac(fac facVar) {
        this.a = facVar;
    }

    @Override
    public final void c(int i, View view) {
        fac facVar = this.a;
        ArrayList arrayList = facVar.d;
        if (((eac) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -facVar.c);
            bundle.putBoolean("for_select", true);
            z9c z9cVar = new z9c(bundle);
            z9cVar.B0 = facVar.e;
            z9cVar.w = new aac(this);
            facVar.presentFragment(z9cVar);
        }
        if (((eac) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((eac) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", facVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            e49 e49Var = new e49(bundle2, null);
            e49Var.s = new bac(this, tL_forumTopic);
            facVar.presentFragment(e49Var);
        }
        if (((eac) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(facVar.getParentActivity());
            String M0 = hi6.M0(2131747555, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = hi6.M0(2131747556, null);
            alertDialog$Builder.j(hi6.M0(2131751557, null), new aac(this));
            alertDialog$Builder.g(hi6.M0(2131752564, null), null);
            facVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                ezb.X(textView, cyb.k7, null);
            }
        }
    }
}

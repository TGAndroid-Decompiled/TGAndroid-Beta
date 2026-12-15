package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gac implements uf9 {
    public final jac a;

    public gac(jac jacVar) {
        this.a = jacVar;
    }

    @Override
    public final void c(int i, View view) {
        jac jacVar = this.a;
        ArrayList arrayList = jacVar.d;
        if (((iac) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -jacVar.c);
            bundle.putBoolean("for_select", true);
            dac dacVar = new dac(bundle);
            dacVar.B0 = jacVar.e;
            dacVar.w = new eac(this);
            jacVar.presentFragment(dacVar);
        }
        if (((iac) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((iac) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", jacVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            h49 h49Var = new h49(bundle2, null);
            h49Var.s = new fac(this, tL_forumTopic);
            jacVar.presentFragment(h49Var);
        }
        if (((iac) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jacVar.getParentActivity());
            String M0 = ki6.M0(2131747555, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.M0(2131747556, null);
            alertDialog$Builder.j(ki6.M0(2131751557, null), new eac(this));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            jacVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                izb.X(textView, gyb.k7, null);
            }
        }
    }
}

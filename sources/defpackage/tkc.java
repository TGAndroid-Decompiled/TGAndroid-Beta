package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class tkc implements io9 {
    public final wkc a;

    public tkc(wkc wkcVar) {
        this.a = wkcVar;
    }

    @Override
    public final void d(int i, View view) {
        wkc wkcVar = this.a;
        ArrayList arrayList = wkcVar.d;
        if (((vkc) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -wkcVar.c);
            bundle.putBoolean("for_select", true);
            qkc qkcVar = new qkc(bundle);
            qkcVar.E0 = wkcVar.e;
            qkcVar.w = new rkc(this);
            wkcVar.presentFragment(qkcVar);
        }
        if (((vkc) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((vkc) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", wkcVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            rc9 rc9Var = new rc9(bundle2, null);
            rc9Var.s = new skc(this, tL_forumTopic);
            wkcVar.presentFragment(rc9Var);
        }
        if (((vkc) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wkcVar.getParentActivity());
            String M0 = xo6.M0(2131747475, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = xo6.M0(2131747476, null);
            alertDialog$Builder.j(xo6.M0(2131751521, null), new rkc(this));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            wkcVar.showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                n9c.X(textView, l8c.k7, null);
            }
        }
    }
}

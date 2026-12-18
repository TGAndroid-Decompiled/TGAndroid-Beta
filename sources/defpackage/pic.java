package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pic implements pm9 {
    public final sic a;

    public pic(sic sicVar) {
        this.a = sicVar;
    }

    @Override
    public final void d(int i, View view) {
        sic sicVar = this.a;
        ArrayList arrayList = sicVar.d;
        if (((ric) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -sicVar.c);
            bundle.putBoolean("for_select", true);
            lic licVar = new lic(bundle);
            licVar.E0 = sicVar.e;
            licVar.w = new mic(this);
            sicVar.presentFragment(licVar);
        }
        if (((ric) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((ric) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", sicVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            za9 za9Var = new za9(bundle2, null);
            za9Var.s = new oic(this, tL_forumTopic);
            sicVar.presentFragment(za9Var);
        }
        if (((ric) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sicVar.getParentActivity());
            String M0 = on6.M0(2131747519, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131747520, null);
            alertDialog$Builder.j(on6.M0(2131751557, null), new mic(this));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            sicVar.showDialog(eeVar);
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, null);
            }
        }
    }
}

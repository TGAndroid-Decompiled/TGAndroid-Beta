package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class eac implements sf9 {
    public final hac a;

    public eac(hac hacVar) {
        this.a = hacVar;
    }

    @Override
    public final void c(int i, View view) {
        hac hacVar = this.a;
        ArrayList arrayList = hacVar.d;
        if (((gac) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -hacVar.c);
            bundle.putBoolean("for_select", true);
            bac bacVar = new bac(bundle);
            bacVar.B0 = hacVar.e;
            bacVar.w = new cac(this);
            hacVar.presentFragment(bacVar);
        }
        if (((gac) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((gac) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", hacVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            f49 f49Var = new f49(bundle2, null);
            f49Var.s = new dac(this, tL_forumTopic);
            hacVar.presentFragment(f49Var);
        }
        if (((gac) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hacVar.getParentActivity());
            String M0 = ii6.M0(2131747555, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ii6.M0(2131747556, null);
            alertDialog$Builder.j(ii6.M0(2131751557, null), new cac(this));
            alertDialog$Builder.g(ii6.M0(2131752564, null), null);
            hacVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                gzb.X(textView, eyb.k7, null);
            }
        }
    }
}

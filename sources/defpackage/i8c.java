package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class i8c implements ve9 {
    public final l8c a;

    public i8c(l8c l8cVar) {
        this.a = l8cVar;
    }

    @Override
    public final void d(int i, View view) {
        l8c l8cVar = this.a;
        ArrayList arrayList = l8cVar.d;
        if (((k8c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -l8cVar.c);
            bundle.putBoolean("for_select", true);
            f8c f8cVar = new f8c(bundle);
            f8cVar.B0 = l8cVar.e;
            f8cVar.w = new g8c(this);
            l8cVar.presentFragment(f8cVar);
        }
        if (((k8c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((k8c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", l8cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            k39 k39Var = new k39(bundle2, null);
            k39Var.s = new h8c(this, tL_forumTopic);
            l8cVar.presentFragment(k39Var);
        }
        if (((k8c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l8cVar.getParentActivity());
            String M0 = kh6.M0(2131747579, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131747580, null);
            alertDialog$Builder.j(kh6.M0(2131751556, null), new g8c(this));
            alertDialog$Builder.g(kh6.M0(2131752563, null), null);
            l8cVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                lxb.X(textView, nwb.q7, null);
            }
        }
    }
}

package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class u5c implements ac9 {
    public final x5c a;

    public u5c(x5c x5cVar) {
        this.a = x5cVar;
    }

    @Override
    public final void c(int i, View view) {
        x5c x5cVar = this.a;
        ArrayList arrayList = x5cVar.d;
        if (((w5c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -x5cVar.c);
            bundle.putBoolean("for_select", true);
            r5c r5cVar = new r5c(bundle);
            r5cVar.B0 = x5cVar.e;
            r5cVar.w = new s5c(this);
            x5cVar.presentFragment(r5cVar);
        }
        if (((w5c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((w5c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", x5cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            k09 k09Var = new k09(bundle2, null);
            k09Var.s = new t5c(this, tL_forumTopic);
            x5cVar.presentFragment(k09Var);
        }
        if (((w5c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x5cVar.getParentActivity());
            String M0 = qf6.M0(2131747627, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131747628, null);
            alertDialog$Builder.j(qf6.M0(2131751555, null), new s5c(this));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            x5cVar.showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
            }
        }
    }
}

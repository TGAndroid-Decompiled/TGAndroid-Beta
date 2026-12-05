package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class i7c implements hd9 {
    public final l7c a;

    public i7c(l7c l7cVar) {
        this.a = l7cVar;
    }

    @Override
    public final void c(int i, View view) {
        l7c l7cVar = this.a;
        ArrayList arrayList = l7cVar.d;
        if (((k7c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -l7cVar.c);
            bundle.putBoolean("for_select", true);
            f7c f7cVar = new f7c(bundle);
            f7cVar.B0 = l7cVar.e;
            f7cVar.w = new g7c(this);
            l7cVar.presentFragment(f7cVar);
        }
        if (((k7c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((k7c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", l7cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            r19 r19Var = new r19(bundle2, null);
            r19Var.s = new h7c(this, tL_forumTopic);
            l7cVar.presentFragment(r19Var);
        }
        if (((k7c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l7cVar.getParentActivity());
            String M0 = ag6.M0(2131747587, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131747588, null);
            alertDialog$Builder.j(ag6.M0(2131751555, null), new g7c(this));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
            l7cVar.showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                jwb.X(textView, lvb.q7, null);
            }
        }
    }
}

package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class c8c implements me9 {
    public final f8c a;

    public c8c(f8c f8cVar) {
        this.a = f8cVar;
    }

    @Override
    public final void d(int i, View view) {
        f8c f8cVar = this.a;
        ArrayList arrayList = f8cVar.d;
        if (((e8c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -f8cVar.c);
            bundle.putBoolean("for_select", true);
            z7c z7cVar = new z7c(bundle);
            z7cVar.B0 = f8cVar.e;
            z7cVar.w = new a8c(this);
            f8cVar.presentFragment(z7cVar);
        }
        if (((e8c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((e8c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", f8cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            z29 z29Var = new z29(bundle2, null);
            z29Var.s = new b8c(this, tL_forumTopic);
            f8cVar.presentFragment(z29Var);
        }
        if (((e8c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(f8cVar.getParentActivity());
            String M0 = jh6.M0(2131747571, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131747572, null);
            alertDialog$Builder.j(jh6.M0(2131751557, null), new a8c(this));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            f8cVar.showDialog(ceVar);
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, null);
            }
        }
    }
}

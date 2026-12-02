package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class b5c implements ib9 {
    public final e5c a;

    public b5c(e5c e5cVar) {
        this.a = e5cVar;
    }

    @Override
    public final void c(int i, View view) {
        e5c e5cVar = this.a;
        ArrayList arrayList = e5cVar.d;
        if (((d5c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -e5cVar.c);
            bundle.putBoolean("for_select", true);
            y4c y4cVar = new y4c(bundle);
            y4cVar.B0 = e5cVar.e;
            y4cVar.w = new z4c(this);
            e5cVar.presentFragment(y4cVar);
        }
        if (((d5c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((d5c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", e5cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            sz8 sz8Var = new sz8(bundle2, null);
            sz8Var.s = new a5c(this, tL_forumTopic);
            e5cVar.presentFragment(sz8Var);
        }
        if (((d5c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(e5cVar.getParentActivity());
            String M0 = ue6.M0(2131747627, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131747628, null);
            alertDialog$Builder.j(ue6.M0(2131751555, null), new z4c(this));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            e5cVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.q7, null);
            }
        }
    }
}

package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class vcc implements ph9 {
    public final ycc a;

    public vcc(ycc yccVar) {
        this.a = yccVar;
    }

    @Override
    public final void e(int i, View view) {
        ycc yccVar = this.a;
        ArrayList arrayList = yccVar.d;
        if (((xcc) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -yccVar.c);
            bundle.putBoolean("for_select", true);
            scc sccVar = new scc(bundle);
            sccVar.B0 = yccVar.e;
            sccVar.w = new tcc(this);
            yccVar.presentFragment(sccVar);
        }
        if (((xcc) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((xcc) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", yccVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            b69 b69Var = new b69(bundle2, null);
            b69Var.s = new ucc(this, tL_forumTopic);
            yccVar.presentFragment(b69Var);
        }
        if (((xcc) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yccVar.getParentActivity());
            String M0 = wi6.M0(2131747506, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131747507, null);
            alertDialog$Builder.j(wi6.M0(2131751554, null), new tcc(this));
            alertDialog$Builder.g(wi6.M0(2131752564, null), null);
            yccVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                r1c.X(textView, p0c.k7, null);
            }
        }
    }
}

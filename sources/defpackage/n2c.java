package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class n2c implements z89 {
    public final q2c a;

    public n2c(q2c q2cVar) {
        this.a = q2cVar;
    }

    @Override
    public final void e(int i, View view) {
        q2c q2cVar = this.a;
        ArrayList arrayList = q2cVar.d;
        if (((p2c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -q2cVar.c);
            bundle.putBoolean("for_select", true);
            k2c k2cVar = new k2c(bundle);
            k2cVar.B0 = q2cVar.e;
            k2cVar.w = new l2c(this);
            q2cVar.presentFragment(k2cVar);
        }
        if (((p2c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((p2c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", q2cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            fx8 fx8Var = new fx8(bundle2, null);
            fx8Var.s = new m2c(this, tL_forumTopic);
            q2cVar.presentFragment(fx8Var);
        }
        if (((p2c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2cVar.getParentActivity());
            String M0 = sc6.M0(2131747632, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131747633, null);
            alertDialog$Builder.j(sc6.M0(2131751555, null), new l2c(this));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            q2cVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                nrb.X(textView, pqb.q7, null);
            }
        }
    }
}

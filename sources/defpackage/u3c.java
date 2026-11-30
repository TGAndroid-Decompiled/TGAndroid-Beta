package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class u3c implements fa9 {
    public final x3c a;

    public u3c(x3c x3cVar) {
        this.a = x3cVar;
    }

    @Override
    public final void d(int i, View view) {
        x3c x3cVar = this.a;
        ArrayList arrayList = x3cVar.d;
        if (((w3c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -x3cVar.c);
            bundle.putBoolean("for_select", true);
            r3c r3cVar = new r3c(bundle);
            r3cVar.B0 = x3cVar.e;
            r3cVar.w = new s3c(this);
            x3cVar.presentFragment(r3cVar);
        }
        if (((w3c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((w3c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", x3cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            oy8 oy8Var = new oy8(bundle2, null);
            oy8Var.s = new t3c(this, tL_forumTopic);
            x3cVar.presentFragment(oy8Var);
        }
        if (((w3c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x3cVar.getParentActivity());
            String M0 = xd6.M0(2131747632, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131747633, null);
            alertDialog$Builder.j(xd6.M0(2131751555, null), new s3c(this));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            x3cVar.showDialog(idVar);
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, null);
            }
        }
    }
}

package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class v9c implements of9 {
    public final y9c a;

    public v9c(y9c y9cVar) {
        this.a = y9cVar;
    }

    @Override
    public final void c(int i, View view) {
        y9c y9cVar = this.a;
        ArrayList arrayList = y9cVar.d;
        if (((x9c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -y9cVar.c);
            bundle.putBoolean("for_select", true);
            s9c s9cVar = new s9c(bundle);
            s9cVar.B0 = y9cVar.e;
            s9cVar.w = new t9c(this);
            y9cVar.presentFragment(s9cVar);
        }
        if (((x9c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((x9c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", y9cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            b49 b49Var = new b49(bundle2, null);
            b49Var.s = new u9c(this, tL_forumTopic);
            y9cVar.presentFragment(b49Var);
        }
        if (((x9c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(y9cVar.getParentActivity());
            String M0 = fi6.M0(2131747555, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = fi6.M0(2131747556, null);
            alertDialog$Builder.j(fi6.M0(2131751557, null), new t9c(this));
            alertDialog$Builder.g(fi6.M0(2131752564, null), null);
            y9cVar.showDialog(deVar);
            TextView textView = (TextView) deVar.d(-1);
            if (textView != null) {
                xyb.X(textView, vxb.k7, null);
            }
        }
    }
}

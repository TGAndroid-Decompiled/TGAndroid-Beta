package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class o7c implements qd9 {
    public final r7c a;

    public o7c(r7c r7cVar) {
        this.a = r7cVar;
    }

    @Override
    public final void d(int i, View view) {
        r7c r7cVar = this.a;
        ArrayList arrayList = r7cVar.d;
        if (((q7c) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -r7cVar.c);
            bundle.putBoolean("for_select", true);
            l7c l7cVar = new l7c(bundle);
            l7cVar.B0 = r7cVar.e;
            l7cVar.w = new m7c(this);
            r7cVar.presentFragment(l7cVar);
        }
        if (((q7c) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((q7c) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", r7cVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            a29 a29Var = new a29(bundle2, null);
            a29Var.s = new n7c(this, tL_forumTopic);
            r7cVar.presentFragment(a29Var);
        }
        if (((q7c) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r7cVar.getParentActivity());
            String M0 = fg6.M0(2131747588, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131747589, null);
            alertDialog$Builder.j(fg6.M0(2131751556, null), new m7c(this));
            alertDialog$Builder.g(fg6.M0(2131752563, null), null);
            r7cVar.showDialog(wdVar);
            TextView textView = (TextView) wdVar.f(-1);
            if (textView != null) {
                qwb.X(textView, svb.q7, null);
            }
        }
    }
}

package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class aye implements qg9 {
    public final dye a;

    public aye(dye dyeVar) {
        this.a = dyeVar;
    }

    @Override
    public final void f(int i, View view) {
        dye dyeVar = this.a;
        ArrayList arrayList = dyeVar.d;
        if (((cye) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -dyeVar.c);
            bundle.putBoolean("for_select", true);
            xxe xxeVar = new xxe(bundle);
            xxeVar.E0 = dyeVar.e;
            xxeVar.w = new yxe(this);
            dyeVar.presentFragment(xxeVar);
        }
        if (((cye) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((cye) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", dyeVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            j59 j59Var = new j59(bundle2, null);
            j59Var.s = new zxe(this, tL_forumTopic);
            dyeVar.presentFragment(j59Var);
        }
        if (((cye) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dyeVar.getParentActivity());
            String M0 = fj6.M0(2131747445, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131747446, null);
            alertDialog$Builder.j(fj6.M0(2131751521, null), new yxe(this));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            dyeVar.showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, null);
            }
        }
    }
}

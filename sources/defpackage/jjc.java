package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jjc implements in9 {
    public final mjc a;

    public jjc(mjc mjcVar) {
        this.a = mjcVar;
    }

    @Override
    public final void d(int i, View view) {
        mjc mjcVar = this.a;
        ArrayList arrayList = mjcVar.d;
        if (((ljc) arrayList.get(i)).a == 1) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", -mjcVar.c);
            bundle.putBoolean("for_select", true);
            gjc gjcVar = new gjc(bundle);
            gjcVar.E0 = mjcVar.e;
            gjcVar.w = new hjc(this);
            mjcVar.presentFragment(gjcVar);
        }
        if (((ljc) arrayList.get(i)).a == 2) {
            TLRPC.TL_forumTopic tL_forumTopic = ((ljc) arrayList.get(i)).c;
            Bundle bundle2 = new Bundle();
            bundle2.putLong("dialog_id", mjcVar.c);
            bundle2.putLong("topic_id", tL_forumTopic.id);
            bundle2.putBoolean("exception", false);
            sb9 sb9Var = new sb9(bundle2, null);
            sb9Var.s = new ijc(this, tL_forumTopic);
            mjcVar.presentFragment(sb9Var);
        }
        if (((ljc) arrayList.get(i)).a == 4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mjcVar.getParentActivity());
            String M0 = uo6.M0(2131747478, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131747479, null);
            alertDialog$Builder.j(uo6.M0(2131751521, null), new hjc(this));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            mjcVar.showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, null);
            }
        }
    }
}

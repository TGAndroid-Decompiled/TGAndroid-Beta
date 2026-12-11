package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pg3 implements Runnable {
    public final byte a;
    public final vg3 b;

    public pg3(vg3 vg3Var, byte b) {
        this.a = b;
        this.b = vg3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        vg3 vg3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                vg3Var.Y0(false);
                return;
            default:
                Context context2 = vg3Var.getContext();
                ewb ewbVar = vg3Var.H0;
                int i = vg3Var.a;
                long j = vg3Var.h2;
                ArrayList<Long> arrayList = vg3Var.i2.joined_chat_ids;
                qg3 qg3Var = new qg3(vg3Var, (byte) 5);
                Pattern pattern = ck.a;
                LinearLayout j2 = gp9.j(context2, 1);
                ce[] ceVarArr = new ce[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context2);
                String M0 = jh6.M0(2131751918, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = am.V2(jh6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", fi3.r(i, j)));
                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    ce ceVar2 = ceVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat M02 = li7.s1(i).M0(l2);
                    TLRPC.ChatFull N0 = li7.s1(i).N0(longValue);
                    if (M02 == null) {
                        ceVar = ceVar2;
                    } else {
                        m91 m91Var = new m91(ewbVar, context2, z2);
                        int i3 = size;
                        ((TextView) m91Var.c).setText(fi3.l(M02));
                        TextView textView = (TextView) m91Var.d;
                        if (N0 != null) {
                            context = context2;
                            z = false;
                            charSequence = jh6.G(N0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((lf0) m91Var.b).g(M02, new zc0(M02));
                        m91Var.setBackground(jwb.M0(z));
                        m91Var.setOnClickListener(new wg(ceVarArr, qg3Var, longValue, (byte) 1));
                        j2.addView(m91Var, b1f.o(-1, -2));
                        ceVar = ceVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                ce ceVar3 = ceVar;
                ceVarArr[z2 ? 1 : 0] = ceVar3;
                ceVar3.show();
                return;
        }
    }
}

package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pf3 implements Runnable {
    public final byte a;
    public final vf3 b;

    public pf3(vf3 vf3Var, byte b) {
        this.a = b;
        this.b = vf3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        vf3 vf3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                vf3Var.e1(false);
                return;
            default:
                Context context2 = vf3Var.getContext();
                wqb wqbVar = vf3Var.J0;
                int i = vf3Var.a;
                long j = vf3Var.l2;
                ArrayList<Long> arrayList = vf3Var.m2.joined_chat_ids;
                qf3 qf3Var = new qf3(vf3Var, (byte) 5);
                Pattern pattern = jk.a;
                LinearLayout j2 = mk9.j(context2, 1);
                ie[] ieVarArr = new ie[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context2);
                String M0 = nd6.M0(2131751892, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = hm.S2(nd6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", fh3.r(i, j)));
                alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    ie ieVar2 = ieVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat N0 = ye7.t1(i).N0(l2);
                    TLRPC.ChatFull O0 = ye7.t1(i).O0(longValue);
                    if (N0 == null) {
                        ieVar = ieVar2;
                    } else {
                        d91 d91Var = new d91(wqbVar, context2, z2);
                        int i3 = size;
                        ((TextView) d91Var.c).setText(fh3.l(N0));
                        TextView textView = (TextView) d91Var.d;
                        if (O0 != null) {
                            context = context2;
                            z = false;
                            charSequence = nd6.G(O0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((df0) d91Var.b).g(N0, new rc0(N0));
                        d91Var.setBackground(brb.L0(z));
                        d91Var.setOnClickListener(new dh(ieVarArr, qf3Var, longValue, (byte) 1));
                        j2.addView(d91Var, dve.o(-1, -2));
                        ieVar = ieVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                ie ieVar3 = ieVar;
                ieVarArr[z2 ? 1 : 0] = ieVar3;
                ieVar3.show();
                return;
        }
    }
}

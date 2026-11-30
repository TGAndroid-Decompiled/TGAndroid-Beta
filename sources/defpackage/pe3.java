package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pe3 implements Runnable {
    public final byte a;
    public final ve3 b;

    public pe3(ve3 ve3Var, byte b) {
        this.a = b;
        this.b = ve3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        ve3 ve3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                ve3Var.e1(false);
                return;
            default:
                Context context2 = ve3Var.getContext();
                kqb kqbVar = ve3Var.J0;
                int i = ve3Var.a;
                long j = ve3Var.l2;
                ArrayList<Long> arrayList = ve3Var.m2.joined_chat_ids;
                qe3 qe3Var = new qe3(ve3Var, (byte) 5);
                Pattern pattern = ij.a;
                LinearLayout j2 = ck9.j(context2, 1);
                hd[] hdVarArr = new hd[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context2);
                String M0 = sc6.M0(2131751916, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(sc6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", fg3.r(i, j)));
                alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    hd hdVar2 = hdVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat M02 = ce7.s1(i).M0(l2);
                    TLRPC.ChatFull N0 = ce7.s1(i).N0(longValue);
                    if (M02 == null) {
                        hdVar = hdVar2;
                    } else {
                        c81 c81Var = new c81(kqbVar, context2, z2);
                        int i3 = size;
                        ((TextView) c81Var.c).setText(fg3.l(M02));
                        TextView textView = (TextView) c81Var.d;
                        if (N0 != null) {
                            context = context2;
                            z = false;
                            charSequence = sc6.G(N0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((de0) c81Var.b).g(M02, new rb0(M02));
                        c81Var.setBackground(pqb.L0(z));
                        c81Var.setOnClickListener(new cg(hdVarArr, qe3Var, longValue, (byte) 1));
                        j2.addView(c81Var, que.o(-1, -2));
                        hdVar = hdVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                hd hdVar3 = hdVar;
                hdVarArr[z2 ? 1 : 0] = hdVar3;
                hdVar3.show();
                return;
        }
    }
}

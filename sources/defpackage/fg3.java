package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fg3 implements Runnable {
    public final byte a;
    public final lg3 b;

    public fg3(lg3 lg3Var, byte b) {
        this.a = b;
        this.b = lg3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        lg3 lg3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                lg3Var.Y0(false);
                return;
            default:
                Context context2 = lg3Var.getContext();
                hvb hvbVar = lg3Var.H0;
                int i = lg3Var.a;
                long j = lg3Var.h2;
                ArrayList<Long> arrayList = lg3Var.i2.joined_chat_ids;
                gg3 gg3Var = new gg3(lg3Var, (byte) 5);
                Pattern pattern = rj.a;
                LinearLayout i2 = io9.i(context2, 1);
                qd[] qdVarArr = new qd[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context2);
                String M0 = ag6.M0(2131751916, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = pl.U2(ag6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", uh3.r(i, j)));
                alertDialog$Builder.j(ag6.M0(2131747505, null), null);
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.n(i2);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Long l = arrayList.get(i3);
                    i3++;
                    Long l2 = l;
                    qd qdVar2 = qdVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat M02 = kh7.s1(i).M0(l2);
                    TLRPC.ChatFull N0 = kh7.s1(i).N0(longValue);
                    if (M02 == null) {
                        qdVar = qdVar2;
                    } else {
                        b91 b91Var = new b91(hvbVar, context2, z2);
                        int i4 = size;
                        ((TextView) b91Var.c).setText(uh3.l(M02));
                        TextView textView = (TextView) b91Var.d;
                        if (N0 != null) {
                            context = context2;
                            z = false;
                            charSequence = ag6.G(N0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((bf0) b91Var.b).g(M02, new pc0(M02));
                        b91Var.setBackground(lvb.L0(z));
                        b91Var.setOnClickListener(new lg(qdVarArr, gg3Var, longValue, (byte) 1));
                        i2.addView(b91Var, j0f.o(-1, -2));
                        qdVar = qdVar2;
                        z2 = z;
                        context2 = context;
                        size = i4;
                    }
                }
                qd qdVar3 = qdVar;
                qdVarArr[z2 ? 1 : 0] = qdVar3;
                qdVar3.show();
                return;
        }
    }
}

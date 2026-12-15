package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bh3 implements Runnable {
    public final byte a;
    public final hh3 b;

    public bh3(hh3 hh3Var, byte b) {
        this.a = b;
        this.b = hh3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        hh3 hh3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                hh3Var.Y0(false);
                return;
            default:
                Context context2 = hh3Var.getContext();
                rxb rxbVar = hh3Var.H0;
                int i = hh3Var.a;
                long j = hh3Var.h2;
                ArrayList<Long> arrayList = hh3Var.i2.joined_chat_ids;
                ch3 ch3Var = new ch3(hh3Var, (byte) 5);
                Pattern pattern = dk.a;
                LinearLayout i2 = ms9.i(context2, 1);
                de[] deVarArr = new de[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context2);
                String M0 = fi6.M0(2131751918, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.V2(fi6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", ri3.r(i, j)));
                alertDialog$Builder.j(fi6.M0(2131747473, null), null);
                alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder.n(i2);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Long l = arrayList.get(i3);
                    i3++;
                    Long l2 = l;
                    de deVar2 = deVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat M02 = ij7.s1(i).M0(l2);
                    TLRPC.ChatFull N0 = ij7.s1(i).N0(longValue);
                    if (M02 == null) {
                        deVar = deVar2;
                    } else {
                        p91 p91Var = new p91(rxbVar, context2, z2);
                        int i4 = size;
                        ((TextView) p91Var.c).setText(ri3.l(M02));
                        TextView textView = (TextView) p91Var.d;
                        if (N0 != null) {
                            context = context2;
                            z = false;
                            charSequence = fi6.G(N0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((mf0) p91Var.b).g(M02, new ad0(M02));
                        p91Var.setBackground(vxb.K0(z));
                        p91Var.setOnClickListener(new xg(deVarArr, ch3Var, longValue, (byte) 1));
                        i2.addView(p91Var, x2f.o(-1, -2));
                        deVar = deVar2;
                        z2 = z;
                        context2 = context;
                        size = i4;
                    }
                }
                de deVar3 = deVar;
                deVarArr[z2 ? 1 : 0] = deVar3;
                deVar3.show();
                return;
        }
    }
}

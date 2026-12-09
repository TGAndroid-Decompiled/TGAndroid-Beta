package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qg3 implements Runnable {
    public final byte a;
    public final wg3 b;

    public qg3(wg3 wg3Var, byte b) {
        this.a = b;
        this.b = wg3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        wg3 wg3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                wg3Var.Y0(false);
                return;
            default:
                Context context2 = wg3Var.getContext();
                iwb iwbVar = wg3Var.H0;
                int i = wg3Var.a;
                long j = wg3Var.h2;
                ArrayList<Long> arrayList = wg3Var.i2.joined_chat_ids;
                rg3 rg3Var = new rg3(wg3Var, (byte) 5);
                Pattern pattern = dk.a;
                LinearLayout j2 = op9.j(context2, 1);
                de[] deVarArr = new de[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context2);
                String M0 = kh6.M0(2131751917, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = bm.V2(kh6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", gi3.r(i, j)));
                alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    de deVar2 = deVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat M02 = xi7.s1(i).M0(l2);
                    TLRPC.ChatFull N0 = xi7.s1(i).N0(longValue);
                    if (M02 == null) {
                        deVar = deVar2;
                    } else {
                        m91 m91Var = new m91(iwbVar, context2, z2);
                        int i3 = size;
                        ((TextView) m91Var.c).setText(gi3.l(M02));
                        TextView textView = (TextView) m91Var.d;
                        if (N0 != null) {
                            context = context2;
                            z = false;
                            charSequence = kh6.G(N0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((lf0) m91Var.b).g(M02, new zc0(M02));
                        m91Var.setBackground(nwb.M0(z));
                        m91Var.setOnClickListener(new xg(deVarArr, rg3Var, longValue, (byte) 1));
                        j2.addView(m91Var, k1f.o(-1, -2));
                        deVar = deVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                de deVar3 = deVar;
                deVarArr[z2 ? 1 : 0] = deVar3;
                deVar3.show();
                return;
        }
    }
}

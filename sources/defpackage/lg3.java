package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class lg3 implements Runnable {
    public final byte a;
    public final rg3 b;

    public lg3(rg3 rg3Var, byte b) {
        this.a = b;
        this.b = rg3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        rg3 rg3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                rg3Var.Y0(false);
                return;
            default:
                Context context2 = rg3Var.getContext();
                nvb nvbVar = rg3Var.H0;
                int i = rg3Var.a;
                long j = rg3Var.h2;
                ArrayList<Long> arrayList = rg3Var.i2.joined_chat_ids;
                mg3 mg3Var = new mg3(rg3Var, (byte) 5);
                Pattern pattern = xj.a;
                LinearLayout j2 = to9.j(context2, 1);
                wd[] wdVarArr = new wd[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context2);
                String M0 = fg6.M0(2131751917, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = ul.U2(fg6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", ai3.r(i, j)));
                alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    wd wdVar2 = wdVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat M02 = qh7.s1(i).M0(l2);
                    TLRPC.ChatFull N0 = qh7.s1(i).N0(longValue);
                    if (M02 == null) {
                        wdVar = wdVar2;
                    } else {
                        g91 g91Var = new g91(nvbVar, context2, z2);
                        int i3 = size;
                        ((TextView) g91Var.c).setText(ai3.l(M02));
                        TextView textView = (TextView) g91Var.d;
                        if (N0 != null) {
                            context = context2;
                            z = false;
                            charSequence = fg6.G(N0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((gf0) g91Var.b).g(M02, new uc0(M02));
                        g91Var.setBackground(svb.M0(z));
                        g91Var.setOnClickListener(new rg(wdVarArr, mg3Var, longValue, (byte) 1));
                        j2.addView(g91Var, n0f.o(-1, -2));
                        wdVar = wdVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                wd wdVar3 = wdVar;
                wdVarArr[z2 ? 1 : 0] = wdVar3;
                wdVar3.show();
                return;
        }
    }
}

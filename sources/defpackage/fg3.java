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
                stb stbVar = lg3Var.H0;
                int i = lg3Var.a;
                long j = lg3Var.h2;
                ArrayList<Long> arrayList = lg3Var.i2.joined_chat_ids;
                gg3 gg3Var = new gg3(lg3Var, (byte) 5);
                Pattern pattern = qj.a;
                LinearLayout j2 = dn9.j(context2, 1);
                pd[] pdVarArr = new pd[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context2);
                String M0 = pf6.M0(2131751916, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = ol.T2(pf6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", uh3.r(i, j)));
                alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    pd pdVar2 = pdVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat M02 = zg7.s1(i).M0(l2);
                    TLRPC.ChatFull N0 = zg7.s1(i).N0(longValue);
                    if (M02 == null) {
                        pdVar = pdVar2;
                    } else {
                        a91 a91Var = new a91(stbVar, context2, z2);
                        int i3 = size;
                        ((TextView) a91Var.c).setText(uh3.l(M02));
                        TextView textView = (TextView) a91Var.d;
                        if (N0 != null) {
                            context = context2;
                            z = false;
                            charSequence = pf6.G(N0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((af0) a91Var.b).g(M02, new oc0(M02));
                        a91Var.setBackground(xtb.L0(z));
                        a91Var.setOnClickListener(new kg(pdVarArr, gg3Var, longValue, (byte) 1));
                        j2.addView(a91Var, tye.o(-1, -2));
                        pdVar = pdVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                pd pdVar3 = pdVar;
                pdVarArr[z2 ? 1 : 0] = pdVar3;
                pdVar3.show();
                return;
        }
    }
}

package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class mf3 implements Runnable {
    public final byte a;
    public final sf3 b;

    public mf3(sf3 sf3Var, byte b) {
        this.a = b;
        this.b = sf3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        sf3 sf3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                sf3Var.Y0(false);
                return;
            default:
                Context context2 = sf3Var.getContext();
                atb atbVar = sf3Var.H0;
                int i = sf3Var.a;
                long j = sf3Var.h2;
                ArrayList<Long> arrayList = sf3Var.i2.joined_chat_ids;
                nf3 nf3Var = new nf3(sf3Var, (byte) 5);
                Pattern pattern = ij.a;
                LinearLayout i2 = nm9.i(context2, 1);
                hd[] hdVarArr = new hd[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context2);
                String M0 = ue6.M0(2131751916, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = gl.T2(ue6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", bh3.r(i, j)));
                alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.n(i2);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Long l = arrayList.get(i3);
                    i3++;
                    Long l2 = l;
                    hd hdVar2 = hdVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat M02 = fg7.s1(i).M0(l2);
                    TLRPC.ChatFull N0 = fg7.s1(i).N0(longValue);
                    if (M02 == null) {
                        hdVar = hdVar2;
                    } else {
                        o81 o81Var = new o81(atbVar, context2, z2);
                        int i4 = size;
                        ((TextView) o81Var.c).setText(bh3.l(M02));
                        TextView textView = (TextView) o81Var.d;
                        if (N0 != null) {
                            context = context2;
                            z = false;
                            charSequence = ue6.G(N0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((ne0) o81Var.b).g(M02, new bc0(M02));
                        o81Var.setBackground(etb.L0(z));
                        o81Var.setOnClickListener(new cg(hdVarArr, nf3Var, longValue, (byte) 1));
                        i2.addView(o81Var, vxe.o(-1, -2));
                        hdVar = hdVar2;
                        z2 = z;
                        context2 = context;
                        size = i4;
                    }
                }
                hd hdVar3 = hdVar;
                hdVarArr[z2 ? 1 : 0] = hdVar3;
                hdVar3.show();
                return;
        }
    }
}

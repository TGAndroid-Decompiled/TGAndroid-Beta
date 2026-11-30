package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class se3 implements Runnable {
    public final byte a;
    public final ye3 b;

    public se3(ye3 ye3Var, byte b) {
        this.a = b;
        this.b = ye3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        ye3 ye3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                ye3Var.e1(false);
                return;
            default:
                Context context2 = ye3Var.getContext();
                trb trbVar = ye3Var.J0;
                int i = ye3Var.a;
                long j = ye3Var.l2;
                ArrayList<Long> arrayList = ye3Var.m2.joined_chat_ids;
                te3 te3Var = new te3(ye3Var, (byte) 5);
                Pattern pattern = jj.a;
                LinearLayout i2 = jl9.i(context2, 1);
                id[] idVarArr = new id[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context2);
                String M0 = xd6.M0(2131751916, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = hl.T2(xd6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", ig3.r(i, j)));
                alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.n(i2);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Long l = arrayList.get(i3);
                    i3++;
                    Long l2 = l;
                    id idVar2 = idVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat M02 = ef7.s1(i).M0(l2);
                    TLRPC.ChatFull N0 = ef7.s1(i).N0(longValue);
                    if (M02 == null) {
                        idVar = idVar2;
                    } else {
                        c81 c81Var = new c81(trbVar, context2, z2);
                        int i4 = size;
                        ((TextView) c81Var.c).setText(ig3.l(M02));
                        TextView textView = (TextView) c81Var.d;
                        if (N0 != null) {
                            context = context2;
                            z = false;
                            charSequence = xd6.G(N0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((de0) c81Var.b).g(M02, new rb0(M02));
                        c81Var.setBackground(xrb.L0(z));
                        c81Var.setOnClickListener(new dg(idVarArr, te3Var, longValue, (byte) 1));
                        i2.addView(c81Var, rwe.o(-1, -2));
                        idVar = idVar2;
                        z2 = z;
                        context2 = context;
                        size = i4;
                    }
                }
                id idVar3 = idVar;
                idVarArr[z2 ? 1 : 0] = idVar3;
                idVar3.show();
                return;
        }
    }
}

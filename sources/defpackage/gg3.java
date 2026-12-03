package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gg3 implements Runnable {
    public final byte a;
    public final mg3 b;

    public gg3(mg3 mg3Var, byte b) {
        this.a = b;
        this.b = mg3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        mg3 mg3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                mg3Var.Y0(false);
                return;
            default:
                Context context2 = mg3Var.getContext();
                stb stbVar = mg3Var.H0;
                int i = mg3Var.a;
                long j = mg3Var.h2;
                ArrayList<Long> arrayList = mg3Var.i2.joined_chat_ids;
                hg3 hg3Var = new hg3(mg3Var, (byte) 5);
                Pattern pattern = rj.a;
                LinearLayout i2 = ep9.i(context2, 1);
                qd[] qdVarArr = new qd[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context2);
                String M0 = qf6.M0(2131751916, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = pl.U2(qf6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", vh3.r(i, j)));
                alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.n(i2);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Long l = arrayList.get(i3);
                    i3++;
                    Long l2 = l;
                    qd qdVar2 = qdVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat M02 = ah7.s1(i).M0(l2);
                    TLRPC.ChatFull N0 = ah7.s1(i).N0(longValue);
                    if (M02 == null) {
                        qdVar = qdVar2;
                    } else {
                        b91 b91Var = new b91(stbVar, context2, z2);
                        int i4 = size;
                        ((TextView) b91Var.c).setText(vh3.l(M02));
                        TextView textView = (TextView) b91Var.d;
                        if (N0 != null) {
                            context = context2;
                            z = false;
                            charSequence = qf6.G(N0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((bf0) b91Var.b).g(M02, new pc0(M02));
                        b91Var.setBackground(wtb.L0(z));
                        b91Var.setOnClickListener(new lg(qdVarArr, hg3Var, longValue, (byte) 1));
                        i2.addView(b91Var, sye.o(-1, -2));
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

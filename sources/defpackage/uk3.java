package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class uk3 implements Runnable {
    public final byte a;
    public final bl3 b;

    public uk3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        bl3 bl3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                bl3Var.Z0(false);
                return;
            default:
                Context context2 = bl3Var.getContext();
                h8c h8cVar = bl3Var.K0;
                int i = bl3Var.a;
                long j = bl3Var.k2;
                ArrayList<Long> arrayList = bl3Var.l2.joined_chat_ids;
                vk3 vk3Var = new vk3(bl3Var, (byte) 5);
                Pattern pattern = el.a;
                LinearLayout j2 = dg9.j(context2, 1);
                ef[] efVarArr = new ef[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context2);
                String M0 = xo6.M0(2131751882, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = cn.W2(xo6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", km3.r(i, j)));
                alertDialog$Builder.j(xo6.M0(2131747393, null), null);
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    ef efVar2 = efVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat N0 = pq7.v1(i).N0(l2);
                    TLRPC.ChatFull O0 = pq7.v1(i).O0(longValue);
                    if (N0 == null) {
                        efVar = efVar2;
                    } else {
                        fb1 fb1Var = new fb1(h8cVar, context2, z2);
                        int i3 = size;
                        ((TextView) fb1Var.c).setText(km3.l(N0));
                        TextView textView = (TextView) fb1Var.d;
                        if (O0 != null) {
                            context = context2;
                            z = false;
                            charSequence = xo6.G(O0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((yg0) fb1Var.b).g(N0, new le0(N0));
                        fb1Var.setBackground(l8c.L0(z));
                        fb1Var.setOnClickListener(new yh(efVarArr, vk3Var, longValue, (byte) 1));
                        j2.addView(fb1Var, mgf.o(-1, -2));
                        efVar = efVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                ef efVar3 = efVar;
                efVarArr[z2 ? 1 : 0] = efVar3;
                efVar3.show();
                return;
        }
    }
}

package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sk3 implements Runnable {
    public final byte a;
    public final zk3 b;

    public sk3(zk3 zk3Var, byte b) {
        this.a = b;
        this.b = zk3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        zk3 zk3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                zk3Var.Z0(false);
                return;
            default:
                Context context2 = zk3Var.getContext();
                z6c z6cVar = zk3Var.K0;
                int i = zk3Var.a;
                long j = zk3Var.k2;
                ArrayList<Long> arrayList = zk3Var.l2.joined_chat_ids;
                tk3 tk3Var = new tk3(zk3Var, (byte) 5);
                Pattern pattern = el.a;
                LinearLayout j2 = hd9.j(context2, 1);
                ef[] efVarArr = new ef[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context2);
                String M0 = uo6.M0(2131751882, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = cn.W2(uo6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", im3.r(i, j)));
                alertDialog$Builder.j(uo6.M0(2131747396, null), null);
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    ef efVar2 = efVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat O0 = cq7.w1(i).O0(l2);
                    TLRPC.ChatFull P0 = cq7.w1(i).P0(longValue);
                    if (O0 == null) {
                        efVar = efVar2;
                    } else {
                        db1 db1Var = new db1(z6cVar, context2, z2);
                        int i3 = size;
                        ((TextView) db1Var.c).setText(im3.l(O0));
                        TextView textView = (TextView) db1Var.d;
                        if (P0 != null) {
                            context = context2;
                            z = false;
                            charSequence = uo6.G(P0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((yg0) db1Var.b).g(O0, new le0(O0));
                        db1Var.setBackground(d7c.L0(z));
                        db1Var.setOnClickListener(new yh(efVarArr, tk3Var, longValue, (byte) 1));
                        j2.addView(db1Var, eff.o(-1, -2));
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

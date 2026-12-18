package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qj3 implements Runnable {
    public final byte a;
    public final wj3 b;

    public qj3(wj3 wj3Var, byte b) {
        this.a = b;
        this.b = wj3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        wj3 wj3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                wj3Var.Y0(false);
                return;
            default:
                Context context2 = wj3Var.getContext();
                f6c f6cVar = wj3Var.K0;
                int i = wj3Var.a;
                long j = wj3Var.k2;
                ArrayList<Long> arrayList = wj3Var.l2.joined_chat_ids;
                rj3 rj3Var = new rj3(wj3Var, (byte) 5);
                Pattern pattern = ek.a;
                LinearLayout k = le9.k(context2, 1);
                ee[] eeVarArr = new ee[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context2);
                String M0 = on6.M0(2131751918, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = cm.V2(on6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", gl3.r(i, j)));
                alertDialog$Builder.j(on6.M0(2131747437, null), null);
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                alertDialog$Builder.n(k);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    ee eeVar2 = eeVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat M02 = ep7.s1(i).M0(l2);
                    TLRPC.ChatFull N0 = ep7.s1(i).N0(longValue);
                    if (M02 == null) {
                        eeVar = eeVar2;
                    } else {
                        ga1 ga1Var = new ga1(f6cVar, context2, z2);
                        int i3 = size;
                        ((TextView) ga1Var.c).setText(gl3.l(M02));
                        TextView textView = (TextView) ga1Var.d;
                        if (N0 != null) {
                            context = context2;
                            z = false;
                            charSequence = on6.G(N0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((xf0) ga1Var.b).g(M02, new ld0(M02));
                        ga1Var.setBackground(j6c.K0(z));
                        ga1Var.setOnClickListener(new yg(eeVarArr, rj3Var, longValue, (byte) 1));
                        k.addView(ga1Var, zdf.o(-1, -2));
                        eeVar = eeVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                ee eeVar3 = eeVar;
                eeVarArr[z2 ? 1 : 0] = eeVar3;
                eeVar3.show();
                return;
        }
    }
}

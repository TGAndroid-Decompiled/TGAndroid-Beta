package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qh3 implements Runnable {
    public final byte a;
    public final xh3 b;

    public qh3(xh3 xh3Var, byte b) {
        this.a = b;
        this.b = xh3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        xh3 xh3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                xh3Var.Z0(false);
                return;
            default:
                Context context2 = xh3Var.getContext();
                wie wieVar = xh3Var.K0;
                int i = xh3Var.a;
                long j = xh3Var.k2;
                ArrayList<Long> arrayList = xh3Var.l2.joined_chat_ids;
                rh3 rh3Var = new rh3(xh3Var, (byte) 5);
                Pattern pattern = qk.a;
                LinearLayout j2 = g59.j(context2, 1);
                ze[] zeVarArr = new ze[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context2);
                String M0 = ki6.M0(2131751882, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = nm.X2(ki6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", fj3.r(i, j)));
                alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    ze zeVar2 = zeVar;
                    long longValue = l2.longValue();
                    tub O0 = gj7.w1(i).O0(l2);
                    vub P0 = gj7.w1(i).P0(longValue);
                    if (O0 == null) {
                        zeVar = zeVar2;
                    } else {
                        u91 u91Var = new u91(wieVar, context2, z2);
                        int i3 = size;
                        ((TextView) u91Var.c).setText(fj3.l(O0));
                        TextView textView = (TextView) u91Var.d;
                        if (P0 != null) {
                            context = context2;
                            z = false;
                            charSequence = ki6.G(P0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((cg0) u91Var.b).g(O0, new sd0(O0));
                        u91Var.setBackground(aje.L0(z));
                        u91Var.setOnClickListener(new uh(zeVarArr, rh3Var, longValue, (byte) 1));
                        j2.addView(u91Var, nqh.o(-1, -2));
                        zeVar = zeVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                ze zeVar3 = zeVar;
                zeVarArr[z2 ? 1 : 0] = zeVar3;
                zeVar3.show();
                return;
        }
    }
}

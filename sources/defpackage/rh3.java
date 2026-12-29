package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rh3 implements Runnable {
    public final byte a;
    public final yh3 b;

    public rh3(yh3 yh3Var, byte b) {
        this.a = b;
        this.b = yh3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        yh3 yh3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                yh3Var.Z0(false);
                return;
            default:
                Context context2 = yh3Var.getContext();
                ule uleVar = yh3Var.K0;
                int i = yh3Var.a;
                long j = yh3Var.k2;
                ArrayList<Long> arrayList = yh3Var.l2.joined_chat_ids;
                sh3 sh3Var = new sh3(yh3Var, (byte) 5);
                Pattern pattern = qk.a;
                LinearLayout j2 = y69.j(context2, 1);
                ze[] zeVarArr = new ze[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context2);
                String M0 = fj6.M0(2131751882, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = nm.X2(fj6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", gj3.r(i, j)));
                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    ze zeVar2 = zeVar;
                    long longValue = l2.longValue();
                    bxb O0 = mk7.w1(i).O0(l2);
                    dxb P0 = mk7.w1(i).P0(longValue);
                    if (O0 == null) {
                        zeVar = zeVar2;
                    } else {
                        v91 v91Var = new v91(uleVar, context2, z2);
                        int i3 = size;
                        ((TextView) v91Var.c).setText(gj3.l(O0));
                        TextView textView = (TextView) v91Var.d;
                        if (P0 != null) {
                            context = context2;
                            z = false;
                            charSequence = fj6.G(P0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((cg0) v91Var.b).g(O0, new sd0(O0));
                        v91Var.setBackground(yle.L0(z));
                        v91Var.setOnClickListener(new uh(zeVarArr, sh3Var, longValue, (byte) 1));
                        j2.addView(v91Var, euh.o(-1, -2));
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

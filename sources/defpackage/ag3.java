package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ag3 implements Runnable {
    public final byte a;
    public final gg3 b;

    public ag3(gg3 gg3Var, byte b) {
        this.a = b;
        this.b = gg3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        gg3 gg3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                gg3Var.Z0(false);
                return;
            default:
                Context context2 = gg3Var.getContext();
                wue wueVar = gg3Var.K0;
                int i = gg3Var.a;
                long j = gg3Var.k2;
                ArrayList<Long> arrayList = gg3Var.l2.joined_chat_ids;
                bg3 bg3Var = new bg3(gg3Var, (byte) 5);
                Pattern pattern = sk.a;
                LinearLayout j2 = dd8.j(context2, 1);
                bf[] bfVarArr = new bf[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, context2);
                String M0 = rf6.M0(2131751882, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = pm.X2(rf6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", nth.r(i, j)));
                alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    bf bfVar2 = bfVar;
                    long longValue = l2.longValue();
                    iqb O0 = gg7.w1(i).O0(l2);
                    lqb P0 = gg7.w1(i).P0(longValue);
                    if (O0 == null) {
                        bfVar = bfVar2;
                    } else {
                        b10 b10Var = new b10(wueVar, context2, z2);
                        int i3 = size;
                        ((TextView) b10Var.c).setText(nth.l(O0));
                        TextView textView = (TextView) b10Var.d;
                        if (P0 != null) {
                            context = context2;
                            z = false;
                            charSequence = rf6.G(P0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((wf0) b10Var.b).g(O0, new nd0(O0));
                        b10Var.setBackground(ave.L0(z));
                        b10Var.setOnClickListener(new wh(bfVarArr, bg3Var, longValue, (byte) 1));
                        j2.addView(b10Var, g2i.o(-1, -2));
                        bfVar = bfVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                bf bfVar3 = bfVar;
                bfVarArr[z2 ? 1 : 0] = bfVar3;
                bfVar3.show();
                return;
        }
    }
}

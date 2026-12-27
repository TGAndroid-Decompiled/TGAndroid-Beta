package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class mk3 implements Runnable {
    public final byte a;
    public final tk3 b;

    public mk3(tk3 tk3Var, byte b) {
        this.a = b;
        this.b = tk3Var;
    }

    @Override
    public final void run() {
        Context context;
        boolean z;
        CharSequence charSequence;
        byte b = this.a;
        tk3 tk3Var = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                tk3Var.Z0(false);
                return;
            default:
                Context context2 = tk3Var.getContext();
                krd krdVar = tk3Var.K0;
                int i = tk3Var.a;
                long j = tk3Var.k2;
                ArrayList<Long> arrayList = tk3Var.l2.joined_chat_ids;
                nk3 nk3Var = new nk3(tk3Var, (byte) 5);
                Pattern pattern = dl.a;
                LinearLayout j2 = de9.j(context2, 1);
                df[] dfVarArr = new df[1];
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context2);
                String M0 = qo6.M0(2131751882, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = an.X2(qo6.G(arrayList.size(), "CommunityBanWillRemoveFromChats", dm3.r(i, j)));
                alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.n(j2);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Long l = arrayList.get(i2);
                    i2++;
                    Long l2 = l;
                    df dfVar2 = dfVar;
                    long longValue = l2.longValue();
                    TLRPC.Chat O0 = kq7.w1(i).O0(l2);
                    TLRPC.ChatFull P0 = kq7.w1(i).P0(longValue);
                    if (O0 == null) {
                        dfVar = dfVar2;
                    } else {
                        za1 za1Var = new za1(krdVar, context2, z2);
                        int i3 = size;
                        ((TextView) za1Var.c).setText(dm3.l(O0));
                        TextView textView = (TextView) za1Var.d;
                        if (P0 != null) {
                            context = context2;
                            z = false;
                            charSequence = qo6.G(P0.participants_count, "Members", new Object[0]);
                        } else {
                            context = context2;
                            z = false;
                            charSequence = null;
                        }
                        textView.setText(charSequence);
                        ((vg0) za1Var.b).g(O0, new je0(O0));
                        za1Var.setBackground(ord.L0(z));
                        za1Var.setOnClickListener(new xh(dfVarArr, nk3Var, longValue, (byte) 1));
                        j2.addView(za1Var, tzg.o(-1, -2));
                        dfVar = dfVar2;
                        z2 = z;
                        context2 = context;
                        size = i3;
                    }
                }
                df dfVar3 = dfVar;
                dfVarArr[z2 ? 1 : 0] = dfVar3;
                dfVar3.show();
                return;
        }
    }
}

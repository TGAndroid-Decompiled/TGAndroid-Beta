package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class tmc implements View.OnClickListener {
    public final byte a;
    public final bnc b;

    public tmc(bnc bncVar, byte b) {
        this.a = b;
        this.b = bncVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        bnc bncVar = this.b;
        switch (b) {
            case 0:
                bncVar.dismiss();
                return;
            case 1:
                bncVar.dismiss();
                return;
            case 2:
                bncVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = bncVar.W1;
                if (charSequence != null) {
                    bncVar.X1.a(charSequence);
                }
                bncVar.dismiss();
                return;
            default:
                final bnc bncVar2 = this.b;
                y56 I = y56.I(bncVar2.c, bncVar2.K0, view);
                I.p0 = cm.M(450.0f);
                int i = 0;
                I.t = false;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(bncVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(bncVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < bncVar2.b2.length; i2++) {
                    if (bncVar2.a2 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bncVar2.T0(I, linearLayout, z, bncVar2.c2[i2], new do7(bncVar2, i2, (byte) 29));
                }
                View l8Var = new l8(bncVar2.getContext(), bncVar2.K0);
                l8Var.setTag(2131296439, 1);
                linearLayout.addView(l8Var, zdf.o(-1, 8));
                ArrayList o = boc.o(null);
                ArrayList n = boc.n();
                if (!TextUtils.isEmpty(bncVar2.Z1)) {
                    bncVar2.T0(I, linearLayout, true, rmc.A0(rmc.F0(bncVar2.Z1, null, null, false)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final tnc tncVar = (tnc) o.get(i3);
                    if (!TextUtils.equals(tncVar.a, bncVar2.Z1)) {
                        bncVar2.T0(I, linearLayout, false, tncVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                tnc tncVar2 = tncVar;
                                bnc bncVar3 = bncVar2;
                                switch (b2) {
                                    case 0:
                                        bncVar3.U0();
                                        String str = tncVar2.a;
                                        bncVar3.Z1 = str;
                                        rmc.K0(str);
                                        bncVar3.V0();
                                        return;
                                    default:
                                        bncVar3.U0();
                                        String str2 = tncVar2.a;
                                        bncVar3.Z1 = str2;
                                        rmc.K0(str2);
                                        bncVar3.V0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(bncVar2.getContext(), bncVar2.K0);
                l8Var2.setTag(2131296439, 1);
                linearLayout.addView(l8Var2, zdf.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final tnc tncVar2 = (tnc) obj;
                    bncVar2.T0(I, linearLayout, TextUtils.equals(tncVar2.a, bncVar2.Z1), tncVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            tnc tncVar22 = tncVar2;
                            bnc bncVar3 = bncVar2;
                            switch (b2) {
                                case 0:
                                    bncVar3.U0();
                                    String str = tncVar22.a;
                                    bncVar3.Z1 = str;
                                    rmc.K0(str);
                                    bncVar3.V0();
                                    return;
                                default:
                                    bncVar3.U0();
                                    String str2 = tncVar22.a;
                                    bncVar3.Z1 = str2;
                                    rmc.K0(str2);
                                    bncVar3.V0();
                                    return;
                            }
                        }
                    });
                }
                I.c0();
                return;
        }
    }
}

package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class bec implements View.OnClickListener {
    public final byte a;
    public final jec b;

    public bec(jec jecVar, byte b) {
        this.a = b;
        this.b = jecVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        jec jecVar = this.b;
        switch (b) {
            case 0:
                jecVar.dismiss();
                return;
            case 1:
                jecVar.dismiss();
                return;
            case 2:
                jecVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = jecVar.T1;
                if (charSequence != null) {
                    jecVar.U1.a(charSequence);
                }
                jecVar.dismiss();
                return;
            default:
                final jec jecVar2 = this.b;
                t06 I = t06.I(jecVar2.c, jecVar2.H0, view);
                I.p0 = bm.M(450.0f);
                int i = 0;
                I.t = false;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(jecVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(jecVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < jecVar2.Y1.length; i2++) {
                    if (jecVar2.X1 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jecVar2.T0(I, linearLayout, z, jecVar2.Z1[i2], new ki7(jecVar2, i2, (byte) 29));
                }
                View l8Var = new l8(jecVar2.getContext(), jecVar2.H0);
                l8Var.setTag(2131296439, 1);
                linearLayout.addView(l8Var, j3f.o(-1, 8));
                ArrayList o = jfc.o(null);
                ArrayList n = jfc.n();
                if (!TextUtils.isEmpty(jecVar2.W1)) {
                    jecVar2.T0(I, linearLayout, true, zdc.A0(zdc.F0(jecVar2.W1, null, null, false)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final bfc bfcVar = (bfc) o.get(i3);
                    if (!TextUtils.equals(bfcVar.a, jecVar2.W1)) {
                        jecVar2.T0(I, linearLayout, false, bfcVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                bfc bfcVar2 = bfcVar;
                                jec jecVar3 = jecVar2;
                                switch (b2) {
                                    case 0:
                                        jecVar3.U0();
                                        String str = bfcVar2.a;
                                        jecVar3.W1 = str;
                                        zdc.K0(str);
                                        jecVar3.V0();
                                        return;
                                    default:
                                        jecVar3.U0();
                                        String str2 = bfcVar2.a;
                                        jecVar3.W1 = str2;
                                        zdc.K0(str2);
                                        jecVar3.V0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(jecVar2.getContext(), jecVar2.H0);
                l8Var2.setTag(2131296439, 1);
                linearLayout.addView(l8Var2, j3f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final bfc bfcVar2 = (bfc) obj;
                    jecVar2.T0(I, linearLayout, TextUtils.equals(bfcVar2.a, jecVar2.W1), bfcVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            bfc bfcVar22 = bfcVar2;
                            jec jecVar3 = jecVar2;
                            switch (b2) {
                                case 0:
                                    jecVar3.U0();
                                    String str = bfcVar22.a;
                                    jecVar3.W1 = str;
                                    zdc.K0(str);
                                    jecVar3.V0();
                                    return;
                                default:
                                    jecVar3.U0();
                                    String str2 = bfcVar22.a;
                                    jecVar3.W1 = str2;
                                    zdc.K0(str2);
                                    jecVar3.V0();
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

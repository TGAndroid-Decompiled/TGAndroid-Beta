package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class fcc implements View.OnClickListener {
    public final byte a;
    public final ncc b;

    public fcc(ncc nccVar, byte b) {
        this.a = b;
        this.b = nccVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        ncc nccVar = this.b;
        switch (b) {
            case 0:
                nccVar.dismiss();
                return;
            case 1:
                nccVar.dismiss();
                return;
            case 2:
                nccVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = nccVar.T1;
                if (charSequence != null) {
                    nccVar.U1.a(charSequence);
                }
                nccVar.dismiss();
                return;
            default:
                final ncc nccVar2 = this.b;
                wz5 I = wz5.I(nccVar2.c, nccVar2.H0, view);
                I.p0 = bm.M(450.0f);
                int i = 0;
                I.t = false;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(nccVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(nccVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < nccVar2.Y1.length; i2++) {
                    if (nccVar2.X1 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nccVar2.T0(I, linearLayout, z, nccVar2.Z1[i2], new xh7(nccVar2, i2, (byte) 29));
                }
                View l8Var = new l8(nccVar2.getContext(), nccVar2.H0);
                l8Var.setTag(2131296439, 1);
                linearLayout.addView(l8Var, k1f.o(-1, 8));
                ArrayList o = ndc.o(null);
                ArrayList n = ndc.n();
                if (!TextUtils.isEmpty(nccVar2.W1)) {
                    nccVar2.T0(I, linearLayout, true, dcc.A0(dcc.F0(nccVar2.W1, null, null, false)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final fdc fdcVar = (fdc) o.get(i3);
                    if (!TextUtils.equals(fdcVar.a, nccVar2.W1)) {
                        nccVar2.T0(I, linearLayout, false, fdcVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                fdc fdcVar2 = fdcVar;
                                ncc nccVar3 = nccVar2;
                                switch (b2) {
                                    case 0:
                                        nccVar3.U0();
                                        String str = fdcVar2.a;
                                        nccVar3.W1 = str;
                                        dcc.K0(str);
                                        nccVar3.V0();
                                        return;
                                    default:
                                        nccVar3.U0();
                                        String str2 = fdcVar2.a;
                                        nccVar3.W1 = str2;
                                        dcc.K0(str2);
                                        nccVar3.V0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(nccVar2.getContext(), nccVar2.H0);
                l8Var2.setTag(2131296439, 1);
                linearLayout.addView(l8Var2, k1f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final fdc fdcVar2 = (fdc) obj;
                    nccVar2.T0(I, linearLayout, TextUtils.equals(fdcVar2.a, nccVar2.W1), fdcVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            fdc fdcVar22 = fdcVar2;
                            ncc nccVar3 = nccVar2;
                            switch (b2) {
                                case 0:
                                    nccVar3.U0();
                                    String str = fdcVar22.a;
                                    nccVar3.W1 = str;
                                    dcc.K0(str);
                                    nccVar3.V0();
                                    return;
                                default:
                                    nccVar3.U0();
                                    String str2 = fdcVar22.a;
                                    nccVar3.W1 = str2;
                                    dcc.K0(str2);
                                    nccVar3.V0();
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

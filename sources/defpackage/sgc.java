package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class sgc implements View.OnClickListener {
    public final byte a;
    public final ahc b;

    public sgc(ahc ahcVar, byte b) {
        this.a = b;
        this.b = ahcVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        ahc ahcVar = this.b;
        switch (b) {
            case 0:
                ahcVar.dismiss();
                return;
            case 1:
                ahcVar.dismiss();
                return;
            case 2:
                ahcVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = ahcVar.T1;
                if (charSequence != null) {
                    ahcVar.U1.a(charSequence);
                }
                ahcVar.dismiss();
                return;
            default:
                final ahc ahcVar2 = this.b;
                g16 I = g16.I(ahcVar2.c, ahcVar2.H0, view);
                I.p0 = bm.M(450.0f);
                int i = 0;
                I.t = false;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(ahcVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(ahcVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < ahcVar2.Y1.length; i2++) {
                    if (ahcVar2.X1 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ahcVar2.U0(I, linearLayout, z, ahcVar2.Z1[i2], new cm7(ahcVar2, i2, (byte) 29));
                }
                View l8Var = new l8(ahcVar2.getContext(), ahcVar2.H0);
                l8Var.setTag(2131296439, 1);
                linearLayout.addView(l8Var, n6f.o(-1, 8));
                ArrayList o = aic.o(null);
                ArrayList n = aic.n();
                if (!TextUtils.isEmpty(ahcVar2.W1)) {
                    ahcVar2.U0(I, linearLayout, true, qgc.B0(qgc.G0(ahcVar2.W1, null, null)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final shc shcVar = (shc) o.get(i3);
                    if (!TextUtils.equals(shcVar.a, ahcVar2.W1)) {
                        ahcVar2.U0(I, linearLayout, false, shcVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                shc shcVar2 = shcVar;
                                ahc ahcVar3 = ahcVar2;
                                switch (b2) {
                                    case 0:
                                        ahcVar3.V0();
                                        String str = shcVar2.a;
                                        ahcVar3.W1 = str;
                                        qgc.L0(str);
                                        ahcVar3.W0();
                                        return;
                                    default:
                                        ahcVar3.V0();
                                        String str2 = shcVar2.a;
                                        ahcVar3.W1 = str2;
                                        qgc.L0(str2);
                                        ahcVar3.W0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(ahcVar2.getContext(), ahcVar2.H0);
                l8Var2.setTag(2131296439, 1);
                linearLayout.addView(l8Var2, n6f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final shc shcVar2 = (shc) obj;
                    ahcVar2.U0(I, linearLayout, TextUtils.equals(shcVar2.a, ahcVar2.W1), shcVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            shc shcVar22 = shcVar2;
                            ahc ahcVar3 = ahcVar2;
                            switch (b2) {
                                case 0:
                                    ahcVar3.V0();
                                    String str = shcVar22.a;
                                    ahcVar3.W1 = str;
                                    qgc.L0(str);
                                    ahcVar3.W0();
                                    return;
                                default:
                                    ahcVar3.V0();
                                    String str2 = shcVar22.a;
                                    ahcVar3.W1 = str2;
                                    qgc.L0(str2);
                                    ahcVar3.W0();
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

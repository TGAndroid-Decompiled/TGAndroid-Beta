package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class qnc implements View.OnClickListener {
    public final byte a;
    public final ync b;

    public qnc(ync yncVar, byte b) {
        this.a = b;
        this.b = yncVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        ync yncVar = this.b;
        switch (b) {
            case 0:
                yncVar.dismiss();
                return;
            case 1:
                yncVar.dismiss();
                return;
            case 2:
                yncVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = yncVar.W1;
                if (charSequence != null) {
                    yncVar.X1.a(charSequence);
                }
                yncVar.dismiss();
                return;
            default:
                final ync yncVar2 = this.b;
                d76 I = d76.I(yncVar2.c, yncVar2.K0, view);
                I.p0 = cn.M(450.0f);
                int i = 0;
                I.t = false;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(yncVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(yncVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < yncVar2.b2.length; i2++) {
                    if (yncVar2.a2 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yncVar2.U0(I, linearLayout, z, yncVar2.c2[i2], new pr7(yncVar2, i2, (byte) 29));
                }
                View l8Var = new l8(yncVar2.getContext(), yncVar2.K0);
                l8Var.setTag(2131296439, 1);
                linearLayout.addView(l8Var, eff.o(-1, 8));
                ArrayList o = yoc.o(null);
                ArrayList n = yoc.n();
                if (!TextUtils.isEmpty(yncVar2.Z1)) {
                    yncVar2.U0(I, linearLayout, true, onc.B0(onc.G0(yncVar2.Z1, null, null)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final qoc qocVar = (qoc) o.get(i3);
                    if (!TextUtils.equals(qocVar.a, yncVar2.Z1)) {
                        yncVar2.U0(I, linearLayout, false, qocVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                qoc qocVar2 = qocVar;
                                ync yncVar3 = yncVar2;
                                switch (b2) {
                                    case 0:
                                        yncVar3.V0();
                                        String str = qocVar2.a;
                                        yncVar3.Z1 = str;
                                        onc.L0(str);
                                        yncVar3.W0();
                                        return;
                                    default:
                                        yncVar3.V0();
                                        String str2 = qocVar2.a;
                                        yncVar3.Z1 = str2;
                                        onc.L0(str2);
                                        yncVar3.W0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(yncVar2.getContext(), yncVar2.K0);
                l8Var2.setTag(2131296439, 1);
                linearLayout.addView(l8Var2, eff.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final qoc qocVar2 = (qoc) obj;
                    yncVar2.U0(I, linearLayout, TextUtils.equals(qocVar2.a, yncVar2.Z1), qocVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            qoc qocVar22 = qocVar2;
                            ync yncVar3 = yncVar2;
                            switch (b2) {
                                case 0:
                                    yncVar3.V0();
                                    String str = qocVar22.a;
                                    yncVar3.Z1 = str;
                                    onc.L0(str);
                                    yncVar3.W0();
                                    return;
                                default:
                                    yncVar3.V0();
                                    String str2 = qocVar22.a;
                                    yncVar3.Z1 = str2;
                                    onc.L0(str2);
                                    yncVar3.W0();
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

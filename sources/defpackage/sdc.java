package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class sdc implements View.OnClickListener {
    public final byte a;
    public final aec b;

    public sdc(aec aecVar, byte b) {
        this.a = b;
        this.b = aecVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        aec aecVar = this.b;
        switch (b) {
            case 0:
                aecVar.dismiss();
                return;
            case 1:
                aecVar.dismiss();
                return;
            case 2:
                aecVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = aecVar.T1;
                if (charSequence != null) {
                    aecVar.U1.a(charSequence);
                }
                aecVar.dismiss();
                return;
            default:
                final aec aecVar2 = this.b;
                q06 I = q06.I(aecVar2.c, aecVar2.H0, view);
                I.p0 = bm.M(450.0f);
                int i = 0;
                I.t = false;
                I.q0 = true;
                ScrollView scrollView = new ScrollView(aecVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(aecVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < aecVar2.Y1.length; i2++) {
                    if (aecVar2.X1 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    aecVar2.T0(I, linearLayout, z, aecVar2.Z1[i2], new gi7(aecVar2, i2, (byte) 29));
                }
                View l8Var = new l8(aecVar2.getContext(), aecVar2.H0);
                l8Var.setTag(2131296439, 1);
                linearLayout.addView(l8Var, x2f.o(-1, 8));
                ArrayList o = afc.o(null);
                ArrayList n = afc.n();
                if (!TextUtils.isEmpty(aecVar2.W1)) {
                    aecVar2.T0(I, linearLayout, true, qdc.A0(qdc.F0(aecVar2.W1, null, null, false)), null);
                }
                int size = o.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final sec secVar = (sec) o.get(i3);
                    if (!TextUtils.equals(secVar.a, aecVar2.W1)) {
                        aecVar2.T0(I, linearLayout, false, secVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                sec secVar2 = secVar;
                                aec aecVar3 = aecVar2;
                                switch (b2) {
                                    case 0:
                                        aecVar3.U0();
                                        String str = secVar2.a;
                                        aecVar3.W1 = str;
                                        qdc.K0(str);
                                        aecVar3.V0();
                                        return;
                                    default:
                                        aecVar3.U0();
                                        String str2 = secVar2.a;
                                        aecVar3.W1 = str2;
                                        qdc.K0(str2);
                                        aecVar3.V0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View l8Var2 = new l8(aecVar2.getContext(), aecVar2.H0);
                l8Var2.setTag(2131296439, 1);
                linearLayout.addView(l8Var2, x2f.o(-1, 8));
                int size2 = n.size();
                while (i < size2) {
                    Object obj = n.get(i);
                    i++;
                    final sec secVar2 = (sec) obj;
                    aecVar2.T0(I, linearLayout, TextUtils.equals(secVar2.a, aecVar2.W1), secVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            sec secVar22 = secVar2;
                            aec aecVar3 = aecVar2;
                            switch (b2) {
                                case 0:
                                    aecVar3.U0();
                                    String str = secVar22.a;
                                    aecVar3.W1 = str;
                                    qdc.K0(str);
                                    aecVar3.V0();
                                    return;
                                default:
                                    aecVar3.U0();
                                    String str2 = secVar22.a;
                                    aecVar3.W1 = str2;
                                    qdc.K0(str2);
                                    aecVar3.V0();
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

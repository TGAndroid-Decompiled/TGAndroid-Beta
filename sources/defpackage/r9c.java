package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class r9c implements View.OnClickListener {
    public final byte a;
    public final z9c b;

    public r9c(z9c z9cVar, byte b) {
        this.a = b;
        this.b = z9cVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        z9c z9cVar = this.b;
        switch (b) {
            case 0:
                z9cVar.dismiss();
                return;
            case 1:
                z9cVar.dismiss();
                return;
            case 2:
                z9cVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = z9cVar.T1;
                if (charSequence != null) {
                    z9cVar.U1.a(charSequence);
                }
                z9cVar.dismiss();
                return;
            default:
                final z9c z9cVar2 = this.b;
                cy5 I = cy5.I(z9cVar2.c, z9cVar2.H0, view);
                I.i0 = ol.M(450.0f);
                int i = 0;
                I.t = false;
                I.j0 = true;
                ScrollView scrollView = new ScrollView(z9cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(z9cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < z9cVar2.Y1.length; i2++) {
                    if (z9cVar2.X1 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z9cVar2.T0(I, linearLayout, z, z9cVar2.Z1[i2], new ni7(z9cVar2, i2, (byte) 25));
                }
                View j8Var = new j8(z9cVar2.getContext(), z9cVar2.H0);
                j8Var.setTag(2131296439, 1);
                linearLayout.addView(j8Var, tye.o(-1, 8));
                ArrayList n = zac.n(null);
                ArrayList m = zac.m();
                if (!TextUtils.isEmpty(z9cVar2.W1)) {
                    z9cVar2.T0(I, linearLayout, true, p9c.z0(p9c.E0(z9cVar2.W1, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final sac sacVar = (sac) n.get(i3);
                    if (!TextUtils.equals(sacVar.a, z9cVar2.W1)) {
                        z9cVar2.T0(I, linearLayout, false, sacVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                sac sacVar2 = sacVar;
                                z9c z9cVar3 = z9cVar2;
                                switch (b2) {
                                    case 0:
                                        z9cVar3.U0();
                                        String str = sacVar2.a;
                                        z9cVar3.W1 = str;
                                        p9c.J0(str);
                                        z9cVar3.V0();
                                        return;
                                    default:
                                        z9cVar3.U0();
                                        String str2 = sacVar2.a;
                                        z9cVar3.W1 = str2;
                                        p9c.J0(str2);
                                        z9cVar3.V0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(z9cVar2.getContext(), z9cVar2.H0);
                j8Var2.setTag(2131296439, 1);
                linearLayout.addView(j8Var2, tye.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final sac sacVar2 = (sac) obj;
                    z9cVar2.T0(I, linearLayout, TextUtils.equals(sacVar2.a, z9cVar2.W1), sacVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            sac sacVar22 = sacVar2;
                            z9c z9cVar3 = z9cVar2;
                            switch (b2) {
                                case 0:
                                    z9cVar3.U0();
                                    String str = sacVar22.a;
                                    z9cVar3.W1 = str;
                                    p9c.J0(str);
                                    z9cVar3.V0();
                                    return;
                                default:
                                    z9cVar3.U0();
                                    String str2 = sacVar22.a;
                                    z9cVar3.W1 = str2;
                                    p9c.J0(str2);
                                    z9cVar3.V0();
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

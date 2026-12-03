package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class q9c implements View.OnClickListener {
    public final byte a;
    public final y9c b;

    public q9c(y9c y9cVar, byte b) {
        this.a = b;
        this.b = y9cVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        y9c y9cVar = this.b;
        switch (b) {
            case 0:
                y9cVar.dismiss();
                return;
            case 1:
                y9cVar.dismiss();
                return;
            case 2:
                y9cVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = y9cVar.T1;
                if (charSequence != null) {
                    y9cVar.U1.a(charSequence);
                }
                y9cVar.dismiss();
                return;
            default:
                final y9c y9cVar2 = this.b;
                by5 I = by5.I(y9cVar2.c, y9cVar2.H0, view);
                I.i0 = ol.M(450.0f);
                int i = 0;
                I.t = false;
                I.j0 = true;
                ScrollView scrollView = new ScrollView(y9cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(y9cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < y9cVar2.Y1.length; i2++) {
                    if (y9cVar2.X1 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    y9cVar2.T0(I, linearLayout, z, y9cVar2.Z1[i2], new mi7(y9cVar2, i2, (byte) 25));
                }
                View j8Var = new j8(y9cVar2.getContext(), y9cVar2.H0);
                j8Var.setTag(2131296439, 1);
                linearLayout.addView(j8Var, sye.o(-1, 8));
                ArrayList n = yac.n(null);
                ArrayList m = yac.m();
                if (!TextUtils.isEmpty(y9cVar2.W1)) {
                    y9cVar2.T0(I, linearLayout, true, o9c.z0(o9c.E0(y9cVar2.W1, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final rac racVar = (rac) n.get(i3);
                    if (!TextUtils.equals(racVar.a, y9cVar2.W1)) {
                        y9cVar2.T0(I, linearLayout, false, racVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                rac racVar2 = racVar;
                                y9c y9cVar3 = y9cVar2;
                                switch (b2) {
                                    case 0:
                                        y9cVar3.U0();
                                        String str = racVar2.a;
                                        y9cVar3.W1 = str;
                                        o9c.J0(str);
                                        y9cVar3.V0();
                                        return;
                                    default:
                                        y9cVar3.U0();
                                        String str2 = racVar2.a;
                                        y9cVar3.W1 = str2;
                                        o9c.J0(str2);
                                        y9cVar3.V0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(y9cVar2.getContext(), y9cVar2.H0);
                j8Var2.setTag(2131296439, 1);
                linearLayout.addView(j8Var2, sye.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final rac racVar2 = (rac) obj;
                    y9cVar2.T0(I, linearLayout, TextUtils.equals(racVar2.a, y9cVar2.W1), racVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            rac racVar22 = racVar2;
                            y9c y9cVar3 = y9cVar2;
                            switch (b2) {
                                case 0:
                                    y9cVar3.U0();
                                    String str = racVar22.a;
                                    y9cVar3.W1 = str;
                                    o9c.J0(str);
                                    y9cVar3.V0();
                                    return;
                                default:
                                    y9cVar3.U0();
                                    String str2 = racVar22.a;
                                    y9cVar3.W1 = str2;
                                    o9c.J0(str2);
                                    y9cVar3.V0();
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

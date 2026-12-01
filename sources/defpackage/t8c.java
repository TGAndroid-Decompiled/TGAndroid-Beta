package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class t8c implements View.OnClickListener {
    public final byte a;
    public final b9c b;

    public t8c(b9c b9cVar, byte b) {
        this.a = b;
        this.b = b9cVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        b9c b9cVar = this.b;
        switch (b) {
            case 0:
                b9cVar.dismiss();
                return;
            case 1:
                b9cVar.dismiss();
                return;
            case 2:
                b9cVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = b9cVar.T1;
                if (charSequence != null) {
                    b9cVar.U1.a(charSequence);
                }
                b9cVar.dismiss();
                return;
            default:
                final b9c b9cVar2 = this.b;
                hx5 I = hx5.I(b9cVar2.c, b9cVar2.H0, view);
                I.i0 = gl.M(450.0f);
                int i = 0;
                I.t = false;
                I.j0 = true;
                ScrollView scrollView = new ScrollView(b9cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(b9cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < b9cVar2.Y1.length; i2++) {
                    if (b9cVar2.X1 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    b9cVar2.T0(I, linearLayout, z, b9cVar2.Z1[i2], new yh7(b9cVar2, i2, (byte) 23));
                }
                View j8Var = new j8(b9cVar2.getContext(), b9cVar2.H0);
                j8Var.setTag(2131296439, 1);
                linearLayout.addView(j8Var, rxe.o(-1, 8));
                ArrayList n = aac.n(null);
                ArrayList m = aac.m();
                if (!TextUtils.isEmpty(b9cVar2.W1)) {
                    b9cVar2.T0(I, linearLayout, true, r8c.z0(r8c.E0(b9cVar2.W1, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final t9c t9cVar = (t9c) n.get(i3);
                    if (!TextUtils.equals(t9cVar.a, b9cVar2.W1)) {
                        b9cVar2.T0(I, linearLayout, false, t9cVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                t9c t9cVar2 = t9cVar;
                                b9c b9cVar3 = b9cVar2;
                                switch (b2) {
                                    case 0:
                                        b9cVar3.U0();
                                        String str = t9cVar2.a;
                                        b9cVar3.W1 = str;
                                        r8c.J0(str);
                                        b9cVar3.V0();
                                        return;
                                    default:
                                        b9cVar3.U0();
                                        String str2 = t9cVar2.a;
                                        b9cVar3.W1 = str2;
                                        r8c.J0(str2);
                                        b9cVar3.V0();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(b9cVar2.getContext(), b9cVar2.H0);
                j8Var2.setTag(2131296439, 1);
                linearLayout.addView(j8Var2, rxe.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final t9c t9cVar2 = (t9c) obj;
                    b9cVar2.T0(I, linearLayout, TextUtils.equals(t9cVar2.a, b9cVar2.W1), t9cVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            t9c t9cVar22 = t9cVar2;
                            b9c b9cVar3 = b9cVar2;
                            switch (b2) {
                                case 0:
                                    b9cVar3.U0();
                                    String str = t9cVar22.a;
                                    b9cVar3.W1 = str;
                                    r8c.J0(str);
                                    b9cVar3.V0();
                                    return;
                                default:
                                    b9cVar3.U0();
                                    String str2 = t9cVar22.a;
                                    b9cVar3.W1 = str2;
                                    r8c.J0(str2);
                                    b9cVar3.V0();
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

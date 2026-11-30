package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
public final class k6c implements View.OnClickListener {
    public final byte a;
    public final s6c b;

    public k6c(s6c s6cVar, byte b) {
        this.a = b;
        this.b = s6cVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        s6c s6cVar = this.b;
        switch (b) {
            case 0:
                s6cVar.dismiss();
                return;
            case 1:
                s6cVar.dismiss();
                return;
            case 2:
                s6cVar.dismiss();
                return;
            case 3:
                CharSequence charSequence = s6cVar.X1;
                if (charSequence != null) {
                    s6cVar.Y1.a(charSequence);
                }
                s6cVar.dismiss();
                return;
            default:
                final s6c s6cVar2 = this.b;
                gv5 I = gv5.I(s6cVar2.c, s6cVar2.J0, view);
                I.i0 = gl.M(450.0f);
                int i = 0;
                I.t = false;
                I.j0 = true;
                ScrollView scrollView = new ScrollView(s6cVar2.getContext());
                LinearLayout linearLayout = new LinearLayout(s6cVar2.getContext());
                linearLayout.setOrientation(1);
                scrollView.addView(linearLayout);
                I.q(scrollView);
                for (int i2 = 0; i2 < s6cVar2.c2.length; i2++) {
                    if (s6cVar2.b2 == i2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    s6cVar2.Z0(I, linearLayout, z, s6cVar2.d2[i2], new vf7(s6cVar2, i2, (byte) 24));
                }
                View j8Var = new j8(s6cVar2.getContext(), s6cVar2.J0);
                j8Var.setTag(2131296439, 1);
                linearLayout.addView(j8Var, que.o(-1, 8));
                ArrayList n = r7c.n(null);
                ArrayList m = r7c.m();
                if (!TextUtils.isEmpty(s6cVar2.a2)) {
                    s6cVar2.Z0(I, linearLayout, true, i6c.F0(i6c.K0(s6cVar2.a2, null, null)), null);
                }
                int size = n.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    final k7c k7cVar = (k7c) n.get(i3);
                    if (!TextUtils.equals(k7cVar.a, s6cVar2.a2)) {
                        s6cVar2.Z0(I, linearLayout, false, k7cVar.b, new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r3;
                                k7c k7cVar2 = k7cVar;
                                s6c s6cVar3 = s6cVar2;
                                switch (b2) {
                                    case 0:
                                        s6cVar3.a1();
                                        String str = k7cVar2.a;
                                        s6cVar3.a2 = str;
                                        i6c.P0(str);
                                        s6cVar3.b1();
                                        return;
                                    default:
                                        s6cVar3.a1();
                                        String str2 = k7cVar2.a;
                                        s6cVar3.a2 = str2;
                                        i6c.P0(str2);
                                        s6cVar3.b1();
                                        return;
                                }
                            }
                        });
                    }
                    i3 = i4;
                }
                View j8Var2 = new j8(s6cVar2.getContext(), s6cVar2.J0);
                j8Var2.setTag(2131296439, 1);
                linearLayout.addView(j8Var2, que.o(-1, 8));
                int size2 = m.size();
                while (i < size2) {
                    Object obj = m.get(i);
                    i++;
                    final k7c k7cVar2 = (k7c) obj;
                    s6cVar2.Z0(I, linearLayout, TextUtils.equals(k7cVar2.a, s6cVar2.a2), k7cVar2.b, new Runnable() {
                        @Override
                        public final void run() {
                            byte b2 = r3;
                            k7c k7cVar22 = k7cVar2;
                            s6c s6cVar3 = s6cVar2;
                            switch (b2) {
                                case 0:
                                    s6cVar3.a1();
                                    String str = k7cVar22.a;
                                    s6cVar3.a2 = str;
                                    i6c.P0(str);
                                    s6cVar3.b1();
                                    return;
                                default:
                                    s6cVar3.a1();
                                    String str2 = k7cVar22.a;
                                    s6cVar3.a2 = str2;
                                    i6c.P0(str2);
                                    s6cVar3.b1();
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

package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class o39 extends cc9 {
    public final j49 c;

    public o39(j49 j49Var) {
        this.c = j49Var;
    }

    @Override
    public final int b() {
        return this.c.s;
    }

    @Override
    public final int d(int i) {
        j49 j49Var = this.c;
        s39 s39Var = (s39) j49Var.n.get(j49Var.f(i));
        if (s39Var.b != null && i == s39Var.d) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        String str;
        int i2;
        j49 j49Var = this.c;
        s39 s39Var = (s39) j49Var.n.get(j49Var.f(i));
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        int i4 = 1;
        int i5 = 0;
        if (i3 == 0) {
            r39 r39Var = (r39) view;
            String str2 = s39Var.b;
            if (j49Var.x || s39Var.a != 2) {
                i4 = 0;
            }
            TextView textView = r39Var.b;
            TextView textView2 = r39Var.a;
            if (str2 != null) {
                str = str2.replace('\n', ' ');
            } else {
                str = null;
            }
            textView2.setText(str);
            textView2.setTextColor(r39Var.c.y);
            if (i4 != 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView2.getLayoutParams();
            int M = gl.M(15.0f);
            if (i4 != 0) {
                i5 = gl.M(6.0f) + gl.M(20.0f) + gl.M(12.0f) + ((int) Math.ceil(textView.getPaint().measureText(textView.getText().toString())));
            }
            int i6 = M + i5;
            if (layoutParams.rightMargin != i6) {
                layoutParams.rightMargin = i6;
                textView2.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        ArrayList arrayList = s39Var.c;
        int i7 = i - s39Var.d;
        if (s39Var.b == null) {
            i4 = 0;
        }
        ((p39) view).set((TLRPC.Document) arrayList.get(i7 - i4));
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View p39Var;
        j49 j49Var = this.c;
        if (i == 0) {
            p39Var = new r39(j49Var, viewGroup.getContext());
            p39Var.setLayoutParams(new lc9(-1, gl.M(44.0f)));
        } else {
            p39Var = new p39(viewGroup.getContext(), j49Var.a);
            p39Var.setLayoutParams(new lc9(-1, -2));
        }
        return new zc9(p39Var);
    }
}

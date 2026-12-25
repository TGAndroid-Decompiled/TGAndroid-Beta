package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class vs2 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        int i;
        String p0;
        ws2 ws2Var = (ws2) view;
        us2 us2Var = (us2) yrcVar.H;
        TLRPC.User user = us2Var.b;
        long j = us2Var.a;
        boolean z2 = us2Var.c;
        boolean z3 = !yrcVar.j;
        int i2 = ws2.L;
        TextView textView = ws2Var.d;
        ws2Var.I = (ts2) yrcVar.I;
        ws2Var.J = j;
        ws2Var.K = user.id;
        int i3 = ws2Var.b;
        TLRPC.Chat O0 = cq7.w1(i3).O0(Long.valueOf(-j));
        TLRPC.User b2 = cq7.w1(i3).b2(Long.valueOf(j));
        ws2Var.f.setText(im3.k(yuc.w0, j));
        TextView textView2 = ws2Var.h;
        if (b2 != null) {
            i = 2131751821;
        } else if (fh2.V(O0)) {
            i = 2131751820;
        } else {
            i = 2131751819;
        }
        textView2.setText(cn.Q2(uo6.a0(null, null, i, im3.t(user)), d7c.Rl, null, new wd((byte) 10), false));
        if (b2 != null) {
            textView.setVisibility(8);
        } else if (O0 != null && O0.participants_count > 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("* ");
            spannableStringBuilder.setSpan(ws2Var.s, 0, 1, 33);
            long j2 = O0.participants_count;
            if (j2 < 1000000) {
                p0 = uo6.E(j2, ',');
            } else {
                p0 = cn.p0((int) j2, 1000000);
            }
            spannableStringBuilder.append((CharSequence) p0);
            textView.setText(spannableStringBuilder);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView3 = ws2Var.n;
        if (z2) {
            textView3.setVisibility(0);
        } else {
            textView3.setVisibility(8);
        }
        ws2Var.y = z3;
        yg0 yg0Var = ws2Var.c;
        if (b2 != null) {
            yg0Var.g(b2, new le0(0, b2));
        } else {
            yg0Var.g(O0, new le0(O0));
        }
        ws2Var.e.g(user, new le0(0, user));
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        ws2 ws2Var = new ws2(i, z6cVar, context);
        ws2Var.setLayoutParams(new ho9(-1, -2));
        ws2Var.setClickable(false);
        return ws2Var;
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        us2 us2Var = (us2) yrcVar.H;
        us2 us2Var2 = (us2) yrcVar2.H;
        if (us2Var.a == us2Var2.a && im3.d(us2Var.b) == im3.d(us2Var2.b)) {
            return true;
        }
        return false;
    }
}

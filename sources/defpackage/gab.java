package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class gab extends dz0 {
    public final ct8 k1;
    public boolean l1;
    public final boolean m1;
    public pl3 n1;
    public final zya o1;

    public gab(Context context, float f, int i, wie wieVar) {
        super(1, wieVar, context, false);
        this.o1 = new zya(this, (byte) 15);
        this.m1 = i;
        k25 k25Var = new k25(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = nm.M(80.0f);
        int i2 = aje.xi;
        ShapeDrawable I = aje.I(M, aje.v0(null, i2, false));
        yje M2 = cke.M(i2);
        imageView.setBackground(I);
        cke.j(imageView, I, M2, null, null);
        imageView.setImageResource(2131231626);
        k25Var.addView(imageView, nqh.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        k25Var.addView(linearLayout, nqh.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        du2.t(textView, 1, 20.0f);
        vs8.y(textView, aje.A6, wieVar, null, 2131744331);
        linearLayout.addView(textView, nqh.r(-2, -2, 1));
        hua huaVar = new hua(getContext());
        huaVar.setTextSize(14);
        huaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        huaVar.setMaxLines(100);
        cke.W(huaVar, aje.s6, wieVar);
        if (b6f.h(this.a).p()) {
            huaVar.l(ki6.M0(2131744336, null), false);
        } else {
            huaVar.l(ki6.M0(2131744332, null), false);
        }
        linearLayout.addView(huaVar, nqh.t(-2, -2, 1, 36, 10, 36, 0));
        u91 u91Var = new u91(this, getContext());
        ((ImageView) u91Var.d).setImageResource(2131232395);
        ((TextView) u91Var.b).setText(ki6.M0(2131748953, null));
        ((TextView) u91Var.c).setText(ki6.M0(2131748952, null));
        linearLayout.addView(u91Var, nqh.t(-1, -2, 0, 0, 20, 0, 0));
        u91 u91Var2 = new u91(this, getContext());
        ((ImageView) u91Var2.d).setImageResource(2131232394);
        ((TextView) u91Var2.b).setText(ki6.M0(2131748960, null));
        ((TextView) u91Var2.c).setText(ki6.M0(2131748959, null));
        linearLayout.addView(u91Var2, nqh.t(-1, -2, 0, 0, 10, 0, 0));
        ct8 ct8Var = new ct8(nm.M(8.0f), wieVar, context, true);
        this.k1 = ct8Var;
        ct8Var.P = false;
        ct8Var.r.getDrawable().E = false;
        ct8Var.setIcon(2131624327);
        cxh.a(ct8Var);
        qzc f2 = b6f.h(this.a).f();
        if (!f2.premium) {
            ct8Var.setIcon(2131624327);
            ct8Var.b(ki6.M0(2131743300, null), new dja(this, (byte) 15), false);
        } else {
            A0(false);
        }
        linearLayout.addView(ct8Var, nqh.t(-1, 48, 80, 14, 24, 14, 16));
        this.Q = k25Var;
        ct8Var.setOnClickListener(new e93(this, f2, i, wieVar));
    }

    public static void z0() {
        u41 Y;
        e R = LaunchActivity.R();
        if (R.getLastStoryViewer() != null) {
            Y = new u41(R.getLastStoryViewer().s, R.getLastStoryViewer().H);
        } else {
            Y = u41.Y();
        }
        if (Y != null) {
            String M0 = ki6.M0(2131744334, null);
            String M02 = ki6.M0(2131744333, null);
            j41 j41Var = new j41(Y.X(), Y.c);
            j41Var.a.setImageResource(2131232408);
            j41Var.b.setText(M0);
            TextView textView = j41Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(j41Var, 5000).j();
        }
    }

    public final void A0(boolean z) {
        wrc wrcVar = gj7.w1(this.a).S1().B;
        ct8 ct8Var = this.k1;
        if (wrcVar != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < wrcVar.active_until_date) {
                this.l1 = true;
                ct8Var.c(ki6.M0(2131744335, null), true, z);
                cke.U(ct8Var.r, aje.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = wrcVar.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                ct8Var.c(ki6.a0("AvailableIn", null, 2131753714, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                at8 at8Var = ct8Var.r;
                yje g = cke.g(aje.Bi, 125);
                cke.m(at8Var, g.a, -1, 1, g.d, null);
                zya zyaVar = this.o1;
                nm.r(zyaVar);
                nm.i3(zyaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.m1;
        if (!z2) {
            ct8Var.c(ki6.M0(2131751069, null), true, z);
        } else if (z2) {
            ct8Var.c(ki6.M0(2131751068, null), true, z);
        }
        cke.U(ct8Var.r, aje.Bi, null);
    }
}

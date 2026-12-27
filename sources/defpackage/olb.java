package defpackage;

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class olb extends d01 {
    public final n19 k1;
    public boolean l1;
    public final boolean m1;
    public no3 n1;
    public final tcb o1;

    public olb(Context context, float f, int i, krd krdVar) {
        super(1, krdVar, context, false);
        this.o1 = new tcb(this, (byte) 12);
        this.m1 = i;
        l65 l65Var = new l65(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = an.M(80.0f);
        int i2 = ord.xi;
        ShapeDrawable I = ord.I(M, ord.v0(null, i2, false));
        msd M2 = qsd.M(i2);
        imageView.setBackground(I);
        qsd.j(imageView, I, M2, null, null);
        imageView.setImageResource(2131231626);
        l65Var.addView(imageView, tzg.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        l65Var.addView(linearLayout, tzg.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        sw2.t(textView, 1, 20.0f);
        g19.y(textView, ord.A6, krdVar, null, 2131744331);
        linearLayout.addView(textView, tzg.r(-2, -2, 1));
        i5b i5bVar = new i5b(getContext());
        i5bVar.setTextSize(14);
        i5bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        i5bVar.setMaxLines(100);
        qsd.W(i5bVar, ord.s6, krdVar);
        if (mfe.h(this.a).p()) {
            i5bVar.l(qo6.M0(2131744336, null), false);
        } else {
            i5bVar.l(qo6.M0(2131744332, null), false);
        }
        linearLayout.addView(i5bVar, tzg.t(-2, -2, 1, 36, 10, 36, 0));
        za1 za1Var = new za1(this, getContext());
        ((ImageView) za1Var.d).setImageResource(2131232395);
        ((TextView) za1Var.b).setText(qo6.M0(2131748953, null));
        ((TextView) za1Var.c).setText(qo6.M0(2131748952, null));
        linearLayout.addView(za1Var, tzg.t(-1, -2, 0, 0, 20, 0, 0));
        za1 za1Var2 = new za1(this, getContext());
        ((ImageView) za1Var2.d).setImageResource(2131232394);
        ((TextView) za1Var2.b).setText(qo6.M0(2131748960, null));
        ((TextView) za1Var2.c).setText(qo6.M0(2131748959, null));
        linearLayout.addView(za1Var2, tzg.t(-1, -2, 0, 0, 10, 0, 0));
        n19 n19Var = new n19(an.M(8.0f), krdVar, context, true);
        this.k1 = n19Var;
        n19Var.P = false;
        n19Var.r.getDrawable().E = false;
        n19Var.setIcon(2131624327);
        m6h.a(n19Var);
        TLRPC.User f2 = mfe.h(this.a).f();
        if (!f2.premium) {
            n19Var.setIcon(2131624327);
            n19Var.b(qo6.M0(2131743300, null), new nta(this, (byte) 15), false);
        } else {
            A0(false);
        }
        linearLayout.addView(n19Var, tzg.t(-1, 48, 80, 14, 24, 14, 16));
        this.Q = l65Var;
        n19Var.setOnClickListener(new bc3(this, f2, i, krdVar));
    }

    public static void z0() {
        x51 Y;
        e R = LaunchActivity.R();
        if (R.getLastStoryViewer() != null) {
            Y = new x51(R.getLastStoryViewer().s, R.getLastStoryViewer().H);
        } else {
            Y = x51.Y();
        }
        if (Y != null) {
            String M0 = qo6.M0(2131744334, null);
            String M02 = qo6.M0(2131744333, null);
            m51 m51Var = new m51(Y.X(), Y.c);
            m51Var.a.setImageResource(2131232408);
            m51Var.b.setText(M0);
            TextView textView = m51Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(m51Var, 5000).j();
        }
    }

    public final void A0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kq7.w1(this.a).S1().B;
        n19 n19Var = this.k1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.l1 = true;
                n19Var.c(qo6.M0(2131744335, null), true, z);
                qsd.U(n19Var.r, ord.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                n19Var.c(qo6.a0("AvailableIn", null, 2131753714, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                l19 l19Var = n19Var.r;
                msd g = qsd.g(ord.Bi, 125);
                qsd.m(l19Var, g.a, -1, 1, g.d, null);
                tcb tcbVar = this.o1;
                an.r(tcbVar);
                an.i3(tcbVar, 1000L);
                return;
            }
        }
        boolean z2 = this.m1;
        if (!z2) {
            n19Var.c(qo6.M0(2131751069, null), true, z);
        } else if (z2) {
            n19Var.c(qo6.M0(2131751068, null), true, z);
        }
        qsd.U(n19Var.r, ord.Bi, null);
    }
}

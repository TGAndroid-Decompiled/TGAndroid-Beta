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
public final class bcb extends vy0 {
    public final it8 h1;
    public boolean i1;
    public final boolean j1;
    public cl3 k1;
    public final x8b l1;

    public bcb(Context context, float f, int i, yxb yxbVar) {
        super(1, yxbVar, context, false);
        this.l1 = new x8b(this, (byte) 3);
        this.j1 = i;
        g15 g15Var = new g15(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = bm.M(80.0f);
        int i2 = cyb.xi;
        ShapeDrawable H = cyb.H(M, cyb.v0(null, i2, false));
        azb M2 = ezb.M(i2);
        imageView.setBackground(H);
        ezb.j(imageView, H, M2, null, null);
        imageView.setImageResource(2131231623);
        g15Var.addView(imageView, h3f.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        g15Var.addView(linearLayout, h3f.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        zu2.r(textView, 1, 20.0f);
        ct8.y(textView, cyb.A6, yxbVar, null, 2131744438);
        linearLayout.addView(textView, h3f.r(-2, -2, 1));
        vva vvaVar = new vva(getContext());
        vvaVar.setTextSize(14);
        vvaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        vvaVar.setMaxLines(100);
        ezb.W(vvaVar, cyb.s6, yxbVar);
        if (dlc.h(this.a).p()) {
            vvaVar.l(hi6.M0(2131744443, null), false);
        } else {
            vvaVar.l(hi6.M0(2131744439, null), false);
        }
        linearLayout.addView(vvaVar, h3f.t(-2, -2, 1, 36, 10, 36, 0));
        p91 p91Var = new p91(this, getContext());
        ((ImageView) p91Var.d).setImageResource(2131232390);
        ((TextView) p91Var.b).setText(hi6.M0(2131749032, null));
        ((TextView) p91Var.c).setText(hi6.M0(2131749031, null));
        linearLayout.addView(p91Var, h3f.t(-1, -2, 0, 0, 20, 0, 0));
        p91 p91Var2 = new p91(this, getContext());
        ((ImageView) p91Var2.d).setImageResource(2131232389);
        ((TextView) p91Var2.b).setText(hi6.M0(2131749039, null));
        ((TextView) p91Var2.c).setText(hi6.M0(2131749038, null));
        linearLayout.addView(p91Var2, h3f.t(-1, -2, 0, 0, 10, 0, 0));
        it8 it8Var = new it8(bm.M(8.0f), yxbVar, context, true);
        this.h1 = it8Var;
        it8Var.K = false;
        it8Var.h.getDrawable().E = false;
        it8Var.setIcon(2131624313);
        r9f.a(it8Var);
        TLRPC.User f2 = dlc.h(this.a).f();
        if (!f2.premium) {
            it8Var.setIcon(2131624313);
            it8Var.b(hi6.M0(2131743409, null), new mra(this, (byte) 11), false);
        } else {
            z0(false);
        }
        linearLayout.addView(it8Var, h3f.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = g15Var;
        it8Var.setOnClickListener(new z93(this, f2, i, yxbVar));
    }

    public static void y0() {
        m41 Y;
        e Q = LaunchActivity.Q();
        if (Q.getLastStoryViewer() != null) {
            Y = new m41(Q.getLastStoryViewer().s, Q.getLastStoryViewer().E);
        } else {
            Y = m41.Y();
        }
        if (Y != null) {
            String M0 = hi6.M0(2131744441, null);
            String M02 = hi6.M0(2131744440, null);
            a41 a41Var = new a41(Y.X(), Y.c);
            a41Var.a.setImageResource(2131232403);
            a41Var.b.setText(M0);
            TextView textView = a41Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(a41Var, 5000).j();
        }
    }

    public final void z0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = lj7.s1(this.a).O1().B;
        it8 it8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                it8Var.c(hi6.M0(2131744442, null), true, z);
                ezb.U(it8Var.h, cyb.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                it8Var.c(hi6.a0("AvailableIn", null, 2131753746, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                gt8 gt8Var = it8Var.h;
                azb g = ezb.g(cyb.Bi, 125);
                ezb.m(gt8Var, g.a, -1, 1, g.d, null);
                x8b x8bVar = this.l1;
                bm.r(x8bVar);
                bm.g3(x8bVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            it8Var.c(hi6.M0(2131751105, null), true, z);
        } else if (z2) {
            it8Var.c(hi6.M0(2131751104, null), true, z);
        }
        ezb.U(it8Var.h, cyb.Bi, null);
    }
}

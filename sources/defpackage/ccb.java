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
public final class ccb extends vy0 {
    public final jt8 h1;
    public boolean i1;
    public final boolean j1;
    public cl3 k1;
    public final y8b l1;

    public ccb(Context context, float f, int i, ayb aybVar) {
        super(1, aybVar, context, false);
        this.l1 = new y8b(this, (byte) 3);
        this.j1 = i;
        h15 h15Var = new h15(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = bm.M(80.0f);
        int i2 = eyb.xi;
        ShapeDrawable H = eyb.H(M, eyb.v0(null, i2, false));
        czb M2 = gzb.M(i2);
        imageView.setBackground(H);
        gzb.j(imageView, H, M2, null, null);
        imageView.setImageResource(2131231623);
        h15Var.addView(imageView, j3f.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        h15Var.addView(linearLayout, j3f.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        zu2.r(textView, 1, 20.0f);
        dt8.y(textView, eyb.A6, aybVar, null, 2131744438);
        linearLayout.addView(textView, j3f.r(-2, -2, 1));
        wva wvaVar = new wva(getContext());
        wvaVar.setTextSize(14);
        wvaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        wvaVar.setMaxLines(100);
        gzb.W(wvaVar, eyb.s6, aybVar);
        if (glc.h(this.a).p()) {
            wvaVar.l(ii6.M0(2131744443, null), false);
        } else {
            wvaVar.l(ii6.M0(2131744439, null), false);
        }
        linearLayout.addView(wvaVar, j3f.t(-2, -2, 1, 36, 10, 36, 0));
        p91 p91Var = new p91(this, getContext());
        ((ImageView) p91Var.d).setImageResource(2131232390);
        ((TextView) p91Var.b).setText(ii6.M0(2131749032, null));
        ((TextView) p91Var.c).setText(ii6.M0(2131749031, null));
        linearLayout.addView(p91Var, j3f.t(-1, -2, 0, 0, 20, 0, 0));
        p91 p91Var2 = new p91(this, getContext());
        ((ImageView) p91Var2.d).setImageResource(2131232389);
        ((TextView) p91Var2.b).setText(ii6.M0(2131749039, null));
        ((TextView) p91Var2.c).setText(ii6.M0(2131749038, null));
        linearLayout.addView(p91Var2, j3f.t(-1, -2, 0, 0, 10, 0, 0));
        jt8 jt8Var = new jt8(bm.M(8.0f), aybVar, context, true);
        this.h1 = jt8Var;
        jt8Var.K = false;
        jt8Var.h.getDrawable().E = false;
        jt8Var.setIcon(2131624313);
        t9f.a(jt8Var);
        TLRPC.User f2 = glc.h(this.a).f();
        if (!f2.premium) {
            jt8Var.setIcon(2131624313);
            jt8Var.b(ii6.M0(2131743409, null), new nra(this, (byte) 11), false);
        } else {
            z0(false);
        }
        linearLayout.addView(jt8Var, j3f.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = h15Var;
        jt8Var.setOnClickListener(new z93(this, f2, i, aybVar));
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
            String M0 = ii6.M0(2131744441, null);
            String M02 = ii6.M0(2131744440, null);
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
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = mj7.s1(this.a).O1().B;
        jt8 jt8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                jt8Var.c(ii6.M0(2131744442, null), true, z);
                gzb.U(jt8Var.h, eyb.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                jt8Var.c(ii6.a0("AvailableIn", null, 2131753746, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                ht8 ht8Var = jt8Var.h;
                czb g = gzb.g(eyb.Bi, 125);
                gzb.m(ht8Var, g.a, -1, 1, g.d, null);
                y8b y8bVar = this.l1;
                bm.r(y8bVar);
                bm.g3(y8bVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            jt8Var.c(ii6.M0(2131751105, null), true, z);
        } else if (z2) {
            jt8Var.c(ii6.M0(2131751104, null), true, z);
        }
        gzb.U(jt8Var.h, eyb.Bi, null);
    }
}

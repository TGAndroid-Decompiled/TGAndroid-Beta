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
public final class ecb extends vy0 {
    public final lt8 h1;
    public boolean i1;
    public final boolean j1;
    public cl3 k1;
    public final g8b l1;

    public ecb(Context context, float f, int i, cyb cybVar) {
        super(1, cybVar, context, false);
        this.l1 = new g8b(this, (byte) 4);
        this.j1 = i;
        j15 j15Var = new j15(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = bm.M(80.0f);
        int i2 = gyb.xi;
        ShapeDrawable H = gyb.H(M, gyb.v0(null, i2, false));
        ezb M2 = izb.M(i2);
        imageView.setBackground(H);
        izb.j(imageView, H, M2, null, null);
        imageView.setImageResource(2131231623);
        j15Var.addView(imageView, l3f.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        j15Var.addView(linearLayout, l3f.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        zu2.r(textView, 1, 20.0f);
        ft8.y(textView, gyb.A6, cybVar, null, 2131744438);
        linearLayout.addView(textView, l3f.r(-2, -2, 1));
        yva yvaVar = new yva(getContext());
        yvaVar.setTextSize(14);
        yvaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        yvaVar.setMaxLines(100);
        izb.W(yvaVar, gyb.s6, cybVar);
        if (ilc.h(this.a).p()) {
            yvaVar.l(ki6.M0(2131744443, null), false);
        } else {
            yvaVar.l(ki6.M0(2131744439, null), false);
        }
        linearLayout.addView(yvaVar, l3f.t(-2, -2, 1, 36, 10, 36, 0));
        p91 p91Var = new p91(this, getContext());
        ((ImageView) p91Var.d).setImageResource(2131232390);
        ((TextView) p91Var.b).setText(ki6.M0(2131749032, null));
        ((TextView) p91Var.c).setText(ki6.M0(2131749031, null));
        linearLayout.addView(p91Var, l3f.t(-1, -2, 0, 0, 20, 0, 0));
        p91 p91Var2 = new p91(this, getContext());
        ((ImageView) p91Var2.d).setImageResource(2131232389);
        ((TextView) p91Var2.b).setText(ki6.M0(2131749039, null));
        ((TextView) p91Var2.c).setText(ki6.M0(2131749038, null));
        linearLayout.addView(p91Var2, l3f.t(-1, -2, 0, 0, 10, 0, 0));
        lt8 lt8Var = new lt8(bm.M(8.0f), cybVar, context, true);
        this.h1 = lt8Var;
        lt8Var.K = false;
        lt8Var.h.getDrawable().E = false;
        lt8Var.setIcon(2131624313);
        v9f.a(lt8Var);
        TLRPC.User f2 = ilc.h(this.a).f();
        if (!f2.premium) {
            lt8Var.setIcon(2131624313);
            lt8Var.b(ki6.M0(2131743409, null), new pra(this, (byte) 11), false);
        } else {
            z0(false);
        }
        linearLayout.addView(lt8Var, l3f.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = j15Var;
        lt8Var.setOnClickListener(new z93(this, f2, i, cybVar));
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
            String M0 = ki6.M0(2131744441, null);
            String M02 = ki6.M0(2131744440, null);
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
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = oj7.s1(this.a).O1().B;
        lt8 lt8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                lt8Var.c(ki6.M0(2131744442, null), true, z);
                izb.U(lt8Var.h, gyb.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                lt8Var.c(ki6.a0("AvailableIn", null, 2131753746, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                jt8 jt8Var = lt8Var.h;
                ezb g = izb.g(gyb.Bi, 125);
                izb.m(jt8Var, g.a, -1, 1, g.d, null);
                g8b g8bVar = this.l1;
                bm.r(g8bVar);
                bm.g3(g8bVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            lt8Var.c(ki6.M0(2131751105, null), true, z);
        } else if (z2) {
            lt8Var.c(ki6.M0(2131751104, null), true, z);
        }
        izb.U(lt8Var.h, gyb.Bi, null);
    }
}

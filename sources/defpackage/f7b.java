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
public final class f7b extends yx0 {
    public final ep8 h1;
    public boolean i1;
    public final boolean j1;
    public mj3 k1;
    public final hoa l1;

    public f7b(Context context, float f, int i, ysb ysbVar) {
        super(1, ysbVar, context, false);
        this.l1 = new hoa(this, (byte) 20);
        this.j1 = i;
        e7b e7bVar = new e7b(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = gl.M(80.0f);
        int i2 = ctb.Fi;
        ShapeDrawable K = ctb.K(M, ctb.w0(null, i2, false));
        wtb M2 = aub.M(i2);
        imageView.setBackground(K);
        aub.j(imageView, K, M2, null, null);
        imageView.setImageResource(2131231623);
        e7bVar.addView(imageView, uxe.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        e7bVar.addView(linearLayout, uxe.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        et2.s(textView, 1, 20.0f);
        yo8.x(textView, ctb.G6, ysbVar, null, 2131744527);
        linearLayout.addView(textView, uxe.r(-2, -2, 1));
        dra draVar = new dra(getContext());
        draVar.setTextSize(14);
        draVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        draVar.setMaxLines(100);
        aub.W(draVar, ctb.y6, ysbVar);
        if (bgc.h(this.a).p()) {
            draVar.l(ve6.M0(2131744532, null), false);
        } else {
            draVar.l(ve6.M0(2131744528, null), false);
        }
        linearLayout.addView(draVar, uxe.t(-2, -2, 1, 36, 10, 36, 0));
        o81 o81Var = new o81(this, getContext());
        ((ImageView) o81Var.d).setImageResource(2131232388);
        ((TextView) o81Var.b).setText(ve6.M0(2131749057, null));
        ((TextView) o81Var.c).setText(ve6.M0(2131749056, null));
        linearLayout.addView(o81Var, uxe.t(-1, -2, 0, 0, 20, 0, 0));
        o81 o81Var2 = new o81(this, getContext());
        ((ImageView) o81Var2.d).setImageResource(2131232387);
        ((TextView) o81Var2.b).setText(ve6.M0(2131749064, null));
        ((TextView) o81Var2.c).setText(ve6.M0(2131749063, null));
        linearLayout.addView(o81Var2, uxe.t(-1, -2, 0, 0, 10, 0, 0));
        ep8 ep8Var = new ep8(gl.M(8.0f), ysbVar, context, true);
        this.h1 = ep8Var;
        ep8Var.K = false;
        ep8Var.h.getDrawable().E = false;
        ep8Var.setIcon(2131624312);
        f4f.a(ep8Var);
        TLRPC.User f2 = bgc.h(this.a).f();
        if (!f2.premium) {
            ep8Var.setIcon(2131624312);
            ep8Var.b(ve6.M0(2131743498, null), new mxa(this, (byte) 6), false);
        } else {
            z0(false);
        }
        linearLayout.addView(ep8Var, uxe.t(-1, 48, 80, 14, 24, 14, 16));
        this.N = e7bVar;
        ep8Var.setOnClickListener(new k83(this, f2, i, ysbVar));
    }

    public static void y0() {
        p31 Y;
        e Q = LaunchActivity.Q();
        if (Q.getLastStoryViewer() != null) {
            Y = new p31(Q.getLastStoryViewer().s, Q.getLastStoryViewer().E);
        } else {
            Y = p31.Y();
        }
        if (Y != null) {
            String M0 = ve6.M0(2131744530, null);
            String M02 = ve6.M0(2131744529, null);
            d31 d31Var = new d31(Y.X(), Y.c);
            d31Var.a.setImageResource(2131232401);
            d31Var.b.setText(M0);
            TextView textView = d31Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(d31Var, 5000).j();
        }
    }

    public final void z0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = fg7.s1(this.a).O1().B;
        ep8 ep8Var = this.h1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.i1 = true;
                ep8Var.c(ve6.M0(2131744531, null), true, z);
                aub.U(ep8Var.h, ctb.Ji, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                ep8Var.c(ve6.a0("AvailableIn", null, 2131753745, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                cp8 cp8Var = ep8Var.h;
                wtb g = aub.g(ctb.Ji, 125);
                aub.m(cp8Var, g.a, -1, 1, g.d, null);
                hoa hoaVar = this.l1;
                gl.r(hoaVar);
                gl.e3(hoaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.j1;
        if (!z2) {
            ep8Var.c(ve6.M0(2131751103, null), true, z);
        } else if (z2) {
            ep8Var.c(ve6.M0(2131751102, null), true, z);
        }
        aub.U(ep8Var.h, ctb.Ji, null);
    }
}

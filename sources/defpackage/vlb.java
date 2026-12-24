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
public final class vlb extends i01 {
    public final q19 k1;
    public boolean l1;
    public final boolean m1;
    public uo3 n1;
    public final adb o1;

    public vlb(Context context, float f, int i, h8c h8cVar) {
        super(1, h8cVar, context, false);
        this.o1 = new adb(this, (byte) 12);
        this.m1 = i;
        r65 r65Var = new r65(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = cn.M(80.0f);
        int i2 = l8c.xi;
        ShapeDrawable I = l8c.I(M, l8c.v0(null, i2, false));
        j9c M2 = n9c.M(i2);
        imageView.setBackground(I);
        n9c.j(imageView, I, M2, null, null);
        imageView.setImageResource(2131231626);
        r65Var.addView(imageView, mgf.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        r65Var.addView(linearLayout, mgf.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        ax2.t(textView, 1, 20.0f);
        j19.y(textView, l8c.A6, h8cVar, null, 2131744328);
        linearLayout.addView(textView, mgf.r(-2, -2, 1));
        p5b p5bVar = new p5b(getContext());
        p5bVar.setTextSize(14);
        p5bVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        p5bVar.setMaxLines(100);
        n9c.W(p5bVar, l8c.s6, h8cVar);
        if (hwc.h(this.a).p()) {
            p5bVar.l(xo6.M0(2131744333, null), false);
        } else {
            p5bVar.l(xo6.M0(2131744329, null), false);
        }
        linearLayout.addView(p5bVar, mgf.t(-2, -2, 1, 36, 10, 36, 0));
        fb1 fb1Var = new fb1(this, getContext());
        ((ImageView) fb1Var.d).setImageResource(2131232395);
        ((TextView) fb1Var.b).setText(xo6.M0(2131748950, null));
        ((TextView) fb1Var.c).setText(xo6.M0(2131748949, null));
        linearLayout.addView(fb1Var, mgf.t(-1, -2, 0, 0, 20, 0, 0));
        fb1 fb1Var2 = new fb1(this, getContext());
        ((ImageView) fb1Var2.d).setImageResource(2131232394);
        ((TextView) fb1Var2.b).setText(xo6.M0(2131748957, null));
        ((TextView) fb1Var2.c).setText(xo6.M0(2131748956, null));
        linearLayout.addView(fb1Var2, mgf.t(-1, -2, 0, 0, 10, 0, 0));
        q19 q19Var = new q19(cn.M(8.0f), h8cVar, context, true);
        this.k1 = q19Var;
        q19Var.P = false;
        q19Var.r.getDrawable().E = false;
        q19Var.setIcon(2131624327);
        anf.a(q19Var);
        TLRPC.User f2 = hwc.h(this.a).f();
        if (!f2.premium) {
            q19Var.setIcon(2131624327);
            q19Var.b(xo6.M0(2131743297, null), new rxa(this, (byte) 14), false);
        } else {
            A0(false);
        }
        linearLayout.addView(q19Var, mgf.t(-1, 48, 80, 14, 24, 14, 16));
        this.Q = r65Var;
        q19Var.setOnClickListener(new jc3(this, f2, i, h8cVar));
    }

    public static void z0() {
        d61 Y;
        e R = LaunchActivity.R();
        if (R.getLastStoryViewer() != null) {
            Y = new d61(R.getLastStoryViewer().s, R.getLastStoryViewer().H);
        } else {
            Y = d61.Y();
        }
        if (Y != null) {
            String M0 = xo6.M0(2131744331, null);
            String M02 = xo6.M0(2131744330, null);
            s51 s51Var = new s51(Y.X(), Y.c);
            s51Var.a.setImageResource(2131232408);
            s51Var.b.setText(M0);
            TextView textView = s51Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            Y.b(s51Var, 5000).j();
        }
    }

    public final void A0(boolean z) {
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = pq7.v1(this.a).R1().B;
        q19 q19Var = this.k1;
        if (tL_storiesStealthMode != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                this.l1 = true;
                q19Var.c(xo6.M0(2131744332, null), true, z);
                n9c.U(q19Var.r, l8c.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = tL_storiesStealthMode.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                q19Var.c(xo6.a0("AvailableIn", null, 2131753714, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                o19 o19Var = q19Var.r;
                j9c g = n9c.g(l8c.Bi, 125);
                n9c.m(o19Var, g.a, -1, 1, g.d, null);
                adb adbVar = this.o1;
                cn.r(adbVar);
                cn.h3(adbVar, 1000L);
                return;
            }
        }
        boolean z2 = this.m1;
        if (!z2) {
            q19Var.c(xo6.M0(2131751069, null), true, z);
        } else if (z2) {
            q19Var.c(xo6.M0(2131751068, null), true, z);
        }
        n9c.U(q19Var.r, l8c.Bi, null);
    }
}

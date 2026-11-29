package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qf5 extends nz0 {
    public final byte S1 = 1;
    public final LinearLayout T1;
    public ncc U1;

    public qf5(Activity activity, wqb wqbVar, op9 op9Var) {
        super(activity, null, false, false, wqbVar);
        int i;
        J();
        this.u1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = brb.Fi;
        paint.setColor(brb.v0(i2, wqbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.T1 = linearLayout;
        linearLayout.setPadding(hm.L(6.0f) + this.u0, 0, hm.L(6.0f) + this.u0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231605);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = brb.K(hm.L(80.0f), brb.v0(i2, wqbVar));
        wrb M = asb.M(i2);
        imageView.setBackground(K);
        asb.j(imageView, K, M, null, wqbVar);
        frameLayout.addView(imageView, dve.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(nd6.M0(2131745521, null));
        textView.setTypeface(hm.o());
        int i3 = brb.G6;
        asb.X(textView, i3, wqbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, dve.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(nd6.M0(2131745522, null));
        asb.X(textView2, i3, wqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, dve.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new xt8(this, activity, 2131231865, nd6.M0(2131745529, null), nd6.M0(2131745530, null)), dve.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = aec.h(this.a).p();
        String M0 = nd6.M0(2131745526, null);
        if (p) {
            i = 2131745527;
        } else {
            i = 2131745528;
        }
        linearLayout.addView(new xt8(this, activity, 2131231812, M0, hm.D2(hm.N2(nd6.M0(i, null), -1, 0, new tt6(this, p, op9Var, (byte) 21), null), true)), dve.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        asb.h(brb.d7, wqbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(hm.L(24.0f), hm.L(20.0f), hm.L(24.0f), hm.L(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(nd6.M0(2131745523, null));
        textView3.setTypeface(hm.o());
        asb.X(textView3, i3, wqbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, dve.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder G2 = hm.G2(hm.S2(nd6.M0(2131745524, null)), hm.D2(hm.N2(nd6.M0(2131745525, null), -1, 0, new j89(this, (byte) 27), null), true), "%1$s");
        n86 n86Var = new n86(activity, null);
        n86Var.setText(G2);
        asb.X(n86Var, i3, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        n86Var.setTextSize(1, 14.0f);
        n86Var.setGravity(1);
        n86Var.setLineSpacing(hm.L(2.0f), 1.0f);
        linearLayout.addView(n86Var, dve.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        asb.X(textView4, brb.Ji, wqbVar);
        textView4.setTypeface(hm.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(nd6.M0(2131745520, null));
        hg0 e = sqb.e(brb.v0(i2, wqbVar), 24.0f);
        wrb M2 = asb.M(i2);
        wrb e2 = asb.e(i2);
        textView4.setBackground(e);
        asb.j(textView4, e, M2, e2, wqbVar);
        textView4.setOnClickListener(new uo8(this, (byte) 17));
        linearLayout.addView(textView4, dve.t(-1, 48, 0, 14, 22, 14, 14));
        this.U1.O(false);
    }

    public static wt8 Z0(Activity activity, TLObject tLObject, int i) {
        wt8 wt8Var = new wt8(activity);
        wt8Var.setRoundRadius(i / 2);
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(tLObject);
        wt8Var.setImageDrawable(rc0Var);
        wt8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return wt8Var;
    }

    @Override
    public final t99 H0(u99 u99Var) {
        switch (this.S1) {
            case 0:
                ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, true, new iv4(this, (byte) 9), this.J0);
                this.U1 = nccVar;
                nccVar.r = false;
                return nccVar;
            case 1:
                ncc nccVar2 = new ncc(u99Var, getContext(), this.a, 0, true, new tl8(this, (byte) 15), this.J0);
                this.U1 = nccVar2;
                return nccVar2;
            default:
                l84 l84Var = new l84(u99Var, getContext(), this.a, 0, true, new q92(this, (byte) 28), this.J0, (byte) 0);
                this.U1 = l84Var;
                return l84Var;
        }
    }

    @Override
    public final CharSequence K0() {
        switch (this.S1) {
            case 0:
                return "";
            case 1:
                return nd6.M0(2131754939, null);
            default:
                return nd6.M0(2131750793, null);
        }
    }

    public qf5(Context context) {
        super(context, null, false, false, null);
        this.u1 = 0.1f;
        J();
        u99 u99Var = this.n1;
        int i = this.u0;
        u99Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        o1b o1bVar = new o1b(context, 70, 0);
        frameLayout.addView(o1bVar, dve.c(-1.0f, -1));
        ku4 ku4Var = new ku4(context, 1, 2);
        au4 au4Var = ku4Var.b;
        au4Var.z = brb.Wk;
        au4Var.A = brb.Xk;
        au4Var.b();
        ku4Var.setStarParticlesView(o1bVar);
        frameLayout.addView(ku4Var, dve.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        ku4Var.setPaused(false);
        linearLayout.addView(frameLayout, dve.c(150.0f, -1));
        TextView textView = new TextView(context);
        ht2.t(textView, 1, 20.0f);
        int i2 = brb.j5;
        asb.X(textView, i2, this.J0);
        mk9.q(textView, 17, null, 2131750793);
        TextView m = um8.m(linearLayout, textView, dve.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        asb.X(m, i2, this.J0);
        mk9.q(m, 17, null, 2131750792);
        linearLayout.addView(m, dve.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        c61 c61Var = new c61(this.J0, context, true);
        c61Var.i(nd6.M0(2131750802, null), false, true);
        c61Var.setOnClickListener(new jg3(this, (byte) 10));
        frameLayout2.addView(c61Var, dve.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.u0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        asb.h(brb.h5, null, frameLayout2);
        this.b.addView(frameLayout2, dve.e(-1, -2, 87));
        ((l84) this.U1).O(false);
    }

    public qf5(Activity activity, wqb wqbVar, TLRPC.User user, TLObject tLObject, oe2 oe2Var) {
        super(activity, null, false, false, 1, wqbVar);
        J();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        wt8 Z0 = Z0(activity, user, hm.L(60.0f));
        wt8 Z02 = Z0(activity, tLObject, hm.L(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232062);
        asb.s(imageView, brb.z6, wqbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(Z0, dve.o(60, 60));
        linearLayout2.addView(imageView, dve.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(Z02, dve.o(60, 60));
        frameLayout.addView(linearLayout2, dve.e(-2, -2, 17));
        linearLayout.addView(frameLayout, dve.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        textView.setText(nd6.M0(2131749091, null));
        textView.setTextSize(1, 20.0f);
        int i = brb.G6;
        asb.X(textView, i, wqbVar);
        linearLayout.addView(textView, dve.t(-1, -2, 17, 20, 0, 20, 6));
        String t = fh3.t(user);
        String t2 = fh3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        mk9.r(null, null, 2131749092, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        asb.X(textView2, i, wqbVar);
        textView2.setLineSpacing(hm.L(2.66f), 1.0f);
        linearLayout.addView(textView2, dve.t(-1, -2, 17, 24, 0, 24, 29));
        c61 c61Var = new c61(wqbVar, activity, true);
        c61Var.f();
        c61Var.i(nd6.a0(null, null, 2131749090, t2), false, true);
        c61Var.setOnClickListener(new sf3(this, oe2Var, (byte) 26));
        linearLayout.addView(c61Var, dve.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        c61 c61Var2 = new c61(wqbVar, activity, true);
        c61Var2.f();
        c61Var2.e();
        c61Var2.i(nd6.a0(null, null, 2131749093, t), false, true);
        c61Var2.setOnClickListener(new fc5(this, (byte) 8));
        linearLayout.addView(c61Var2, dve.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        u99 u99Var = this.n1;
        int i2 = this.u0;
        u99Var.setPadding(i2, 0, i2, 0);
        this.U1.O(false);
    }
}

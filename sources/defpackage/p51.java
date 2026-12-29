package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class p51 extends FrameLayout {
    public float H;
    public final int a;
    public final sd0 b;
    public final cg0 c;
    public final LinearLayout d;
    public final vo e;
    public final vo f;
    public final xk2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public p51(yv1 yv1Var, ule uleVar, Activity activity) {
        super(activity);
        int i;
        this.a = yv1Var.getCurrentAccount();
        this.r = false;
        cg0 cg0Var = new cg0(activity);
        this.c = cg0Var;
        k2d b2 = yv1Var.getMessagesController().b2(Long.valueOf(this.w));
        sd0 sd0Var = new sd0((ule) null);
        this.b = sd0Var;
        sd0Var.p(b2);
        cg0Var.setRoundRadius(nm.M(16.0f));
        cg0Var.g(b2, sd0Var);
        addView(cg0Var, euh.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        vo voVar = new vo(activity, false, false, false);
        this.e = voVar;
        voVar.n = false;
        voVar.getDrawable().r(true, false);
        voVar.setTypeface(nm.o());
        voVar.setTextSize(nm.M(14.0f));
        voVar.setText(faf.r(b2));
        ane.U(voVar, yle.A6, uleVar);
        voVar.setEllipsizeByGradient(true);
        linearLayout.addView(voVar, euh.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        vo voVar2 = new vo(activity, false, false, false);
        this.f = voVar2;
        voVar2.n = false;
        voVar2.getDrawable().r(true, false);
        voVar2.setTextSize(nm.M(13.0f));
        voVar2.setText(fj6.M0(2131753654, null));
        ane.U(voVar2, yle.Re, uleVar);
        voVar2.setEllipsizeByGradient(true);
        linearLayout.addView(voVar2, euh.o(-1, 17));
        addView(linearLayout, euh.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        xk2 xk2Var = new xk2(activity);
        this.h = xk2Var;
        xk2Var.getDrawable().r(true, true);
        xk2Var.b(0.75f, 350L, i63.h);
        xk2Var.setScaleProperty(0.6f);
        xk2Var.setTypeface(nm.o());
        int M = nm.M(14.0f);
        int i2 = yle.xi;
        int u0 = yle.u0(i2, uleVar);
        int s = yle.s(yle.u0(i2, uleVar), yle.q1(0.12f, -1));
        qw9 h0 = yle.h0(M, M, M, M, u0, s, s);
        wme M2 = ane.M(i2);
        xk2Var.setBackground(h0);
        ane.j(xk2Var, h0, M2, null, uleVar);
        xk2Var.setTextSize(nm.M(14.0f));
        xk2Var.setGravity(5);
        ane.U(xk2Var, yle.Bi, uleVar);
        xk2Var.setPadding(nm.M(13.0f), 0, nm.M(13.0f), 0);
        xk2Var.setOnClickListener(new j1(this, (byte) 27));
        xk2Var.setOnWidthUpdatedListener(new o51(this, (byte) 0));
        if (this.r) {
            i = 2131753655;
        } else {
            i = 2131753652;
        }
        xk2Var.setText(fj6.M0(i, null));
        addView(xk2Var, euh.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232252);
        int i3 = yle.c6;
        qw9 L = yle.L(yle.u0(i3, uleVar), 0, 0);
        wme M3 = ane.M(i3);
        imageView.setBackground(L);
        ane.j(imageView, L, null, M3, uleVar);
        ane.s(imageView, yle.Oe, uleVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new b0(this, yv1Var, uleVar, (byte) 11));
        addView(imageView, euh.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
    }

    public final void a(int i, long j, long j2, String str) {
        int i2;
        int i3;
        this.s = j;
        this.w = j2;
        this.y = str;
        this.x = i;
        boolean z = true;
        if ((i & 1) == 0) {
            z = false;
        }
        this.r = z;
        k2d b2 = mk7.w1(this.a).b2(Long.valueOf(j2));
        sd0 sd0Var = this.b;
        sd0Var.p(b2);
        this.c.g(b2, sd0Var);
        this.e.setText(faf.r(b2));
        if (this.r) {
            i2 = 2131753653;
        } else {
            i2 = 2131753654;
        }
        this.f.setText(fj6.M0(i2, null));
        if (this.r) {
            i3 = 2131753655;
        } else {
            i3 = 2131753652;
        }
        this.h.setText(fj6.M0(i3, null));
    }

    public final void b() {
        float f = this.H;
        xk2 xk2Var = this.h;
        float c = xk2Var.getDrawable().c() + f + xk2Var.getPaddingLeft() + xk2Var.getPaddingRight() + nm.M(12.0f);
        this.e.setRightPadding(c);
        this.f.setRightPadding(c);
    }

    public void setLeftMargin(float f) {
        this.H = f;
        this.c.setTranslationX(f);
        this.d.setTranslationX(f);
        b();
    }
}

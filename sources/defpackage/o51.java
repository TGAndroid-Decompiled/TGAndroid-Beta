package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class o51 extends FrameLayout {
    public float H;
    public final int a;
    public final sd0 b;
    public final cg0 c;
    public final LinearLayout d;
    public final vo e;
    public final vo f;
    public final wk2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public o51(yv1 yv1Var, wie wieVar, Activity activity) {
        super(activity);
        int i;
        this.a = yv1Var.getCurrentAccount();
        this.r = false;
        cg0 cg0Var = new cg0(activity);
        this.c = cg0Var;
        qzc b2 = yv1Var.getMessagesController().b2(Long.valueOf(this.w));
        sd0 sd0Var = new sd0((wie) null);
        this.b = sd0Var;
        sd0Var.p(b2);
        cg0Var.setRoundRadius(nm.M(16.0f));
        cg0Var.g(b2, sd0Var);
        addView(cg0Var, nqh.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        vo voVar = new vo(activity, false, false, false);
        this.e = voVar;
        voVar.n = false;
        voVar.getDrawable().r(true, false);
        voVar.setTypeface(nm.o());
        voVar.setTextSize(nm.M(14.0f));
        voVar.setText(n6f.r(b2));
        cke.U(voVar, aje.A6, wieVar);
        voVar.setEllipsizeByGradient(true);
        linearLayout.addView(voVar, nqh.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        vo voVar2 = new vo(activity, false, false, false);
        this.f = voVar2;
        voVar2.n = false;
        voVar2.getDrawable().r(true, false);
        voVar2.setTextSize(nm.M(13.0f));
        voVar2.setText(ki6.M0(2131753654, null));
        cke.U(voVar2, aje.Re, wieVar);
        voVar2.setEllipsizeByGradient(true);
        linearLayout.addView(voVar2, nqh.o(-1, 17));
        addView(linearLayout, nqh.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        wk2 wk2Var = new wk2(activity);
        this.h = wk2Var;
        wk2Var.getDrawable().r(true, true);
        wk2Var.b(0.75f, 350L, h63.h);
        wk2Var.setScaleProperty(0.6f);
        wk2Var.setTypeface(nm.o());
        int M = nm.M(14.0f);
        int i2 = aje.xi;
        int u0 = aje.u0(i2, wieVar);
        int s = aje.s(aje.u0(i2, wieVar), aje.q1(0.12f, -1));
        wu9 h0 = aje.h0(M, M, M, M, u0, s, s);
        yje M2 = cke.M(i2);
        wk2Var.setBackground(h0);
        cke.j(wk2Var, h0, M2, null, wieVar);
        wk2Var.setTextSize(nm.M(14.0f));
        wk2Var.setGravity(5);
        cke.U(wk2Var, aje.Bi, wieVar);
        wk2Var.setPadding(nm.M(13.0f), 0, nm.M(13.0f), 0);
        wk2Var.setOnClickListener(new j1(this, (byte) 27));
        wk2Var.setOnWidthUpdatedListener(new n51(this, (byte) 0));
        if (this.r) {
            i = 2131753655;
        } else {
            i = 2131753652;
        }
        wk2Var.setText(ki6.M0(i, null));
        addView(wk2Var, nqh.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232252);
        int i3 = aje.c6;
        wu9 L = aje.L(aje.u0(i3, wieVar), 0, 0);
        yje M3 = cke.M(i3);
        imageView.setBackground(L);
        cke.j(imageView, L, null, M3, wieVar);
        cke.s(imageView, aje.Oe, wieVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new b0(this, yv1Var, wieVar, (byte) 11));
        addView(imageView, nqh.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        qzc b2 = gj7.w1(this.a).b2(Long.valueOf(j2));
        sd0 sd0Var = this.b;
        sd0Var.p(b2);
        this.c.g(b2, sd0Var);
        this.e.setText(n6f.r(b2));
        if (this.r) {
            i2 = 2131753653;
        } else {
            i2 = 2131753654;
        }
        this.f.setText(ki6.M0(i2, null));
        if (this.r) {
            i3 = 2131753655;
        } else {
            i3 = 2131753652;
        }
        this.h.setText(ki6.M0(i3, null));
    }

    public final void b() {
        float f = this.H;
        wk2 wk2Var = this.h;
        float c = wk2Var.getDrawable().c() + f + wk2Var.getPaddingLeft() + wk2Var.getPaddingRight() + nm.M(12.0f);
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

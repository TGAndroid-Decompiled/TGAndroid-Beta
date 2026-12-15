package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class g51 extends FrameLayout {
    public float E;
    public final int a;
    public final ad0 b;
    public final mf0 c;
    public final LinearLayout d;
    public final jo e;
    public final jo f;
    public final ol2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public g51(gw1 gw1Var, cyb cybVar, Activity activity) {
        super(activity);
        int i;
        this.a = gw1Var.getCurrentAccount();
        this.r = false;
        mf0 mf0Var = new mf0(activity);
        this.c = mf0Var;
        TLRPC.User X1 = gw1Var.getMessagesController().X1(Long.valueOf(this.w));
        ad0 ad0Var = new ad0((cyb) null);
        this.b = ad0Var;
        ad0Var.q(X1);
        mf0Var.setRoundRadius(bm.M(16.0f));
        mf0Var.g(X1, ad0Var);
        addView(mf0Var, l3f.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        jo joVar = new jo(activity, false, false, false);
        this.e = joVar;
        joVar.n = false;
        joVar.getDrawable().r(true, false);
        joVar.setTypeface(bm.o());
        joVar.setTextSize(bm.M(14.0f));
        joVar.setText(wlc.r(X1));
        izb.U(joVar, gyb.A6, cybVar);
        joVar.setEllipsizeByGradient(true);
        linearLayout.addView(joVar, l3f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        jo joVar2 = new jo(activity, false, false, false);
        this.f = joVar2;
        joVar2.n = false;
        joVar2.getDrawable().r(true, false);
        joVar2.setTextSize(bm.M(13.0f));
        joVar2.setText(ki6.M0(2131753686, null));
        izb.U(joVar2, gyb.Re, cybVar);
        joVar2.setEllipsizeByGradient(true);
        linearLayout.addView(joVar2, l3f.o(-1, 17));
        addView(linearLayout, l3f.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        ol2 ol2Var = new ol2(activity);
        this.h = ol2Var;
        ol2Var.getDrawable().r(true, true);
        ol2Var.b(0.75f, 350L, f73.h);
        ol2Var.setScaleProperty(0.6f);
        ol2Var.setTypeface(bm.o());
        int M = bm.M(14.0f);
        int i2 = gyb.xi;
        int u0 = gyb.u0(i2, cybVar);
        int s = gyb.s(gyb.u0(i2, cybVar), gyb.p1(0.12f, -1));
        zv9 g0 = gyb.g0(M, M, M, M, u0, s, s);
        ezb M2 = izb.M(i2);
        ol2Var.setBackground(g0);
        izb.j(ol2Var, g0, M2, null, cybVar);
        ol2Var.setTextSize(bm.M(14.0f));
        ol2Var.setGravity(5);
        izb.U(ol2Var, gyb.Bi, cybVar);
        ol2Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), 0);
        ol2Var.setOnClickListener(new k1(this, (byte) 26));
        ol2Var.setOnWidthUpdatedListener(new f51(this, (byte) 0));
        if (this.r) {
            i = 2131753687;
        } else {
            i = 2131753684;
        }
        ol2Var.setText(ki6.M0(i, null));
        addView(ol2Var, l3f.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232247);
        int i3 = gyb.c6;
        zv9 K = gyb.K(gyb.u0(i3, cybVar), 0, 0);
        ezb M3 = izb.M(i3);
        imageView.setBackground(K);
        izb.j(imageView, K, null, M3, cybVar);
        izb.s(imageView, gyb.Oe, cybVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, gw1Var, cybVar, (byte) 11));
        addView(imageView, l3f.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User X1 = oj7.s1(this.a).X1(Long.valueOf(j2));
        ad0 ad0Var = this.b;
        ad0Var.q(X1);
        this.c.g(X1, ad0Var);
        this.e.setText(wlc.r(X1));
        if (this.r) {
            i2 = 2131753685;
        } else {
            i2 = 2131753686;
        }
        this.f.setText(ki6.M0(i2, null));
        if (this.r) {
            i3 = 2131753687;
        } else {
            i3 = 2131753684;
        }
        this.h.setText(ki6.M0(i3, null));
    }

    public final void b() {
        float f = this.E;
        ol2 ol2Var = this.h;
        float c = ol2Var.getDrawable().c() + f + ol2Var.getPaddingLeft() + ol2Var.getPaddingRight() + bm.M(12.0f);
        this.e.setRightPadding(c);
        this.f.setRightPadding(c);
    }

    public void setLeftMargin(float f) {
        this.E = f;
        this.c.setTranslationX(f);
        this.d.setTranslationX(f);
        b();
    }
}

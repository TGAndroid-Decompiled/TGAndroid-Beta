package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class d51 extends FrameLayout {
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

    public d51(zv1 zv1Var, k0c k0cVar, Activity activity) {
        super(activity);
        int i;
        this.a = zv1Var.getCurrentAccount();
        this.r = false;
        mf0 mf0Var = new mf0(activity);
        this.c = mf0Var;
        TLRPC.User Z1 = zv1Var.getMessagesController().Z1(Long.valueOf(this.w));
        ad0 ad0Var = new ad0((k0c) null);
        this.b = ad0Var;
        ad0Var.q(Z1);
        mf0Var.setRoundRadius(bm.M(16.0f));
        mf0Var.g(Z1, ad0Var);
        addView(mf0Var, o6f.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        jo joVar = new jo(activity, false, false, false);
        this.e = joVar;
        joVar.n = false;
        joVar.getDrawable().r(true, false);
        joVar.setTypeface(bm.o());
        joVar.setTextSize(bm.M(14.0f));
        joVar.setText(moc.r(Z1));
        r1c.U(joVar, p0c.A6, k0cVar);
        joVar.setEllipsizeByGradient(true);
        linearLayout.addView(joVar, o6f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        jo joVar2 = new jo(activity, false, false, false);
        this.f = joVar2;
        joVar2.n = false;
        joVar2.getDrawable().r(true, false);
        joVar2.setTextSize(bm.M(13.0f));
        joVar2.setText(wi6.M0(2131753686, null));
        r1c.U(joVar2, p0c.Re, k0cVar);
        joVar2.setEllipsizeByGradient(true);
        linearLayout.addView(joVar2, o6f.o(-1, 17));
        addView(linearLayout, o6f.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        ol2 ol2Var = new ol2(activity);
        this.h = ol2Var;
        ol2Var.getDrawable().r(true, true);
        ol2Var.b(0.75f, 350L, a73.h);
        ol2Var.setScaleProperty(0.6f);
        ol2Var.setTypeface(bm.o());
        int M = bm.M(14.0f);
        int i2 = p0c.xi;
        int u0 = p0c.u0(i2, k0cVar);
        int s = p0c.s(p0c.u0(i2, k0cVar), p0c.p1(0.12f, -1));
        tx9 h0 = p0c.h0(M, M, M, M, u0, s, s);
        n1c M2 = r1c.M(i2);
        ol2Var.setBackground(h0);
        r1c.j(ol2Var, h0, M2, null, k0cVar);
        ol2Var.setTextSize(bm.M(14.0f));
        ol2Var.setGravity(5);
        r1c.U(ol2Var, p0c.Bi, k0cVar);
        ol2Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), 0);
        ol2Var.setOnClickListener(new k1(this, (byte) 26));
        ol2Var.setOnWidthUpdatedListener(new c51(this, (byte) 0));
        if (this.r) {
            i = 2131753687;
        } else {
            i = 2131753684;
        }
        ol2Var.setText(wi6.M0(i, null));
        addView(ol2Var, o6f.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232251);
        int i3 = p0c.c6;
        tx9 L = p0c.L(p0c.u0(i3, k0cVar), 0, 0);
        n1c M3 = r1c.M(i3);
        imageView.setBackground(L);
        r1c.j(imageView, L, null, M3, k0cVar);
        r1c.s(imageView, p0c.Oe, k0cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, zv1Var, k0cVar, (byte) 11));
        addView(imageView, o6f.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User Z1 = pk7.u1(this.a).Z1(Long.valueOf(j2));
        ad0 ad0Var = this.b;
        ad0Var.q(Z1);
        this.c.g(Z1, ad0Var);
        this.e.setText(moc.r(Z1));
        if (this.r) {
            i2 = 2131753685;
        } else {
            i2 = 2131753686;
        }
        this.f.setText(wi6.M0(i2, null));
        if (this.r) {
            i3 = 2131753687;
        } else {
            i3 = 2131753684;
        }
        this.h.setText(wi6.M0(i3, null));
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

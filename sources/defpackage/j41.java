package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class j41 extends FrameLayout {
    public float E;
    public final int a;
    public final bc0 b;
    public final ne0 c;
    public final LinearLayout d;
    public final hn e;
    public final hn f;
    public final gk2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public j41(ov1 ov1Var, vsb vsbVar, Activity activity) {
        super(activity);
        int i;
        this.a = ov1Var.getCurrentAccount();
        this.r = false;
        ne0 ne0Var = new ne0(activity);
        this.c = ne0Var;
        TLRPC.User X1 = ov1Var.getMessagesController().X1(Long.valueOf(this.w));
        bc0 bc0Var = new bc0((vsb) null);
        this.b = bc0Var;
        bc0Var.q(X1);
        ne0Var.setRoundRadius(gl.M(16.0f));
        ne0Var.g(X1, bc0Var);
        addView(ne0Var, rxe.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        hn hnVar = new hn(activity, false, false, false);
        this.e = hnVar;
        hnVar.n = false;
        hnVar.getDrawable().r(true, false);
        hnVar.setTypeface(gl.o());
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setText(lgc.r(X1));
        xtb.U(hnVar, zsb.G6, vsbVar);
        hnVar.setEllipsizeByGradient(true);
        linearLayout.addView(hnVar, rxe.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        hn hnVar2 = new hn(activity, false, false, false);
        this.f = hnVar2;
        hnVar2.n = false;
        hnVar2.getDrawable().r(true, false);
        hnVar2.setTextSize(gl.M(13.0f));
        hnVar2.setText(ue6.M0(2131753685, null));
        xtb.U(hnVar2, zsb.Xe, vsbVar);
        hnVar2.setEllipsizeByGradient(true);
        linearLayout.addView(hnVar2, rxe.o(-1, 17));
        addView(linearLayout, rxe.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        gk2 gk2Var = new gk2(activity);
        this.h = gk2Var;
        gk2Var.getDrawable().r(true, true);
        gk2Var.b(0.75f, 350L, q53.h);
        gk2Var.setScaleProperty(0.6f);
        gk2Var.setTypeface(gl.o());
        int M = gl.M(14.0f);
        int i2 = zsb.Fi;
        int v0 = zsb.v0(i2, vsbVar);
        int v = zsb.v(zsb.v0(i2, vsbVar), zsb.p1(0.12f, -1));
        rf0 i0 = zsb.i0(M, M, M, M, v0, v, v);
        ttb M2 = xtb.M(i2);
        gk2Var.setBackground(i0);
        xtb.j(gk2Var, i0, M2, null, vsbVar);
        gk2Var.setTextSize(gl.M(14.0f));
        gk2Var.setGravity(5);
        xtb.U(gk2Var, zsb.Ji, vsbVar);
        gk2Var.setPadding(gl.M(13.0f), 0, gl.M(13.0f), 0);
        gk2Var.setOnClickListener(new k1(this, (byte) 25));
        gk2Var.setOnWidthUpdatedListener(new i41(this, (byte) 0));
        if (this.r) {
            i = 2131753686;
        } else {
            i = 2131753683;
        }
        gk2Var.setText(ue6.M0(i, null));
        addView(gk2Var, rxe.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232245);
        int i3 = zsb.i6;
        rf0 N = zsb.N(zsb.v0(i3, vsbVar), 0, 0);
        ttb M3 = xtb.M(i3);
        imageView.setBackground(N);
        xtb.j(imageView, N, null, M3, vsbVar);
        xtb.s(imageView, zsb.Ue, vsbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, ov1Var, vsbVar, (byte) 11));
        addView(imageView, rxe.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(j2));
        bc0 bc0Var = this.b;
        bc0Var.q(X1);
        this.c.g(X1, bc0Var);
        this.e.setText(lgc.r(X1));
        if (this.r) {
            i2 = 2131753684;
        } else {
            i2 = 2131753685;
        }
        this.f.setText(ue6.M0(i2, null));
        if (this.r) {
            i3 = 2131753686;
        } else {
            i3 = 2131753683;
        }
        this.h.setText(ue6.M0(i3, null));
    }

    public final void b() {
        float f = this.E;
        gk2 gk2Var = this.h;
        float c = gk2Var.getDrawable().c() + f + gk2Var.getPaddingLeft() + gk2Var.getPaddingRight() + gl.M(12.0f);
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

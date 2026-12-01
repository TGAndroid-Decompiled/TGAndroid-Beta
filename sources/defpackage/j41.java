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

    public j41(ov1 ov1Var, ysb ysbVar, Activity activity) {
        super(activity);
        int i;
        this.a = ov1Var.getCurrentAccount();
        this.r = false;
        ne0 ne0Var = new ne0(activity);
        this.c = ne0Var;
        TLRPC.User X1 = ov1Var.getMessagesController().X1(Long.valueOf(this.w));
        bc0 bc0Var = new bc0((ysb) null);
        this.b = bc0Var;
        bc0Var.q(X1);
        ne0Var.setRoundRadius(gl.M(16.0f));
        ne0Var.g(X1, bc0Var);
        addView(ne0Var, uxe.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        hn hnVar = new hn(activity, false, false, false);
        this.e = hnVar;
        hnVar.n = false;
        hnVar.getDrawable().r(true, false);
        hnVar.setTypeface(gl.o());
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setText(ogc.r(X1));
        aub.U(hnVar, ctb.G6, ysbVar);
        hnVar.setEllipsizeByGradient(true);
        linearLayout.addView(hnVar, uxe.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        hn hnVar2 = new hn(activity, false, false, false);
        this.f = hnVar2;
        hnVar2.n = false;
        hnVar2.getDrawable().r(true, false);
        hnVar2.setTextSize(gl.M(13.0f));
        hnVar2.setText(ve6.M0(2131753685, null));
        aub.U(hnVar2, ctb.Xe, ysbVar);
        hnVar2.setEllipsizeByGradient(true);
        linearLayout.addView(hnVar2, uxe.o(-1, 17));
        addView(linearLayout, uxe.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        gk2 gk2Var = new gk2(activity);
        this.h = gk2Var;
        gk2Var.getDrawable().r(true, true);
        gk2Var.b(0.75f, 350L, q53.h);
        gk2Var.setScaleProperty(0.6f);
        gk2Var.setTypeface(gl.o());
        int M = gl.M(14.0f);
        int i2 = ctb.Fi;
        int v0 = ctb.v0(i2, ysbVar);
        int v = ctb.v(ctb.v0(i2, ysbVar), ctb.p1(0.12f, -1));
        rf0 i0 = ctb.i0(M, M, M, M, v0, v, v);
        wtb M2 = aub.M(i2);
        gk2Var.setBackground(i0);
        aub.j(gk2Var, i0, M2, null, ysbVar);
        gk2Var.setTextSize(gl.M(14.0f));
        gk2Var.setGravity(5);
        aub.U(gk2Var, ctb.Ji, ysbVar);
        gk2Var.setPadding(gl.M(13.0f), 0, gl.M(13.0f), 0);
        gk2Var.setOnClickListener(new k1(this, (byte) 25));
        gk2Var.setOnWidthUpdatedListener(new i41(this, (byte) 0));
        if (this.r) {
            i = 2131753686;
        } else {
            i = 2131753683;
        }
        gk2Var.setText(ve6.M0(i, null));
        addView(gk2Var, uxe.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232245);
        int i3 = ctb.i6;
        rf0 N = ctb.N(ctb.v0(i3, ysbVar), 0, 0);
        wtb M3 = aub.M(i3);
        imageView.setBackground(N);
        aub.j(imageView, N, null, M3, ysbVar);
        aub.s(imageView, ctb.Ue, ysbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, ov1Var, ysbVar, (byte) 11));
        addView(imageView, uxe.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        this.e.setText(ogc.r(X1));
        if (this.r) {
            i2 = 2131753684;
        } else {
            i2 = 2131753685;
        }
        this.f.setText(ve6.M0(i2, null));
        if (this.r) {
            i3 = 2131753686;
        } else {
            i3 = 2131753683;
        }
        this.h.setText(ve6.M0(i3, null));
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

package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class b51 extends FrameLayout {
    public float E;
    public final int a;
    public final uc0 b;
    public final gf0 c;
    public final LinearLayout d;
    public final ao e;
    public final ao f;
    public final yk2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public b51(gw1 gw1Var, nvb nvbVar, Activity activity) {
        super(activity);
        int i;
        this.a = gw1Var.getCurrentAccount();
        this.r = false;
        gf0 gf0Var = new gf0(activity);
        this.c = gf0Var;
        TLRPC.User X1 = gw1Var.getMessagesController().X1(Long.valueOf(this.w));
        uc0 uc0Var = new uc0((nvb) null);
        this.b = uc0Var;
        uc0Var.q(X1);
        gf0Var.setRoundRadius(ul.M(16.0f));
        gf0Var.g(X1, uc0Var);
        addView(gf0Var, n0f.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        ao aoVar = new ao(activity, false, false, false);
        this.e = aoVar;
        aoVar.n = false;
        aoVar.getDrawable().r(true, false);
        aoVar.setTypeface(ul.o());
        aoVar.setTextSize(ul.M(14.0f));
        aoVar.setText(ijc.r(X1));
        qwb.U(aoVar, svb.G6, nvbVar);
        aoVar.setEllipsizeByGradient(true);
        linearLayout.addView(aoVar, n0f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        ao aoVar2 = new ao(activity, false, false, false);
        this.f = aoVar2;
        aoVar2.n = false;
        aoVar2.getDrawable().r(true, false);
        aoVar2.setTextSize(ul.M(13.0f));
        aoVar2.setText(fg6.M0(2131753685, null));
        qwb.U(aoVar2, svb.Xe, nvbVar);
        aoVar2.setEllipsizeByGradient(true);
        linearLayout.addView(aoVar2, n0f.o(-1, 17));
        addView(linearLayout, n0f.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        yk2 yk2Var = new yk2(activity);
        this.h = yk2Var;
        yk2Var.getDrawable().r(true, true);
        yk2Var.b(0.75f, 350L, n63.h);
        yk2Var.setScaleProperty(0.6f);
        yk2Var.setTypeface(ul.o());
        int M = ul.M(14.0f);
        int i2 = svb.Di;
        int w0 = svb.w0(i2, nvbVar);
        int v = svb.v(svb.w0(i2, nvbVar), svb.r1(0.12f, -1));
        kg0 i0 = svb.i0(M, M, M, M, w0, v, v);
        mwb M2 = qwb.M(i2);
        yk2Var.setBackground(i0);
        qwb.j(yk2Var, i0, M2, null, nvbVar);
        yk2Var.setTextSize(ul.M(14.0f));
        yk2Var.setGravity(5);
        qwb.U(yk2Var, svb.Hi, nvbVar);
        yk2Var.setPadding(ul.M(13.0f), 0, ul.M(13.0f), 0);
        yk2Var.setOnClickListener(new k1(this, (byte) 25));
        yk2Var.setOnWidthUpdatedListener(new a51(this, (byte) 0));
        if (this.r) {
            i = 2131753686;
        } else {
            i = 2131753683;
        }
        yk2Var.setText(fg6.M0(i, null));
        addView(yk2Var, n0f.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232245);
        int i3 = svb.i6;
        kg0 N = svb.N(svb.w0(i3, nvbVar), 0, 0);
        mwb M3 = qwb.M(i3);
        imageView.setBackground(N);
        qwb.j(imageView, N, null, M3, nvbVar);
        qwb.s(imageView, svb.Ue, nvbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, gw1Var, nvbVar, (byte) 11));
        addView(imageView, n0f.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User X1 = qh7.s1(this.a).X1(Long.valueOf(j2));
        uc0 uc0Var = this.b;
        uc0Var.q(X1);
        this.c.g(X1, uc0Var);
        this.e.setText(ijc.r(X1));
        if (this.r) {
            i2 = 2131753684;
        } else {
            i2 = 2131753685;
        }
        this.f.setText(fg6.M0(i2, null));
        if (this.r) {
            i3 = 2131753686;
        } else {
            i3 = 2131753683;
        }
        this.h.setText(fg6.M0(i3, null));
    }

    public final void b() {
        float f = this.E;
        yk2 yk2Var = this.h;
        float c = yk2Var.getDrawable().c() + f + yk2Var.getPaddingLeft() + yk2Var.getPaddingRight() + ul.M(12.0f);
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

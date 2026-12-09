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
    public final zc0 b;
    public final lf0 c;
    public final LinearLayout d;
    public final io e;
    public final io f;
    public final cl2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public g51(kw1 kw1Var, iwb iwbVar, Activity activity) {
        super(activity);
        int i;
        this.a = kw1Var.getCurrentAccount();
        this.r = false;
        lf0 lf0Var = new lf0(activity);
        this.c = lf0Var;
        TLRPC.User X1 = kw1Var.getMessagesController().X1(Long.valueOf(this.w));
        zc0 zc0Var = new zc0((iwb) null);
        this.b = zc0Var;
        zc0Var.q(X1);
        lf0Var.setRoundRadius(bm.M(16.0f));
        lf0Var.g(X1, zc0Var);
        addView(lf0Var, k1f.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        io ioVar = new io(activity, false, false, false);
        this.e = ioVar;
        ioVar.n = false;
        ioVar.getDrawable().r(true, false);
        ioVar.setTypeface(bm.o());
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setText(bkc.r(X1));
        lxb.U(ioVar, nwb.G6, iwbVar);
        ioVar.setEllipsizeByGradient(true);
        linearLayout.addView(ioVar, k1f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        io ioVar2 = new io(activity, false, false, false);
        this.f = ioVar2;
        ioVar2.n = false;
        ioVar2.getDrawable().r(true, false);
        ioVar2.setTextSize(bm.M(13.0f));
        ioVar2.setText(kh6.M0(2131753685, null));
        lxb.U(ioVar2, nwb.Xe, iwbVar);
        ioVar2.setEllipsizeByGradient(true);
        linearLayout.addView(ioVar2, k1f.o(-1, 17));
        addView(linearLayout, k1f.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        cl2 cl2Var = new cl2(activity);
        this.h = cl2Var;
        cl2Var.getDrawable().r(true, true);
        cl2Var.b(0.75f, 350L, t63.h);
        cl2Var.setScaleProperty(0.6f);
        cl2Var.setTypeface(bm.o());
        int M = bm.M(14.0f);
        int i2 = nwb.Di;
        int w0 = nwb.w0(i2, iwbVar);
        int v = nwb.v(nwb.w0(i2, iwbVar), nwb.r1(0.12f, -1));
        pg0 i0 = nwb.i0(M, M, M, M, w0, v, v);
        hxb M2 = lxb.M(i2);
        cl2Var.setBackground(i0);
        lxb.j(cl2Var, i0, M2, null, iwbVar);
        cl2Var.setTextSize(bm.M(14.0f));
        cl2Var.setGravity(5);
        lxb.U(cl2Var, nwb.Hi, iwbVar);
        cl2Var.setPadding(bm.M(13.0f), 0, bm.M(13.0f), 0);
        cl2Var.setOnClickListener(new k1(this, (byte) 26));
        cl2Var.setOnWidthUpdatedListener(new f51(this, (byte) 0));
        if (this.r) {
            i = 2131753686;
        } else {
            i = 2131753683;
        }
        cl2Var.setText(kh6.M0(i, null));
        addView(cl2Var, k1f.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232247);
        int i3 = nwb.i6;
        pg0 N = nwb.N(nwb.w0(i3, iwbVar), 0, 0);
        hxb M3 = lxb.M(i3);
        imageView.setBackground(N);
        lxb.j(imageView, N, null, M3, iwbVar);
        lxb.s(imageView, nwb.Ue, iwbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, kw1Var, iwbVar, (byte) 11));
        addView(imageView, k1f.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User X1 = xi7.s1(this.a).X1(Long.valueOf(j2));
        zc0 zc0Var = this.b;
        zc0Var.q(X1);
        this.c.g(X1, zc0Var);
        this.e.setText(bkc.r(X1));
        if (this.r) {
            i2 = 2131753684;
        } else {
            i2 = 2131753685;
        }
        this.f.setText(kh6.M0(i2, null));
        if (this.r) {
            i3 = 2131753686;
        } else {
            i3 = 2131753683;
        }
        this.h.setText(kh6.M0(i3, null));
    }

    public final void b() {
        float f = this.E;
        cl2 cl2Var = this.h;
        float c = cl2Var.getDrawable().c() + f + cl2Var.getPaddingLeft() + cl2Var.getPaddingRight() + bm.M(12.0f);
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

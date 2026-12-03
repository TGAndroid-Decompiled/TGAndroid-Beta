package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class v41 extends FrameLayout {
    public float E;
    public final int a;
    public final oc0 b;
    public final af0 c;
    public final LinearLayout d;
    public final un e;
    public final un f;
    public final tk2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public v41(bw1 bw1Var, rtb rtbVar, Activity activity) {
        super(activity);
        int i;
        this.a = bw1Var.getCurrentAccount();
        this.r = false;
        af0 af0Var = new af0(activity);
        this.c = af0Var;
        TLRPC.User X1 = bw1Var.getMessagesController().X1(Long.valueOf(this.w));
        oc0 oc0Var = new oc0((rtb) null);
        this.b = oc0Var;
        oc0Var.q(X1);
        af0Var.setRoundRadius(ol.M(16.0f));
        af0Var.g(X1, oc0Var);
        addView(af0Var, sye.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        un unVar = new un(activity, false, false, false);
        this.e = unVar;
        unVar.n = false;
        unVar.getDrawable().r(true, false);
        unVar.setTypeface(ol.o());
        unVar.setTextSize(ol.M(14.0f));
        unVar.setText(lhc.r(X1));
        uub.U(unVar, wtb.G6, rtbVar);
        unVar.setEllipsizeByGradient(true);
        linearLayout.addView(unVar, sye.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        un unVar2 = new un(activity, false, false, false);
        this.f = unVar2;
        unVar2.n = false;
        unVar2.getDrawable().r(true, false);
        unVar2.setTextSize(ol.M(13.0f));
        unVar2.setText(of6.M0(2131753685, null));
        uub.U(unVar2, wtb.Xe, rtbVar);
        unVar2.setEllipsizeByGradient(true);
        linearLayout.addView(unVar2, sye.o(-1, 17));
        addView(linearLayout, sye.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        tk2 tk2Var = new tk2(activity);
        this.h = tk2Var;
        tk2Var.getDrawable().r(true, true);
        tk2Var.b(0.75f, 350L, j63.h);
        tk2Var.setScaleProperty(0.6f);
        tk2Var.setTypeface(ol.o());
        int M = ol.M(14.0f);
        int i2 = wtb.Fi;
        int v0 = wtb.v0(i2, rtbVar);
        int v = wtb.v(wtb.v0(i2, rtbVar), wtb.p1(0.12f, -1));
        eg0 i0 = wtb.i0(M, M, M, M, v0, v, v);
        qub M2 = uub.M(i2);
        tk2Var.setBackground(i0);
        uub.j(tk2Var, i0, M2, null, rtbVar);
        tk2Var.setTextSize(ol.M(14.0f));
        tk2Var.setGravity(5);
        uub.U(tk2Var, wtb.Ji, rtbVar);
        tk2Var.setPadding(ol.M(13.0f), 0, ol.M(13.0f), 0);
        tk2Var.setOnClickListener(new k1(this, (byte) 25));
        tk2Var.setOnWidthUpdatedListener(new u41(this, (byte) 0));
        if (this.r) {
            i = 2131753686;
        } else {
            i = 2131753683;
        }
        tk2Var.setText(of6.M0(i, null));
        addView(tk2Var, sye.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232245);
        int i3 = wtb.i6;
        eg0 N = wtb.N(wtb.v0(i3, rtbVar), 0, 0);
        qub M3 = uub.M(i3);
        imageView.setBackground(N);
        uub.j(imageView, N, null, M3, rtbVar);
        uub.s(imageView, wtb.Ue, rtbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new c0(this, bw1Var, rtbVar, (byte) 11));
        addView(imageView, sye.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User X1 = yg7.s1(this.a).X1(Long.valueOf(j2));
        oc0 oc0Var = this.b;
        oc0Var.q(X1);
        this.c.g(X1, oc0Var);
        this.e.setText(lhc.r(X1));
        if (this.r) {
            i2 = 2131753684;
        } else {
            i2 = 2131753685;
        }
        this.f.setText(of6.M0(i2, null));
        if (this.r) {
            i3 = 2131753686;
        } else {
            i3 = 2131753683;
        }
        this.h.setText(of6.M0(i3, null));
    }

    public final void b() {
        float f = this.E;
        tk2 tk2Var = this.h;
        float c = tk2Var.getDrawable().c() + f + tk2Var.getPaddingLeft() + tk2Var.getPaddingRight() + ol.M(12.0f);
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

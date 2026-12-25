package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class v61 extends FrameLayout {
    public float H;
    public final int a;
    public final le0 b;
    public final yg0 c;
    public final LinearLayout d;
    public final kp e;
    public final kp f;
    public final sn2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public v61(wx1 wx1Var, z6c z6cVar, Activity activity) {
        super(activity);
        int i;
        this.a = wx1Var.getCurrentAccount();
        this.r = false;
        yg0 yg0Var = new yg0(activity);
        this.c = yg0Var;
        TLRPC.User b2 = wx1Var.getMessagesController().b2(Long.valueOf(this.w));
        le0 le0Var = new le0((z6c) null);
        this.b = le0Var;
        le0Var.q(b2);
        yg0Var.setRoundRadius(cn.M(16.0f));
        yg0Var.g(b2, le0Var);
        addView(yg0Var, eff.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        kp kpVar = new kp(activity, false, false, false);
        this.e = kpVar;
        kpVar.n = false;
        kpVar.getDrawable().r(true, false);
        kpVar.setTypeface(cn.o());
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setText(lvc.r(b2));
        f8c.U(kpVar, d7c.A6, z6cVar);
        kpVar.setEllipsizeByGradient(true);
        linearLayout.addView(kpVar, eff.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        kp kpVar2 = new kp(activity, false, false, false);
        this.f = kpVar2;
        kpVar2.n = false;
        kpVar2.getDrawable().r(true, false);
        kpVar2.setTextSize(cn.M(13.0f));
        kpVar2.setText(uo6.M0(2131753654, null));
        f8c.U(kpVar2, d7c.Re, z6cVar);
        kpVar2.setEllipsizeByGradient(true);
        linearLayout.addView(kpVar2, eff.o(-1, 17));
        addView(linearLayout, eff.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        sn2 sn2Var = new sn2(activity);
        this.h = sn2Var;
        sn2Var.getDrawable().r(true, true);
        sn2Var.b(0.75f, 350L, k93.h);
        sn2Var.setScaleProperty(0.6f);
        sn2Var.setTypeface(cn.o());
        int M = cn.M(14.0f);
        int i2 = d7c.xi;
        int u0 = d7c.u0(i2, z6cVar);
        int s = d7c.s(d7c.u0(i2, z6cVar), d7c.q1(0.12f, -1));
        k3a h0 = d7c.h0(M, M, M, M, u0, s, s);
        b8c M2 = f8c.M(i2);
        sn2Var.setBackground(h0);
        f8c.j(sn2Var, h0, M2, null, z6cVar);
        sn2Var.setTextSize(cn.M(14.0f));
        sn2Var.setGravity(5);
        f8c.U(sn2Var, d7c.Bi, z6cVar);
        sn2Var.setPadding(cn.M(13.0f), 0, cn.M(13.0f), 0);
        sn2Var.setOnClickListener(new j1(this, (byte) 27));
        sn2Var.setOnWidthUpdatedListener(new u61(this, (byte) 0));
        if (this.r) {
            i = 2131753655;
        } else {
            i = 2131753652;
        }
        sn2Var.setText(uo6.M0(i, null));
        addView(sn2Var, eff.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232252);
        int i3 = d7c.c6;
        k3a L = d7c.L(d7c.u0(i3, z6cVar), 0, 0);
        b8c M3 = f8c.M(i3);
        imageView.setBackground(L);
        f8c.j(imageView, L, null, M3, z6cVar);
        f8c.s(imageView, d7c.Oe, z6cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new b0(this, wx1Var, z6cVar, (byte) 11));
        addView(imageView, eff.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User b2 = cq7.w1(this.a).b2(Long.valueOf(j2));
        le0 le0Var = this.b;
        le0Var.q(b2);
        this.c.g(b2, le0Var);
        this.e.setText(lvc.r(b2));
        if (this.r) {
            i2 = 2131753653;
        } else {
            i2 = 2131753654;
        }
        this.f.setText(uo6.M0(i2, null));
        if (this.r) {
            i3 = 2131753655;
        } else {
            i3 = 2131753652;
        }
        this.h.setText(uo6.M0(i3, null));
    }

    public final void b() {
        float f = this.H;
        sn2 sn2Var = this.h;
        float c = sn2Var.getDrawable().c() + f + sn2Var.getPaddingLeft() + sn2Var.getPaddingRight() + cn.M(12.0f);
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

package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class r61 extends FrameLayout {
    public float H;
    public final int a;
    public final je0 b;
    public final vg0 c;
    public final LinearLayout d;
    public final ip e;
    public final ip f;
    public final mn2 h;
    public final ImageView n;
    public boolean r;
    public long s;
    public long w;
    public int x;
    public String y;

    public r61(rx1 rx1Var, krd krdVar, Activity activity) {
        super(activity);
        int i;
        this.a = rx1Var.getCurrentAccount();
        this.r = false;
        vg0 vg0Var = new vg0(activity);
        this.c = vg0Var;
        TLRPC.User b2 = rx1Var.getMessagesController().b2(Long.valueOf(this.w));
        je0 je0Var = new je0((krd) null);
        this.b = je0Var;
        je0Var.q(b2);
        vg0Var.setRoundRadius(an.M(16.0f));
        vg0Var.g(b2, je0Var);
        addView(vg0Var, tzg.d(32, 32.0f, 19, 10.0f, 0.0f, 10.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        ip ipVar = new ip(activity, false, false, false);
        this.e = ipVar;
        ipVar.n = false;
        ipVar.getDrawable().r(true, false);
        ipVar.setTypeface(an.o());
        ipVar.setTextSize(an.M(14.0f));
        ipVar.setText(zfe.r(b2));
        qsd.U(ipVar, ord.A6, krdVar);
        ipVar.setEllipsizeByGradient(true);
        linearLayout.addView(ipVar, tzg.k(0.0f, 0.0f, 0.0f, 1.0f, -1, 17));
        ip ipVar2 = new ip(activity, false, false, false);
        this.f = ipVar2;
        ipVar2.n = false;
        ipVar2.getDrawable().r(true, false);
        ipVar2.setTextSize(an.M(13.0f));
        ipVar2.setText(qo6.M0(2131753654, null));
        qsd.U(ipVar2, ord.Re, krdVar);
        ipVar2.setEllipsizeByGradient(true);
        linearLayout.addView(ipVar2, tzg.o(-1, 17));
        addView(linearLayout, tzg.d(-2, -2.0f, 16, 52.0f, 0.0f, 49.0f, 0.0f));
        mn2 mn2Var = new mn2(activity);
        this.h = mn2Var;
        mn2Var.getDrawable().r(true, true);
        mn2Var.b(0.75f, 350L, d93.h);
        mn2Var.setScaleProperty(0.6f);
        mn2Var.setTypeface(an.o());
        int M = an.M(14.0f);
        int i2 = ord.xi;
        int u0 = ord.u0(i2, krdVar);
        int s = ord.s(ord.u0(i2, krdVar), ord.q1(0.12f, -1));
        e4a h0 = ord.h0(M, M, M, M, u0, s, s);
        msd M2 = qsd.M(i2);
        mn2Var.setBackground(h0);
        qsd.j(mn2Var, h0, M2, null, krdVar);
        mn2Var.setTextSize(an.M(14.0f));
        mn2Var.setGravity(5);
        qsd.U(mn2Var, ord.Bi, krdVar);
        mn2Var.setPadding(an.M(13.0f), 0, an.M(13.0f), 0);
        mn2Var.setOnClickListener(new j1(this, (byte) 27));
        mn2Var.setOnWidthUpdatedListener(new q61(this, (byte) 0));
        if (this.r) {
            i = 2131753655;
        } else {
            i = 2131753652;
        }
        mn2Var.setText(qo6.M0(i, null));
        addView(mn2Var, tzg.d(64, 28.0f, 21, 0.0f, 0.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232252);
        int i3 = ord.c6;
        e4a L = ord.L(ord.u0(i3, krdVar), 0, 0);
        msd M3 = qsd.M(i3);
        imageView.setBackground(L);
        qsd.j(imageView, L, null, M3, krdVar);
        qsd.s(imageView, ord.Oe, krdVar, PorterDuff.Mode.MULTIPLY);
        imageView.setOnClickListener(new b0(this, rx1Var, krdVar, (byte) 11));
        addView(imageView, tzg.d(32, 32.0f, 21, 8.0f, 0.0f, 6.0f, 0.0f));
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
        TLRPC.User b2 = kq7.w1(this.a).b2(Long.valueOf(j2));
        je0 je0Var = this.b;
        je0Var.q(b2);
        this.c.g(b2, je0Var);
        this.e.setText(zfe.r(b2));
        if (this.r) {
            i2 = 2131753653;
        } else {
            i2 = 2131753654;
        }
        this.f.setText(qo6.M0(i2, null));
        if (this.r) {
            i3 = 2131753655;
        } else {
            i3 = 2131753652;
        }
        this.h.setText(qo6.M0(i3, null));
    }

    public final void b() {
        float f = this.H;
        mn2 mn2Var = this.h;
        float c = mn2Var.getDrawable().c() + f + mn2Var.getPaddingLeft() + mn2Var.getPaddingRight() + an.M(12.0f);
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

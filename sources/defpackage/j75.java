package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class j75 extends h01 {
    public boolean A1;
    public final h75 B1;
    public final TL_stars.TL_starGiftUnique C1;
    public final long D1;
    public i75 E1;
    public boolean F1;
    public final qdb k1;
    public final phd l1;
    public final kb5 m1;
    public final jo0 n1;
    public final mqa o1;
    public final de2 p1;
    public final qpd q1;
    public final f75 r1;
    public final FrameLayout s1;
    public final dl2 t1;
    public final TextView u1;
    public final kp v1;
    public final ImageView w1;
    public final Drawable x1;
    public final int y1;
    public int z1;

    public j75(Context context, z6c z6cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((z6c) null, context, true, true);
        boolean z;
        wx1 wx1Var;
        this.l1 = new phd();
        this.o1 = new mqa();
        qpd qpdVar = new qpd(new b75(this, (byte) 0));
        this.q1 = qpdVar;
        this.A1 = true;
        cn.T(getWindow());
        this.C1 = tL_starGiftUnique;
        this.D1 = j;
        this.y1 = cq7.w1(this.a).r4.T1.f();
        d75 d75Var = new d75(this, z6cVar);
        ?? obj = new Object();
        this.m1 = obj;
        jo0 jo0Var = new jo0(obj, obj, obj);
        this.n1 = jo0Var;
        e75 e75Var = new e75(this, context, z6cVar);
        this.b = e75Var;
        int i = this.v0;
        e75Var.setPadding(i, 0, i, 0);
        r4d r4dVar = new r4d(this.b);
        ViewGroup viewGroup = this.b;
        jo0Var.h = r4dVar;
        jo0Var.i = viewGroup;
        fod fodVar = new fod(this.c);
        ViewGroup viewGroup2 = this.b;
        qpdVar.H = fodVar;
        qpdVar.I = viewGroup2;
        fodVar.d.add(qpdVar);
        Drawable d = s29.d(null, this.a, j, d7c.I.o());
        this.x1 = d;
        e75Var.O(d);
        qdb qdbVar = new qdb(this.a, z6cVar, context);
        this.k1 = qdbVar;
        qdbVar.a(tL_starGiftUnique, yuc.h(this.a).e(), null, uo6.M0(2131749593, null), false);
        qdbVar.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
        qdbVar.setLayoutBackground(d7c.f0(cn.M(18.0f), qdbVar, this.b, d75Var));
        e75Var.addView(qdbVar, eff.e(-2, -2, 48));
        de2 de2Var = new de2(context);
        this.p1 = de2Var;
        de2Var.setClipChildren(false);
        de2Var.setWindowInsetsProvider(qpdVar);
        de2Var.setInputIslandBubbleDrawable(jo0Var.c(de2Var, che.b(z6cVar), false));
        de2Var.setUnderKeyboardBackgroundDrawable(jo0Var.c(de2Var, che.b(z6cVar), false));
        FrameLayout inputIslandBubbleContainer = de2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = de2Var.getInAppKeyboardBubbleContainer();
        f75 f75Var = new f75(this, cn.v0(), e75Var);
        this.r1 = f75Var;
        f75Var.setInAppInsetsController(qpdVar);
        f75Var.setOverrideHint(uo6.M0(2131749598, null));
        f75Var.l6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        if (!cn.E && ((wx1Var = f75Var.H3) == null || !wx1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        f75Var.a3 = z;
        f75Var.M1(false, false, false);
        f75Var.X1(true, false);
        f75Var.r2.setPadding(0, cn.M(1.0f), cn.M(20.0f), 0);
        f75Var.getSendButton().setAlpha(0.0f);
        f75Var.getEditField().setMaxLines(3);
        f75Var.setCustomWindowView(this.c);
        f75Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(f75Var, eff.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(de2Var.getFadeView(), eff.c(-1.0f, -1));
        this.b.addView(de2Var, eff.c(-1.0f, -1));
        f75Var.setDelegate(new g75(this, tL_starGiftUnique));
        u02 u02Var = f75Var.I0;
        bz1 bz1Var = new bz1((byte) 0);
        InputFilter[] filters = u02Var.getFilters();
        if (filters == null) {
            u02Var.setFilters(new InputFilter[]{bz1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = bz1Var;
            u02Var.setFilters(inputFilterArr);
        }
        kp kpVar = new kp(context, false, false, false);
        this.v1 = kpVar;
        kpVar.setAllowCancel(true);
        kpVar.setScaleProperty(0.6f);
        kpVar.setVisibility(8);
        kpVar.setTextSize(cn.M(15.0f));
        f8c.U(kpVar, d7c.s6, z6cVar);
        kpVar.setTypeface(cn.o());
        kpVar.setGravity(17);
        this.b.addView(kpVar, eff.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? e22Var = new e22(2131232725, z6cVar, context, false);
        this.B1 = e22Var;
        int M = cn.M(38.0f);
        int M2 = cn.M(38.0f);
        e22Var.O = M;
        e22Var.P = M2;
        e22Var.S = cn.M(6.0f);
        e22Var.T = cn.M(8.0f);
        e22Var.w0 = true;
        this.b.addView((View) e22Var, eff.e(110, 54, 85));
        e22Var.setScrimViewBackgroundColor(d7c.u0(d7c.X5, this.K0));
        e22Var.setOnClickListener(new View.OnClickListener(this) {
            public final j75 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j75 j75Var = this.b;
                switch (b) {
                    case 0:
                        if (j75Var.y1 - j75Var.z1 < 0) {
                            cn.D3(j75Var.v1);
                            return;
                        }
                        i75 i75Var = j75Var.E1;
                        if (i75Var != null) {
                            i75Var.a(j75Var.r1.getTextWithEntities(), j75Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = j75Var.A1;
                        j75Var.A1 = !z2;
                        j75Var.t1.a(z2, true);
                        return;
                    default:
                        j75Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.u1 = textView;
        int i2 = d7c.Tc;
        pl4.w(textView, i2, z6cVar, 1, 14.0f);
        textView.setText(uo6.M0(2131749594, null));
        textView.setGravity(17);
        textView.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        textView.setBackground(d7c.f0(cn.M(23.0f) / 2, textView, this.b, d75Var));
        this.b.addView(textView, eff.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        TextView textView2 = new TextView(context);
        f8c.X(textView2, i2, z6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setText(uo6.M0(2131749595, null));
        frameLayout.addView(textView2, eff.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        dl2 dl2Var = new dl2(18, z6cVar, context);
        this.t1 = dl2Var;
        dl2Var.getCheckBoxBase().j(true);
        dl2Var.getCheckBoxBase().e = 0.9f;
        dl2Var.b(i2, i2, d7c.e7);
        dl2Var.setDrawUnchecked(true);
        dl2Var.a(!this.A1, false);
        qdbVar.getLayout().V = new b75(this, (byte) 1);
        qdbVar.getLayout().U = new b75(this, (byte) 2);
        dl2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(dl2Var, eff.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(d7c.f0(cn.M(16.0f), frameLayout, this.b, d75Var));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final j75 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j75 j75Var = this.b;
                switch (b) {
                    case 0:
                        if (j75Var.y1 - j75Var.z1 < 0) {
                            cn.D3(j75Var.v1);
                            return;
                        }
                        i75 i75Var = j75Var.E1;
                        if (i75Var != null) {
                            i75Var.a(j75Var.r1.getTextWithEntities(), j75Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = j75Var.A1;
                        j75Var.A1 = !z2;
                        j75Var.t1.a(z2, true);
                        return;
                    default:
                        j75Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, eff.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.w1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        oba f0 = d7c.f0(cn.M(16.0f), imageView, this.b, d75Var);
        int M3 = cn.M(32.0f);
        int M4 = cn.M(32.0f);
        Matrix matrix = un0.a;
        imageView.setBackground(new tn0(M3, M4, f0));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final j75 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j75 j75Var = this.b;
                switch (b) {
                    case 0:
                        if (j75Var.y1 - j75Var.z1 < 0) {
                            cn.D3(j75Var.v1);
                            return;
                        }
                        i75 i75Var = j75Var.E1;
                        if (i75Var != null) {
                            i75Var.a(j75Var.r1.getTextWithEntities(), j75Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = j75Var.A1;
                        j75Var.A1 = !z2;
                        j75Var.t1.a(z2, true);
                        return;
                    default:
                        j75Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, eff.e(56, 56, 53));
        slf.b(frameLayout, 0.05f, 1.2f);
        slf.a(imageView);
        ViewGroup viewGroup3 = this.b;
        w55 w55Var = new w55(this, (byte) 1);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(viewGroup3, w55Var);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            this.B1.h(z);
        }
    }

    @Override
    public final void D() {
        super.D();
        this.r1.m1();
    }

    @Override
    public final void i0() {
        n0(false);
        k00 k00Var = new k00(this, (byte) 12);
        yz0 yz0Var = this.c;
        u51.a(yz0Var, k00Var);
        us5 us5Var = us5.s;
        if (us5Var.c()) {
            us5Var.b();
            TLObject f2 = cq7.w1(this.a).f2(this.D1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.C1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new b61(yz0Var, this.K0).V(Arrays.asList(f2), uo6.M0(2131749597, null), cn.W2(uo6.a0(null, null, 2131749599, im3.t(f2), jz6.l(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            h75 h75Var = this.B1;
            if (h75Var != null) {
                h75Var.setScrimViewBackgroundColor(d7c.u0(d7c.X5, this.K0));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        f75 f75Var = this.r1;
        if (f75Var != null && f75Var.Z0()) {
            f75Var.Q0(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void z0() {
        qpd qpdVar = this.q1;
        int i = qpdVar.f(647).b;
        float inputBubbleHeight = this.p1.getInputBubbleHeight() + qpdVar.d() + cn.M(9.0f);
        int height = this.b.getHeight();
        qdb qdbVar = this.k1;
        float M = (((cn.M(36.0f) + i) - (cn.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - qdbVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - cn.M(14.0f);
        FrameLayout frameLayout = this.s1;
        qdbVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - cn.M(10.0f)) - qdbVar.getHeight()));
        qdbVar.invalidate();
        float y = qdbVar.getY() - cn.M(33.0f);
        TextView textView = this.u1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + cn.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.w1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }
}

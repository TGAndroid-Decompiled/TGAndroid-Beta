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
public final class m75 extends i01 {
    public final k75 A1;
    public final TL_stars.TL_starGiftUnique B1;
    public final long C1;
    public l75 D1;
    public boolean E1;
    public final peb k1;
    public final zid l1;
    public final mb5 m1;
    public final ko0 n1;
    public final ee2 o1;
    public final zqd p1;
    public final i75 q1;
    public final FrameLayout r1;
    public final fl2 s1;
    public final TextView t1;
    public final kp u1;
    public final ImageView v1;
    public final Drawable w1;
    public final int x1;
    public int y1;
    public boolean z1;

    public m75(Context context, h8c h8cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((h8c) null, context, true, true);
        boolean z;
        yx1 yx1Var;
        this.l1 = new zid();
        zqd zqdVar = new zqd(new e75(this, (byte) 0));
        this.p1 = zqdVar;
        cn.T(getWindow());
        this.B1 = tL_starGiftUnique;
        this.C1 = j;
        this.x1 = pq7.v1(this.a).r4.T1.f();
        ?? obj = new Object();
        this.m1 = obj;
        ko0 ko0Var = new ko0(obj, obj, obj);
        this.n1 = ko0Var;
        h75 h75Var = new h75(this, context);
        this.b = h75Var;
        int i = this.v0;
        h75Var.setPadding(i, 0, i, 0);
        c6d c6dVar = new c6d(this.b);
        ViewGroup viewGroup = this.b;
        ko0Var.h = c6dVar;
        ko0Var.i = viewGroup;
        ppd ppdVar = new ppd(this.c);
        ViewGroup viewGroup2 = this.b;
        zqdVar.H = ppdVar;
        zqdVar.I = viewGroup2;
        ppdVar.d.add(zqdVar);
        Drawable d = s39.d(null, this.a, j, l8c.I.o());
        this.w1 = d;
        h75Var.O(d);
        peb pebVar = new peb(this.a, h8cVar, context);
        this.k1 = pebVar;
        pebVar.a(tL_starGiftUnique, hwc.h(this.a).e(), null, xo6.M0(2131749590, null), false);
        pebVar.setPadding(0, cn.M(4.0f), 0, cn.M(4.0f));
        pebVar.setLayoutBackground(l8c.f0(cn.M(18.0f), pebVar, this.b, h8cVar));
        h75Var.addView(pebVar, mgf.e(-2, -2, 48));
        ee2 ee2Var = new ee2(context);
        this.o1 = ee2Var;
        ee2Var.setClipChildren(false);
        ee2Var.setWindowInsetsProvider(zqdVar);
        ee2Var.setInputIslandBubbleDrawable(ko0Var.c(ee2Var, fie.b(h8cVar), false));
        ee2Var.setUnderKeyboardBackgroundDrawable(ko0Var.c(ee2Var, fie.b(h8cVar), false));
        FrameLayout inputIslandBubbleContainer = ee2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ee2Var.getInAppKeyboardBubbleContainer();
        i75 i75Var = new i75(this, cn.v0(), h75Var);
        this.q1 = i75Var;
        i75Var.setInAppInsetsController(zqdVar);
        i75Var.setOverrideHint(xo6.M0(2131749595, null));
        i75Var.l6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        if (!cn.E && ((yx1Var = i75Var.H3) == null || !yx1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        i75Var.a3 = z;
        i75Var.M1(false, false, false);
        i75Var.X1(true, false);
        i75Var.r2.setPadding(0, cn.M(1.0f), cn.M(20.0f), 0);
        i75Var.getSendButton().setAlpha(0.0f);
        i75Var.getEditField().setMaxLines(3);
        i75Var.setCustomWindowView(this.c);
        i75Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(i75Var, mgf.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ee2Var.getFadeView(), mgf.c(-1.0f, -1));
        this.b.addView(ee2Var, mgf.c(-1.0f, -1));
        i75Var.setDelegate(new j75(this, tL_starGiftUnique));
        w02 w02Var = i75Var.I0;
        dz1 dz1Var = new dz1((byte) 0);
        InputFilter[] filters = w02Var.getFilters();
        if (filters == null) {
            w02Var.setFilters(new InputFilter[]{dz1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = dz1Var;
            w02Var.setFilters(inputFilterArr);
        }
        kp kpVar = new kp(context, false, false, false);
        this.u1 = kpVar;
        kpVar.setAllowCancel(true);
        kpVar.setScaleProperty(0.6f);
        kpVar.setVisibility(8);
        kpVar.setTextSize(cn.M(15.0f));
        n9c.U(kpVar, l8c.s6, h8cVar);
        kpVar.setTypeface(cn.o());
        kpVar.setGravity(17);
        this.b.addView(kpVar, mgf.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? g22Var = new g22(2131232725, h8cVar, context, false);
        this.A1 = g22Var;
        int M = cn.M(38.0f);
        int M2 = cn.M(38.0f);
        g22Var.O = M;
        g22Var.P = M2;
        g22Var.S = cn.M(6.0f);
        g22Var.T = cn.M(8.0f);
        g22Var.w0 = true;
        this.b.addView((View) g22Var, mgf.e(110, 50, 85));
        g22Var.setScrimViewBackgroundColor(l8c.u0(l8c.X5, this.K0));
        g22Var.setOnClickListener(new View.OnClickListener(this) {
            public final m75 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m75 m75Var = this.b;
                switch (b) {
                    case 0:
                        if (m75Var.x1 - m75Var.y1 < 0) {
                            cn.D3(m75Var.u1);
                            return;
                        }
                        l75 l75Var = m75Var.D1;
                        if (l75Var != null) {
                            l75Var.a(m75Var.q1.getTextWithEntities(), m75Var.z1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = m75Var.z1;
                        m75Var.z1 = !z2;
                        m75Var.s1.a(z2, true);
                        return;
                    default:
                        m75Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.t1 = textView;
        int i2 = l8c.Tc;
        rl4.w(textView, i2, h8cVar, 1, 14.0f);
        textView.setText(xo6.M0(2131749591, null));
        textView.setGravity(17);
        textView.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
        textView.setBackground(l8c.f0(cn.M(23.0f) / 2, textView, this.b, h8cVar));
        this.b.addView(textView, mgf.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r1 = frameLayout;
        TextView textView2 = new TextView(context);
        n9c.X(textView2, i2, h8cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setText(xo6.M0(2131749592, null));
        frameLayout.addView(textView2, mgf.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        fl2 fl2Var = new fl2(18, h8cVar, context);
        this.s1 = fl2Var;
        fl2Var.getCheckBoxBase().j(true);
        fl2Var.getCheckBoxBase().e = 0.9f;
        fl2Var.b(i2, i2, l8c.e7);
        fl2Var.setDrawUnchecked(true);
        fl2Var.a(!this.z1, false);
        pebVar.getLayout().V = new e75(this, (byte) 1);
        pebVar.getLayout().U = new e75(this, (byte) 2);
        fl2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(fl2Var, mgf.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(l8c.f0(cn.M(16.0f), frameLayout, this.b, h8cVar));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final m75 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m75 m75Var = this.b;
                switch (b) {
                    case 0:
                        if (m75Var.x1 - m75Var.y1 < 0) {
                            cn.D3(m75Var.u1);
                            return;
                        }
                        l75 l75Var = m75Var.D1;
                        if (l75Var != null) {
                            l75Var.a(m75Var.q1.getTextWithEntities(), m75Var.z1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = m75Var.z1;
                        m75Var.z1 = !z2;
                        m75Var.s1.a(z2, true);
                        return;
                    default:
                        m75Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, mgf.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.v1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231278);
        oca f0 = l8c.f0(cn.M(16.0f), imageView, this.b, h8cVar);
        int M3 = cn.M(32.0f);
        int M4 = cn.M(32.0f);
        Matrix matrix = vn0.a;
        imageView.setBackground(new un0(M3, M4, f0));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final m75 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m75 m75Var = this.b;
                switch (b) {
                    case 0:
                        if (m75Var.x1 - m75Var.y1 < 0) {
                            cn.D3(m75Var.u1);
                            return;
                        }
                        l75 l75Var = m75Var.D1;
                        if (l75Var != null) {
                            l75Var.a(m75Var.q1.getTextWithEntities(), m75Var.z1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = m75Var.z1;
                        m75Var.z1 = !z2;
                        m75Var.s1.a(z2, true);
                        return;
                    default:
                        m75Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, mgf.e(56, 56, 53));
        anf.b(frameLayout, 0.05f, 1.2f);
        anf.a(imageView);
        ViewGroup viewGroup3 = this.b;
        g75 g75Var = new g75(this, (byte) 0);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(viewGroup3, g75Var);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        if (this.E1 != z) {
            this.E1 = z;
            this.A1.h(z);
        }
    }

    @Override
    public final void D() {
        super.D();
        this.q1.m1();
    }

    @Override
    public final void i0() {
        n0(false);
        k00 k00Var = new k00(this, (byte) 12);
        zz0 zz0Var = this.c;
        w51.a(zz0Var, k00Var);
        ys5 ys5Var = ys5.s;
        if (ys5Var.c()) {
            ys5Var.b();
            TLObject e2 = pq7.v1(this.a).e2(this.C1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.B1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new d61(zz0Var, this.K0).V(Arrays.asList(e2), xo6.M0(2131749594, null), cn.W2(xo6.a0(null, null, 2131749596, km3.t(e2), yz6.k(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            k75 k75Var = this.A1;
            if (k75Var != null) {
                k75Var.setScrimViewBackgroundColor(l8c.u0(l8c.X5, this.K0));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        i75 i75Var = this.q1;
        if (i75Var != null && i75Var.Z0()) {
            i75Var.Q0(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void z0() {
        zqd zqdVar = this.p1;
        int i = zqdVar.f(647).b;
        float inputBubbleHeight = this.o1.getInputBubbleHeight() + zqdVar.d() + cn.M(9.0f);
        int height = this.b.getHeight();
        peb pebVar = this.k1;
        float M = (((cn.M(36.0f) + i) - (cn.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - pebVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - cn.M(14.0f);
        FrameLayout frameLayout = this.r1;
        pebVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - cn.M(10.0f)) - pebVar.getHeight()));
        pebVar.invalidate();
        float y = pebVar.getY() - cn.M(33.0f);
        TextView textView = this.t1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + cn.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.v1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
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
public final class j15 extends vy0 {
    public i15 A1;
    public boolean B1;
    public final g3b h1;
    public final v3d i1;
    public final w45 j1;
    public final tm0 k1;
    public final wb2 l1;
    public final tbd m1;
    public final f15 n1;
    public final FrameLayout o1;
    public final mi2 p1;
    public final TextView q1;
    public final io r1;
    public final ImageView s1;
    public final Drawable t1;
    public final int u1;
    public int v1;
    public boolean w1;
    public final h15 x1;
    public final TL_stars.TL_starGiftUnique y1;
    public final long z1;

    public j15(Context context, ewb ewbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((ewb) null, context, true, true);
        boolean z;
        hw1 hw1Var;
        this.i1 = new v3d();
        tbd tbdVar = new tbd(new c15(this, (byte) 0));
        this.m1 = tbdVar;
        am.T(getWindow());
        this.y1 = tL_starGiftUnique;
        this.z1 = j;
        this.u1 = li7.s1(this.a).n4.O1.f();
        ?? obj = new Object();
        this.j1 = obj;
        tm0 tm0Var = new tm0(obj, obj, obj);
        this.k1 = tm0Var;
        e15 e15Var = new e15(this, context);
        this.b = e15Var;
        int i = this.s0;
        e15Var.setPadding(i, 0, i, 0);
        frc frcVar = new frc(this.b);
        ViewGroup viewGroup = this.b;
        tm0Var.h = frcVar;
        tm0Var.i = viewGroup;
        iad iadVar = new iad(this.c);
        ViewGroup viewGroup2 = this.b;
        tbdVar.E = iadVar;
        tbdVar.F = viewGroup2;
        iadVar.d.add(tbdVar);
        Drawable d = gu8.d(null, this.a, j, jwb.I.o());
        this.t1 = d;
        e15Var.P(d);
        g3b g3bVar = new g3b(this.a, ewbVar, context);
        this.h1 = g3bVar;
        g3bVar.a(tL_starGiftUnique, djc.h(this.a).e(), null, jh6.M0(2131749669, null), false);
        g3bVar.setPadding(0, am.M(4.0f), 0, am.M(4.0f));
        g3bVar.setLayoutBackground(new y1a(g3bVar, this.b, am.M(18.0f), z0("paintChatActionBackground")));
        e15Var.addView(g3bVar, b1f.e(-2, -2, 48));
        wb2 wb2Var = new wb2(context);
        this.l1 = wb2Var;
        wb2Var.setClipChildren(false);
        wb2Var.setWindowInsetsProvider(tbdVar);
        wb2Var.setInputIslandBubbleDrawable(tm0Var.c(wb2Var, o2e.b(ewbVar), false));
        wb2Var.setUnderKeyboardBackgroundDrawable(tm0Var.c(wb2Var, o2e.b(ewbVar), false));
        FrameLayout inputIslandBubbleContainer = wb2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = wb2Var.getInAppKeyboardBubbleContainer();
        f15 f15Var = new f15(this, am.v0(), e15Var);
        this.n1 = f15Var;
        f15Var.setInAppInsetsController(tbdVar);
        f15Var.setOverrideHint(jh6.M0(2131749674, null));
        f15Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        if (!am.E && ((hw1Var = f15Var.E3) == null || !hw1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        f15Var.X2 = z;
        f15Var.F1(false, false, false);
        f15Var.Q1(true, false);
        f15Var.o2.setPadding(0, am.M(1.0f), am.M(20.0f), 0);
        f15Var.getSendButton().setAlpha(0.0f);
        f15Var.getEditField().setMaxLines(3);
        f15Var.setCustomWindowView(this.c);
        f15Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(f15Var, b1f.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(wb2Var.getFadeView(), b1f.c(-1.0f, -1));
        this.b.addView(wb2Var, b1f.c(-1.0f, -1));
        f15Var.setDelegate(new g15(this, tL_starGiftUnique));
        az1 az1Var = f15Var.F0;
        gx1 gx1Var = new gx1((byte) 0);
        InputFilter[] filters = az1Var.getFilters();
        if (filters == null) {
            az1Var.setFilters(new InputFilter[]{gx1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = gx1Var;
            az1Var.setFilters(inputFilterArr);
        }
        io ioVar = new io(context, false, false, false);
        this.r1 = ioVar;
        ioVar.setAllowCancel(true);
        ioVar.setScaleProperty(0.6f);
        ioVar.setVisibility(8);
        ioVar.setTextSize(am.M(15.0f));
        hxb.U(ioVar, jwb.y6, ewbVar);
        ioVar.setTypeface(am.o());
        ioVar.setGravity(17);
        this.b.addView(ioVar, b1f.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? i02Var = new i02(2131232720, ewbVar, context, false);
        this.x1 = i02Var;
        int M = am.M(38.0f);
        int M2 = am.M(38.0f);
        i02Var.L = M;
        i02Var.M = M2;
        i02Var.P = am.M(6.0f);
        i02Var.Q = am.M(8.0f);
        i02Var.t0 = true;
        this.b.addView((View) i02Var, b1f.e(110, 50, 85));
        i02Var.setScrimViewBackgroundColor(jwb.w0(jwb.d6, this.H0));
        i02Var.setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        if (j15Var.u1 - j15Var.v1 < 0) {
                            am.C3(j15Var.r1);
                            return;
                        }
                        i15 i15Var = j15Var.A1;
                        if (i15Var != null) {
                            i15Var.b(j15Var.n1.getTextWithEntities(), j15Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = j15Var.w1;
                        j15Var.w1 = !z2;
                        j15Var.p1.a(z2, true);
                        return;
                    default:
                        j15Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.q1 = textView;
        int i2 = jwb.Zc;
        ah4.w(textView, i2, ewbVar, 1, 14.0f);
        textView.setText(jh6.M0(2131749670, null));
        textView.setGravity(17);
        textView.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
        textView.setBackground(new y1a(textView, this.b, am.M(23.0f) / 2, z0("paintChatActionBackground")));
        this.b.addView(textView, b1f.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.o1 = frameLayout;
        TextView textView2 = new TextView(context);
        hxb.X(textView2, i2, ewbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        textView2.setText(jh6.M0(2131749671, null));
        frameLayout.addView(textView2, b1f.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        mi2 mi2Var = new mi2(18, ewbVar, context);
        this.p1 = mi2Var;
        mi2Var.getCheckBoxBase().j(true);
        mi2Var.getCheckBoxBase().e = 0.9f;
        mi2Var.b(i2, i2, jwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(!this.w1, false);
        g3bVar.getLayout().V = new c15(this, (byte) 1);
        g3bVar.getLayout().U = new c15(this, (byte) 2);
        mi2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(mi2Var, b1f.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new y1a(frameLayout, this.b, am.M(16.0f), z0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        if (j15Var.u1 - j15Var.v1 < 0) {
                            am.C3(j15Var.r1);
                            return;
                        }
                        i15 i15Var = j15Var.A1;
                        if (i15Var != null) {
                            i15Var.b(j15Var.n1.getTextWithEntities(), j15Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = j15Var.w1;
                        j15Var.w1 = !z2;
                        j15Var.p1.a(z2, true);
                        return;
                    default:
                        j15Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, b1f.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.s1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        y1a y1aVar = new y1a(imageView, this.b, am.M(16.0f), z0("paintChatActionBackground"));
        int M3 = am.M(32.0f);
        int M4 = am.M(32.0f);
        Matrix matrix = em0.a;
        imageView.setBackground(new dm0(M3, M4, y1aVar));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final j15 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j15 j15Var = this.b;
                switch (b) {
                    case 0:
                        if (j15Var.u1 - j15Var.v1 < 0) {
                            am.C3(j15Var.r1);
                            return;
                        }
                        i15 i15Var = j15Var.A1;
                        if (i15Var != null) {
                            i15Var.b(j15Var.n1.getTextWithEntities(), j15Var.w1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = j15Var.w1;
                        j15Var.w1 = !z2;
                        j15Var.p1.a(z2, true);
                        return;
                    default:
                        j15Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, b1f.e(56, 56, 53));
        n7f.b(frameLayout, 0.05f, 1.2f);
        n7f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        lw3 lw3Var = new lw3(this, (byte) 28);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(viewGroup3, lw3Var);
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0(boolean z) {
        if (this.B1 != z) {
            this.B1 = z;
            this.x1.h(z);
        }
    }

    @Override
    public final void E() {
        super.E();
        this.n1.f1();
    }

    @Override
    public final void i0() {
        n0(false);
        cz czVar = new cz(this, (byte) 11);
        my0 my0Var = this.c;
        e41.a(my0Var, czVar);
        zl5 zl5Var = zl5.s;
        if (zl5Var.c()) {
            zl5Var.b();
            TLObject b2 = li7.s1(this.a).b2(this.z1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.y1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new m41(my0Var, this.H0).V(Arrays.asList(b2), jh6.M0(2131749673, null), am.V2(jh6.a0(null, null, 2131749675, fi3.t(b2), xz6.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            h15 h15Var = this.x1;
            if (h15Var != null) {
                h15Var.setScrimViewBackgroundColor(jwb.w0(jwb.d6, this.H0));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        f15 f15Var = this.n1;
        if (f15Var != null && f15Var.T0()) {
            f15Var.M0(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void y0() {
        tbd tbdVar = this.m1;
        int i = tbdVar.f(647).b;
        float inputBubbleHeight = this.l1.getInputBubbleHeight() + tbdVar.d() + am.M(9.0f);
        int height = this.b.getHeight();
        g3b g3bVar = this.h1;
        float M = (((am.M(36.0f) + i) - (am.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - g3bVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - am.M(14.0f);
        FrameLayout frameLayout = this.o1;
        g3bVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - am.M(10.0f)) - g3bVar.getHeight()));
        g3bVar.invalidate();
        float y = g3bVar.getY() - am.M(33.0f);
        TextView textView = this.q1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + am.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.s1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    public final Paint z0(String str) {
        Paint paint;
        ewb ewbVar = this.H0;
        if (ewbVar != null) {
            paint = ewbVar.e("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return jwb.U0("paintChatActionBackground");
    }
}

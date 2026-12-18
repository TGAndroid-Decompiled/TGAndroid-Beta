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
public final class e65 extends jz0 {
    public final c65 A1;
    public final TL_stars.TL_starGiftUnique B1;
    public final long C1;
    public d65 D1;
    public boolean E1;
    public final scb k1;
    public final kgd l1;
    public final da5 m1;
    public final jn0 n1;
    public final dd2 o1;
    public final kod p1;
    public final a65 q1;
    public final FrameLayout r1;
    public final ck2 s1;
    public final TextView t1;
    public final ko u1;
    public final ImageView v1;
    public final Drawable w1;
    public final int x1;
    public int y1;
    public boolean z1;

    public e65(Context context, f6c f6cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((f6c) null, context, true, true);
        boolean z;
        zw1 zw1Var;
        this.l1 = new kgd();
        kod kodVar = new kod(new x55(this, (byte) 0));
        this.p1 = kodVar;
        cm.T(getWindow());
        this.B1 = tL_starGiftUnique;
        this.C1 = j;
        this.x1 = ep7.s1(this.a).q4.O1.f();
        ?? obj = new Object();
        this.m1 = obj;
        jn0 jn0Var = new jn0(obj, obj, obj);
        this.n1 = jn0Var;
        z55 z55Var = new z55(this, context);
        this.b = z55Var;
        int i = this.v0;
        z55Var.setPadding(i, 0, i, 0);
        s3d s3dVar = new s3d(this.b);
        ViewGroup viewGroup = this.b;
        jn0Var.h = s3dVar;
        jn0Var.i = viewGroup;
        and andVar = new and(this.c);
        ViewGroup viewGroup2 = this.b;
        kodVar.H = andVar;
        kodVar.I = viewGroup2;
        andVar.d.add(kodVar);
        Drawable d = f29.d(null, this.a, j, j6c.I.o());
        this.w1 = d;
        z55Var.O(d);
        scb scbVar = new scb(this.a, f6cVar, context);
        this.k1 = scbVar;
        scbVar.a(tL_starGiftUnique, ztc.h(this.a).e(), null, on6.M0(2131749636, null), false);
        scbVar.setPadding(0, cm.M(4.0f), 0, cm.M(4.0f));
        scbVar.setLayoutBackground(j6c.e0(cm.M(18.0f), scbVar, this.b, f6cVar));
        z55Var.addView(scbVar, zdf.e(-2, -2, 48));
        dd2 dd2Var = new dd2(context);
        this.o1 = dd2Var;
        dd2Var.setClipChildren(false);
        dd2Var.setWindowInsetsProvider(kodVar);
        dd2Var.setInputIslandBubbleDrawable(jn0Var.c(dd2Var, pfe.b(f6cVar), false));
        dd2Var.setUnderKeyboardBackgroundDrawable(jn0Var.c(dd2Var, pfe.b(f6cVar), false));
        FrameLayout inputIslandBubbleContainer = dd2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = dd2Var.getInAppKeyboardBubbleContainer();
        a65 a65Var = new a65(this, cm.v0(), z55Var);
        this.q1 = a65Var;
        a65Var.setInAppInsetsController(kodVar);
        a65Var.setOverrideHint(on6.M0(2131749641, null));
        a65Var.l6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        if (!cm.E && ((zw1Var = a65Var.H3) == null || !zw1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        a65Var.a3 = z;
        a65Var.I1(false, false, false);
        a65Var.T1(true, false);
        a65Var.r2.setPadding(0, cm.M(1.0f), cm.M(20.0f), 0);
        a65Var.getSendButton().setAlpha(0.0f);
        a65Var.getEditField().setMaxLines(3);
        a65Var.setCustomWindowView(this.c);
        a65Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(a65Var, zdf.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(dd2Var.getFadeView(), zdf.c(-1.0f, -1));
        this.b.addView(dd2Var, zdf.c(-1.0f, -1));
        a65Var.setDelegate(new b65(this, tL_starGiftUnique));
        yz1 yz1Var = a65Var.I0;
        cy1 cy1Var = new cy1((byte) 0);
        InputFilter[] filters = yz1Var.getFilters();
        if (filters == null) {
            yz1Var.setFilters(new InputFilter[]{cy1Var});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = cy1Var;
            yz1Var.setFilters(inputFilterArr);
        }
        ko koVar = new ko(context, false, false, false);
        this.u1 = koVar;
        koVar.setAllowCancel(true);
        koVar.setScaleProperty(0.6f);
        koVar.setVisibility(8);
        koVar.setTextSize(cm.M(15.0f));
        m7c.U(koVar, j6c.s6, f6cVar);
        koVar.setTypeface(cm.o());
        koVar.setGravity(17);
        this.b.addView(koVar, zdf.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? j12Var = new j12(2131232724, f6cVar, context, false);
        this.A1 = j12Var;
        int M = cm.M(38.0f);
        int M2 = cm.M(38.0f);
        j12Var.O = M;
        j12Var.P = M2;
        j12Var.S = cm.M(6.0f);
        j12Var.T = cm.M(8.0f);
        j12Var.w0 = true;
        this.b.addView((View) j12Var, zdf.e(110, 50, 85));
        j12Var.setScrimViewBackgroundColor(j6c.u0(j6c.X5, this.K0));
        j12Var.setOnClickListener(new View.OnClickListener(this) {
            public final e65 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e65 e65Var = this.b;
                switch (b) {
                    case 0:
                        if (e65Var.x1 - e65Var.y1 < 0) {
                            cm.C3(e65Var.u1);
                            return;
                        }
                        d65 d65Var = e65Var.D1;
                        if (d65Var != null) {
                            d65Var.a(e65Var.q1.getTextWithEntities(), e65Var.z1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = e65Var.z1;
                        e65Var.z1 = !z2;
                        e65Var.s1.a(z2, true);
                        return;
                    default:
                        e65Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.t1 = textView;
        int i2 = j6c.Tc;
        nk4.w(textView, i2, f6cVar, 1, 14.0f);
        textView.setText(on6.M0(2131749637, null));
        textView.setGravity(17);
        textView.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
        textView.setBackground(j6c.e0(cm.M(23.0f) / 2, textView, this.b, f6cVar));
        this.b.addView(textView, zdf.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r1 = frameLayout;
        TextView textView2 = new TextView(context);
        m7c.X(textView2, i2, f6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setText(on6.M0(2131749638, null));
        frameLayout.addView(textView2, zdf.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        ck2 ck2Var = new ck2(18, f6cVar, context);
        this.s1 = ck2Var;
        ck2Var.getCheckBoxBase().j(true);
        ck2Var.getCheckBoxBase().e = 0.9f;
        ck2Var.b(i2, i2, j6c.e7);
        ck2Var.setDrawUnchecked(true);
        ck2Var.a(!this.z1, false);
        scbVar.getLayout().V = new x55(this, (byte) 1);
        scbVar.getLayout().U = new x55(this, (byte) 2);
        ck2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(ck2Var, zdf.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(j6c.e0(cm.M(16.0f), frameLayout, this.b, f6cVar));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final e65 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e65 e65Var = this.b;
                switch (b) {
                    case 0:
                        if (e65Var.x1 - e65Var.y1 < 0) {
                            cm.C3(e65Var.u1);
                            return;
                        }
                        d65 d65Var = e65Var.D1;
                        if (d65Var != null) {
                            d65Var.a(e65Var.q1.getTextWithEntities(), e65Var.z1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = e65Var.z1;
                        e65Var.z1 = !z2;
                        e65Var.s1.a(z2, true);
                        return;
                    default:
                        e65Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, zdf.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.v1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231277);
        aba e0 = j6c.e0(cm.M(16.0f), imageView, this.b, f6cVar);
        int M3 = cm.M(32.0f);
        int M4 = cm.M(32.0f);
        Matrix matrix = um0.a;
        imageView.setBackground(new tm0(M3, M4, e0));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final e65 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e65 e65Var = this.b;
                switch (b) {
                    case 0:
                        if (e65Var.x1 - e65Var.y1 < 0) {
                            cm.C3(e65Var.u1);
                            return;
                        }
                        d65 d65Var = e65Var.D1;
                        if (d65Var != null) {
                            d65Var.a(e65Var.q1.getTextWithEntities(), e65Var.z1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = e65Var.z1;
                        e65Var.z1 = !z2;
                        e65Var.s1.a(z2, true);
                        return;
                    default:
                        e65Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, zdf.e(56, 56, 53));
        nkf.b(frameLayout, 0.05f, 1.2f);
        nkf.a(imageView);
        ViewGroup viewGroup3 = this.b;
        b04 b04Var = new b04(this, (byte) 27);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(viewGroup3, b04Var);
    }

    @Override
    public final void C() {
        super.C();
        this.q1.i1();
    }

    @Override
    public final void h0() {
        m0(false);
        iz izVar = new iz(this, (byte) 11);
        az0 az0Var = this.c;
        w41.a(az0Var, izVar);
        rr5 rr5Var = rr5.s;
        if (rr5Var.c()) {
            rr5Var.b();
            TLObject b2 = ep7.s1(this.a).b2(this.C1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.B1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new d51(az0Var, this.K0).V(Arrays.asList(b2), on6.M0(2131749640, null), cm.V2(on6.a0(null, null, 2131749642, gl3.t(b2), ny6.k(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }

    @Override
    public final void k0() {
        super.k0();
        try {
            c65 c65Var = this.A1;
            if (c65Var != null) {
                c65Var.setScrimViewBackgroundColor(j6c.u0(j6c.X5, this.K0));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        a65 a65Var = this.q1;
        if (a65Var != null && a65Var.W0()) {
            a65Var.P0(true);
        } else {
            super.onBackPressed();
        }
    }

    public final void x0() {
        kod kodVar = this.p1;
        int i = kodVar.f(647).b;
        float inputBubbleHeight = this.o1.getInputBubbleHeight() + kodVar.d() + cm.M(9.0f);
        int height = this.b.getHeight();
        scb scbVar = this.k1;
        float M = (((cm.M(36.0f) + i) - (cm.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - scbVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - cm.M(14.0f);
        FrameLayout frameLayout = this.r1;
        scbVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - cm.M(10.0f)) - scbVar.getHeight()));
        scbVar.invalidate();
        float y = scbVar.getY() - cm.M(33.0f);
        TextView textView = this.t1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + cm.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.v1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    public final void y0(boolean z) {
        if (this.E1 != z) {
            this.E1 = z;
            this.A1.h(z);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}

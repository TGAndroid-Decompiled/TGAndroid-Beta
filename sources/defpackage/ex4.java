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
public final class ex4 extends nx0 {
    public boolean A1;
    public final cx4 B1;
    public final TL_stars.TL_starGiftUnique C1;
    public final long D1;
    public dx4 E1;
    public boolean F1;
    public final nxa l1;
    public final wxc m1;
    public final p05 n1;
    public final ll0 o1;
    public final ga2 p1;
    public final s5d q1;
    public final ax4 r1;
    public final FrameLayout s1;
    public final xg2 t1;
    public final TextView u1;
    public final hn v1;
    public final ImageView w1;
    public final Drawable x1;
    public final int y1;
    public int z1;

    public ex4(Context context, kqb kqbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        super((kqb) null, context, true, true);
        boolean z;
        cv1 cv1Var;
        this.m1 = new wxc();
        s5d s5dVar = new s5d(new xw4(this, (byte) 0));
        this.q1 = s5dVar;
        gl.T(getWindow());
        this.C1 = tL_starGiftUnique;
        this.D1 = j;
        this.y1 = ce7.s1(this.a).l4.M1.f();
        ?? obj = new Object();
        this.n1 = obj;
        ll0 ll0Var = new ll0(obj, obj, obj);
        this.o1 = ll0Var;
        zw4 zw4Var = new zw4(this, context);
        this.b = zw4Var;
        int i = this.u0;
        zw4Var.setPadding(i, 0, i, 0);
        plc plcVar = new plc(this.b);
        ViewGroup viewGroup = this.b;
        ll0Var.h = plcVar;
        ll0Var.i = viewGroup;
        g4d g4dVar = new g4d(this.c);
        ViewGroup viewGroup2 = this.b;
        s5dVar.E = g4dVar;
        s5dVar.F = viewGroup2;
        g4dVar.d.add(s5dVar);
        Drawable d = ro8.d(null, this.a, j, pqb.I.o());
        this.x1 = d;
        zw4Var.U(d);
        nxa nxaVar = new nxa(this.a, kqbVar, context);
        this.l1 = nxaVar;
        nxaVar.a(tL_starGiftUnique, pdc.h(this.a).e(), null, sc6.M0(2131749682, null), false);
        nxaVar.setPadding(0, gl.M(4.0f), 0, gl.M(4.0f));
        nxaVar.setLayoutBackground(new uw9(nxaVar, this.b, gl.M(18.0f), F0("paintChatActionBackground")));
        zw4Var.addView(nxaVar, que.e(-2, -2, 48));
        ga2 ga2Var = new ga2(context);
        this.p1 = ga2Var;
        ga2Var.setClipChildren(false);
        ga2Var.setWindowInsetsProvider(s5dVar);
        ga2Var.setInputIslandBubbleDrawable(ll0Var.c(ga2Var, awd.b(kqbVar), false));
        ga2Var.setUnderKeyboardBackgroundDrawable(ll0Var.c(ga2Var, awd.b(kqbVar), false));
        FrameLayout inputIslandBubbleContainer = ga2Var.getInputIslandBubbleContainer();
        inputIslandBubbleContainer.setClipChildren(false);
        FrameLayout inAppKeyboardBubbleContainer = ga2Var.getInAppKeyboardBubbleContainer();
        ax4 ax4Var = new ax4(this, gl.v0(), zw4Var);
        this.r1 = ax4Var;
        ax4Var.setInAppInsetsController(s5dVar);
        ax4Var.setOverrideHint(sc6.M0(2131749687, null));
        ax4Var.i6 = false;
        this.b.setClipChildren(false);
        this.b.setClipToPadding(false);
        ax4Var.h6 = false;
        if (!gl.E && ((cv1Var = ax4Var.E3) == null || !cv1Var.isInBubbleMode())) {
            z = true;
        } else {
            z = false;
        }
        ax4Var.X2 = z;
        ax4Var.G1(false, false, false);
        ax4Var.R1(true, false);
        ax4Var.o2.setPadding(0, gl.M(1.0f), gl.M(20.0f), 0);
        ax4Var.getSendButton().setAlpha(0.0f);
        ax4Var.getEditField().setMaxLines(3);
        ax4Var.setCustomWindowView(this.c);
        ax4Var.setViewParentForEmoji(inAppKeyboardBubbleContainer);
        inputIslandBubbleContainer.addView(ax4Var, que.d(-1, -2.0f, 83, 7.0f, 0.0f, 7.0f, 0.0f));
        this.b.addView(ga2Var.getFadeView(), que.c(-1.0f, -1));
        this.b.addView(ga2Var, que.c(-1.0f, -1));
        ax4Var.setDelegate(new bx4(this, tL_starGiftUnique));
        wx1 wx1Var = ax4Var.F0;
        Object obj2 = new Object();
        InputFilter[] filters = wx1Var.getFilters();
        if (filters == null) {
            wx1Var.setFilters(new InputFilter[]{obj2});
        } else {
            InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
            inputFilterArr[filters.length] = obj2;
            wx1Var.setFilters(inputFilterArr);
        }
        hn hnVar = new hn(context, false, false, false);
        this.v1 = hnVar;
        hnVar.setAllowCancel(true);
        hnVar.setScaleProperty(0.6f);
        hnVar.setVisibility(8);
        hnVar.setTextSize(gl.M(15.0f));
        nrb.U(hnVar, pqb.y6, kqbVar);
        hnVar.setTypeface(gl.o());
        hnVar.setGravity(17);
        this.b.addView(hnVar, que.d(56, 20.0f, 85, 3.0f, 0.0f, 3.0f, 54.0f));
        ?? ez1Var = new ez1(2131232713, kqbVar, context, false);
        this.B1 = ez1Var;
        int M = gl.M(38.0f);
        int M2 = gl.M(38.0f);
        ez1Var.L = M;
        ez1Var.M = M2;
        ez1Var.P = gl.M(6.0f);
        ez1Var.Q = gl.M(8.0f);
        ez1Var.t0 = true;
        this.b.addView((View) ez1Var, que.e(110, 50, 85));
        ez1Var.setScrimViewBackgroundColor(pqb.v0(pqb.d6, this.J0));
        ez1Var.setOnClickListener(new View.OnClickListener(this) {
            public final ex4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ex4 ex4Var = this.b;
                switch (b) {
                    case 0:
                        if (ex4Var.y1 - ex4Var.z1 < 0) {
                            gl.A3(ex4Var.v1);
                            return;
                        }
                        dx4 dx4Var = ex4Var.E1;
                        if (dx4Var != null) {
                            dx4Var.b(ex4Var.r1.getTextWithEntities(), ex4Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = ex4Var.A1;
                        ex4Var.A1 = !z2;
                        ex4Var.t1.a(z2, true);
                        return;
                    default:
                        ex4Var.dismiss();
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.u1 = textView;
        int i2 = pqb.Zc;
        me4.w(textView, i2, kqbVar, 1, 14.0f);
        textView.setText(sc6.M0(2131749683, null));
        textView.setGravity(17);
        textView.setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
        textView.setBackground(new uw9(textView, this.b, gl.M(23.0f) / 2, F0("paintChatActionBackground")));
        this.b.addView(textView, que.e(-2, 23, 49));
        FrameLayout frameLayout = new FrameLayout(context);
        this.s1 = frameLayout;
        TextView textView2 = new TextView(context);
        nrb.X(textView2, i2, kqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(sc6.M0(2131749684, null));
        frameLayout.addView(textView2, que.d(-2, -2.0f, 16, 36.0f, 0.0f, 14.0f, 0.0f));
        xg2 xg2Var = new xg2(18, kqbVar, context);
        this.t1 = xg2Var;
        xg2Var.getCheckBoxBase().j(true);
        xg2Var.getCheckBoxBase().e = 0.9f;
        xg2Var.b(i2, i2, pqb.k7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(!this.A1, false);
        nxaVar.getLayout().V = new xw4(this, (byte) 1);
        nxaVar.getLayout().U = new xw4(this, (byte) 2);
        xg2Var.setDrawBackgroundAsArc(10);
        frameLayout.addView(xg2Var, que.d(18, 18.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setBackground(new uw9(frameLayout, this.b, gl.M(16.0f), F0("paintChatActionBackground")));
        frameLayout.setOnClickListener(new View.OnClickListener(this) {
            public final ex4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ex4 ex4Var = this.b;
                switch (b) {
                    case 0:
                        if (ex4Var.y1 - ex4Var.z1 < 0) {
                            gl.A3(ex4Var.v1);
                            return;
                        }
                        dx4 dx4Var = ex4Var.E1;
                        if (dx4Var != null) {
                            dx4Var.b(ex4Var.r1.getTextWithEntities(), ex4Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = ex4Var.A1;
                        ex4Var.A1 = !z2;
                        ex4Var.t1.a(z2, true);
                        return;
                    default:
                        ex4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(frameLayout, que.e(-2, 32, 81));
        ImageView imageView = new ImageView(context);
        this.w1 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231275);
        uw9 uw9Var = new uw9(imageView, this.b, gl.M(16.0f), F0("paintChatActionBackground"));
        int M3 = gl.M(32.0f);
        int M4 = gl.M(32.0f);
        Matrix matrix = uk0.a;
        imageView.setBackground(new tk0(M3, M4, uw9Var));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ex4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ex4 ex4Var = this.b;
                switch (b) {
                    case 0:
                        if (ex4Var.y1 - ex4Var.z1 < 0) {
                            gl.A3(ex4Var.v1);
                            return;
                        }
                        dx4 dx4Var = ex4Var.E1;
                        if (dx4Var != null) {
                            dx4Var.b(ex4Var.r1.getTextWithEntities(), ex4Var.A1);
                            return;
                        }
                        return;
                    case 1:
                        boolean z2 = ex4Var.A1;
                        ex4Var.A1 = !z2;
                        ex4Var.t1.a(z2, true);
                        return;
                    default:
                        ex4Var.dismiss();
                        return;
                }
            }
        });
        this.b.addView(imageView, que.e(56, 56, 53));
        g1f.b(frameLayout, 0.05f, 1.2f);
        g1f.a(imageView);
        ViewGroup viewGroup3 = this.b;
        ou3 ou3Var = new ou3(this, (byte) 27);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(viewGroup3, ou3Var);
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void E0() {
        s5d s5dVar = this.q1;
        int i = s5dVar.f(647).b;
        float inputBubbleHeight = this.p1.getInputBubbleHeight() + s5dVar.d() + gl.M(9.0f);
        int height = this.b.getHeight();
        nxa nxaVar = this.l1;
        float M = (((gl.M(36.0f) + i) - (gl.M(46.0f) + inputBubbleHeight)) / 2.0f) + ((height - nxaVar.getHeight()) / 2.0f);
        float height2 = (this.b.getHeight() - inputBubbleHeight) - gl.M(14.0f);
        FrameLayout frameLayout = this.s1;
        nxaVar.setTranslationY(Math.min(M, ((height2 - frameLayout.getHeight()) - gl.M(10.0f)) - nxaVar.getHeight()));
        nxaVar.invalidate();
        float y = nxaVar.getY() - gl.M(33.0f);
        TextView textView = this.u1;
        textView.setTranslationY(y);
        textView.invalidate();
        frameLayout.setTranslationY(-(inputBubbleHeight + gl.M(14.0f)));
        frameLayout.invalidate();
        ImageView imageView = this.w1;
        imageView.setTranslationY(i);
        imageView.invalidate();
    }

    public final Paint F0(String str) {
        Paint paint;
        kqb kqbVar = this.J0;
        if (kqbVar != null) {
            paint = kqbVar.d("paintChatActionBackground");
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return pqb.T0("paintChatActionBackground");
    }

    public final void G0(boolean z) {
        if (this.F1 != z) {
            this.F1 = z;
            this.B1.h(z);
        }
    }

    @Override
    public final void H() {
        super.H();
        this.r1.g1();
    }

    @Override
    public final void onBackPressed() {
        ax4 ax4Var = this.r1;
        if (ax4Var != null && ax4Var.U0()) {
            ax4Var.N0(true);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void p0() {
        super.p0();
        try {
            cx4 cx4Var = this.B1;
            if (cx4Var != null) {
                cx4Var.setScrimViewBackgroundColor(pqb.v0(pqb.d6, this.J0));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void x() {
        r0(false);
        s10 s10Var = new s10(this, (byte) 10);
        ex0 ex0Var = this.c;
        w21.a(ex0Var, s10Var);
        lh5 lh5Var = lh5.s;
        if (lh5Var.c()) {
            lh5Var.b();
            TLObject b2 = ce7.s1(this.a).b2(this.D1);
            StringBuilder sb = new StringBuilder();
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.C1;
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            new e31(ex0Var, this.J0).V(Arrays.asList(b2), sc6.M0(2131749686, null), gl.T2(sc6.a0(null, null, 2131749688, fg3.t(b2), uv6.m(tL_starGiftUnique.num, ',', sb))), null).k(true);
        }
    }
}

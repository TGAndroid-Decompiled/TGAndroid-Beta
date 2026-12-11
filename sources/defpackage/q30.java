package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.RadialProgress2;
public final class q30 extends FrameLayout implements ss3, bwb {
    public final int E;
    public final int F;
    public byte G;
    public int H;
    public final RadialProgress2 I;
    public final int J;
    public final SpannableStringBuilder K;
    public final ewb L;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public wm f;
    public StaticLayout h;
    public final int n;
    public wm r;
    public StaticLayout s;
    public final ImageView w;
    public ca7 x;
    public boolean y;

    public q30(int i, ewb ewbVar, Activity activity) {
        super(activity);
        int i2;
        this.e = am.M(9.0f);
        this.n = am.M(29.0f);
        int i3 = djc.t0;
        this.E = i3;
        setWillNotDraw(false);
        this.L = ewbVar;
        this.J = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        hxb.s(imageView, jwb.m6, ewbVar, PorterDuff.Mode.SRC_IN);
        int i4 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i4, ewbVar), 1, -1);
        dxb M = hxb.M(i4);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M, ewbVar);
        if (jh6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, b1f.d(42, 42.0f, i2 | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new f20((byte) 1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, ewbVar);
        this.I = radialProgress2;
        radialProgress2.g(jwb.Ze, jwb.af, jwb.ld, jwb.md);
        this.F = us3.q(i3).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.K = spannableStringBuilder;
            spannableStringBuilder.setSpan(new wr3(), 0, 1, 0);
        }
    }

    private int getIconForCurrentState() {
        byte b = this.G;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        if (b == 4) {
            return 3;
        }
        return 0;
    }

    private int getMiniIconForCurrentState() {
        int i = this.H;
        if (i < 0) {
            return 4;
        }
        if (i == 0) {
            return 2;
        }
        return 3;
    }

    @Override
    public final void C(boolean z) {
        b(true, z);
    }

    @Override
    public final void O(String str) {
        this.I.o(true, 1.0f);
        b(false, true);
    }

    public final void a() {
        boolean z;
        byte b = this.G;
        int i = this.E;
        RadialProgress2 radialProgress2 = this.I;
        if (b == 0) {
            if (this.H == 0) {
                gf4.H(i).Z(this.x.F0(), this.x, 1, 0);
            }
            MediaController y = MediaController.y();
            ca7 ca7Var = this.x;
            int indexOf = y.S0.indexOf(ca7Var);
            if (indexOf == -1) {
                z = y.R(ca7Var);
            } else {
                y.S(indexOf);
                z = true;
            }
            if (z) {
                if (this.b == 2 && this.H != 1) {
                    this.H = 1;
                    radialProgress2.o(false, 0.0f);
                    radialProgress2.k(getMiniIconForCurrentState(), false, true);
                }
                this.G = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 1) {
            if (MediaController.y().Q(this.x, true)) {
                this.G = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 2) {
            radialProgress2.o(false, 0.0f);
            gf4.H(i).Z(this.x.F0(), this.x, 1, 0);
            this.G = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            gf4.H(i).g(this.x.F0());
            this.G = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(boolean r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q30.b(boolean, boolean):void");
    }

    public ca7 getMessageObject() {
        return this.x;
    }

    @Override
    public int getObserverTag() {
        return this.F;
    }

    @Override
    public final void h(long j, long j2) {
        this.I.o(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.b != 0) {
            if (this.H != 1) {
                b(false, true);
            }
        } else if (this.G != 4) {
            b(false, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.I.e();
        this.f = an.update(0, this, this.f, this.h);
        this.r = an.update(0, this, this.r, this.s);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.f();
        us3.q(this.E).v(this);
        an.release(this, this.f);
        an.release(this, this.r);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint V0;
        float f;
        int i;
        StaticLayout staticLayout = this.h;
        int i2 = 0;
        ImageView imageView = this.w;
        float f2 = 16.0f;
        if (staticLayout != null) {
            canvas.save();
            if (jh6.a0) {
                f = 16.0f;
            } else {
                f = am.C;
            }
            int M = am.M(f);
            if (jh6.a0 && imageView.getVisibility() == 0) {
                i = am.M(32.0f);
            } else {
                i = 0;
            }
            canvas.translate(M + i, this.e);
            this.h.draw(canvas);
            an.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        ewb ewbVar = this.L;
        if (staticLayout2 != null) {
            jwb.g3.setColor(jwb.w0(jwb.z6, ewbVar));
            canvas.save();
            if (!jh6.a0) {
                f2 = am.C;
            }
            int M2 = am.M(f2);
            if (jh6.a0 && imageView.getVisibility() == 0) {
                i2 = am.M(32.0f);
            }
            canvas.translate(M2 + i2, this.n);
            this.s.draw(canvas);
            an.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int w0 = jwb.w0(jwb.Zd, ewbVar);
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.d = w0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (this.y && (V0 = jwb.V0("paintDivider", ewbVar)) != null) {
            if (jh6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - am.M(am.C), getHeight(), V0);
            } else {
                canvas.drawRect(am.M(am.C), getHeight() - 1, getWidth(), getHeight(), V0);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.J3()) {
            accessibilityNodeInfo.setText(jh6.a0("AccDescrMusicInfo", null, 2131754827, this.x.x1(true), this.x.z1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        CharSequence charSequence;
        CharSequence charSequence2;
        ewb ewbVar = this.L;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - am.M(am.C)) - am.M(48.0f);
        try {
            String z1 = this.x.z1(true);
            CharSequence ellipsize = TextUtils.ellipsize(z1.replace('\n', ' '), jwb.f3, Math.min((int) Math.ceil(jwb.f3.measureText(z1)), size), TextUtils.TruncateAt.END);
            CharSequence y1 = am.y1(ellipsize, this.x.a2, ewbVar);
            if (y1 == null) {
                charSequence2 = ellipsize;
            } else {
                charSequence2 = y1;
            }
            StaticLayout staticLayout = new StaticLayout(charSequence2, jwb.f3, size + am.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = an.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            lf4.g(e, true);
        }
        try {
            CharSequence replace = this.x.x1(true).replace('\n', ' ');
            if (this.J == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.K).append(' ').append(kk4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, jwb.g3, size, TextUtils.TruncateAt.END);
            CharSequence y12 = am.y1(ellipsize2, this.x.a2, ewbVar);
            if (y12 == null) {
                charSequence = ellipsize2;
            } else {
                charSequence = y12;
            }
            StaticLayout staticLayout2 = new StaticLayout(charSequence, jwb.g3, size + am.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = an.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(56.0f), 1073741824));
        int M2 = am.M(52.0f);
        if (jh6.a0) {
            M = xz6.x(8.0f, View.MeasureSpec.getSize(i), M2);
        } else {
            M = am.M(8.0f);
        }
        int M3 = am.M(4.0f) + M;
        this.c = M3;
        int M4 = am.M(6.0f);
        this.d = M4;
        this.I.p(M3, M4, am.M(48.0f) + M, am.M(50.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q30.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        ca7 ca7Var;
        int i;
        try {
            RadialProgress2 radialProgress2 = this.I;
            if (radialProgress2 != null && (ca7Var = this.x) != null && this.b != 0) {
                if (ca7Var.P3()) {
                    i = jwb.Ec;
                } else {
                    i = jwb.Ze;
                }
                radialProgress2.l(jwb.w0(i, this.L));
                invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}

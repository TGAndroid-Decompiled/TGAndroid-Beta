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
public final class t20 extends FrameLayout implements qr3, ssb {
    public final int E;
    public final int F;
    public byte G;
    public int H;
    public final RadialProgress2 I;
    public final int J;
    public final SpannableStringBuilder K;
    public final vsb L;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public cm f;
    public StaticLayout h;
    public final int n;
    public cm r;
    public StaticLayout s;
    public final ImageView w;
    public z77 x;
    public boolean y;

    public t20(int i, vsb vsbVar, Activity activity) {
        super(activity);
        int i2;
        this.e = gl.M(9.0f);
        this.n = gl.M(29.0f);
        int i3 = yfc.t0;
        this.E = i3;
        setWillNotDraw(false);
        this.L = vsbVar;
        this.J = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        xtb.s(imageView, zsb.m6, vsbVar, PorterDuff.Mode.SRC_IN);
        int i4 = zsb.i6;
        rf0 f0 = zsb.f0(zsb.v0(i4, vsbVar), 1, -1);
        ttb M = xtb.M(i4);
        imageView.setBackground(f0);
        xtb.j(imageView, f0, null, M, vsbVar);
        if (ue6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, rxe.d(42, 42.0f, i2 | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new i10((byte) 1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, vsbVar);
        this.I = radialProgress2;
        radialProgress2.g(zsb.Ze, zsb.af, zsb.ld, zsb.md);
        this.F = sr3.q(i3).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.K = spannableStringBuilder;
            spannableStringBuilder.setSpan(new uq3(), 0, 1, 0);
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
    public final void B(boolean z) {
        b(true, z);
    }

    @Override
    public final void N(String str) {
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
                ud4.H(i).Z(this.x.F0(), this.x, 1, 0);
            }
            MediaController z2 = MediaController.z();
            z77 z77Var = this.x;
            int indexOf = z2.S0.indexOf(z77Var);
            if (indexOf == -1) {
                z = z2.V(z77Var);
            } else {
                z2.W(indexOf);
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
            if (MediaController.z().U(this.x, true)) {
                this.G = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 2) {
            radialProgress2.o(false, 0.0f);
            ud4.H(i).Z(this.x.F0(), this.x, 1, 0);
            this.G = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            ud4.H(i).g(this.x.F0());
            this.G = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(boolean r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t20.b(boolean, boolean):void");
    }

    public z77 getMessageObject() {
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
        this.f = gm.update(0, this, this.f, this.h);
        this.r = gm.update(0, this, this.r, this.s);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.f();
        sr3.q(this.E).v(this);
        gm.release(this, this.f);
        gm.release(this, this.r);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint U0;
        float f;
        int i;
        StaticLayout staticLayout = this.h;
        int i2 = 0;
        ImageView imageView = this.w;
        float f2 = 16.0f;
        if (staticLayout != null) {
            canvas.save();
            if (ue6.a0) {
                f = 16.0f;
            } else {
                f = gl.C;
            }
            int M = gl.M(f);
            if (ue6.a0 && imageView.getVisibility() == 0) {
                i = gl.M(32.0f);
            } else {
                i = 0;
            }
            canvas.translate(M + i, this.e);
            this.h.draw(canvas);
            gm.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        vsb vsbVar = this.L;
        if (staticLayout2 != null) {
            zsb.g3.setColor(zsb.v0(zsb.z6, vsbVar));
            canvas.save();
            if (!ue6.a0) {
                f2 = gl.C;
            }
            int M2 = gl.M(f2);
            if (ue6.a0 && imageView.getVisibility() == 0) {
                i2 = gl.M(32.0f);
            }
            canvas.translate(M2 + i2, this.n);
            this.s.draw(canvas);
            gm.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int v0 = zsb.v0(zsb.Zd, vsbVar);
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.d = v0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (this.y && (U0 = zsb.U0("paintDivider", vsbVar)) != null) {
            if (ue6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - gl.M(gl.C), getHeight(), U0);
            } else {
                canvas.drawRect(gl.M(gl.C), getHeight() - 1, getWidth(), getHeight(), U0);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.I3()) {
            accessibilityNodeInfo.setText(ue6.a0("AccDescrMusicInfo", null, 2131754827, this.x.w1(true), this.x.y1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        CharSequence charSequence;
        CharSequence charSequence2;
        vsb vsbVar = this.L;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - gl.M(gl.C)) - gl.M(48.0f);
        try {
            String y1 = this.x.y1(true);
            CharSequence ellipsize = TextUtils.ellipsize(y1.replace('\n', ' '), zsb.f3, Math.min((int) Math.ceil(zsb.f3.measureText(y1)), size), TextUtils.TruncateAt.END);
            CharSequence w1 = gl.w1(ellipsize, this.x.a2, vsbVar);
            if (w1 == null) {
                charSequence2 = ellipsize;
            } else {
                charSequence2 = w1;
            }
            StaticLayout staticLayout = new StaticLayout(charSequence2, zsb.f3, size + gl.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = gm.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            CharSequence replace = this.x.w1(true).replace('\n', ' ');
            if (this.J == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.K).append(' ').append(zi4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, zsb.g3, size, TextUtils.TruncateAt.END);
            CharSequence w12 = gl.w1(ellipsize2, this.x.a2, vsbVar);
            if (w12 == null) {
                charSequence = ellipsize2;
            } else {
                charSequence = w12;
            }
            StaticLayout staticLayout2 = new StaticLayout(charSequence, zsb.g3, size + gl.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = gm.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), 1073741824));
        int M2 = gl.M(52.0f);
        if (ue6.a0) {
            M = rw6.y(8.0f, View.MeasureSpec.getSize(i), M2);
        } else {
            M = gl.M(8.0f);
        }
        int M3 = gl.M(4.0f) + M;
        this.c = M3;
        int M4 = gl.M(6.0f);
        this.d = M4;
        this.I.p(M3, M4, gl.M(48.0f) + M, gl.M(50.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t20.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        z77 z77Var;
        int i;
        try {
            RadialProgress2 radialProgress2 = this.I;
            if (radialProgress2 != null && (z77Var = this.x) != null && this.b != 0) {
                if (z77Var.O3()) {
                    i = zsb.Ec;
                } else {
                    i = zsb.Ze;
                }
                radialProgress2.l(zsb.v0(i, this.L));
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}

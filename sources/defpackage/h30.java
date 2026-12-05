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
public final class h30 extends FrameLayout implements ms3, evb {
    public final int E;
    public final int F;
    public byte G;
    public int H;
    public final RadialProgress2 I;
    public final int J;
    public final SpannableStringBuilder K;
    public final hvb L;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public lm f;
    public StaticLayout h;
    public final int n;
    public lm r;
    public StaticLayout s;
    public final ImageView w;
    public e97 x;
    public boolean y;

    public h30(int i, hvb hvbVar, Activity activity) {
        super(activity);
        int i2;
        this.e = pl.M(9.0f);
        this.n = pl.M(29.0f);
        int i3 = nic.t0;
        this.E = i3;
        setWillNotDraw(false);
        this.L = hvbVar;
        this.J = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        jwb.s(imageView, lvb.m6, hvbVar, PorterDuff.Mode.SRC_IN);
        int i4 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i4, hvbVar), 1, -1);
        fwb M = jwb.M(i4);
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M, hvbVar);
        if (ag6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, j0f.d(42, 42.0f, i2 | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new w10((byte) 1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, hvbVar);
        this.I = radialProgress2;
        radialProgress2.g(lvb.Ze, lvb.af, lvb.ld, lvb.md);
        this.F = os3.q(i3).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.K = spannableStringBuilder;
            spannableStringBuilder.setSpan(new qr3(), 0, 1, 0);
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
                ze4.H(i).Z(this.x.F0(), this.x, 1, 0);
            }
            MediaController z2 = MediaController.z();
            e97 e97Var = this.x;
            int indexOf = z2.S0.indexOf(e97Var);
            if (indexOf == -1) {
                z = z2.V(e97Var);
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
            ze4.H(i).Z(this.x.F0(), this.x, 1, 0);
            this.G = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            ze4.H(i).g(this.x.F0());
            this.G = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(boolean r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h30.b(boolean, boolean):void");
    }

    public e97 getMessageObject() {
        return this.x;
    }

    @Override
    public int getObserverTag() {
        return this.F;
    }

    @Override
    public final void i(long j, long j2) {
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
        this.f = pm.update(0, this, this.f, this.h);
        this.r = pm.update(0, this, this.r, this.s);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.f();
        os3.q(this.E).v(this);
        pm.release(this, this.f);
        pm.release(this, this.r);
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
            if (ag6.a0) {
                f = 16.0f;
            } else {
                f = pl.C;
            }
            int M = pl.M(f);
            if (ag6.a0 && imageView.getVisibility() == 0) {
                i = pl.M(32.0f);
            } else {
                i = 0;
            }
            canvas.translate(M + i, this.e);
            this.h.draw(canvas);
            pm.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        hvb hvbVar = this.L;
        if (staticLayout2 != null) {
            lvb.g3.setColor(lvb.v0(lvb.z6, hvbVar));
            canvas.save();
            if (!ag6.a0) {
                f2 = pl.C;
            }
            int M2 = pl.M(f2);
            if (ag6.a0 && imageView.getVisibility() == 0) {
                i2 = pl.M(32.0f);
            }
            canvas.translate(M2 + i2, this.n);
            this.s.draw(canvas);
            pm.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int v0 = lvb.v0(lvb.Zd, hvbVar);
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.d = v0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (this.y && (U0 = lvb.U0("paintDivider", hvbVar)) != null) {
            if (ag6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - pl.M(pl.C), getHeight(), U0);
            } else {
                canvas.drawRect(pl.M(pl.C), getHeight() - 1, getWidth(), getHeight(), U0);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.J3()) {
            accessibilityNodeInfo.setText(ag6.a0("AccDescrMusicInfo", null, 2131754827, this.x.x1(true), this.x.z1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        CharSequence charSequence;
        CharSequence charSequence2;
        hvb hvbVar = this.L;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - pl.M(pl.C)) - pl.M(48.0f);
        try {
            String z1 = this.x.z1(true);
            CharSequence ellipsize = TextUtils.ellipsize(z1.replace('\n', ' '), lvb.f3, Math.min((int) Math.ceil(lvb.f3.measureText(z1)), size), TextUtils.TruncateAt.END);
            CharSequence x1 = pl.x1(ellipsize, this.x.a2, hvbVar);
            if (x1 == null) {
                charSequence2 = ellipsize;
            } else {
                charSequence2 = x1;
            }
            StaticLayout staticLayout = new StaticLayout(charSequence2, lvb.f3, size + pl.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = pm.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            ef4.g(e, true);
        }
        try {
            CharSequence replace = this.x.x1(true).replace('\n', ' ');
            if (this.J == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.K).append(' ').append(ek4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, lvb.g3, size, TextUtils.TruncateAt.END);
            CharSequence x12 = pl.x1(ellipsize2, this.x.a2, hvbVar);
            if (x12 == null) {
                charSequence = ellipsize2;
            } else {
                charSequence = x12;
            }
            StaticLayout staticLayout2 = new StaticLayout(charSequence, lvb.g3, size + pl.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = pm.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), 1073741824));
        int M2 = pl.M(52.0f);
        if (ag6.a0) {
            M = wx6.y(8.0f, View.MeasureSpec.getSize(i), M2);
        } else {
            M = pl.M(8.0f);
        }
        int M3 = pl.M(4.0f) + M;
        this.c = M3;
        int M4 = pl.M(6.0f);
        this.d = M4;
        this.I.p(M3, M4, pl.M(48.0f) + M, pl.M(50.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h30.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        e97 e97Var;
        int i;
        try {
            RadialProgress2 radialProgress2 = this.I;
            if (radialProgress2 != null && (e97Var = this.x) != null && this.b != 0) {
                if (e97Var.P3()) {
                    i = lvb.Ec;
                } else {
                    i = lvb.Ze;
                }
                radialProgress2.l(lvb.v0(i, this.L));
                invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}

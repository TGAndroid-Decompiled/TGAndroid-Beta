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
public final class f40 extends FrameLayout implements js3, tue {
    public final int H;
    public final int I;
    public byte J;
    public int K;
    public final RadialProgress2 L;
    public final int M;
    public final SpannableStringBuilder N;
    public final wue O;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public ln f;
    public StaticLayout h;
    public final int n;
    public ln r;
    public StaticLayout s;
    public final ImageView w;
    public z77 x;
    public boolean y;

    public f40(int i, wue wueVar, Activity activity) {
        super(activity);
        int i2;
        this.e = pm.M(9.0f);
        this.n = pm.M(29.0f);
        int i3 = zhf.w0;
        this.H = i3;
        setWillNotDraw(false);
        this.O = wueVar;
        this.M = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        bwe.s(imageView, ave.g6, wueVar, PorterDuff.Mode.SRC_IN);
        int i4 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i4, wueVar), 1, -1);
        xve M = bwe.M(i4);
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, wueVar);
        if (rf6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, g2i.d(42, 42.0f, i2 | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new u20((byte) 1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wueVar);
        this.L = radialProgress2;
        radialProgress2.f(ave.Te, ave.Ue, ave.fd, ave.gd);
        this.I = ls3.q(i3).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.N = spannableStringBuilder;
            spannableStringBuilder.setSpan(new nr3(), 0, 1, 0);
        }
    }

    private int getIconForCurrentState() {
        byte b = this.J;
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
        int i = this.K;
        if (i < 0) {
            return 4;
        }
        if (i == 0) {
            return 2;
        }
        return 3;
    }

    @Override
    public final void G(boolean z) {
        b(true, z);
    }

    @Override
    public final void S(String str) {
        this.L.n(true, 1.0f);
        b(false, true);
    }

    public final void a() {
        boolean z;
        byte b = this.J;
        int i = this.H;
        RadialProgress2 radialProgress2 = this.L;
        if (b == 0) {
            if (this.K == 0) {
                le4.I(i).a0(this.x.I0(), this.x, 1, 0);
            }
            MediaController x = MediaController.x();
            z77 z77Var = this.x;
            int indexOf = x.V0.indexOf(z77Var);
            if (indexOf == -1) {
                z = x.Q(z77Var);
            } else {
                x.R(indexOf);
                z = true;
            }
            if (z) {
                if (this.b == 2 && this.K != 1) {
                    this.K = 1;
                    radialProgress2.n(false, 0.0f);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                }
                this.J = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 1) {
            if (MediaController.x().P(this.x, true)) {
                this.J = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 2) {
            radialProgress2.n(false, 0.0f);
            le4.I(i).a0(this.x.I0(), this.x, 1, 0);
            this.J = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            le4.I(i).g(this.x.I0());
            this.J = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(boolean r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f40.b(boolean, boolean):void");
    }

    public z77 getMessageObject() {
        return this.x;
    }

    @Override
    public int getObserverTag() {
        return this.I;
    }

    @Override
    public final void i(long j, long j2) {
        this.L.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
        if (this.b != 0) {
            if (this.K != 1) {
                b(false, true);
            }
        } else if (this.J != 4) {
            b(false, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.L.d();
        this.f = pn.update(0, this, this.f, this.h);
        this.r = pn.update(0, this, this.r, this.s);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.e();
        ls3.q(this.H).v(this);
        pn.release(this, this.f);
        pn.release(this, this.r);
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
            if (rf6.a0) {
                f = 16.0f;
            } else {
                f = pm.C;
            }
            int M = pm.M(f);
            if (rf6.a0 && imageView.getVisibility() == 0) {
                i = pm.M(32.0f);
            } else {
                i = 0;
            }
            canvas.translate(M + i, this.e);
            this.h.draw(canvas);
            pn.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        wue wueVar = this.O;
        if (staticLayout2 != null) {
            ave.a3.setColor(ave.u0(ave.t6, wueVar));
            canvas.save();
            if (!rf6.a0) {
                f2 = pm.C;
            }
            int M2 = pm.M(f2);
            if (rf6.a0 && imageView.getVisibility() == 0) {
                i2 = pm.M(32.0f);
            }
            canvas.translate(M2 + i2, this.n);
            this.s.draw(canvas);
            pn.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int u0 = ave.u0(ave.Td, wueVar);
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.d = u0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (this.y && (V0 = ave.V0(wueVar)) != null) {
            if (rf6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - pm.M(pm.C), getHeight(), V0);
            } else {
                canvas.drawRect(pm.M(pm.C), getHeight() - 1, getWidth(), getHeight(), V0);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.W3()) {
            accessibilityNodeInfo.setText(rf6.a0("AccDescrMusicInfo", null, 2131754827, this.x.B1(true), this.x.D1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        CharSequence charSequence;
        CharSequence charSequence2;
        wue wueVar = this.O;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - pm.M(pm.C)) - pm.M(48.0f);
        try {
            String D1 = this.x.D1(true);
            CharSequence ellipsize = TextUtils.ellipsize(D1.replace('\n', ' '), ave.Z2, Math.min((int) Math.ceil(ave.Z2.measureText(D1)), size), TextUtils.TruncateAt.END);
            CharSequence z1 = pm.z1(ellipsize, this.x.b2, wueVar);
            if (z1 == null) {
                charSequence2 = ellipsize;
            } else {
                charSequence2 = z1;
            }
            StaticLayout staticLayout = new StaticLayout(charSequence2, ave.Z2, size + pm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = pn.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            CharSequence replace = this.x.B1(true).replace('\n', ' ');
            if (this.M == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.N).append(' ').append(hj4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, ave.a3, size, TextUtils.TruncateAt.END);
            CharSequence z12 = pm.z1(ellipsize2, this.x.b2, wueVar);
            if (z12 == null) {
                charSequence = ellipsize2;
            } else {
                charSequence = z12;
            }
            StaticLayout staticLayout2 = new StaticLayout(charSequence, ave.a3, size + pm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = pn.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), 1073741824));
        int M2 = pm.M(52.0f);
        if (rf6.a0) {
            M = zo6.A(8.0f, View.MeasureSpec.getSize(i), M2);
        } else {
            M = pm.M(8.0f);
        }
        int M3 = pm.M(4.0f) + M;
        this.c = M3;
        int M4 = pm.M(6.0f);
        this.d = M4;
        this.L.o(M3, M4, pm.M(48.0f) + M, pm.M(50.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f40.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        z77 z77Var;
        int i;
        try {
            RadialProgress2 radialProgress2 = this.L;
            if (radialProgress2 != null && (z77Var = this.x) != null && this.b != 0) {
                if (z77Var.c4()) {
                    i = ave.yc;
                } else {
                    i = ave.Te;
                }
                radialProgress2.k(ave.u0(i, this.O));
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}

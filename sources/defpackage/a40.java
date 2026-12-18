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
public final class a40 extends FrameLayout implements zv3, c6c {
    public final int H;
    public final int I;
    public byte J;
    public int K;
    public final RadialProgress2 L;
    public final int M;
    public final SpannableStringBuilder N;
    public final f6c O;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public ym f;
    public StaticLayout h;
    public final int n;
    public ym r;
    public StaticLayout s;
    public final ImageView w;
    public ug7 x;
    public boolean y;

    public a40(int i, f6c f6cVar, Activity activity) {
        super(activity);
        int i2;
        this.e = cm.M(9.0f);
        this.n = cm.M(29.0f);
        int i3 = ztc.w0;
        this.H = i3;
        setWillNotDraw(false);
        this.O = f6cVar;
        this.M = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231252);
        m7c.s(imageView, j6c.g6, f6cVar, PorterDuff.Mode.SRC_IN);
        int i4 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i4, f6cVar), 1, -1);
        i7c M = m7c.M(i4);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, f6cVar);
        if (on6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, zdf.d(42, 42.0f, i2 | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new p20((byte) 1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, f6cVar);
        this.L = radialProgress2;
        radialProgress2.f(j6c.Te, j6c.Ue, j6c.fd, j6c.gd);
        this.I = bw3.q(i3).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.N = spannableStringBuilder;
            spannableStringBuilder.setSpan(new dv3(), 0, 1, 0);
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
    public final void F(boolean z) {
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
                kj4.H(i).Z(this.x.F0(), this.x, 1, 0);
            }
            MediaController x = MediaController.x();
            ug7 ug7Var = this.x;
            int indexOf = x.V0.indexOf(ug7Var);
            if (indexOf == -1) {
                z = x.Q(ug7Var);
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
            kj4.H(i).Z(this.x.F0(), this.x, 1, 0);
            this.J = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            kj4.H(i).g(this.x.F0());
            this.J = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(boolean r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a40.b(boolean, boolean):void");
    }

    public ug7 getMessageObject() {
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
        this.f = cn.update(0, this, this.f, this.h);
        this.r = cn.update(0, this, this.r, this.s);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.e();
        bw3.q(this.H).v(this);
        cn.release(this, this.f);
        cn.release(this, this.r);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Paint T0;
        float f;
        int i;
        StaticLayout staticLayout = this.h;
        int i2 = 0;
        ImageView imageView = this.w;
        float f2 = 16.0f;
        if (staticLayout != null) {
            canvas.save();
            if (on6.a0) {
                f = 16.0f;
            } else {
                f = cm.C;
            }
            int M = cm.M(f);
            if (on6.a0 && imageView.getVisibility() == 0) {
                i = cm.M(32.0f);
            } else {
                i = 0;
            }
            canvas.translate(M + i, this.e);
            this.h.draw(canvas);
            cn.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        f6c f6cVar = this.O;
        if (staticLayout2 != null) {
            j6c.a3.setColor(j6c.u0(j6c.t6, f6cVar));
            canvas.save();
            if (!on6.a0) {
                f2 = cm.C;
            }
            int M2 = cm.M(f2);
            if (on6.a0 && imageView.getVisibility() == 0) {
                i2 = cm.M(32.0f);
            }
            canvas.translate(M2 + i2, this.n);
            this.s.draw(canvas);
            cn.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int u0 = j6c.u0(j6c.Td, f6cVar);
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.d = u0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (this.y && (T0 = j6c.T0(f6cVar)) != null) {
            if (on6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - cm.M(cm.C), getHeight(), T0);
            } else {
                canvas.drawRect(cm.M(cm.C), getHeight() - 1, getWidth(), getHeight(), T0);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.N3()) {
            accessibilityNodeInfo.setText(on6.a0("AccDescrMusicInfo", null, 2131754827, this.x.x1(true), this.x.z1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        CharSequence charSequence;
        CharSequence charSequence2;
        f6c f6cVar = this.O;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - cm.M(cm.C)) - cm.M(48.0f);
        try {
            String z1 = this.x.z1(true);
            CharSequence ellipsize = TextUtils.ellipsize(z1.replace('\n', ' '), j6c.Z2, Math.min((int) Math.ceil(j6c.Z2.measureText(z1)), size), TextUtils.TruncateAt.END);
            CharSequence y1 = cm.y1(ellipsize, this.x.a2, f6cVar);
            if (y1 == null) {
                charSequence2 = ellipsize;
            } else {
                charSequence2 = y1;
            }
            StaticLayout staticLayout = new StaticLayout(charSequence2, j6c.Z2, size + cm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = cn.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            CharSequence replace = this.x.x1(true).replace('\n', ' ');
            if (this.M == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.N).append(' ').append(po4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, j6c.a3, size, TextUtils.TruncateAt.END);
            CharSequence y12 = cm.y1(ellipsize2, this.x.a2, f6cVar);
            if (y12 == null) {
                charSequence = ellipsize2;
            } else {
                charSequence = y12;
            }
            StaticLayout staticLayout2 = new StaticLayout(charSequence, j6c.a3, size + cm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = cn.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), 1073741824));
        int M2 = cm.M(52.0f);
        if (on6.a0) {
            M = ny6.y(8.0f, View.MeasureSpec.getSize(i), M2);
        } else {
            M = cm.M(8.0f);
        }
        int M3 = cm.M(4.0f) + M;
        this.c = M3;
        int M4 = cm.M(6.0f);
        this.d = M4;
        this.L.o(M3, M4, cm.M(48.0f) + M, cm.M(50.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a40.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        ug7 ug7Var;
        int i;
        try {
            RadialProgress2 radialProgress2 = this.L;
            if (radialProgress2 != null && (ug7Var = this.x) != null && this.b != 0) {
                if (ug7Var.T3()) {
                    i = j6c.yc;
                } else {
                    i = j6c.Te;
                }
                radialProgress2.k(j6c.u0(i, this.O));
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}

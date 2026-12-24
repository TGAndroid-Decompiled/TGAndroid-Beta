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
public final class b50 extends FrameLayout implements gx3, e8c {
    public final int H;
    public final int I;
    public byte J;
    public int K;
    public final RadialProgress2 L;
    public final int M;
    public final SpannableStringBuilder N;
    public final h8c O;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public yn f;
    public StaticLayout h;
    public final int n;
    public yn r;
    public StaticLayout s;
    public final ImageView w;
    public fi7 x;
    public boolean y;

    public b50(int i, h8c h8cVar, Activity activity) {
        super(activity);
        int i2;
        this.e = cn.M(9.0f);
        this.n = cn.M(29.0f);
        int i3 = hwc.w0;
        this.H = i3;
        setWillNotDraw(false);
        this.O = h8cVar;
        this.M = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        n9c.s(imageView, l8c.g6, h8cVar, PorterDuff.Mode.SRC_IN);
        int i4 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i4, h8cVar), 1, -1);
        j9c M = n9c.M(i4);
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, h8cVar);
        if (xo6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, mgf.d(42, 42.0f, i2 | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new q30((byte) 1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, h8cVar);
        this.L = radialProgress2;
        radialProgress2.f(l8c.Te, l8c.Ue, l8c.fd, l8c.gd);
        this.I = ix3.q(i3).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.N = spannableStringBuilder;
            spannableStringBuilder.setSpan(new kw3(), 0, 1, 0);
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
                ok4.I(i).a0(this.x.I0(), this.x, 1, 0);
            }
            MediaController x = MediaController.x();
            fi7 fi7Var = this.x;
            int indexOf = x.V0.indexOf(fi7Var);
            if (indexOf == -1) {
                z = x.Q(fi7Var);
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
            ok4.I(i).a0(this.x.I0(), this.x, 1, 0);
            this.J = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            ok4.I(i).g(this.x.I0());
            this.J = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(boolean r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b50.b(boolean, boolean):void");
    }

    public fi7 getMessageObject() {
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
        this.f = co.update(0, this, this.f, this.h);
        this.r = co.update(0, this, this.r, this.s);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.e();
        ix3.q(this.H).v(this);
        co.release(this, this.f);
        co.release(this, this.r);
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
            if (xo6.a0) {
                f = 16.0f;
            } else {
                f = cn.C;
            }
            int M = cn.M(f);
            if (xo6.a0 && imageView.getVisibility() == 0) {
                i = cn.M(32.0f);
            } else {
                i = 0;
            }
            canvas.translate(M + i, this.e);
            this.h.draw(canvas);
            co.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        h8c h8cVar = this.O;
        if (staticLayout2 != null) {
            l8c.a3.setColor(l8c.u0(l8c.t6, h8cVar));
            canvas.save();
            if (!xo6.a0) {
                f2 = cn.C;
            }
            int M2 = cn.M(f2);
            if (xo6.a0 && imageView.getVisibility() == 0) {
                i2 = cn.M(32.0f);
            }
            canvas.translate(M2 + i2, this.n);
            this.s.draw(canvas);
            co.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int u0 = l8c.u0(l8c.Td, h8cVar);
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.d = u0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (this.y && (V0 = l8c.V0(h8cVar)) != null) {
            if (xo6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - cn.M(cn.C), getHeight(), V0);
            } else {
                canvas.drawRect(cn.M(cn.C), getHeight() - 1, getWidth(), getHeight(), V0);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.U3()) {
            accessibilityNodeInfo.setText(xo6.a0("AccDescrMusicInfo", null, 2131754827, this.x.A1(true), this.x.C1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        CharSequence charSequence;
        CharSequence charSequence2;
        h8c h8cVar = this.O;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - cn.M(cn.C)) - cn.M(48.0f);
        try {
            String C1 = this.x.C1(true);
            CharSequence ellipsize = TextUtils.ellipsize(C1.replace('\n', ' '), l8c.Z2, Math.min((int) Math.ceil(l8c.Z2.measureText(C1)), size), TextUtils.TruncateAt.END);
            CharSequence z1 = cn.z1(ellipsize, this.x.b2, h8cVar);
            if (z1 == null) {
                charSequence2 = ellipsize;
            } else {
                charSequence2 = z1;
            }
            StaticLayout staticLayout = new StaticLayout(charSequence2, l8c.Z2, size + cn.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = co.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            CharSequence replace = this.x.A1(true).replace('\n', ' ');
            if (this.M == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.N).append(' ').append(xp4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, l8c.a3, size, TextUtils.TruncateAt.END);
            CharSequence z12 = cn.z1(ellipsize2, this.x.b2, h8cVar);
            if (z12 == null) {
                charSequence = ellipsize2;
            } else {
                charSequence = z12;
            }
            StaticLayout staticLayout2 = new StaticLayout(charSequence, l8c.a3, size + cn.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = co.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
        int M2 = cn.M(52.0f);
        if (xo6.a0) {
            M = yz6.y(8.0f, View.MeasureSpec.getSize(i), M2);
        } else {
            M = cn.M(8.0f);
        }
        int M3 = cn.M(4.0f) + M;
        this.c = M3;
        int M4 = cn.M(6.0f);
        this.d = M4;
        this.L.o(M3, M4, cn.M(48.0f) + M, cn.M(50.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b50.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        fi7 fi7Var;
        int i;
        try {
            RadialProgress2 radialProgress2 = this.L;
            if (radialProgress2 != null && (fi7Var = this.x) != null && this.b != 0) {
                if (fi7Var.a4()) {
                    i = l8c.yc;
                } else {
                    i = l8c.Te;
                }
                radialProgress2.k(l8c.u0(i, this.O));
                invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}

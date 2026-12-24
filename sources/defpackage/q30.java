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
public final class q30 extends FrameLayout implements mt3, h0c {
    public final int E;
    public final int F;
    public byte G;
    public int H;
    public final RadialProgress2 I;
    public final int J;
    public final SpannableStringBuilder K;
    public final k0c L;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public xm f;
    public StaticLayout h;
    public final int n;
    public xm r;
    public StaticLayout s;
    public final ImageView w;
    public fc7 x;
    public boolean y;

    public q30(int i, k0c k0cVar, Activity activity) {
        super(activity);
        int i2;
        this.e = bm.M(9.0f);
        this.n = bm.M(29.0f);
        int i3 = znc.t0;
        this.E = i3;
        setWillNotDraw(false);
        this.L = k0cVar;
        this.J = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231252);
        r1c.s(imageView, p0c.g6, k0cVar, PorterDuff.Mode.SRC_IN);
        int i4 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i4, k0cVar), 1, -1);
        n1c M = r1c.M(i4);
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, M, k0cVar);
        if (wi6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, o6f.d(42, 42.0f, i2 | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new f20((byte) 1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, k0cVar);
        this.I = radialProgress2;
        radialProgress2.f(p0c.Te, p0c.Ue, p0c.fd, p0c.gd);
        this.F = ot3.q(i3).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.K = spannableStringBuilder;
            spannableStringBuilder.setSpan(new qs3(), 0, 1, 0);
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
    public final void N(String str) {
        this.I.n(true, 1.0f);
        b(false, true);
    }

    public final void a() {
        boolean z;
        byte b = this.G;
        int i = this.E;
        RadialProgress2 radialProgress2 = this.I;
        if (b == 0) {
            if (this.H == 0) {
                uf4.I(i).a0(this.x.I0(), this.x, 1, 0);
            }
            MediaController y = MediaController.y();
            fc7 fc7Var = this.x;
            int indexOf = y.S0.indexOf(fc7Var);
            if (indexOf == -1) {
                z = y.Q(fc7Var);
            } else {
                y.R(indexOf);
                z = true;
            }
            if (z) {
                if (this.b == 2 && this.H != 1) {
                    this.H = 1;
                    radialProgress2.n(false, 0.0f);
                    radialProgress2.j(getMiniIconForCurrentState(), false, true);
                }
                this.G = (byte) 1;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 1) {
            if (MediaController.y().P(this.x, true)) {
                this.G = (byte) 0;
                radialProgress2.setIcon(getIconForCurrentState(), false, true);
                invalidate();
            }
        } else if (b == 2) {
            radialProgress2.n(false, 0.0f);
            uf4.I(i).a0(this.x.I0(), this.x, 1, 0);
            this.G = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            uf4.I(i).g(this.x.I0());
            this.G = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(boolean r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q30.b(boolean, boolean):void");
    }

    public fc7 getMessageObject() {
        return this.x;
    }

    @Override
    public int getObserverTag() {
        return this.F;
    }

    @Override
    public final void h(long j, long j2) {
        this.I.n(true, Math.min(1.0f, ((float) j) / ((float) j2)));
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
        this.I.d();
        this.f = bn.update(0, this, this.f, this.h);
        this.r = bn.update(0, this, this.r, this.s);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.e();
        ot3.q(this.E).v(this);
        bn.release(this, this.f);
        bn.release(this, this.r);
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
            if (wi6.a0) {
                f = 16.0f;
            } else {
                f = bm.C;
            }
            int M = bm.M(f);
            if (wi6.a0 && imageView.getVisibility() == 0) {
                i = bm.M(32.0f);
            } else {
                i = 0;
            }
            canvas.translate(M + i, this.e);
            this.h.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        k0c k0cVar = this.L;
        if (staticLayout2 != null) {
            p0c.a3.setColor(p0c.u0(p0c.t6, k0cVar));
            canvas.save();
            if (!wi6.a0) {
                f2 = bm.C;
            }
            int M2 = bm.M(f2);
            if (wi6.a0 && imageView.getVisibility() == 0) {
                i2 = bm.M(32.0f);
            }
            canvas.translate(M2 + i2, this.n);
            this.s.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int u0 = p0c.u0(p0c.Td, k0cVar);
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.d = u0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (this.y && (U0 = p0c.U0(k0cVar)) != null) {
            if (wi6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(bm.C), getHeight(), U0);
            } else {
                canvas.drawRect(bm.M(bm.C), getHeight() - 1, getWidth(), getHeight(), U0);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.S3()) {
            accessibilityNodeInfo.setText(wi6.a0("AccDescrMusicInfo", null, 2131754827, this.x.A1(true), this.x.C1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        CharSequence charSequence;
        CharSequence charSequence2;
        k0c k0cVar = this.L;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - bm.M(bm.C)) - bm.M(48.0f);
        try {
            String C1 = this.x.C1(true);
            CharSequence ellipsize = TextUtils.ellipsize(C1.replace('\n', ' '), p0c.Z2, Math.min((int) Math.ceil(p0c.Z2.measureText(C1)), size), TextUtils.TruncateAt.END);
            CharSequence z1 = bm.z1(ellipsize, this.x.b2, k0cVar);
            if (z1 == null) {
                charSequence2 = ellipsize;
            } else {
                charSequence2 = z1;
            }
            StaticLayout staticLayout = new StaticLayout(charSequence2, p0c.Z2, size + bm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = bn.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            CharSequence replace = this.x.A1(true).replace('\n', ' ');
            if (this.J == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.K).append(' ').append(vk4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, p0c.a3, size, TextUtils.TruncateAt.END);
            CharSequence z12 = bm.z1(ellipsize2, this.x.b2, k0cVar);
            if (z12 == null) {
                charSequence = ellipsize2;
            } else {
                charSequence = z12;
            }
            StaticLayout staticLayout2 = new StaticLayout(charSequence, p0c.a3, size + bm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = bn.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
        int M2 = bm.M(52.0f);
        if (wi6.a0) {
            M = j47.x(8.0f, View.MeasureSpec.getSize(i), M2);
        } else {
            M = bm.M(8.0f);
        }
        int M3 = bm.M(4.0f) + M;
        this.c = M3;
        int M4 = bm.M(6.0f);
        this.d = M4;
        this.I.o(M3, M4, bm.M(48.0f) + M, bm.M(50.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q30.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        fc7 fc7Var;
        int i;
        try {
            RadialProgress2 radialProgress2 = this.I;
            if (radialProgress2 != null && (fc7Var = this.x) != null && this.b != 0) {
                if (fc7Var.Y3()) {
                    i = p0c.yc;
                } else {
                    i = p0c.Te;
                }
                radialProgress2.k(p0c.u0(i, this.L));
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}

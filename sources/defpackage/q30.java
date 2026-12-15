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
public final class q30 extends FrameLayout implements jt3, zxb {
    public final int E;
    public final int F;
    public byte G;
    public int H;
    public final RadialProgress2 I;
    public final int J;
    public final SpannableStringBuilder K;
    public final cyb L;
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
    public db7 x;
    public boolean y;

    public q30(int i, cyb cybVar, Activity activity) {
        super(activity);
        int i2;
        this.e = bm.M(9.0f);
        this.n = bm.M(29.0f);
        int i3 = ilc.t0;
        this.E = i3;
        setWillNotDraw(false);
        this.L = cybVar;
        this.J = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231250);
        izb.s(imageView, gyb.g6, cybVar, PorterDuff.Mode.SRC_IN);
        int i4 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i4, cybVar), 1, -1);
        ezb M = izb.M(i4);
        imageView.setBackground(c0);
        izb.j(imageView, c0, null, M, cybVar);
        if (ki6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, l3f.d(42, 42.0f, i2 | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new f20((byte) 1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, cybVar);
        this.I = radialProgress2;
        radialProgress2.f(gyb.Te, gyb.Ue, gyb.fd, gyb.gd);
        this.F = lt3.q(i3).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.K = spannableStringBuilder;
            spannableStringBuilder.setSpan(new ns3(), 0, 1, 0);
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
                xf4.H(i).Z(this.x.F0(), this.x, 1, 0);
            }
            MediaController y = MediaController.y();
            db7 db7Var = this.x;
            int indexOf = y.S0.indexOf(db7Var);
            if (indexOf == -1) {
                z = y.Q(db7Var);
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
            xf4.H(i).Z(this.x.F0(), this.x, 1, 0);
            this.G = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            xf4.H(i).g(this.x.F0());
            this.G = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(boolean r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q30.b(boolean, boolean):void");
    }

    public db7 getMessageObject() {
        return this.x;
    }

    @Override
    public int getObserverTag() {
        return this.F;
    }

    @Override
    public final void i(long j, long j2) {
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
        lt3.q(this.E).v(this);
        bn.release(this, this.f);
        bn.release(this, this.r);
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
            if (ki6.a0) {
                f = 16.0f;
            } else {
                f = bm.C;
            }
            int M = bm.M(f);
            if (ki6.a0 && imageView.getVisibility() == 0) {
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
        cyb cybVar = this.L;
        if (staticLayout2 != null) {
            gyb.a3.setColor(gyb.u0(gyb.t6, cybVar));
            canvas.save();
            if (!ki6.a0) {
                f2 = bm.C;
            }
            int M2 = bm.M(f2);
            if (ki6.a0 && imageView.getVisibility() == 0) {
                i2 = bm.M(32.0f);
            }
            canvas.translate(M2 + i2, this.n);
            this.s.draw(canvas);
            bn.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int u0 = gyb.u0(gyb.Td, cybVar);
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.d = u0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (this.y && (T0 = gyb.T0(cybVar)) != null) {
            if (ki6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - bm.M(bm.C), getHeight(), T0);
            } else {
                canvas.drawRect(bm.M(bm.C), getHeight() - 1, getWidth(), getHeight(), T0);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.K3()) {
            accessibilityNodeInfo.setText(ki6.a0("AccDescrMusicInfo", null, 2131754827, this.x.x1(true), this.x.z1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        CharSequence charSequence;
        CharSequence charSequence2;
        cyb cybVar = this.L;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - bm.M(bm.C)) - bm.M(48.0f);
        try {
            String z1 = this.x.z1(true);
            CharSequence ellipsize = TextUtils.ellipsize(z1.replace('\n', ' '), gyb.Z2, Math.min((int) Math.ceil(gyb.Z2.measureText(z1)), size), TextUtils.TruncateAt.END);
            CharSequence y1 = bm.y1(ellipsize, this.x.a2, cybVar);
            if (y1 == null) {
                charSequence2 = ellipsize;
            } else {
                charSequence2 = y1;
            }
            StaticLayout staticLayout = new StaticLayout(charSequence2, gyb.Z2, size + bm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = bn.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            cg4.g(e, true);
        }
        try {
            CharSequence replace = this.x.x1(true).replace('\n', ' ');
            if (this.J == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.K).append(' ').append(zk4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, gyb.a3, size, TextUtils.TruncateAt.END);
            CharSequence y12 = bm.y1(ellipsize2, this.x.a2, cybVar);
            if (y12 == null) {
                charSequence = ellipsize2;
            } else {
                charSequence = y12;
            }
            StaticLayout staticLayout2 = new StaticLayout(charSequence, gyb.a3, size + bm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = bn.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            cg4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
        int M2 = bm.M(52.0f);
        if (ki6.a0) {
            M = g37.x(8.0f, View.MeasureSpec.getSize(i), M2);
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
        db7 db7Var;
        int i;
        try {
            RadialProgress2 radialProgress2 = this.I;
            if (radialProgress2 != null && (db7Var = this.x) != null && this.b != 0) {
                if (db7Var.Q3()) {
                    i = gyb.yc;
                } else {
                    i = gyb.Te;
                }
                radialProgress2.k(gyb.u0(i, this.L));
                invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}

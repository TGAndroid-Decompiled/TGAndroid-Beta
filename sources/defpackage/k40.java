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
public final class k40 extends FrameLayout implements yt3, tie {
    public final int H;
    public final int I;
    public byte J;
    public int K;
    public final RadialProgress2 L;
    public final int M;
    public final SpannableStringBuilder N;
    public final wie O;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public jn f;
    public StaticLayout h;
    public final int n;
    public jn r;
    public StaticLayout s;
    public final ImageView w;
    public xa7 x;
    public boolean y;

    public k40(int i, wie wieVar, Activity activity) {
        super(activity);
        int i2;
        this.e = nm.M(9.0f);
        this.n = nm.M(29.0f);
        int i3 = b6f.w0;
        this.H = i3;
        setWillNotDraw(false);
        this.O = wieVar;
        this.M = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        cke.s(imageView, aje.g6, wieVar, PorterDuff.Mode.SRC_IN);
        int i4 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i4, wieVar), 1, -1);
        yje M = cke.M(i4);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M, wieVar);
        if (ki6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, nqh.d(42, 42.0f, i2 | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new z20((byte) 1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wieVar);
        this.L = radialProgress2;
        radialProgress2.f(aje.Te, aje.Ue, aje.fd, aje.gd);
        this.I = au3.q(i3).k();
        setFocusable(true);
        if (i == 1) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(".");
            this.N = spannableStringBuilder;
            spannableStringBuilder.setSpan(new ct3(), 0, 1, 0);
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
    public final void H(boolean z) {
        b(true, z);
    }

    @Override
    public final void T(String str) {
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
                og4.I(i).a0(this.x.I0(), this.x, 1, 0);
            }
            MediaController x = MediaController.x();
            xa7 xa7Var = this.x;
            int indexOf = x.V0.indexOf(xa7Var);
            if (indexOf == -1) {
                z = x.Q(xa7Var);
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
            og4.I(i).a0(this.x.I0(), this.x, 1, 0);
            this.J = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            og4.I(i).g(this.x.I0());
            this.J = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(boolean r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k40.b(boolean, boolean):void");
    }

    public xa7 getMessageObject() {
        return this.x;
    }

    @Override
    public int getObserverTag() {
        return this.I;
    }

    @Override
    public final void j(long j, long j2) {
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
        this.f = nn.update(0, this, this.f, this.h);
        this.r = nn.update(0, this, this.r, this.s);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.e();
        au3.q(this.H).v(this);
        nn.release(this, this.f);
        nn.release(this, this.r);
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
            if (ki6.a0) {
                f = 16.0f;
            } else {
                f = nm.C;
            }
            int M = nm.M(f);
            if (ki6.a0 && imageView.getVisibility() == 0) {
                i = nm.M(32.0f);
            } else {
                i = 0;
            }
            canvas.translate(M + i, this.e);
            this.h.draw(canvas);
            nn.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        wie wieVar = this.O;
        if (staticLayout2 != null) {
            aje.a3.setColor(aje.u0(aje.t6, wieVar));
            canvas.save();
            if (!ki6.a0) {
                f2 = nm.C;
            }
            int M2 = nm.M(f2);
            if (ki6.a0 && imageView.getVisibility() == 0) {
                i2 = nm.M(32.0f);
            }
            canvas.translate(M2 + i2, this.n);
            this.s.draw(canvas);
            nn.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int u0 = aje.u0(aje.Td, wieVar);
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.d = u0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (this.y && (V0 = aje.V0(wieVar)) != null) {
            if (ki6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - nm.M(nm.C), getHeight(), V0);
            } else {
                canvas.drawRect(nm.M(nm.C), getHeight() - 1, getWidth(), getHeight(), V0);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.V3()) {
            accessibilityNodeInfo.setText(ki6.a0("AccDescrMusicInfo", null, 2131754827, this.x.B1(true), this.x.D1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        CharSequence charSequence;
        CharSequence charSequence2;
        wie wieVar = this.O;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - nm.M(nm.C)) - nm.M(48.0f);
        try {
            String D1 = this.x.D1(true);
            CharSequence ellipsize = TextUtils.ellipsize(D1.replace('\n', ' '), aje.Z2, Math.min((int) Math.ceil(aje.Z2.measureText(D1)), size), TextUtils.TruncateAt.END);
            CharSequence z1 = nm.z1(ellipsize, this.x.b2, wieVar);
            if (z1 == null) {
                charSequence2 = ellipsize;
            } else {
                charSequence2 = z1;
            }
            StaticLayout staticLayout = new StaticLayout(charSequence2, aje.Z2, size + nm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = nn.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            CharSequence replace = this.x.B1(true).replace('\n', ' ');
            if (this.M == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.N).append(' ').append(ul4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, aje.a3, size, TextUtils.TruncateAt.END);
            CharSequence z12 = nm.z1(ellipsize2, this.x.b2, wieVar);
            if (z12 == null) {
                charSequence = ellipsize2;
            } else {
                charSequence = z12;
            }
            StaticLayout staticLayout2 = new StaticLayout(charSequence, aje.a3, size + nm.M(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = nn.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), 1073741824));
        int M2 = nm.M(52.0f);
        if (ki6.a0) {
            M = ss6.A(8.0f, View.MeasureSpec.getSize(i), M2);
        } else {
            M = nm.M(8.0f);
        }
        int M3 = nm.M(4.0f) + M;
        this.c = M3;
        int M4 = nm.M(6.0f);
        this.d = M4;
        this.L.o(M3, M4, nm.M(48.0f) + M, nm.M(50.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k40.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        xa7 xa7Var;
        int i;
        try {
            RadialProgress2 radialProgress2 = this.L;
            if (radialProgress2 != null && (xa7Var = this.x) != null && this.b != 0) {
                if (xa7Var.b4()) {
                    i = aje.yc;
                } else {
                    i = aje.Te;
                }
                radialProgress2.k(aje.u0(i, this.O));
                invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}

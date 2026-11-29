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
public final class j30 extends FrameLayout implements qr3, tqb {
    public final int E;
    public final int F;
    public byte G;
    public int H;
    public final RadialProgress2 I;
    public final int J;
    public final SpannableStringBuilder K;
    public final wqb L;
    public boolean a;
    public byte b;
    public int c;
    public int d;
    public final int e;
    public dn f;
    public StaticLayout h;
    public final int n;
    public dn r;
    public StaticLayout s;
    public final ImageView w;
    public s67 x;
    public boolean y;

    public j30(int i, wqb wqbVar, Activity activity) {
        super(activity);
        int i2;
        this.e = hm.L(9.0f);
        this.n = hm.L(29.0f);
        int i3 = aec.t0;
        this.E = i3;
        setWillNotDraw(false);
        this.L = wqbVar;
        this.J = i;
        ImageView imageView = new ImageView(activity);
        this.w = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231248);
        asb.s(imageView, brb.m6, wqbVar, PorterDuff.Mode.SRC_IN);
        int i4 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i4, wqbVar), 1, -1);
        wrb M = asb.M(i4);
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, wqbVar);
        if (nd6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, dve.d(42, 42.0f, i2 | 16, 5.0f, 0.0f, 5.0f, 0.0f));
        imageView.setOnClickListener(new x10((byte) 1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wqbVar);
        this.I = radialProgress2;
        radialProgress2.g(brb.Ze, brb.af, brb.ld, brb.md);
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
    public final void A(boolean z) {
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
                ad4.G(i).X(this.x.F0(), this.x, 1, 0);
            }
            MediaController z2 = MediaController.z();
            s67 s67Var = this.x;
            int indexOf = z2.S0.indexOf(s67Var);
            if (indexOf == -1) {
                z = z2.V(s67Var);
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
            ad4.G(i).X(this.x.F0(), this.x, 1, 0);
            this.G = (byte) 4;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        } else if (b == 4) {
            ad4.G(i).f(this.x.F0());
            this.G = (byte) 2;
            radialProgress2.setIcon(getIconForCurrentState(), false, true);
            invalidate();
        }
    }

    public final void b(boolean r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j30.b(boolean, boolean):void");
    }

    public s67 getMessageObject() {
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
        this.f = hn.update(0, this, this.f, this.h);
        this.r = hn.update(0, this, this.r, this.s);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.f();
        sr3.q(this.E).v(this);
        hn.release(this, this.f);
        hn.release(this, this.r);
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
            if (nd6.a0) {
                f = 16.0f;
            } else {
                f = hm.C;
            }
            int L = hm.L(f);
            if (nd6.a0 && imageView.getVisibility() == 0) {
                i = hm.L(32.0f);
            } else {
                i = 0;
            }
            canvas.translate(L + i, this.e);
            this.h.draw(canvas);
            hn.drawAnimatedEmojis(canvas, this.h, this.f, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        StaticLayout staticLayout2 = this.s;
        wqb wqbVar = this.L;
        if (staticLayout2 != null) {
            brb.g3.setColor(brb.v0(brb.z6, wqbVar));
            canvas.save();
            if (!nd6.a0) {
                f2 = hm.C;
            }
            int L2 = hm.L(f2);
            if (nd6.a0 && imageView.getVisibility() == 0) {
                i2 = hm.L(32.0f);
            }
            canvas.translate(L2 + i2, this.n);
            this.s.draw(canvas);
            hn.drawAnimatedEmojis(canvas, this.s, this.r, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f);
            canvas.restore();
        }
        int v0 = brb.v0(brb.Zd, wqbVar);
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.d = v0;
        radialProgress2.draw(canvas);
        super.onDraw(canvas);
        if (this.y && (U0 = brb.U0("paintDivider", wqbVar)) != null) {
            if (nd6.a0) {
                canvas.drawRect(0.0f, getHeight() - 1, getWidth() - hm.L(hm.C), getHeight(), U0);
            } else {
                canvas.drawRect(hm.L(hm.C), getHeight() - 1, getWidth(), getHeight(), U0);
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.x.I3()) {
            accessibilityNodeInfo.setText(nd6.a0("AccDescrMusicInfo", null, 2131754827, this.x.w1(true), this.x.y1(true)));
            return;
        }
        accessibilityNodeInfo.setText(((Object) this.h.getText()) + ", " + ((Object) this.s.getText()));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int L;
        CharSequence charSequence;
        CharSequence charSequence2;
        wqb wqbVar = this.L;
        this.s = null;
        this.h = null;
        int size = (View.MeasureSpec.getSize(i) - hm.L(hm.C)) - hm.L(48.0f);
        try {
            String y1 = this.x.y1(true);
            CharSequence ellipsize = TextUtils.ellipsize(y1.replace('\n', ' '), brb.f3, Math.min((int) Math.ceil(brb.f3.measureText(y1)), size), TextUtils.TruncateAt.END);
            CharSequence v1 = hm.v1(ellipsize, this.x.a2, wqbVar);
            if (v1 == null) {
                charSequence2 = ellipsize;
            } else {
                charSequence2 = v1;
            }
            StaticLayout staticLayout = new StaticLayout(charSequence2, brb.f3, size + hm.L(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.h = staticLayout;
            this.f = hn.update(0, this, this.f, staticLayout);
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            CharSequence replace = this.x.w1(true).replace('\n', ' ');
            if (this.J == 1) {
                replace = new SpannableStringBuilder(replace).append(' ').append((CharSequence) this.K).append(' ').append(fi4.c(this.x, true, 2, null));
            }
            CharSequence ellipsize2 = TextUtils.ellipsize(replace, brb.g3, size, TextUtils.TruncateAt.END);
            CharSequence v12 = hm.v1(ellipsize2, this.x.a2, wqbVar);
            if (v12 == null) {
                charSequence = ellipsize2;
            } else {
                charSequence = v12;
            }
            StaticLayout staticLayout2 = new StaticLayout(charSequence, brb.g3, size + hm.L(4.0f), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.s = staticLayout2;
            this.r = hn.update(0, this, this.r, staticLayout2);
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), 1073741824));
        int L2 = hm.L(52.0f);
        if (nd6.a0) {
            L = ow6.x(8.0f, View.MeasureSpec.getSize(i), L2);
        } else {
            L = hm.L(8.0f);
        }
        int L3 = hm.L(4.0f) + L;
        this.c = L3;
        int L4 = hm.L(6.0f);
        this.d = L4;
        this.I.p(L3, L4, hm.L(48.0f) + L, hm.L(50.0f));
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j30.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public final void updateColors() {
        s67 s67Var;
        int i;
        try {
            RadialProgress2 radialProgress2 = this.I;
            if (radialProgress2 != null && (s67Var = this.x) != null && this.b != 0) {
                if (s67Var.O3()) {
                    i = brb.Ec;
                } else {
                    i = brb.Ze;
                }
                radialProgress2.l(brb.v0(i, this.L));
                invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}

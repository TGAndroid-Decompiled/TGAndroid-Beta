package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class sf4 extends FrameLayout implements c6c {
    public int H;
    public int I;
    public CharSequence J;
    public int K;
    public float L;
    public final f6c M;
    public boolean N;
    public int O;
    public int P;
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final ub9 d;
    public final TextView e;
    public TLRPC.StickerSetCovered f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final int x;
    public final Paint y;

    public sf4(int i, f6c f6cVar, Context context, boolean z, boolean z2) {
        super(context);
        ViewGroup.LayoutParams d;
        ViewGroup.LayoutParams d2;
        ViewGroup.LayoutParams d3;
        ViewGroup.LayoutParams d4;
        this.x = ztc.w0;
        this.y = new Paint(1);
        this.a = z2;
        this.M = f6cVar;
        TextView textView = new TextView(context);
        this.b = textView;
        nk4.w(textView, j6c.Ef, f6cVar, 1, 17.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        if (z) {
            d = zdf.i(-2.0f, -2.0f, 8388659, i, 8.0f, 40.0f, 0.0f);
        } else {
            d = zdf.d(-2, -2.0f, 51, i, 8.0f, 40.0f, 0.0f);
        }
        addView(textView, d);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        m7c.X(textView2, j6c.If, f6cVar);
        textView2.setTextSize(1, 13.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        if (z) {
            d2 = zdf.i(-2.0f, -2.0f, 8388659, i, 30.0f, 100.0f, 0.0f);
        } else {
            d2 = zdf.d(-2, -2.0f, 51, i, 30.0f, 100.0f, 0.0f);
        }
        addView(textView2, d2);
        if (z2) {
            ub9 ub9Var = new ub9(context);
            this.d = ub9Var;
            m7c.X(ub9Var, j6c.Bi, f6cVar);
            ub9Var.setText(on6.M0(2131754479, null));
            if (z) {
                d3 = zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f);
            } else {
                d3 = zdf.d(-2, 28.0f, 53, 0.0f, 16.0f, 14.0f, 0.0f);
            }
            addView(ub9Var, d3);
            TextView textView3 = new TextView(context);
            this.e = textView3;
            textView3.setGravity(17);
            nk4.w(textView3, j6c.Ai, f6cVar, 1, 14.0f);
            textView3.setText(on6.M0(2131744379, null));
            if (z) {
                d4 = zdf.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f);
            } else {
                d4 = zdf.d(-2, 28.0f, 53, 0.0f, 16.0f, 14.0f, 0.0f);
            }
            addView(textView3, d4);
        }
        setWillNotDraw(false);
        updateColors();
    }

    public static void a(ArrayList arrayList, n7c n7cVar) {
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.wi));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.xi));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.zi));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.k6));
        arrayList.add(new o7c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, n7cVar, j6c.If));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.Ci));
    }

    public final void b(boolean z, boolean z2) {
        if (this.a) {
            this.d.a(z, z2);
        }
    }

    public final void c(TLRPC.StickerSetCovered stickerSetCovered, boolean z, boolean z2, int i, int i2, boolean z3) {
        boolean z4;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
        float f7 = 0.0f;
        if (this.f != stickerSetCovered) {
            if (z) {
                f6 = 1.0f;
            } else {
                f6 = 0.0f;
            }
            this.L = f6;
            invalidate();
        }
        this.f = stickerSetCovered;
        this.H = i;
        this.I = i2;
        TextView textView = this.b;
        if (i2 != 0) {
            if (i2 != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f.set.title);
                try {
                    bw4 bw4Var = new bw4(j6c.k6, this.M);
                    int i3 = this.H;
                    spannableStringBuilder.setSpan(bw4Var, i3, this.I + i3, 33);
                } catch (Exception unused) {
                }
                textView.setText(spannableStringBuilder);
            }
        } else {
            textView.setText(stickerSetCovered.set.title);
        }
        TLRPC.StickerSet stickerSet = stickerSetCovered.set;
        boolean z5 = stickerSet.emojis;
        int i4 = stickerSet.count;
        TextView textView2 = this.c;
        if (z5) {
            textView2.setText(on6.G(i4, "EmojiCount", new Object[0]));
        } else {
            textView2.setText(on6.G(i4, "Stickers", new Object[0]));
        }
        this.w = z;
        if (this.a) {
            boolean z6 = this.s;
            ub9 ub9Var = this.d;
            if (z6) {
                ub9Var.setVisibility(0);
                if (!z3 && !l47.d0(this.x).D0(stickerSetCovered.set.id, true)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.r = z4;
                TextView textView3 = this.e;
                if (z2) {
                    if (z4) {
                        textView3.setVisibility(0);
                    } else {
                        ub9Var.setVisibility(0);
                    }
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    this.h = animatorSet2;
                    animatorSet2.setDuration(250L);
                    AnimatorSet animatorSet3 = this.h;
                    if (this.r) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    float[] fArr = {f};
                    Property property = View.ALPHA;
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView3, property, fArr);
                    if (this.r) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    float[] fArr2 = {f2};
                    Property property2 = View.SCALE_X;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView3, property2, fArr2);
                    if (this.r) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    float[] fArr3 = {f3};
                    Property property3 = View.SCALE_Y;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textView3, property3, fArr3);
                    if (this.r) {
                        f4 = 0.0f;
                    } else {
                        f4 = 1.0f;
                    }
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ub9Var, property, f4);
                    if (this.r) {
                        f5 = 0.0f;
                    } else {
                        f5 = 1.0f;
                    }
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ub9Var, property2, f5);
                    if (!this.r) {
                        f7 = 1.0f;
                    }
                    animatorSet3.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(ub9Var, property3, f7));
                    this.h.addListener(new qf4(this));
                    this.h.setInterpolator(new OvershootInterpolator(1.02f));
                    this.h.start();
                    return;
                } else if (z4) {
                    textView3.setVisibility(0);
                    textView3.setAlpha(1.0f);
                    textView3.setScaleX(1.0f);
                    textView3.setScaleY(1.0f);
                    ub9Var.setVisibility(4);
                    ub9Var.setAlpha(0.0f);
                    ub9Var.setScaleX(0.0f);
                    ub9Var.setScaleY(0.0f);
                    return;
                } else {
                    ub9Var.setVisibility(0);
                    ub9Var.setAlpha(1.0f);
                    ub9Var.setScaleX(1.0f);
                    ub9Var.setScaleY(1.0f);
                    textView3.setVisibility(4);
                    textView3.setAlpha(0.0f);
                    textView3.setScaleX(0.0f);
                    textView3.setScaleY(0.0f);
                    return;
                }
            }
            ub9Var.setVisibility(8);
        }
    }

    public final void d(int i, CharSequence charSequence) {
        this.J = charSequence;
        this.K = i;
        f6c f6cVar = this.M;
        if (charSequence != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.J);
            try {
                spannableStringBuilder.setSpan(new bw4(j6c.k6, f6cVar), 0, this.K, 33);
                spannableStringBuilder.setSpan(new bw4(j6c.If, f6cVar), this.K, this.J.length(), 33);
            } catch (Exception unused) {
            }
            this.c.setText(spannableStringBuilder);
        }
    }

    public TLRPC.StickerSetCovered getStickerSet() {
        return this.f;
    }

    @Override
    public final void onDraw(android.graphics.Canvas r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sf4.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(60.0f), 1073741824));
        if (this.a) {
            int measuredWidth = this.d.getMeasuredWidth();
            TextView textView = this.e;
            int measuredWidth2 = textView.getMeasuredWidth();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
            if (measuredWidth2 < measuredWidth) {
                layoutParams.rightMargin = wz8.g(measuredWidth, measuredWidth2, 2, cm.M(14.0f));
            } else {
                layoutParams.rightMargin = cm.M(14.0f);
            }
            measureChildWithMargins(this.b, i, measuredWidth, i2, 0);
        }
    }

    public void setAddOnClickListener(View.OnClickListener onClickListener) {
        if (this.a) {
            this.s = true;
            this.d.setOnClickListener(onClickListener);
            this.e.setOnClickListener(onClickListener);
        }
    }

    public void setNeedDivider(boolean z) {
        this.n = z;
    }

    @Override
    public final void updateColors() {
        ub9 ub9Var;
        if (this.a && (ub9Var = this.d) != null) {
            int i = j6c.wi;
            f6c f6cVar = this.M;
            ub9Var.setProgressColor(j6c.u0(i, f6cVar));
            int u0 = j6c.u0(j6c.xi, f6cVar);
            int u02 = j6c.u0(j6c.zi, f6cVar);
            if (!this.N || this.O != u0 || this.P != u02) {
                this.N = true;
                this.O = u0;
                this.P = u02;
                ub9Var.setBackground(b6c.e(u0, 14.0f));
            }
            ub9Var.invalidate();
        }
        TextView textView = this.b;
        if (textView != null) {
            textView.invalidate();
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.invalidate();
        }
    }
}

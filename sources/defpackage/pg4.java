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
public final class pg4 extends FrameLayout implements hrd {
    public int H;
    public int I;
    public CharSequence J;
    public int K;
    public float L;
    public final krd M;
    public boolean N;
    public int O;
    public int P;
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final id9 d;
    public final TextView e;
    public TLRPC.StickerSetCovered f;
    public AnimatorSet h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final int x;
    public final Paint y;

    public pg4(int i, krd krdVar, Context context, boolean z, boolean z2) {
        super(context);
        ViewGroup.LayoutParams d;
        ViewGroup.LayoutParams d2;
        ViewGroup.LayoutParams d3;
        ViewGroup.LayoutParams d4;
        this.x = mfe.w0;
        this.y = new Paint(1);
        this.a = z2;
        this.M = krdVar;
        TextView textView = new TextView(context);
        this.b = textView;
        kl4.w(textView, ord.Ef, krdVar, 1, 17.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setSingleLine(true);
        if (z) {
            d = tzg.i(-2.0f, -2.0f, 8388659, i, 8.0f, 40.0f, 0.0f);
        } else {
            d = tzg.d(-2, -2.0f, 51, i, 8.0f, 40.0f, 0.0f);
        }
        addView(textView, d);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        qsd.X(textView2, ord.If, krdVar);
        textView2.setTextSize(1, 13.0f);
        textView2.setEllipsize(truncateAt);
        textView2.setSingleLine(true);
        if (z) {
            d2 = tzg.i(-2.0f, -2.0f, 8388659, i, 30.0f, 100.0f, 0.0f);
        } else {
            d2 = tzg.d(-2, -2.0f, 51, i, 30.0f, 100.0f, 0.0f);
        }
        addView(textView2, d2);
        if (z2) {
            id9 id9Var = new id9(context);
            this.d = id9Var;
            qsd.X(id9Var, ord.Bi, krdVar);
            id9Var.setText(qo6.M0(2131754479, null));
            if (z) {
                d3 = tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f);
            } else {
                d3 = tzg.d(-2, 28.0f, 53, 0.0f, 16.0f, 14.0f, 0.0f);
            }
            addView(id9Var, d3);
            TextView textView3 = new TextView(context);
            this.e = textView3;
            textView3.setGravity(17);
            kl4.w(textView3, ord.Ai, krdVar, 1, 14.0f);
            textView3.setText(qo6.M0(2131744308, null));
            if (z) {
                d4 = tzg.i(-2.0f, 28.0f, 8388661, 0.0f, 16.0f, 14.0f, 0.0f);
            } else {
                d4 = tzg.d(-2, 28.0f, 53, 0.0f, 16.0f, 14.0f, 0.0f);
            }
            addView(textView3, d4);
        }
        setWillNotDraw(false);
        updateColors();
    }

    public static void a(ArrayList arrayList, rsd rsdVar) {
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.wi));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.xi));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.zi));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.k6));
        arrayList.add(new ssd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, rsdVar, ord.If));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.Ci));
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
                    zw4 zw4Var = new zw4(ord.k6, this.M);
                    int i3 = this.H;
                    spannableStringBuilder.setSpan(zw4Var, i3, this.I + i3, 33);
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
            textView2.setText(qo6.G(i4, "EmojiCount", new Object[0]));
        } else {
            textView2.setText(qo6.G(i4, "Stickers", new Object[0]));
        }
        this.w = z;
        if (this.a) {
            boolean z6 = this.s;
            id9 id9Var = this.d;
            if (z6) {
                id9Var.setVisibility(0);
                if (!z3 && !q57.e0(this.x).E0(stickerSetCovered.set.id, true)) {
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
                        id9Var.setVisibility(0);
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
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(id9Var, property, f4);
                    if (this.r) {
                        f5 = 0.0f;
                    } else {
                        f5 = 1.0f;
                    }
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(id9Var, property2, f5);
                    if (!this.r) {
                        f7 = 1.0f;
                    }
                    animatorSet3.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ObjectAnimator.ofFloat(id9Var, property3, f7));
                    this.h.addListener(new ng4(this));
                    this.h.setInterpolator(new OvershootInterpolator(1.02f));
                    this.h.start();
                    return;
                } else if (z4) {
                    textView3.setVisibility(0);
                    textView3.setAlpha(1.0f);
                    textView3.setScaleX(1.0f);
                    textView3.setScaleY(1.0f);
                    id9Var.setVisibility(4);
                    id9Var.setAlpha(0.0f);
                    id9Var.setScaleX(0.0f);
                    id9Var.setScaleY(0.0f);
                    return;
                } else {
                    id9Var.setVisibility(0);
                    id9Var.setAlpha(1.0f);
                    id9Var.setScaleX(1.0f);
                    id9Var.setScaleY(1.0f);
                    textView3.setVisibility(4);
                    textView3.setAlpha(0.0f);
                    textView3.setScaleX(0.0f);
                    textView3.setScaleY(0.0f);
                    return;
                }
            }
            id9Var.setVisibility(8);
        }
    }

    public final void d(int i, CharSequence charSequence) {
        this.J = charSequence;
        this.K = i;
        krd krdVar = this.M;
        if (charSequence != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.J);
            try {
                spannableStringBuilder.setSpan(new zw4(ord.k6, krdVar), 0, this.K, 33);
                spannableStringBuilder.setSpan(new zw4(ord.If, krdVar), this.K, this.J.length(), 33);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg4.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(60.0f), 1073741824));
        if (this.a) {
            int measuredWidth = this.d.getMeasuredWidth();
            TextView textView = this.e;
            int measuredWidth2 = textView.getMeasuredWidth();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
            if (measuredWidth2 < measuredWidth) {
                layoutParams.rightMargin = g19.h(measuredWidth, measuredWidth2, 2, an.M(14.0f));
            } else {
                layoutParams.rightMargin = an.M(14.0f);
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
        id9 id9Var;
        if (this.a && (id9Var = this.d) != null) {
            int i = ord.wi;
            krd krdVar = this.M;
            id9Var.setProgressColor(ord.u0(i, krdVar));
            int u0 = ord.u0(ord.xi, krdVar);
            int u02 = ord.u0(ord.zi, krdVar);
            if (!this.N || this.O != u0 || this.P != u02) {
                this.N = true;
                this.O = u0;
                this.P = u02;
                id9Var.setBackground(grd.e(u0, 14.0f));
            }
            id9Var.invalidate();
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

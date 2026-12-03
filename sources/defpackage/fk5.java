package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public class fk5 extends FrameLayout {
    public final xb a;
    public final ImageView b;
    public View c;
    public AnimatorSet d;
    public Runnable e;
    public final byte f;
    public final boolean h;
    public float n;
    public float r;
    public int s;
    public long w;
    public boolean x;
    Path y;

    public fk5(int i, rtb rtbVar, Context context, boolean z) {
        super(context);
        int i2;
        float f;
        float f2;
        float f3;
        int i3;
        int i4;
        float f4;
        float f5;
        this.w = 2000L;
        this.f = i;
        this.h = z;
        xb xbVar = new xb(context, (byte) 18);
        this.a = xbVar;
        int i5 = wtb.gg;
        uub.X(xbVar, i5, rtbVar);
        xbVar.setTextSize(1, 14.0f);
        xbVar.setMaxLines(2);
        if (i != 7 && i != 8 && i != 9) {
            if (i == 4) {
                xbVar.setMaxWidth(ol.M(280.0f));
            } else {
                xbVar.setMaxWidth(ol.M(250.0f));
            }
        } else {
            xbVar.setMaxWidth(ol.M(310.0f));
        }
        if (i == 3) {
            xbVar.setGravity(19);
            int M = ol.M(5.0f);
            i2 = wtb.hg;
            ShapeDrawable b0 = wtb.b0(M, wtb.v0(i2, rtbVar));
            qub M2 = uub.M(i2);
            xbVar.setBackground(b0);
            uub.j(xbVar, b0, M2, null, rtbVar);
            xbVar.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
            if (z) {
                f4 = 6.0f;
            } else {
                f4 = 0.0f;
            }
            if (z) {
                f5 = 0.0f;
            } else {
                f5 = 6.0f;
            }
            addView(xbVar, sye.d(-2, 30.0f, 51, 0.0f, f4, 0.0f, f5));
        } else {
            xbVar.setGravity(51);
            int M3 = ol.M(10.0f);
            i2 = wtb.hg;
            ShapeDrawable b02 = wtb.b0(M3, wtb.v0(i2, rtbVar));
            qub M4 = uub.M(i2);
            xbVar.setBackground(b02);
            uub.j(xbVar, b02, M4, null, rtbVar);
            if (i == 0) {
                f = 54.0f;
            } else {
                f = 12.0f;
            }
            xbVar.setPadding(ol.M(f), ol.M(9.0f), ol.M(12.0f), ol.M(10.0f));
            if (z) {
                f2 = 6.0f;
            } else {
                f2 = 0.0f;
            }
            if (z) {
                f3 = 0.0f;
            } else {
                f3 = 6.0f;
            }
            addView(xbVar, sye.d(-2, -2.0f, 51, 0.0f, f2, 0.0f, f3));
        }
        if (i == 0) {
            xbVar.setText(of6.M0(2131753747, null));
            ImageView imageView = new ImageView(context);
            imageView.setImageResource(2131232815);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            uub.s(imageView, i5, rtbVar, PorterDuff.Mode.MULTIPLY);
            addView(imageView, sye.d(38, 34.0f, 51, 7.0f, 7.0f, 0.0f, 0.0f));
        }
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        if (z) {
            i3 = 2131232812;
        } else {
            i3 = 2131232811;
        }
        imageView2.setImageResource(i3);
        uub.s(imageView2, i2, rtbVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            i4 = 48;
        } else {
            i4 = 80;
        }
        addView(imageView2, sye.d(14, 6.0f, i4 | 3, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        if (getTag() == null) {
            return;
        }
        setTag(null);
        Runnable runnable = this.e;
        if (runnable != null) {
            ol.r(runnable);
            this.e = null;
        }
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.d = animatorSet2;
        boolean z = this.x;
        Property property = View.ALPHA;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 1.0f, 0.5f), ObjectAnimator.ofFloat(this, View.SCALE_X, 1.0f, 0.5f));
            this.d.setDuration(150L);
            this.d.setInterpolator(j63.f);
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(this, property, 0.0f));
            this.d.setDuration(300L);
        }
        this.d.addListener(new bk5(this, (byte) 1));
        this.d.start();
    }

    public final void b() {
        float f;
        xb xbVar = this.a;
        uub.q(xbVar);
        ImageView imageView = this.b;
        uub.q(imageView);
        xbVar.setTextColor(-1);
        imageView.setColorFilter(new PorterDuffColorFilter(-366530760, PorterDuff.Mode.MULTIPLY));
        byte b = this.f;
        if (b != 7 && b != 8) {
            f = 3.0f;
        } else {
            f = 6.0f;
        }
        xbVar.setBackground(wtb.b0(ol.M(f), -366530760));
    }

    public final void c(View view) {
        if (this.c != view && getTag() == null) {
            Runnable runnable = this.e;
            if (runnable != null) {
                ol.r(runnable);
                this.e = null;
            }
            d(view);
            this.c = view;
            AnimatorSet animatorSet = this.d;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.d = null;
            }
            setTag(1);
            setVisibility(0);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.d = animatorSet2;
            boolean z = this.x;
            Property property = View.ALPHA;
            if (z) {
                ImageView imageView = this.b;
                setPivotX((imageView.getMeasuredWidth() / 2.0f) + imageView.getX());
                setPivotY((imageView.getMeasuredHeight() / 2.0f) + imageView.getY());
                this.d.playTogether(ObjectAnimator.ofFloat(this, property, 0.0f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_Y, 0.5f, 1.0f), ObjectAnimator.ofFloat(this, View.SCALE_X, 0.5f, 1.0f));
                this.d.setDuration(350L);
                this.d.setInterpolator(j63.h);
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(this, property, 0.0f, 1.0f));
                this.d.setDuration(300L);
            }
            this.d.addListener(new bk5(this, (byte) 0));
            this.d.start();
        } else if (getTag() != null) {
            d(view);
        }
    }

    public final void d(android.view.View r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fk5.d(android.view.View):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public float getBaseTranslationY() {
        return this.n;
    }

    public ld2 getMessageCell() {
        return null;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setBottomOffset(int i) {
        this.s = i;
    }

    public void setExtraTranslationY(float f) {
        this.r = f;
        setTranslationY(f + this.n);
    }

    public void setOverrideText(String str) {
        this.a.setText(str);
    }

    public void setShowingDuration(long j) {
        this.w = j;
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setUseScale(boolean z) {
        this.x = z;
    }

    public void setVisibleListener(ck5 ck5Var) {
    }

    public fk5(Context context, int i) {
        this(i, null, context, false);
    }
}

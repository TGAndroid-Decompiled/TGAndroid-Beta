package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.List;
public final class ib8 extends LinearLayout {
    public final yi9[] a;
    public hb8 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    public ib8(Context context, boolean z) {
        super(context);
        Object[] objArr;
        Object[] objArr2;
        float f;
        float f2;
        List list = t31.a;
        this.a = new yi9[list.size() + 2];
        Paint paint = new Paint(1);
        this.c = paint;
        this.f = 1;
        this.h = -1;
        this.n = 0.0f;
        setOrientation(0);
        setGravity(16);
        setWillNotDraw(false);
        setClipToPadding(false);
        paint.setColor(822083583);
        this.d = list.size() - (!z ? 1 : 0);
        int i = 0;
        int i2 = 0;
        while (true) {
            List list2 = t31.a;
            if (i < list2.size() + 2) {
                yi9[] yi9VarArr = this.a;
                if (i == 0) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                if (i == list2.size() + 1) {
                    objArr2 = 1;
                } else {
                    objArr2 = null;
                }
                ImageView imageView = new ImageView(getContext());
                if (objArr != null) {
                    f = 0.0f;
                } else {
                    f = 8.0f;
                }
                int M = cn.M(f);
                int M2 = cn.M(8.0f);
                if (objArr2 != null) {
                    f2 = 0.0f;
                } else {
                    f2 = 8.0f;
                }
                imageView.setPadding(M, M2, cn.M(f2), cn.M(8.0f));
                imageView.setLayoutParams(eff.l(1.0f, 0, 40));
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                yi9VarArr[i2] = imageView;
                if (i == 0) {
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final ib8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ib8 ib8Var = this.b;
                            switch (b) {
                                case 0:
                                    ib8Var.b.a();
                                    return;
                                default:
                                    ib8Var.b.z();
                                    return;
                            }
                        }
                    });
                } else if (i > 0 && i <= list2.size()) {
                    t31 t31Var = (t31) list2.get(i - 1);
                    if (z || !(t31Var instanceof n31)) {
                        this.a[i2].f(t31Var.d(), 28, 28, null);
                        this.a[i2].setOnClickListener(new wf(this, i2, t31Var, (byte) 11));
                    } else {
                        i++;
                    }
                } else if (i == list2.size() + 1) {
                    this.a[i2].setImageResource(2131232057);
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final ib8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ib8 ib8Var = this.b;
                            switch (b) {
                                case 0:
                                    ib8Var.b.a();
                                    return;
                                default:
                                    ib8Var.b.z();
                                    return;
                            }
                        }
                    });
                }
                addView(this.a[i2]);
                i2++;
                i++;
            } else {
                return;
            }
        }
    }

    public final void a(int i) {
        if (i >= 0) {
            yi9[] yi9VarArr = this.a;
            if (i < yi9VarArr.length) {
                if (this.r == null || this.h != i) {
                    yi9 yi9Var = yi9VarArr[i];
                    if (yi9Var != null) {
                        Drawable drawable = yi9Var.getDrawable();
                        if (drawable instanceof vi9) {
                            vi9 vi9Var = (vi9) drawable;
                            vi9Var.I(0);
                            vi9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            cn.P3(yi9VarArr[this.d + 1], 2131232057);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(k93.f);
                        this.r.addUpdateListener(new qg6(this, (byte) 12));
                        this.r.addListener(new a58(this, (byte) 2));
                        this.r.start();
                    }
                }
            }
        }
    }

    public final void b(int i) {
        a(i);
        this.b.w().i(i - 1, true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2 || motionEvent.getAction() == 1) {
            float x = motionEvent.getX();
            motionEvent.getY();
            for (int i = 1; i < getChildCount() - 1; i++) {
                View childAt = getChildAt(i);
                if (x >= childAt.getLeft() && x <= childAt.getRight()) {
                    if (this.r != null) {
                        if (this.h != i) {
                            a(i);
                            post(new he(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new he(childAt, (byte) 3));
                        return true;
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        yi9 yi9Var;
        float f;
        float f2;
        float f3;
        super.onDraw(canvas);
        int i = this.f;
        yi9[] yi9VarArr = this.a;
        yi9 yi9Var2 = yi9VarArr[i];
        int i2 = this.h;
        if (i2 != -1) {
            yi9Var = yi9VarArr[i2];
        } else {
            yi9Var = null;
        }
        float f4 = 0.0f;
        if (yi9Var != null) {
            f = this.n;
        } else {
            f = 0.0f;
        }
        float f5 = 1.0f;
        if (f > 0.25f && f < 0.75f) {
            f5 = (f <= 0.25f || f >= 0.5f) ? pl4.y(0.75f, f, 0.25f, 1.0f) : (0.5f - f) / 0.25f;
        }
        float M = (cn.M(3.0f) * f5) + (Math.min((yi9Var2.getWidth() - yi9Var2.getPaddingLeft()) - yi9Var2.getPaddingRight(), (yi9Var2.getHeight() - yi9Var2.getPaddingTop()) - yi9Var2.getPaddingBottom()) / 2.0f) + cn.M(3.0f);
        float width = (yi9Var2.getWidth() / 2.0f) + yi9Var2.getX();
        int i3 = this.f;
        int i4 = this.d;
        if (i3 == i4 + 1) {
            f2 = cn.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f6 = f2 + width;
        if (yi9Var != null) {
            f3 = (yi9Var.getWidth() / 2.0f) + yi9Var.getX();
        } else {
            f3 = 0.0f;
        }
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f4 = cn.M(4.0f);
        }
        canvas.drawCircle(cn.V1(f6, f3 + f4, f), (yi9Var2.getHeight() / 2.0f) + yi9Var2.getY(), M, this.c);
    }

    public void setDelegate(hb8 hb8Var) {
        this.b = hb8Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            cn.P3(this.a[this.d + 1], 2131232057);
        }
        invalidate();
    }
}

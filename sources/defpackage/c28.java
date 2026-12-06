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
public final class c28 extends LinearLayout {
    public final g99[] a;
    public b28 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    public c28(Context context, boolean z) {
        super(context);
        Object[] objArr;
        Object[] objArr2;
        float f;
        float f2;
        List list = z11.a;
        this.a = new g99[list.size() + 2];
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
            List list2 = z11.a;
            if (i < list2.size() + 2) {
                g99[] g99VarArr = this.a;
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
                int M = ul.M(f);
                int M2 = ul.M(8.0f);
                if (objArr2 != null) {
                    f2 = 0.0f;
                } else {
                    f2 = 8.0f;
                }
                imageView.setPadding(M, M2, ul.M(f2), ul.M(8.0f));
                imageView.setLayoutParams(n0f.l(1.0f, 0, 40));
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                g99VarArr[i2] = imageView;
                if (i == 0) {
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final c28 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            c28 c28Var = this.b;
                            switch (b) {
                                case 0:
                                    c28Var.b.a();
                                    return;
                                default:
                                    c28Var.b.z();
                                    return;
                            }
                        }
                    });
                } else if (i > 0 && i <= list2.size()) {
                    z11 z11Var = (z11) list2.get(i - 1);
                    if (z || !(z11Var instanceof t11)) {
                        this.a[i2].f(z11Var.d(), 28, 28, null);
                        this.a[i2].setOnClickListener(new oe(this, i2, z11Var, (byte) 11));
                    } else {
                        i++;
                    }
                } else if (i == list2.size() + 1) {
                    this.a[i2].setImageResource(2131232050);
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final c28 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            c28 c28Var = this.b;
                            switch (b) {
                                case 0:
                                    c28Var.b.a();
                                    return;
                                default:
                                    c28Var.b.z();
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
            g99[] g99VarArr = this.a;
            if (i < g99VarArr.length) {
                if (this.r == null || this.h != i) {
                    g99 g99Var = g99VarArr[i];
                    if (g99Var != null) {
                        Drawable drawable = g99Var.getDrawable();
                        if (drawable instanceof d99) {
                            d99 d99Var = (d99) drawable;
                            d99Var.I(0);
                            d99Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            ul.N3(g99VarArr[this.d + 1], 2131232050);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(n63.f);
                        this.r.addUpdateListener(new ud6(this, (byte) 6));
                        this.r.addListener(new xw4(this, (byte) 27));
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
                            post(new gd(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new gd(childAt, (byte) 3));
                        return true;
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        g99 g99Var;
        float f;
        float f2;
        float f3;
        super.onDraw(canvas);
        int i = this.f;
        g99[] g99VarArr = this.a;
        g99 g99Var2 = g99VarArr[i];
        int i2 = this.h;
        if (i2 != -1) {
            g99Var = g99VarArr[i2];
        } else {
            g99Var = null;
        }
        float f4 = 0.0f;
        if (g99Var != null) {
            f = this.n;
        } else {
            f = 0.0f;
        }
        float f5 = 1.0f;
        if (f > 0.25f && f < 0.75f) {
            f5 = (f <= 0.25f || f >= 0.5f) ? xg4.x(0.75f, f, 0.25f, 1.0f) : (0.5f - f) / 0.25f;
        }
        float M = (ul.M(3.0f) * f5) + (Math.min((g99Var2.getWidth() - g99Var2.getPaddingLeft()) - g99Var2.getPaddingRight(), (g99Var2.getHeight() - g99Var2.getPaddingTop()) - g99Var2.getPaddingBottom()) / 2.0f) + ul.M(3.0f);
        float width = (g99Var2.getWidth() / 2.0f) + g99Var2.getX();
        int i3 = this.f;
        int i4 = this.d;
        if (i3 == i4 + 1) {
            f2 = ul.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f6 = f2 + width;
        if (g99Var != null) {
            f3 = (g99Var.getWidth() / 2.0f) + g99Var.getX();
        } else {
            f3 = 0.0f;
        }
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f4 = ul.M(4.0f);
        }
        canvas.drawCircle(ul.T1(f6, f3 + f4, f), (g99Var2.getHeight() / 2.0f) + g99Var2.getY(), M, this.c);
    }

    public void setDelegate(b28 b28Var) {
        this.b = b28Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            ul.N3(this.a[this.d + 1], 2131232050);
        }
        invalidate();
    }
}

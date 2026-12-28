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
public final class j48 extends LinearLayout {
    public final sa9[] a;
    public i48 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    public j48(Context context, boolean z) {
        super(context);
        Object[] objArr;
        Object[] objArr2;
        float f;
        float f2;
        List list = n21.a;
        this.a = new sa9[list.size() + 2];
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
            List list2 = n21.a;
            if (i < list2.size() + 2) {
                sa9[] sa9VarArr = this.a;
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
                int M = nm.M(f);
                int M2 = nm.M(8.0f);
                if (objArr2 != null) {
                    f2 = 0.0f;
                } else {
                    f2 = 8.0f;
                }
                imageView.setPadding(M, M2, nm.M(f2), nm.M(8.0f));
                imageView.setLayoutParams(nqh.l(1.0f, 0, 40));
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                sa9VarArr[i2] = imageView;
                if (i == 0) {
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final j48 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            j48 j48Var = this.b;
                            switch (b) {
                                case 0:
                                    j48Var.b.a();
                                    return;
                                default:
                                    j48Var.b.z();
                                    return;
                            }
                        }
                    });
                } else if (i > 0 && i <= list2.size()) {
                    n21 n21Var = (n21) list2.get(i - 1);
                    if (z || !(n21Var instanceof h21)) {
                        this.a[i2].f(n21Var.d(), 28, 28, null);
                        this.a[i2].setOnClickListener(new yf(this, i2, n21Var, (byte) 11));
                    } else {
                        i++;
                    }
                } else if (i == list2.size() + 1) {
                    this.a[i2].setImageResource(2131232057);
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final j48 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            j48 j48Var = this.b;
                            switch (b) {
                                case 0:
                                    j48Var.b.a();
                                    return;
                                default:
                                    j48Var.b.z();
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
            sa9[] sa9VarArr = this.a;
            if (i < sa9VarArr.length) {
                if (this.r == null || this.h != i) {
                    sa9 sa9Var = sa9VarArr[i];
                    if (sa9Var != null) {
                        Drawable drawable = sa9Var.getDrawable();
                        if (drawable instanceof pa9) {
                            pa9 pa9Var = (pa9) drawable;
                            pa9Var.I(0);
                            pa9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            nm.Q3(sa9VarArr[this.d + 1], 2131232057);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(h63.f);
                        this.r.addUpdateListener(new ja6(this, (byte) 12));
                        this.r.addListener(new gx7(this, (byte) 3));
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
                            post(new de(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new de(childAt, (byte) 3));
                        return true;
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        sa9 sa9Var;
        float f;
        float f2;
        float f3;
        super.onDraw(canvas);
        int i = this.f;
        sa9[] sa9VarArr = this.a;
        sa9 sa9Var2 = sa9VarArr[i];
        int i2 = this.h;
        if (i2 != -1) {
            sa9Var = sa9VarArr[i2];
        } else {
            sa9Var = null;
        }
        float f4 = 0.0f;
        if (sa9Var != null) {
            f = this.n;
        } else {
            f = 0.0f;
        }
        float f5 = 1.0f;
        if (f > 0.25f && f < 0.75f) {
            f5 = (f <= 0.25f || f >= 0.5f) ? rh4.y(0.75f, f, 0.25f, 1.0f) : (0.5f - f) / 0.25f;
        }
        float M = (nm.M(3.0f) * f5) + (Math.min((sa9Var2.getWidth() - sa9Var2.getPaddingLeft()) - sa9Var2.getPaddingRight(), (sa9Var2.getHeight() - sa9Var2.getPaddingTop()) - sa9Var2.getPaddingBottom()) / 2.0f) + nm.M(3.0f);
        float width = (sa9Var2.getWidth() / 2.0f) + sa9Var2.getX();
        int i3 = this.f;
        int i4 = this.d;
        if (i3 == i4 + 1) {
            f2 = nm.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f6 = f2 + width;
        if (sa9Var != null) {
            f3 = (sa9Var.getWidth() / 2.0f) + sa9Var.getX();
        } else {
            f3 = 0.0f;
        }
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f4 = nm.M(4.0f);
        }
        canvas.drawCircle(nm.V1(f6, f3 + f4, f), (sa9Var2.getHeight() / 2.0f) + sa9Var2.getY(), M, this.c);
    }

    public void setDelegate(i48 i48Var) {
        this.b = i48Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            nm.Q3(this.a[this.d + 1], 2131232057);
        }
        invalidate();
    }
}

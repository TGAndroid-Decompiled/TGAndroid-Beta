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
public final class dc8 extends LinearLayout {
    public final tj9[] a;
    public cc8 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    public dc8(Context context, boolean z) {
        super(context);
        Object[] objArr;
        Object[] objArr2;
        float f;
        float f2;
        List list = p31.a;
        this.a = new tj9[list.size() + 2];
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
            List list2 = p31.a;
            if (i < list2.size() + 2) {
                tj9[] tj9VarArr = this.a;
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
                int M = an.M(f);
                int M2 = an.M(8.0f);
                if (objArr2 != null) {
                    f2 = 0.0f;
                } else {
                    f2 = 8.0f;
                }
                imageView.setPadding(M, M2, an.M(f2), an.M(8.0f));
                imageView.setLayoutParams(tzg.l(1.0f, 0, 40));
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                tj9VarArr[i2] = imageView;
                if (i == 0) {
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final dc8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            dc8 dc8Var = this.b;
                            switch (b) {
                                case 0:
                                    dc8Var.b.a();
                                    return;
                                default:
                                    dc8Var.b.z();
                                    return;
                            }
                        }
                    });
                } else if (i > 0 && i <= list2.size()) {
                    p31 p31Var = (p31) list2.get(i - 1);
                    if (z || !(p31Var instanceof j31)) {
                        this.a[i2].f(p31Var.d(), 28, 28, null);
                        this.a[i2].setOnClickListener(new vf(this, i2, p31Var, (byte) 11));
                    } else {
                        i++;
                    }
                } else if (i == list2.size() + 1) {
                    this.a[i2].setImageResource(2131232057);
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final dc8 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            dc8 dc8Var = this.b;
                            switch (b) {
                                case 0:
                                    dc8Var.b.a();
                                    return;
                                default:
                                    dc8Var.b.z();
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
            tj9[] tj9VarArr = this.a;
            if (i < tj9VarArr.length) {
                if (this.r == null || this.h != i) {
                    tj9 tj9Var = tj9VarArr[i];
                    if (tj9Var != null) {
                        Drawable drawable = tj9Var.getDrawable();
                        if (drawable instanceof qj9) {
                            qj9 qj9Var = (qj9) drawable;
                            qj9Var.I(0);
                            qj9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            an.Q3(tj9VarArr[this.d + 1], 2131232057);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(d93.f);
                        this.r.addUpdateListener(new lg6(this, (byte) 12));
                        this.r.addListener(new j58(this, (byte) 2));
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
        tj9 tj9Var;
        float f;
        float f2;
        float f3;
        super.onDraw(canvas);
        int i = this.f;
        tj9[] tj9VarArr = this.a;
        tj9 tj9Var2 = tj9VarArr[i];
        int i2 = this.h;
        if (i2 != -1) {
            tj9Var = tj9VarArr[i2];
        } else {
            tj9Var = null;
        }
        float f4 = 0.0f;
        if (tj9Var != null) {
            f = this.n;
        } else {
            f = 0.0f;
        }
        float f5 = 1.0f;
        if (f > 0.25f && f < 0.75f) {
            f5 = (f <= 0.25f || f >= 0.5f) ? kl4.y(0.75f, f, 0.25f, 1.0f) : (0.5f - f) / 0.25f;
        }
        float M = (an.M(3.0f) * f5) + (Math.min((tj9Var2.getWidth() - tj9Var2.getPaddingLeft()) - tj9Var2.getPaddingRight(), (tj9Var2.getHeight() - tj9Var2.getPaddingTop()) - tj9Var2.getPaddingBottom()) / 2.0f) + an.M(3.0f);
        float width = (tj9Var2.getWidth() / 2.0f) + tj9Var2.getX();
        int i3 = this.f;
        int i4 = this.d;
        if (i3 == i4 + 1) {
            f2 = an.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f6 = f2 + width;
        if (tj9Var != null) {
            f3 = (tj9Var.getWidth() / 2.0f) + tj9Var.getX();
        } else {
            f3 = 0.0f;
        }
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f4 = an.M(4.0f);
        }
        canvas.drawCircle(an.V1(f6, f3 + f4, f), (tj9Var2.getHeight() / 2.0f) + tj9Var2.getY(), M, this.c);
    }

    public void setDelegate(cc8 cc8Var) {
        this.b = cc8Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            an.Q3(this.a[this.d + 1], 2131232057);
        }
        invalidate();
    }
}

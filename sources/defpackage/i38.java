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
public final class i38 extends LinearLayout {
    public final la9[] a;
    public h38 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    public i38(Context context, boolean z) {
        super(context);
        Object[] objArr;
        Object[] objArr2;
        float f;
        float f2;
        List list = e21.a;
        this.a = new la9[list.size() + 2];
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
            List list2 = e21.a;
            if (i < list2.size() + 2) {
                la9[] la9VarArr = this.a;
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
                int M = bm.M(f);
                int M2 = bm.M(8.0f);
                if (objArr2 != null) {
                    f2 = 0.0f;
                } else {
                    f2 = 8.0f;
                }
                imageView.setPadding(M, M2, bm.M(f2), bm.M(8.0f));
                imageView.setLayoutParams(k1f.l(1.0f, 0, 40));
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                la9VarArr[i2] = imageView;
                if (i == 0) {
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final i38 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            i38 i38Var = this.b;
                            switch (b) {
                                case 0:
                                    i38Var.b.a();
                                    return;
                                default:
                                    i38Var.b.z();
                                    return;
                            }
                        }
                    });
                } else if (i > 0 && i <= list2.size()) {
                    e21 e21Var = (e21) list2.get(i - 1);
                    if (z || !(e21Var instanceof y11)) {
                        this.a[i2].f(e21Var.d(), 28, 28, null);
                        this.a[i2].setOnClickListener(new ue(this, i2, e21Var, (byte) 11));
                    } else {
                        i++;
                    }
                } else if (i == list2.size() + 1) {
                    this.a[i2].setImageResource(2131232052);
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final i38 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            i38 i38Var = this.b;
                            switch (b) {
                                case 0:
                                    i38Var.b.a();
                                    return;
                                default:
                                    i38Var.b.z();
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
            la9[] la9VarArr = this.a;
            if (i < la9VarArr.length) {
                if (this.r == null || this.h != i) {
                    la9 la9Var = la9VarArr[i];
                    if (la9Var != null) {
                        Drawable drawable = la9Var.getDrawable();
                        if (drawable instanceof ia9) {
                            ia9 ia9Var = (ia9) drawable;
                            ia9Var.I(0);
                            ia9Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            bm.O3(la9VarArr[this.d + 1], 2131232052);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(t63.f);
                        this.r.addUpdateListener(new oe6(this, (byte) 10));
                        this.r.addListener(new cx4(this, (byte) 29));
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
        la9 la9Var;
        float f;
        float f2;
        float f3;
        super.onDraw(canvas);
        int i = this.f;
        la9[] la9VarArr = this.a;
        la9 la9Var2 = la9VarArr[i];
        int i2 = this.h;
        if (i2 != -1) {
            la9Var = la9VarArr[i2];
        } else {
            la9Var = null;
        }
        float f4 = 0.0f;
        if (la9Var != null) {
            f = this.n;
        } else {
            f = 0.0f;
        }
        float f5 = 1.0f;
        if (f > 0.25f && f < 0.75f) {
            f5 = (f <= 0.25f || f >= 0.5f) ? bh4.x(0.75f, f, 0.25f, 1.0f) : (0.5f - f) / 0.25f;
        }
        float M = (bm.M(3.0f) * f5) + (Math.min((la9Var2.getWidth() - la9Var2.getPaddingLeft()) - la9Var2.getPaddingRight(), (la9Var2.getHeight() - la9Var2.getPaddingTop()) - la9Var2.getPaddingBottom()) / 2.0f) + bm.M(3.0f);
        float width = (la9Var2.getWidth() / 2.0f) + la9Var2.getX();
        int i3 = this.f;
        int i4 = this.d;
        if (i3 == i4 + 1) {
            f2 = bm.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f6 = f2 + width;
        if (la9Var != null) {
            f3 = (la9Var.getWidth() / 2.0f) + la9Var.getX();
        } else {
            f3 = 0.0f;
        }
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f4 = bm.M(4.0f);
        }
        canvas.drawCircle(bm.U1(f6, f3 + f4, f), (la9Var2.getHeight() / 2.0f) + la9Var2.getY(), M, this.c);
    }

    public void setDelegate(h38 h38Var) {
        this.b = h38Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            bm.O3(this.a[this.d + 1], 2131232052);
        }
        invalidate();
    }
}

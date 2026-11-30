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
public final class mx7 extends LinearLayout {
    public final m49[] a;
    public lx7 b;
    public final Paint c;
    public final int d;
    public boolean e;
    public int f;
    public int h;
    public float n;
    public ValueAnimator r;

    public mx7(Context context, boolean z) {
        super(context);
        Object[] objArr;
        Object[] objArr2;
        float f;
        float f2;
        List list = w01.a;
        this.a = new m49[list.size() + 2];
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
            List list2 = w01.a;
            if (i < list2.size() + 2) {
                m49[] m49VarArr = this.a;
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
                int M = gl.M(f);
                int M2 = gl.M(8.0f);
                if (objArr2 != null) {
                    f2 = 0.0f;
                } else {
                    f2 = 8.0f;
                }
                imageView.setPadding(M, M2, gl.M(f2), gl.M(8.0f));
                imageView.setLayoutParams(que.l(1.0f, 0, 40));
                imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                m49VarArr[i2] = imageView;
                if (i == 0) {
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final mx7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            mx7 mx7Var = this.b;
                            switch (b) {
                                case 0:
                                    mx7Var.b.a();
                                    return;
                                default:
                                    mx7Var.b.z();
                                    return;
                            }
                        }
                    });
                } else if (i > 0 && i <= list2.size()) {
                    w01 w01Var = (w01) list2.get(i - 1);
                    if (z || !(w01Var instanceof q01)) {
                        this.a[i2].f(w01Var.d(), 28, 28, null);
                        this.a[i2].setOnClickListener(new zd(this, i2, w01Var, (byte) 11));
                    } else {
                        i++;
                    }
                } else if (i == list2.size() + 1) {
                    this.a[i2].setImageResource(2131232050);
                    this.a[i2].setOnClickListener(new View.OnClickListener(this) {
                        public final mx7 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            mx7 mx7Var = this.b;
                            switch (b) {
                                case 0:
                                    mx7Var.b.a();
                                    return;
                                default:
                                    mx7Var.b.z();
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
            m49[] m49VarArr = this.a;
            if (i < m49VarArr.length) {
                if (this.r == null || this.h != i) {
                    m49 m49Var = m49VarArr[i];
                    if (m49Var != null) {
                        Drawable drawable = m49Var.getDrawable();
                        if (drawable instanceof j49) {
                            j49 j49Var = (j49) drawable;
                            j49Var.H(0);
                            j49Var.start();
                        }
                    }
                    ValueAnimator valueAnimator = this.r;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (this.f != i) {
                        if (this.e) {
                            this.e = false;
                            gl.M3(m49VarArr[this.d + 1], 2131232050);
                        }
                        this.h = i;
                        this.n = 0.0f;
                        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
                        this.r = duration;
                        duration.setInterpolator(t43.f);
                        this.r.addUpdateListener(new zh4(this, (byte) 29));
                        this.r.addListener(new yd5(this, (byte) 21));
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
                            post(new uc(childAt, (byte) 3));
                            return true;
                        }
                    } else if (this.f != i) {
                        a(i);
                        post(new uc(childAt, (byte) 3));
                        return true;
                    }
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        m49 m49Var;
        float f;
        float f2;
        float f3;
        super.onDraw(canvas);
        int i = this.f;
        m49[] m49VarArr = this.a;
        m49 m49Var2 = m49VarArr[i];
        int i2 = this.h;
        if (i2 != -1) {
            m49Var = m49VarArr[i2];
        } else {
            m49Var = null;
        }
        float f4 = 0.0f;
        if (m49Var != null) {
            f = this.n;
        } else {
            f = 0.0f;
        }
        float f5 = 1.0f;
        if (f > 0.25f && f < 0.75f) {
            f5 = (f <= 0.25f || f >= 0.5f) ? me4.x(0.75f, f, 0.25f, 1.0f) : (0.5f - f) / 0.25f;
        }
        float M = (gl.M(3.0f) * f5) + (Math.min((m49Var2.getWidth() - m49Var2.getPaddingLeft()) - m49Var2.getPaddingRight(), (m49Var2.getHeight() - m49Var2.getPaddingTop()) - m49Var2.getPaddingBottom()) / 2.0f) + gl.M(3.0f);
        float width = (m49Var2.getWidth() / 2.0f) + m49Var2.getX();
        int i3 = this.f;
        int i4 = this.d;
        if (i3 == i4 + 1) {
            f2 = gl.M(4.0f);
        } else {
            f2 = 0.0f;
        }
        float f6 = f2 + width;
        if (m49Var != null) {
            f3 = (m49Var.getWidth() / 2.0f) + m49Var.getX();
        } else {
            f3 = 0.0f;
        }
        int i5 = this.h;
        if (i5 != -1 && i5 == i4 + 1) {
            f4 = gl.M(4.0f);
        }
        canvas.drawCircle(gl.S1(f6, f3 + f4, f), (m49Var2.getHeight() / 2.0f) + m49Var2.getY(), M, this.c);
    }

    public void setDelegate(lx7 lx7Var) {
        this.b = lx7Var;
    }

    public void setSelectedIndex(int i) {
        this.f = i;
        if (this.e) {
            this.e = false;
            gl.M3(this.a[this.d + 1], 2131232050);
        }
        invalidate();
    }
}

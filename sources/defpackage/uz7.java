package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
public final class uz7 extends FrameLayout implements jr7 {
    public static final List x = Arrays.asList(new rz7(0, 1, 20, 0), new rz7(0, 2, 20, 40), new rz7(1, 0, 0, 20), new rz7(1, 2, 60, 40), new rz7(2, 0, 40, 20), new rz7(2, 1, 40, 60));
    public int a;
    public final u69 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final tz7 f;
    public sz7 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public uz7(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final uz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                uz7 uz7Var = this.b;
                switch (b) {
                    case 0:
                        uz7Var.h.a();
                        return;
                    case 1:
                        uz7Var.d((uz7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        uz7Var.h.b();
                        return;
                    case 3:
                        uz7Var.h.t();
                        return;
                    default:
                        uz7Var.h.D();
                        return;
                }
            }
        });
        addView(view, uxe.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624136, 24, 24, null);
        r69 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.K(20);
        animatedDrawable.H(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final uz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                uz7 uz7Var = this.b;
                switch (b) {
                    case 0:
                        uz7Var.h.a();
                        return;
                    case 1:
                        uz7Var.d((uz7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        uz7Var.h.b();
                        return;
                    case 3:
                        uz7Var.h.t();
                        return;
                    default:
                        uz7Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        addView((View) imageView, uxe.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232407);
        imageView2.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final uz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                uz7 uz7Var = this.b;
                switch (b) {
                    case 0:
                        uz7Var.h.a();
                        return;
                    case 1:
                        uz7Var.d((uz7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        uz7Var.h.b();
                        return;
                    case 3:
                        uz7Var.h.t();
                        return;
                    default:
                        uz7Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, uxe.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232050);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(ctb.f0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final uz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                uz7 uz7Var = this.b;
                switch (b) {
                    case 0:
                        uz7Var.h.a();
                        return;
                    case 1:
                        uz7Var.d((uz7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        uz7Var.h.b();
                        return;
                    case 3:
                        uz7Var.h.t();
                        return;
                    default:
                        uz7Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        addView(imageView3, uxe.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        tz7 tz7Var = new tz7(context);
        this.f = tz7Var;
        tz7Var.setCurrent(true);
        tz7Var.setOnClickListener(new View.OnClickListener(this) {
            public final uz7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                uz7 uz7Var = this.b;
                switch (b) {
                    case 0:
                        uz7Var.h.a();
                        return;
                    case 1:
                        uz7Var.d((uz7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        uz7Var.h.b();
                        return;
                    case 3:
                        uz7Var.h.t();
                        return;
                    default:
                        uz7Var.h.D();
                        return;
                }
            }
        });
        addView(tz7Var, uxe.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232050;
        }
        if (this.s != i) {
            this.s = i;
            gl.M3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        tz7 tz7Var = this.f;
        rectF.set(gl.M(8.0f) + tz7Var.getLeft(), tz7Var.getTop(), gl.M(8.0f) + tz7Var.getRight(), tz7Var.getBottom());
    }

    public final void c(View view) {
        if (view.getVisibility() != 8) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int i = this.r + layoutParams.leftMargin;
            this.r = i;
            view.layout(i, (getMeasuredHeight() - layoutParams.height) / 2, this.r + layoutParams.width, (getMeasuredHeight() + layoutParams.height) / 2);
            this.r = layoutParams.width + layoutParams.rightMargin + this.r;
        }
    }

    public final void d(int i, boolean z) {
        int i2 = this.a;
        this.a = i;
        List list = x;
        u69 u69Var = this.b;
        if (i2 == i) {
            r69 animatedDrawable = u69Var.getAnimatedDrawable();
            rz7 rz7Var = (rz7) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                rz7 rz7Var2 = (rz7) it.next();
                if (this.a == rz7Var2.b) {
                    rz7Var = rz7Var2;
                    break;
                }
            }
            animatedDrawable.H(rz7Var.d);
            animatedDrawable.K(rz7Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        rz7 rz7Var3 = (rz7) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            rz7 rz7Var4 = (rz7) it2.next();
            if (i2 == rz7Var4.a && this.a == rz7Var4.b) {
                rz7Var3 = rz7Var4;
                break;
            }
        }
        r69 animatedDrawable2 = u69Var.getAnimatedDrawable();
        animatedDrawable2.H(rz7Var3.c);
        animatedDrawable2.K(rz7Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == nr7.F5 && (str = this.w) != null) {
            setTypeface(str);
            this.w = null;
        }
    }

    public final void e(int i, boolean z) {
        int i2;
        if (this.n == i) {
            return;
        }
        this.n = i;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    i2 = 2131232295;
                } else {
                    i2 = 2131232298;
                }
            } else {
                i2 = 2131232297;
            }
        } else {
            i2 = 2131232296;
        }
        ImageView imageView = this.c;
        if (z) {
            gl.M3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public wz1 getEmojiButton() {
        return null;
    }

    public tz7 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.e().b(this, nr7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.e().n(this, nr7.F5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        tz7 tz7Var = this.f;
        tz7Var.layout(measuredWidth - tz7Var.getMeasuredWidth(), (getMeasuredHeight() - tz7Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (tz7Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            tz7 tz7Var = this.f;
            if (childAt == tz7Var) {
                tz7Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            } else {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                childAt.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824));
                paddingLeft -= (childAt.getMeasuredWidth() + layoutParams.leftMargin) + layoutParams.rightMargin;
            }
        }
        setMeasuredDimension(size, size2);
    }

    public void setAlignment(int i) {
        d(i, false);
    }

    public void setDelegate(sz7 sz7Var) {
        this.h = sz7Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        tz7 tz7Var = this.f;
        if (tz7Var != null) {
            for (d08 d08Var : d08.a()) {
                if (d08Var.a.equals(str)) {
                    tz7Var.setTypeface(d08Var.b());
                    String str2 = d08Var.c;
                    if (str2 == null) {
                        str2 = ve6.N0(d08Var.b);
                    }
                    tz7Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(f08 f08Var) {
    }
}

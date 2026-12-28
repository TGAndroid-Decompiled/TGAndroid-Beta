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
public final class g48 extends FrameLayout implements uv7 {
    public static final List x = Arrays.asList(new d48(0, 1, 20, 0), new d48(0, 2, 20, 40), new d48(1, 0, 0, 20), new d48(1, 2, 60, 40), new d48(2, 0, 40, 20), new d48(2, 1, 40, 60));
    public int a;
    public final sa9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final f48 f;
    public e48 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public g48(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final g48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                g48 g48Var = this.b;
                switch (b) {
                    case 0:
                        g48Var.h.a();
                        return;
                    case 1:
                        g48Var.d((g48Var.a + 1) % 3, true);
                        return;
                    case 2:
                        g48Var.h.b();
                        return;
                    case 3:
                        g48Var.h.t();
                        return;
                    default:
                        g48Var.h.D();
                        return;
                }
            }
        });
        addView(view, nqh.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624154, 24, 24, null);
        pa9 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final g48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                g48 g48Var = this.b;
                switch (b) {
                    case 0:
                        g48Var.h.a();
                        return;
                    case 1:
                        g48Var.d((g48Var.a + 1) % 3, true);
                        return;
                    case 2:
                        g48Var.h.b();
                        return;
                    case 3:
                        g48Var.h.t();
                        return;
                    default:
                        g48Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        addView((View) imageView, nqh.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232414);
        imageView2.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final g48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                g48 g48Var = this.b;
                switch (b) {
                    case 0:
                        g48Var.h.a();
                        return;
                    case 1:
                        g48Var.d((g48Var.a + 1) % 3, true);
                        return;
                    case 2:
                        g48Var.h.b();
                        return;
                    case 3:
                        g48Var.h.t();
                        return;
                    default:
                        g48Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, nqh.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232057);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(aje.d0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final g48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                g48 g48Var = this.b;
                switch (b) {
                    case 0:
                        g48Var.h.a();
                        return;
                    case 1:
                        g48Var.d((g48Var.a + 1) % 3, true);
                        return;
                    case 2:
                        g48Var.h.b();
                        return;
                    case 3:
                        g48Var.h.t();
                        return;
                    default:
                        g48Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        addView(imageView3, nqh.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        f48 f48Var = new f48(context);
        this.f = f48Var;
        f48Var.setCurrent(true);
        f48Var.setOnClickListener(new View.OnClickListener(this) {
            public final g48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                g48 g48Var = this.b;
                switch (b) {
                    case 0:
                        g48Var.h.a();
                        return;
                    case 1:
                        g48Var.d((g48Var.a + 1) % 3, true);
                        return;
                    case 2:
                        g48Var.h.b();
                        return;
                    case 3:
                        g48Var.h.t();
                        return;
                    default:
                        g48Var.h.D();
                        return;
                }
            }
        });
        addView(f48Var, nqh.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232057;
        }
        if (this.s != i) {
            this.s = i;
            nm.Q3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        f48 f48Var = this.f;
        rectF.set(nm.M(8.0f) + f48Var.getLeft(), f48Var.getTop(), nm.M(8.0f) + f48Var.getRight(), f48Var.getBottom());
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
        sa9 sa9Var = this.b;
        if (i2 == i) {
            pa9 animatedDrawable = sa9Var.getAnimatedDrawable();
            d48 d48Var = (d48) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                d48 d48Var2 = (d48) it.next();
                if (this.a == d48Var2.b) {
                    d48Var = d48Var2;
                    break;
                }
            }
            animatedDrawable.I(d48Var.d);
            animatedDrawable.L(d48Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        d48 d48Var3 = (d48) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            d48 d48Var4 = (d48) it2.next();
            if (i2 == d48Var4.a && this.a == d48Var4.b) {
                d48Var3 = d48Var4;
                break;
            }
        }
        pa9 animatedDrawable2 = sa9Var.getAnimatedDrawable();
        animatedDrawable2.I(d48Var3.c);
        animatedDrawable2.L(d48Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == yv7.L5 && (str = this.w) != null) {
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
                    i2 = 2131232302;
                } else {
                    i2 = 2131232305;
                }
            } else {
                i2 = 2131232304;
            }
        } else {
            i2 = 2131232303;
        }
        ImageView imageView = this.c;
        if (z) {
            nm.Q3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public m02 getEmojiButton() {
        return null;
    }

    public f48 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.L5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.L5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        f48 f48Var = this.f;
        f48Var.layout(measuredWidth - f48Var.getMeasuredWidth(), (getMeasuredHeight() - f48Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (f48Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            f48 f48Var = this.f;
            if (childAt == f48Var) {
                f48Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(e48 e48Var) {
        this.h = e48Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        f48 f48Var = this.f;
        if (f48Var != null) {
            for (p48 p48Var : p48.a()) {
                if (p48Var.a.equals(str)) {
                    f48Var.setTypeface(p48Var.b());
                    String str2 = p48Var.c;
                    if (str2 == null) {
                        str2 = ki6.N0(p48Var.b);
                    }
                    f48Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(r48 r48Var) {
    }
}

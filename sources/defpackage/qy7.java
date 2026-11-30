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
public final class qy7 extends FrameLayout implements hq7 {
    public static final List x = Arrays.asList(new ny7(0, 1, 20, 0), new ny7(0, 2, 20, 40), new ny7(1, 0, 0, 20), new ny7(1, 2, 60, 40), new ny7(2, 0, 40, 20), new ny7(2, 1, 40, 60));
    public int a;
    public final s59 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final py7 f;
    public oy7 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public qy7(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final qy7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qy7 qy7Var = this.b;
                switch (b) {
                    case 0:
                        qy7Var.h.a();
                        return;
                    case 1:
                        qy7Var.d((qy7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        qy7Var.h.b();
                        return;
                    case 3:
                        qy7Var.h.t();
                        return;
                    default:
                        qy7Var.h.D();
                        return;
                }
            }
        });
        addView(view, rwe.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624136, 24, 24, null);
        p59 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.K(20);
        animatedDrawable.H(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final qy7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qy7 qy7Var = this.b;
                switch (b) {
                    case 0:
                        qy7Var.h.a();
                        return;
                    case 1:
                        qy7Var.d((qy7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        qy7Var.h.b();
                        return;
                    case 3:
                        qy7Var.h.t();
                        return;
                    default:
                        qy7Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(hl.M(2.0f), hl.M(2.0f), hl.M(2.0f), hl.M(2.0f));
        addView((View) imageView, rwe.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232407);
        imageView2.setPadding(hl.M(1.0f), hl.M(1.0f), hl.M(1.0f), hl.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final qy7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qy7 qy7Var = this.b;
                switch (b) {
                    case 0:
                        qy7Var.h.a();
                        return;
                    case 1:
                        qy7Var.d((qy7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        qy7Var.h.b();
                        return;
                    case 3:
                        qy7Var.h.t();
                        return;
                    default:
                        qy7Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, rwe.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232050);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(xrb.f0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final qy7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qy7 qy7Var = this.b;
                switch (b) {
                    case 0:
                        qy7Var.h.a();
                        return;
                    case 1:
                        qy7Var.d((qy7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        qy7Var.h.b();
                        return;
                    case 3:
                        qy7Var.h.t();
                        return;
                    default:
                        qy7Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(hl.M(2.0f), hl.M(2.0f), hl.M(2.0f), hl.M(2.0f));
        addView(imageView3, rwe.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        py7 py7Var = new py7(context);
        this.f = py7Var;
        py7Var.setCurrent(true);
        py7Var.setOnClickListener(new View.OnClickListener(this) {
            public final qy7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                qy7 qy7Var = this.b;
                switch (b) {
                    case 0:
                        qy7Var.h.a();
                        return;
                    case 1:
                        qy7Var.d((qy7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        qy7Var.h.b();
                        return;
                    case 3:
                        qy7Var.h.t();
                        return;
                    default:
                        qy7Var.h.D();
                        return;
                }
            }
        });
        addView(py7Var, rwe.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232050;
        }
        if (this.s != i) {
            this.s = i;
            hl.M3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        py7 py7Var = this.f;
        rectF.set(hl.M(8.0f) + py7Var.getLeft(), py7Var.getTop(), hl.M(8.0f) + py7Var.getRight(), py7Var.getBottom());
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
        s59 s59Var = this.b;
        if (i2 == i) {
            p59 animatedDrawable = s59Var.getAnimatedDrawable();
            ny7 ny7Var = (ny7) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ny7 ny7Var2 = (ny7) it.next();
                if (this.a == ny7Var2.b) {
                    ny7Var = ny7Var2;
                    break;
                }
            }
            animatedDrawable.H(ny7Var.d);
            animatedDrawable.K(ny7Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        ny7 ny7Var3 = (ny7) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ny7 ny7Var4 = (ny7) it2.next();
            if (i2 == ny7Var4.a && this.a == ny7Var4.b) {
                ny7Var3 = ny7Var4;
                break;
            }
        }
        p59 animatedDrawable2 = s59Var.getAnimatedDrawable();
        animatedDrawable2.H(ny7Var3.c);
        animatedDrawable2.K(ny7Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == lq7.F5 && (str = this.w) != null) {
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
            hl.M3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public lz1 getEmojiButton() {
        return null;
    }

    public py7 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.F5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        py7 py7Var = this.f;
        py7Var.layout(measuredWidth - py7Var.getMeasuredWidth(), (getMeasuredHeight() - py7Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (py7Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            py7 py7Var = this.f;
            if (childAt == py7Var) {
                py7Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(oy7 oy7Var) {
        this.h = oy7Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        py7 py7Var = this.f;
        if (py7Var != null) {
            for (zy7 zy7Var : zy7.a()) {
                if (zy7Var.a.equals(str)) {
                    py7Var.setTypeface(zy7Var.b());
                    String str2 = zy7Var.c;
                    if (str2 == null) {
                        str2 = xd6.N0(zy7Var.b);
                    }
                    py7Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(bz7 bz7Var) {
    }
}

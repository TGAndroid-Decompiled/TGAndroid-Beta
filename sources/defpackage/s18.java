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
public final class s18 extends FrameLayout implements nt7 {
    public static final List x = Arrays.asList(new p18(0, 1, 20, 0), new p18(0, 2, 20, 40), new p18(1, 0, 0, 20), new p18(1, 2, 60, 40), new p18(2, 0, 40, 20), new p18(2, 1, 40, 60));
    public int a;
    public final x89 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final r18 f;
    public q18 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public s18(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final s18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                s18 s18Var = this.b;
                switch (b) {
                    case 0:
                        s18Var.h.a();
                        return;
                    case 1:
                        s18Var.d((s18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        s18Var.h.b();
                        return;
                    case 3:
                        s18Var.h.t();
                        return;
                    default:
                        s18Var.h.D();
                        return;
                }
            }
        });
        addView(view, j0f.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624136, 24, 24, null);
        u89 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final s18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                s18 s18Var = this.b;
                switch (b) {
                    case 0:
                        s18Var.h.a();
                        return;
                    case 1:
                        s18Var.d((s18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        s18Var.h.b();
                        return;
                    case 3:
                        s18Var.h.t();
                        return;
                    default:
                        s18Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        addView((View) imageView, j0f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232407);
        imageView2.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final s18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                s18 s18Var = this.b;
                switch (b) {
                    case 0:
                        s18Var.h.a();
                        return;
                    case 1:
                        s18Var.d((s18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        s18Var.h.b();
                        return;
                    case 3:
                        s18Var.h.t();
                        return;
                    default:
                        s18Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, j0f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232050);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(lvb.f0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final s18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                s18 s18Var = this.b;
                switch (b) {
                    case 0:
                        s18Var.h.a();
                        return;
                    case 1:
                        s18Var.d((s18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        s18Var.h.b();
                        return;
                    case 3:
                        s18Var.h.t();
                        return;
                    default:
                        s18Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        addView(imageView3, j0f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        r18 r18Var = new r18(context);
        this.f = r18Var;
        r18Var.setCurrent(true);
        r18Var.setOnClickListener(new View.OnClickListener(this) {
            public final s18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                s18 s18Var = this.b;
                switch (b) {
                    case 0:
                        s18Var.h.a();
                        return;
                    case 1:
                        s18Var.d((s18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        s18Var.h.b();
                        return;
                    case 3:
                        s18Var.h.t();
                        return;
                    default:
                        s18Var.h.D();
                        return;
                }
            }
        });
        addView(r18Var, j0f.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232050;
        }
        if (this.s != i) {
            this.s = i;
            pl.N3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        r18 r18Var = this.f;
        rectF.set(pl.M(8.0f) + r18Var.getLeft(), r18Var.getTop(), pl.M(8.0f) + r18Var.getRight(), r18Var.getBottom());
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
        x89 x89Var = this.b;
        if (i2 == i) {
            u89 animatedDrawable = x89Var.getAnimatedDrawable();
            p18 p18Var = (p18) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                p18 p18Var2 = (p18) it.next();
                if (this.a == p18Var2.b) {
                    p18Var = p18Var2;
                    break;
                }
            }
            animatedDrawable.I(p18Var.d);
            animatedDrawable.L(p18Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        p18 p18Var3 = (p18) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            p18 p18Var4 = (p18) it2.next();
            if (i2 == p18Var4.a && this.a == p18Var4.b) {
                p18Var3 = p18Var4;
                break;
            }
        }
        u89 animatedDrawable2 = x89Var.getAnimatedDrawable();
        animatedDrawable2.I(p18Var3.c);
        animatedDrawable2.L(p18Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == rt7.H5 && (str = this.w) != null) {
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
            pl.N3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public j02 getEmojiButton() {
        return null;
    }

    public r18 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        r18 r18Var = this.f;
        r18Var.layout(measuredWidth - r18Var.getMeasuredWidth(), (getMeasuredHeight() - r18Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (r18Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            r18 r18Var = this.f;
            if (childAt == r18Var) {
                r18Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(q18 q18Var) {
        this.h = q18Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        r18 r18Var = this.f;
        if (r18Var != null) {
            for (b28 b28Var : b28.a()) {
                if (b28Var.a.equals(str)) {
                    r18Var.setTypeface(b28Var.b());
                    String str2 = b28Var.c;
                    if (str2 == null) {
                        str2 = ag6.N0(b28Var.b);
                    }
                    r18Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(d28 d28Var) {
    }
}

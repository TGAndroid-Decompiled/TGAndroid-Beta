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
public final class l08 extends FrameLayout implements as7 {
    public static final List x = Arrays.asList(new i08(0, 1, 20, 0), new i08(0, 2, 20, 40), new i08(1, 0, 0, 20), new i08(1, 2, 60, 40), new i08(2, 0, 40, 20), new i08(2, 1, 40, 60));
    public int a;
    public final o79 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final k08 f;
    public j08 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public l08(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final l08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                l08 l08Var = this.b;
                switch (b) {
                    case 0:
                        l08Var.h.a();
                        return;
                    case 1:
                        l08Var.d((l08Var.a + 1) % 3, true);
                        return;
                    case 2:
                        l08Var.h.b();
                        return;
                    case 3:
                        l08Var.h.t();
                        return;
                    default:
                        l08Var.h.D();
                        return;
                }
            }
        });
        addView(view, sye.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624136, 24, 24, null);
        l79 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final l08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                l08 l08Var = this.b;
                switch (b) {
                    case 0:
                        l08Var.h.a();
                        return;
                    case 1:
                        l08Var.d((l08Var.a + 1) % 3, true);
                        return;
                    case 2:
                        l08Var.h.b();
                        return;
                    case 3:
                        l08Var.h.t();
                        return;
                    default:
                        l08Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        addView((View) imageView, sye.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232407);
        imageView2.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final l08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                l08 l08Var = this.b;
                switch (b) {
                    case 0:
                        l08Var.h.a();
                        return;
                    case 1:
                        l08Var.d((l08Var.a + 1) % 3, true);
                        return;
                    case 2:
                        l08Var.h.b();
                        return;
                    case 3:
                        l08Var.h.t();
                        return;
                    default:
                        l08Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, sye.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232050);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(wtb.f0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final l08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                l08 l08Var = this.b;
                switch (b) {
                    case 0:
                        l08Var.h.a();
                        return;
                    case 1:
                        l08Var.d((l08Var.a + 1) % 3, true);
                        return;
                    case 2:
                        l08Var.h.b();
                        return;
                    case 3:
                        l08Var.h.t();
                        return;
                    default:
                        l08Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        addView(imageView3, sye.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        k08 k08Var = new k08(context);
        this.f = k08Var;
        k08Var.setCurrent(true);
        k08Var.setOnClickListener(new View.OnClickListener(this) {
            public final l08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                l08 l08Var = this.b;
                switch (b) {
                    case 0:
                        l08Var.h.a();
                        return;
                    case 1:
                        l08Var.d((l08Var.a + 1) % 3, true);
                        return;
                    case 2:
                        l08Var.h.b();
                        return;
                    case 3:
                        l08Var.h.t();
                        return;
                    default:
                        l08Var.h.D();
                        return;
                }
            }
        });
        addView(k08Var, sye.p(-2, -2, 0.0f, 21));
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
        k08 k08Var = this.f;
        rectF.set(pl.M(8.0f) + k08Var.getLeft(), k08Var.getTop(), pl.M(8.0f) + k08Var.getRight(), k08Var.getBottom());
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
        o79 o79Var = this.b;
        if (i2 == i) {
            l79 animatedDrawable = o79Var.getAnimatedDrawable();
            i08 i08Var = (i08) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                i08 i08Var2 = (i08) it.next();
                if (this.a == i08Var2.b) {
                    i08Var = i08Var2;
                    break;
                }
            }
            animatedDrawable.I(i08Var.d);
            animatedDrawable.L(i08Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        i08 i08Var3 = (i08) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            i08 i08Var4 = (i08) it2.next();
            if (i2 == i08Var4.a && this.a == i08Var4.b) {
                i08Var3 = i08Var4;
                break;
            }
        }
        l79 animatedDrawable2 = o79Var.getAnimatedDrawable();
        animatedDrawable2.I(i08Var3.c);
        animatedDrawable2.L(i08Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == es7.F5 && (str = this.w) != null) {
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

    public k02 getEmojiButton() {
        return null;
    }

    public k08 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.e().b(this, es7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.e().n(this, es7.F5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        k08 k08Var = this.f;
        k08Var.layout(measuredWidth - k08Var.getMeasuredWidth(), (getMeasuredHeight() - k08Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (k08Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            k08 k08Var = this.f;
            if (childAt == k08Var) {
                k08Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(j08 j08Var) {
        this.h = j08Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        k08 k08Var = this.f;
        if (k08Var != null) {
            for (u08 u08Var : u08.a()) {
                if (u08Var.a.equals(str)) {
                    k08Var.setTypeface(u08Var.b());
                    String str2 = u08Var.c;
                    if (str2 == null) {
                        str2 = qf6.N0(u08Var.b);
                    }
                    k08Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(w08 w08Var) {
    }
}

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
public final class k08 extends FrameLayout implements zr7 {
    public static final List x = Arrays.asList(new h08(0, 1, 20, 0), new h08(0, 2, 20, 40), new h08(1, 0, 0, 20), new h08(1, 2, 60, 40), new h08(2, 0, 40, 20), new h08(2, 1, 40, 60));
    public int a;
    public final n79 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final j08 f;
    public i08 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public k08(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final k08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                k08 k08Var = this.b;
                switch (b) {
                    case 0:
                        k08Var.h.a();
                        return;
                    case 1:
                        k08Var.d((k08Var.a + 1) % 3, true);
                        return;
                    case 2:
                        k08Var.h.b();
                        return;
                    case 3:
                        k08Var.h.t();
                        return;
                    default:
                        k08Var.h.D();
                        return;
                }
            }
        });
        addView(view, sye.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624136, 24, 24, null);
        k79 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final k08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                k08 k08Var = this.b;
                switch (b) {
                    case 0:
                        k08Var.h.a();
                        return;
                    case 1:
                        k08Var.d((k08Var.a + 1) % 3, true);
                        return;
                    case 2:
                        k08Var.h.b();
                        return;
                    case 3:
                        k08Var.h.t();
                        return;
                    default:
                        k08Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(2.0f));
        addView((View) imageView, sye.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232407);
        imageView2.setPadding(ol.M(1.0f), ol.M(1.0f), ol.M(1.0f), ol.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final k08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                k08 k08Var = this.b;
                switch (b) {
                    case 0:
                        k08Var.h.a();
                        return;
                    case 1:
                        k08Var.d((k08Var.a + 1) % 3, true);
                        return;
                    case 2:
                        k08Var.h.b();
                        return;
                    case 3:
                        k08Var.h.t();
                        return;
                    default:
                        k08Var.h.D();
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
            public final k08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                k08 k08Var = this.b;
                switch (b) {
                    case 0:
                        k08Var.h.a();
                        return;
                    case 1:
                        k08Var.d((k08Var.a + 1) % 3, true);
                        return;
                    case 2:
                        k08Var.h.b();
                        return;
                    case 3:
                        k08Var.h.t();
                        return;
                    default:
                        k08Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(2.0f));
        addView(imageView3, sye.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        j08 j08Var = new j08(context);
        this.f = j08Var;
        j08Var.setCurrent(true);
        j08Var.setOnClickListener(new View.OnClickListener(this) {
            public final k08 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                k08 k08Var = this.b;
                switch (b) {
                    case 0:
                        k08Var.h.a();
                        return;
                    case 1:
                        k08Var.d((k08Var.a + 1) % 3, true);
                        return;
                    case 2:
                        k08Var.h.b();
                        return;
                    case 3:
                        k08Var.h.t();
                        return;
                    default:
                        k08Var.h.D();
                        return;
                }
            }
        });
        addView(j08Var, sye.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232050;
        }
        if (this.s != i) {
            this.s = i;
            ol.M3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        j08 j08Var = this.f;
        rectF.set(ol.M(8.0f) + j08Var.getLeft(), j08Var.getTop(), ol.M(8.0f) + j08Var.getRight(), j08Var.getBottom());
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
        n79 n79Var = this.b;
        if (i2 == i) {
            k79 animatedDrawable = n79Var.getAnimatedDrawable();
            h08 h08Var = (h08) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                h08 h08Var2 = (h08) it.next();
                if (this.a == h08Var2.b) {
                    h08Var = h08Var2;
                    break;
                }
            }
            animatedDrawable.I(h08Var.d);
            animatedDrawable.L(h08Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        h08 h08Var3 = (h08) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            h08 h08Var4 = (h08) it2.next();
            if (i2 == h08Var4.a && this.a == h08Var4.b) {
                h08Var3 = h08Var4;
                break;
            }
        }
        k79 animatedDrawable2 = n79Var.getAnimatedDrawable();
        animatedDrawable2.I(h08Var3.c);
        animatedDrawable2.L(h08Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == ds7.F5 && (str = this.w) != null) {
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
            ol.M3(imageView, i2);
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

    public j08 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.e().b(this, ds7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.e().n(this, ds7.F5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        j08 j08Var = this.f;
        j08Var.layout(measuredWidth - j08Var.getMeasuredWidth(), (getMeasuredHeight() - j08Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (j08Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            j08 j08Var = this.f;
            if (childAt == j08Var) {
                j08Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(i08 i08Var) {
        this.h = i08Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        j08 j08Var = this.f;
        if (j08Var != null) {
            for (t08 t08Var : t08.a()) {
                if (t08Var.a.equals(str)) {
                    j08Var.setTypeface(t08Var.b());
                    String str2 = t08Var.c;
                    if (str2 == null) {
                        str2 = of6.N0(t08Var.b);
                    }
                    j08Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(v08 v08Var) {
    }
}

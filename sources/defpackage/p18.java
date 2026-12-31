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
public final class p18 extends FrameLayout implements ss7 {
    public static final List x = Arrays.asList(new m18(0, 1, 20, 0), new m18(0, 2, 20, 40), new m18(1, 0, 0, 20), new m18(1, 2, 60, 40), new m18(2, 0, 40, 20), new m18(2, 1, 40, 60));
    public int a;
    public final d79 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final o18 f;
    public n18 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public p18(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final p18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                p18 p18Var = this.b;
                switch (b) {
                    case 0:
                        p18Var.h.a();
                        return;
                    case 1:
                        p18Var.d((p18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        p18Var.h.b();
                        return;
                    case 3:
                        p18Var.h.t();
                        return;
                    default:
                        p18Var.h.D();
                        return;
                }
            }
        });
        addView(view, g2i.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624154, 24, 24, null);
        a79 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final p18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                p18 p18Var = this.b;
                switch (b) {
                    case 0:
                        p18Var.h.a();
                        return;
                    case 1:
                        p18Var.d((p18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        p18Var.h.b();
                        return;
                    case 3:
                        p18Var.h.t();
                        return;
                    default:
                        p18Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        addView((View) imageView, g2i.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232414);
        imageView2.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final p18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                p18 p18Var = this.b;
                switch (b) {
                    case 0:
                        p18Var.h.a();
                        return;
                    case 1:
                        p18Var.d((p18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        p18Var.h.b();
                        return;
                    case 3:
                        p18Var.h.t();
                        return;
                    default:
                        p18Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, g2i.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232057);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(ave.d0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final p18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                p18 p18Var = this.b;
                switch (b) {
                    case 0:
                        p18Var.h.a();
                        return;
                    case 1:
                        p18Var.d((p18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        p18Var.h.b();
                        return;
                    case 3:
                        p18Var.h.t();
                        return;
                    default:
                        p18Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        addView(imageView3, g2i.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        o18 o18Var = new o18(context);
        this.f = o18Var;
        o18Var.setCurrent(true);
        o18Var.setOnClickListener(new View.OnClickListener(this) {
            public final p18 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                p18 p18Var = this.b;
                switch (b) {
                    case 0:
                        p18Var.h.a();
                        return;
                    case 1:
                        p18Var.d((p18Var.a + 1) % 3, true);
                        return;
                    case 2:
                        p18Var.h.b();
                        return;
                    case 3:
                        p18Var.h.t();
                        return;
                    default:
                        p18Var.h.D();
                        return;
                }
            }
        });
        addView(o18Var, g2i.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232057;
        }
        if (this.s != i) {
            this.s = i;
            pm.Q3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        o18 o18Var = this.f;
        rectF.set(pm.M(8.0f) + o18Var.getLeft(), o18Var.getTop(), pm.M(8.0f) + o18Var.getRight(), o18Var.getBottom());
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
        d79 d79Var = this.b;
        if (i2 == i) {
            a79 animatedDrawable = d79Var.getAnimatedDrawable();
            m18 m18Var = (m18) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m18 m18Var2 = (m18) it.next();
                if (this.a == m18Var2.b) {
                    m18Var = m18Var2;
                    break;
                }
            }
            animatedDrawable.I(m18Var.d);
            animatedDrawable.L(m18Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        m18 m18Var3 = (m18) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            m18 m18Var4 = (m18) it2.next();
            if (i2 == m18Var4.a && this.a == m18Var4.b) {
                m18Var3 = m18Var4;
                break;
            }
        }
        a79 animatedDrawable2 = d79Var.getAnimatedDrawable();
        animatedDrawable2.I(m18Var3.c);
        animatedDrawable2.L(m18Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == ws7.L5 && (str = this.w) != null) {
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
            pm.Q3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public jz1 getEmojiButton() {
        return null;
    }

    public o18 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.L5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.L5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        o18 o18Var = this.f;
        o18Var.layout(measuredWidth - o18Var.getMeasuredWidth(), (getMeasuredHeight() - o18Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (o18Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            o18 o18Var = this.f;
            if (childAt == o18Var) {
                o18Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(n18 n18Var) {
        this.h = n18Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        o18 o18Var = this.f;
        if (o18Var != null) {
            for (y18 y18Var : y18.a()) {
                if (y18Var.a.equals(str)) {
                    o18Var.setTypeface(y18Var.b());
                    String str2 = y18Var.c;
                    if (str2 == null) {
                        str2 = rf6.N0(y18Var.b);
                    }
                    o18Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(a28 a28Var) {
    }
}

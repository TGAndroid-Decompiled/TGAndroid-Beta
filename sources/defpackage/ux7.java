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
public final class ux7 extends FrameLayout implements kp7 {
    public static final List x = Arrays.asList(new rx7(0, 1, 20, 0), new rx7(0, 2, 20, 40), new rx7(1, 0, 0, 20), new rx7(1, 2, 60, 40), new rx7(2, 0, 40, 20), new rx7(2, 1, 40, 60));
    public int a;
    public final t49 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final tx7 f;
    public sx7 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public ux7(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final ux7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ux7 ux7Var = this.b;
                switch (b) {
                    case 0:
                        ux7Var.h.a();
                        return;
                    case 1:
                        ux7Var.d((ux7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        ux7Var.h.b();
                        return;
                    case 3:
                        ux7Var.h.t();
                        return;
                    default:
                        ux7Var.h.D();
                        return;
                }
            }
        });
        addView(view, dve.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624134, 24, 24, null);
        q49 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.K(20);
        animatedDrawable.H(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ux7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ux7 ux7Var = this.b;
                switch (b) {
                    case 0:
                        ux7Var.h.a();
                        return;
                    case 1:
                        ux7Var.d((ux7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        ux7Var.h.b();
                        return;
                    case 3:
                        ux7Var.h.t();
                        return;
                    default:
                        ux7Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(hm.L(2.0f), hm.L(2.0f), hm.L(2.0f), hm.L(2.0f));
        addView((View) imageView, dve.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232405);
        imageView2.setPadding(hm.L(1.0f), hm.L(1.0f), hm.L(1.0f), hm.L(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final ux7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ux7 ux7Var = this.b;
                switch (b) {
                    case 0:
                        ux7Var.h.a();
                        return;
                    case 1:
                        ux7Var.d((ux7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        ux7Var.h.b();
                        return;
                    case 3:
                        ux7Var.h.t();
                        return;
                    default:
                        ux7Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, dve.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232048);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(brb.f0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final ux7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ux7 ux7Var = this.b;
                switch (b) {
                    case 0:
                        ux7Var.h.a();
                        return;
                    case 1:
                        ux7Var.d((ux7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        ux7Var.h.b();
                        return;
                    case 3:
                        ux7Var.h.t();
                        return;
                    default:
                        ux7Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(hm.L(2.0f), hm.L(2.0f), hm.L(2.0f), hm.L(2.0f));
        addView(imageView3, dve.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        tx7 tx7Var = new tx7(context);
        this.f = tx7Var;
        tx7Var.setCurrent(true);
        tx7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ux7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ux7 ux7Var = this.b;
                switch (b) {
                    case 0:
                        ux7Var.h.a();
                        return;
                    case 1:
                        ux7Var.d((ux7Var.a + 1) % 3, true);
                        return;
                    case 2:
                        ux7Var.h.b();
                        return;
                    case 3:
                        ux7Var.h.t();
                        return;
                    default:
                        ux7Var.h.D();
                        return;
                }
            }
        });
        addView(tx7Var, dve.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232048;
        }
        if (this.s != i) {
            this.s = i;
            hm.L3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        tx7 tx7Var = this.f;
        rectF.set(hm.L(8.0f) + tx7Var.getLeft(), tx7Var.getTop(), hm.L(8.0f) + tx7Var.getRight(), tx7Var.getBottom());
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
        t49 t49Var = this.b;
        if (i2 == i) {
            q49 animatedDrawable = t49Var.getAnimatedDrawable();
            rx7 rx7Var = (rx7) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                rx7 rx7Var2 = (rx7) it.next();
                if (this.a == rx7Var2.b) {
                    rx7Var = rx7Var2;
                    break;
                }
            }
            animatedDrawable.H(rx7Var.d);
            animatedDrawable.K(rx7Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        rx7 rx7Var3 = (rx7) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            rx7 rx7Var4 = (rx7) it2.next();
            if (i2 == rx7Var4.a && this.a == rx7Var4.b) {
                rx7Var3 = rx7Var4;
                break;
            }
        }
        q49 animatedDrawable2 = t49Var.getAnimatedDrawable();
        animatedDrawable2.H(rx7Var3.c);
        animatedDrawable2.K(rx7Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == op7.F5 && (str = this.w) != null) {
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
                    i2 = 2131232293;
                } else {
                    i2 = 2131232296;
                }
            } else {
                i2 = 2131232295;
            }
        } else {
            i2 = 2131232294;
        }
        ImageView imageView = this.c;
        if (z) {
            hm.L3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public h02 getEmojiButton() {
        return null;
    }

    public tx7 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.F5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.F5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        tx7 tx7Var = this.f;
        tx7Var.layout(measuredWidth - tx7Var.getMeasuredWidth(), (getMeasuredHeight() - tx7Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (tx7Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            tx7 tx7Var = this.f;
            if (childAt == tx7Var) {
                tx7Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(sx7 sx7Var) {
        this.h = sx7Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        tx7 tx7Var = this.f;
        if (tx7Var != null) {
            for (dy7 dy7Var : dy7.a()) {
                if (dy7Var.a.equals(str)) {
                    tx7Var.setTypeface(dy7Var.b());
                    String str2 = dy7Var.c;
                    if (str2 == null) {
                        str2 = nd6.N0(dy7Var.b);
                    }
                    tx7Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(fy7 fy7Var) {
    }
}

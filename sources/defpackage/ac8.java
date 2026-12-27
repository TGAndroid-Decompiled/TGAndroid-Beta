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
public final class ac8 extends FrameLayout implements a38 {
    public static final List x = Arrays.asList(new xb8(0, 1, 20, 0), new xb8(0, 2, 20, 40), new xb8(1, 0, 0, 20), new xb8(1, 2, 60, 40), new xb8(2, 0, 40, 20), new xb8(2, 1, 40, 60));
    public int a;
    public final tj9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final zb8 f;
    public yb8 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public ac8(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final ac8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ac8 ac8Var = this.b;
                switch (b) {
                    case 0:
                        ac8Var.h.a();
                        return;
                    case 1:
                        ac8Var.d((ac8Var.a + 1) % 3, true);
                        return;
                    case 2:
                        ac8Var.h.b();
                        return;
                    case 3:
                        ac8Var.h.t();
                        return;
                    default:
                        ac8Var.h.D();
                        return;
                }
            }
        });
        addView(view, tzg.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624154, 24, 24, null);
        qj9 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ac8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ac8 ac8Var = this.b;
                switch (b) {
                    case 0:
                        ac8Var.h.a();
                        return;
                    case 1:
                        ac8Var.d((ac8Var.a + 1) % 3, true);
                        return;
                    case 2:
                        ac8Var.h.b();
                        return;
                    case 3:
                        ac8Var.h.t();
                        return;
                    default:
                        ac8Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        addView((View) imageView, tzg.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232414);
        imageView2.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final ac8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ac8 ac8Var = this.b;
                switch (b) {
                    case 0:
                        ac8Var.h.a();
                        return;
                    case 1:
                        ac8Var.d((ac8Var.a + 1) % 3, true);
                        return;
                    case 2:
                        ac8Var.h.b();
                        return;
                    case 3:
                        ac8Var.h.t();
                        return;
                    default:
                        ac8Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, tzg.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232057);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(ord.d0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final ac8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ac8 ac8Var = this.b;
                switch (b) {
                    case 0:
                        ac8Var.h.a();
                        return;
                    case 1:
                        ac8Var.d((ac8Var.a + 1) % 3, true);
                        return;
                    case 2:
                        ac8Var.h.b();
                        return;
                    case 3:
                        ac8Var.h.t();
                        return;
                    default:
                        ac8Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        addView(imageView3, tzg.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        zb8 zb8Var = new zb8(context);
        this.f = zb8Var;
        zb8Var.setCurrent(true);
        zb8Var.setOnClickListener(new View.OnClickListener(this) {
            public final ac8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ac8 ac8Var = this.b;
                switch (b) {
                    case 0:
                        ac8Var.h.a();
                        return;
                    case 1:
                        ac8Var.d((ac8Var.a + 1) % 3, true);
                        return;
                    case 2:
                        ac8Var.h.b();
                        return;
                    case 3:
                        ac8Var.h.t();
                        return;
                    default:
                        ac8Var.h.D();
                        return;
                }
            }
        });
        addView(zb8Var, tzg.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232057;
        }
        if (this.s != i) {
            this.s = i;
            an.Q3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        zb8 zb8Var = this.f;
        rectF.set(an.M(8.0f) + zb8Var.getLeft(), zb8Var.getTop(), an.M(8.0f) + zb8Var.getRight(), zb8Var.getBottom());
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
        tj9 tj9Var = this.b;
        if (i2 == i) {
            qj9 animatedDrawable = tj9Var.getAnimatedDrawable();
            xb8 xb8Var = (xb8) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                xb8 xb8Var2 = (xb8) it.next();
                if (this.a == xb8Var2.b) {
                    xb8Var = xb8Var2;
                    break;
                }
            }
            animatedDrawable.I(xb8Var.d);
            animatedDrawable.L(xb8Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        xb8 xb8Var3 = (xb8) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            xb8 xb8Var4 = (xb8) it2.next();
            if (i2 == xb8Var4.a && this.a == xb8Var4.b) {
                xb8Var3 = xb8Var4;
                break;
            }
        }
        qj9 animatedDrawable2 = tj9Var.getAnimatedDrawable();
        animatedDrawable2.I(xb8Var3.c);
        animatedDrawable2.L(xb8Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == e38.L5 && (str = this.w) != null) {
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
            an.Q3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public h22 getEmojiButton() {
        return null;
    }

    public zb8 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e38.e().b(this, e38.L5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.e().n(this, e38.L5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        zb8 zb8Var = this.f;
        zb8Var.layout(measuredWidth - zb8Var.getMeasuredWidth(), (getMeasuredHeight() - zb8Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (zb8Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            zb8 zb8Var = this.f;
            if (childAt == zb8Var) {
                zb8Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(yb8 yb8Var) {
        this.h = yb8Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        zb8 zb8Var = this.f;
        if (zb8Var != null) {
            for (jc8 jc8Var : jc8.a()) {
                if (jc8Var.a.equals(str)) {
                    zb8Var.setTypeface(jc8Var.b());
                    String str2 = jc8Var.c;
                    if (str2 == null) {
                        str2 = qo6.N0(jc8Var.b);
                    }
                    zb8Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(lc8 lc8Var) {
    }
}

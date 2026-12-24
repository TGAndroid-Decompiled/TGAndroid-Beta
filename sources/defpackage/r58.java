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
public final class r58 extends FrameLayout implements tw7 {
    public static final List x = Arrays.asList(new o58(0, 1, 20, 0), new o58(0, 2, 20, 40), new o58(1, 0, 0, 20), new o58(1, 2, 60, 40), new o58(2, 0, 40, 20), new o58(2, 1, 40, 60));
    public int a;
    public final fd9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final q58 f;
    public p58 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public r58(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final r58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                r58 r58Var = this.b;
                switch (b) {
                    case 0:
                        r58Var.h.a();
                        return;
                    case 1:
                        r58Var.d((r58Var.a + 1) % 3, true);
                        return;
                    case 2:
                        r58Var.h.b();
                        return;
                    case 3:
                        r58Var.h.t();
                        return;
                    default:
                        r58Var.h.D();
                        return;
                }
            }
        });
        addView(view, n6f.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624138, 24, 24, null);
        cd9 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final r58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                r58 r58Var = this.b;
                switch (b) {
                    case 0:
                        r58Var.h.a();
                        return;
                    case 1:
                        r58Var.d((r58Var.a + 1) % 3, true);
                        return;
                    case 2:
                        r58Var.h.b();
                        return;
                    case 3:
                        r58Var.h.t();
                        return;
                    default:
                        r58Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        addView((View) imageView, n6f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232413);
        imageView2.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final r58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                r58 r58Var = this.b;
                switch (b) {
                    case 0:
                        r58Var.h.a();
                        return;
                    case 1:
                        r58Var.d((r58Var.a + 1) % 3, true);
                        return;
                    case 2:
                        r58Var.h.b();
                        return;
                    case 3:
                        r58Var.h.t();
                        return;
                    default:
                        r58Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, n6f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232056);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(p0c.d0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final r58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                r58 r58Var = this.b;
                switch (b) {
                    case 0:
                        r58Var.h.a();
                        return;
                    case 1:
                        r58Var.d((r58Var.a + 1) % 3, true);
                        return;
                    case 2:
                        r58Var.h.b();
                        return;
                    case 3:
                        r58Var.h.t();
                        return;
                    default:
                        r58Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        addView(imageView3, n6f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        q58 q58Var = new q58(context);
        this.f = q58Var;
        q58Var.setCurrent(true);
        q58Var.setOnClickListener(new View.OnClickListener(this) {
            public final r58 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                r58 r58Var = this.b;
                switch (b) {
                    case 0:
                        r58Var.h.a();
                        return;
                    case 1:
                        r58Var.d((r58Var.a + 1) % 3, true);
                        return;
                    case 2:
                        r58Var.h.b();
                        return;
                    case 3:
                        r58Var.h.t();
                        return;
                    default:
                        r58Var.h.D();
                        return;
                }
            }
        });
        addView(q58Var, n6f.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232056;
        }
        if (this.s != i) {
            this.s = i;
            bm.P3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        q58 q58Var = this.f;
        rectF.set(bm.M(8.0f) + q58Var.getLeft(), q58Var.getTop(), bm.M(8.0f) + q58Var.getRight(), q58Var.getBottom());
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
        fd9 fd9Var = this.b;
        if (i2 == i) {
            cd9 animatedDrawable = fd9Var.getAnimatedDrawable();
            o58 o58Var = (o58) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                o58 o58Var2 = (o58) it.next();
                if (this.a == o58Var2.b) {
                    o58Var = o58Var2;
                    break;
                }
            }
            animatedDrawable.I(o58Var.d);
            animatedDrawable.L(o58Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        o58 o58Var3 = (o58) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            o58 o58Var4 = (o58) it2.next();
            if (i2 == o58Var4.a && this.a == o58Var4.b) {
                o58Var3 = o58Var4;
                break;
            }
        }
        cd9 animatedDrawable2 = fd9Var.getAnimatedDrawable();
        animatedDrawable2.I(o58Var3.c);
        animatedDrawable2.L(o58Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == xw7.K5 && (str = this.w) != null) {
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
                    i2 = 2131232301;
                } else {
                    i2 = 2131232304;
                }
            } else {
                i2 = 2131232303;
            }
        } else {
            i2 = 2131232302;
        }
        ImageView imageView = this.c;
        if (z) {
            bm.P3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public i02 getEmojiButton() {
        return null;
    }

    public q58 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.e().b(this, xw7.K5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.e().n(this, xw7.K5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        q58 q58Var = this.f;
        q58Var.layout(measuredWidth - q58Var.getMeasuredWidth(), (getMeasuredHeight() - q58Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (q58Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            q58 q58Var = this.f;
            if (childAt == q58Var) {
                q58Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(p58 p58Var) {
        this.h = p58Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        q58 q58Var = this.f;
        if (q58Var != null) {
            for (b68 b68Var : b68.a()) {
                if (b68Var.a.equals(str)) {
                    q58Var.setTypeface(b68Var.b());
                    String str2 = b68Var.c;
                    if (str2 == null) {
                        str2 = wi6.N0(b68Var.b);
                    }
                    q58Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(d68 d68Var) {
    }
}

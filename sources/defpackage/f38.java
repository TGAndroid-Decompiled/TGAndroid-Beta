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
public final class f38 extends FrameLayout implements zu7 {
    public static final List x = Arrays.asList(new c38(0, 1, 20, 0), new c38(0, 2, 20, 40), new c38(1, 0, 0, 20), new c38(1, 2, 60, 40), new c38(2, 0, 40, 20), new c38(2, 1, 40, 60));
    public int a;
    public final la9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final e38 f;
    public d38 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public f38(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final f38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                f38 f38Var = this.b;
                switch (b) {
                    case 0:
                        f38Var.h.a();
                        return;
                    case 1:
                        f38Var.d((f38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        f38Var.h.b();
                        return;
                    case 3:
                        f38Var.h.t();
                        return;
                    default:
                        f38Var.h.D();
                        return;
                }
            }
        });
        addView(view, k1f.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624137, 24, 24, null);
        ia9 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final f38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                f38 f38Var = this.b;
                switch (b) {
                    case 0:
                        f38Var.h.a();
                        return;
                    case 1:
                        f38Var.d((f38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        f38Var.h.b();
                        return;
                    case 3:
                        f38Var.h.t();
                        return;
                    default:
                        f38Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        addView((View) imageView, k1f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232409);
        imageView2.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final f38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                f38 f38Var = this.b;
                switch (b) {
                    case 0:
                        f38Var.h.a();
                        return;
                    case 1:
                        f38Var.d((f38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        f38Var.h.b();
                        return;
                    case 3:
                        f38Var.h.t();
                        return;
                    default:
                        f38Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, k1f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232052);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(nwb.f0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final f38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                f38 f38Var = this.b;
                switch (b) {
                    case 0:
                        f38Var.h.a();
                        return;
                    case 1:
                        f38Var.d((f38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        f38Var.h.b();
                        return;
                    case 3:
                        f38Var.h.t();
                        return;
                    default:
                        f38Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        addView(imageView3, k1f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        e38 e38Var = new e38(context);
        this.f = e38Var;
        e38Var.setCurrent(true);
        e38Var.setOnClickListener(new View.OnClickListener(this) {
            public final f38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                f38 f38Var = this.b;
                switch (b) {
                    case 0:
                        f38Var.h.a();
                        return;
                    case 1:
                        f38Var.d((f38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        f38Var.h.b();
                        return;
                    case 3:
                        f38Var.h.t();
                        return;
                    default:
                        f38Var.h.D();
                        return;
                }
            }
        });
        addView(e38Var, k1f.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232052;
        }
        if (this.s != i) {
            this.s = i;
            bm.O3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        e38 e38Var = this.f;
        rectF.set(bm.M(8.0f) + e38Var.getLeft(), e38Var.getTop(), bm.M(8.0f) + e38Var.getRight(), e38Var.getBottom());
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
        la9 la9Var = this.b;
        if (i2 == i) {
            ia9 animatedDrawable = la9Var.getAnimatedDrawable();
            c38 c38Var = (c38) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                c38 c38Var2 = (c38) it.next();
                if (this.a == c38Var2.b) {
                    c38Var = c38Var2;
                    break;
                }
            }
            animatedDrawable.I(c38Var.d);
            animatedDrawable.L(c38Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        c38 c38Var3 = (c38) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            c38 c38Var4 = (c38) it2.next();
            if (i2 == c38Var4.a && this.a == c38Var4.b) {
                c38Var3 = c38Var4;
                break;
            }
        }
        ia9 animatedDrawable2 = la9Var.getAnimatedDrawable();
        animatedDrawable2.I(c38Var3.c);
        animatedDrawable2.L(c38Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == dv7.H5 && (str = this.w) != null) {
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
                    i2 = 2131232297;
                } else {
                    i2 = 2131232300;
                }
            } else {
                i2 = 2131232299;
            }
        } else {
            i2 = 2131232298;
        }
        ImageView imageView = this.c;
        if (z) {
            bm.O3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public s02 getEmojiButton() {
        return null;
    }

    public e38 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.e().b(this, dv7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.e().n(this, dv7.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        e38 e38Var = this.f;
        e38Var.layout(measuredWidth - e38Var.getMeasuredWidth(), (getMeasuredHeight() - e38Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (e38Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            e38 e38Var = this.f;
            if (childAt == e38Var) {
                e38Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(d38 d38Var) {
        this.h = d38Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        e38 e38Var = this.f;
        if (e38Var != null) {
            for (o38 o38Var : o38.a()) {
                if (o38Var.a.equals(str)) {
                    e38Var.setTypeface(o38Var.b());
                    String str2 = o38Var.c;
                    if (str2 == null) {
                        str2 = kh6.N0(o38Var.b);
                    }
                    e38Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(q38 q38Var) {
    }
}

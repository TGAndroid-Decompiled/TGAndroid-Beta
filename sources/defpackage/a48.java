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
public final class a48 extends FrameLayout implements ov7 {
    public static final List x = Arrays.asList(new x38(0, 1, 20, 0), new x38(0, 2, 20, 40), new x38(1, 0, 0, 20), new x38(1, 2, 60, 40), new x38(2, 0, 40, 20), new x38(2, 1, 40, 60));
    public int a;
    public final hb9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final z38 f;
    public y38 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public a48(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final a48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                a48 a48Var = this.b;
                switch (b) {
                    case 0:
                        a48Var.h.a();
                        return;
                    case 1:
                        a48Var.d((a48Var.a + 1) % 3, true);
                        return;
                    case 2:
                        a48Var.h.b();
                        return;
                    case 3:
                        a48Var.h.t();
                        return;
                    default:
                        a48Var.h.D();
                        return;
                }
            }
        });
        addView(view, j3f.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624137, 24, 24, null);
        eb9 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final a48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                a48 a48Var = this.b;
                switch (b) {
                    case 0:
                        a48Var.h.a();
                        return;
                    case 1:
                        a48Var.d((a48Var.a + 1) % 3, true);
                        return;
                    case 2:
                        a48Var.h.b();
                        return;
                    case 3:
                        a48Var.h.t();
                        return;
                    default:
                        a48Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        addView((View) imageView, j3f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232409);
        imageView2.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final a48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                a48 a48Var = this.b;
                switch (b) {
                    case 0:
                        a48Var.h.a();
                        return;
                    case 1:
                        a48Var.d((a48Var.a + 1) % 3, true);
                        return;
                    case 2:
                        a48Var.h.b();
                        return;
                    case 3:
                        a48Var.h.t();
                        return;
                    default:
                        a48Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, j3f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232052);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(eyb.c0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final a48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                a48 a48Var = this.b;
                switch (b) {
                    case 0:
                        a48Var.h.a();
                        return;
                    case 1:
                        a48Var.d((a48Var.a + 1) % 3, true);
                        return;
                    case 2:
                        a48Var.h.b();
                        return;
                    case 3:
                        a48Var.h.t();
                        return;
                    default:
                        a48Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        addView(imageView3, j3f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        z38 z38Var = new z38(context);
        this.f = z38Var;
        z38Var.setCurrent(true);
        z38Var.setOnClickListener(new View.OnClickListener(this) {
            public final a48 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                a48 a48Var = this.b;
                switch (b) {
                    case 0:
                        a48Var.h.a();
                        return;
                    case 1:
                        a48Var.d((a48Var.a + 1) % 3, true);
                        return;
                    case 2:
                        a48Var.h.b();
                        return;
                    case 3:
                        a48Var.h.t();
                        return;
                    default:
                        a48Var.h.D();
                        return;
                }
            }
        });
        addView(z38Var, j3f.p(-2, -2, 0.0f, 21));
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
        z38 z38Var = this.f;
        rectF.set(bm.M(8.0f) + z38Var.getLeft(), z38Var.getTop(), bm.M(8.0f) + z38Var.getRight(), z38Var.getBottom());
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
        hb9 hb9Var = this.b;
        if (i2 == i) {
            eb9 animatedDrawable = hb9Var.getAnimatedDrawable();
            x38 x38Var = (x38) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                x38 x38Var2 = (x38) it.next();
                if (this.a == x38Var2.b) {
                    x38Var = x38Var2;
                    break;
                }
            }
            animatedDrawable.I(x38Var.d);
            animatedDrawable.L(x38Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        x38 x38Var3 = (x38) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            x38 x38Var4 = (x38) it2.next();
            if (i2 == x38Var4.a && this.a == x38Var4.b) {
                x38Var3 = x38Var4;
                break;
            }
        }
        eb9 animatedDrawable2 = hb9Var.getAnimatedDrawable();
        animatedDrawable2.I(x38Var3.c);
        animatedDrawable2.L(x38Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == sv7.H5 && (str = this.w) != null) {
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

    public p02 getEmojiButton() {
        return null;
    }

    public z38 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.e().b(this, sv7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.e().n(this, sv7.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        z38 z38Var = this.f;
        z38Var.layout(measuredWidth - z38Var.getMeasuredWidth(), (getMeasuredHeight() - z38Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (z38Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            z38 z38Var = this.f;
            if (childAt == z38Var) {
                z38Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(y38 y38Var) {
        this.h = y38Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        z38 z38Var = this.f;
        if (z38Var != null) {
            for (k48 k48Var : k48.a()) {
                if (k48Var.a.equals(str)) {
                    z38Var.setTypeface(k48Var.b());
                    String str2 = k48Var.c;
                    if (str2 == null) {
                        str2 = ii6.N0(k48Var.b);
                    }
                    z38Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(m48 m48Var) {
    }
}

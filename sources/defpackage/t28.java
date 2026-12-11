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
public final class t28 extends FrameLayout implements nu7 {
    public static final List x = Arrays.asList(new q28(0, 1, 20, 0), new q28(0, 2, 20, 40), new q28(1, 0, 0, 20), new q28(1, 2, 60, 40), new q28(2, 0, 40, 20), new q28(2, 1, 40, 60));
    public int a;
    public final ca9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final s28 f;
    public r28 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public t28(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final t28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                t28 t28Var = this.b;
                switch (b) {
                    case 0:
                        t28Var.h.a();
                        return;
                    case 1:
                        t28Var.d((t28Var.a + 1) % 3, true);
                        return;
                    case 2:
                        t28Var.h.b();
                        return;
                    case 3:
                        t28Var.h.t();
                        return;
                    default:
                        t28Var.h.D();
                        return;
                }
            }
        });
        addView(view, b1f.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624137, 24, 24, null);
        z99 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final t28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                t28 t28Var = this.b;
                switch (b) {
                    case 0:
                        t28Var.h.a();
                        return;
                    case 1:
                        t28Var.d((t28Var.a + 1) % 3, true);
                        return;
                    case 2:
                        t28Var.h.b();
                        return;
                    case 3:
                        t28Var.h.t();
                        return;
                    default:
                        t28Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(am.M(2.0f), am.M(2.0f), am.M(2.0f), am.M(2.0f));
        addView((View) imageView, b1f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232409);
        imageView2.setPadding(am.M(1.0f), am.M(1.0f), am.M(1.0f), am.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final t28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                t28 t28Var = this.b;
                switch (b) {
                    case 0:
                        t28Var.h.a();
                        return;
                    case 1:
                        t28Var.d((t28Var.a + 1) % 3, true);
                        return;
                    case 2:
                        t28Var.h.b();
                        return;
                    case 3:
                        t28Var.h.t();
                        return;
                    default:
                        t28Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, b1f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232052);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(jwb.f0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final t28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                t28 t28Var = this.b;
                switch (b) {
                    case 0:
                        t28Var.h.a();
                        return;
                    case 1:
                        t28Var.d((t28Var.a + 1) % 3, true);
                        return;
                    case 2:
                        t28Var.h.b();
                        return;
                    case 3:
                        t28Var.h.t();
                        return;
                    default:
                        t28Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(am.M(2.0f), am.M(2.0f), am.M(2.0f), am.M(2.0f));
        addView(imageView3, b1f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        s28 s28Var = new s28(context);
        this.f = s28Var;
        s28Var.setCurrent(true);
        s28Var.setOnClickListener(new View.OnClickListener(this) {
            public final t28 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                t28 t28Var = this.b;
                switch (b) {
                    case 0:
                        t28Var.h.a();
                        return;
                    case 1:
                        t28Var.d((t28Var.a + 1) % 3, true);
                        return;
                    case 2:
                        t28Var.h.b();
                        return;
                    case 3:
                        t28Var.h.t();
                        return;
                    default:
                        t28Var.h.D();
                        return;
                }
            }
        });
        addView(s28Var, b1f.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232052;
        }
        if (this.s != i) {
            this.s = i;
            am.O3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        s28 s28Var = this.f;
        rectF.set(am.M(8.0f) + s28Var.getLeft(), s28Var.getTop(), am.M(8.0f) + s28Var.getRight(), s28Var.getBottom());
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
        ca9 ca9Var = this.b;
        if (i2 == i) {
            z99 animatedDrawable = ca9Var.getAnimatedDrawable();
            q28 q28Var = (q28) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                q28 q28Var2 = (q28) it.next();
                if (this.a == q28Var2.b) {
                    q28Var = q28Var2;
                    break;
                }
            }
            animatedDrawable.I(q28Var.d);
            animatedDrawable.L(q28Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        q28 q28Var3 = (q28) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            q28 q28Var4 = (q28) it2.next();
            if (i2 == q28Var4.a && this.a == q28Var4.b) {
                q28Var3 = q28Var4;
                break;
            }
        }
        z99 animatedDrawable2 = ca9Var.getAnimatedDrawable();
        animatedDrawable2.I(q28Var3.c);
        animatedDrawable2.L(q28Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == ru7.H5 && (str = this.w) != null) {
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
            am.O3(imageView, i2);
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

    public s28 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.e().b(this, ru7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.e().n(this, ru7.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        s28 s28Var = this.f;
        s28Var.layout(measuredWidth - s28Var.getMeasuredWidth(), (getMeasuredHeight() - s28Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (s28Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            s28 s28Var = this.f;
            if (childAt == s28Var) {
                s28Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(r28 r28Var) {
        this.h = r28Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        s28 s28Var = this.f;
        if (s28Var != null) {
            for (c38 c38Var : c38.a()) {
                if (c38Var.a.equals(str)) {
                    s28Var.setTypeface(c38Var.b());
                    String str2 = c38Var.c;
                    if (str2 == null) {
                        str2 = jh6.N0(c38Var.b);
                    }
                    s28Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(e38 e38Var) {
    }
}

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
public final class pa8 extends FrameLayout implements r18 {
    public static final List x = Arrays.asList(new ma8(0, 1, 20, 0), new ma8(0, 2, 20, 40), new ma8(1, 0, 0, 20), new ma8(1, 2, 60, 40), new ma8(2, 0, 40, 20), new ma8(2, 1, 40, 60));
    public int a;
    public final ei9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final oa8 f;
    public na8 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public pa8(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final pa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pa8 pa8Var = this.b;
                switch (b) {
                    case 0:
                        pa8Var.h.a();
                        return;
                    case 1:
                        pa8Var.d((pa8Var.a + 1) % 3, true);
                        return;
                    case 2:
                        pa8Var.h.b();
                        return;
                    case 3:
                        pa8Var.h.t();
                        return;
                    default:
                        pa8Var.h.D();
                        return;
                }
            }
        });
        addView(view, zdf.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624153, 24, 24, null);
        bi9 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final pa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pa8 pa8Var = this.b;
                switch (b) {
                    case 0:
                        pa8Var.h.a();
                        return;
                    case 1:
                        pa8Var.d((pa8Var.a + 1) % 3, true);
                        return;
                    case 2:
                        pa8Var.h.b();
                        return;
                    case 3:
                        pa8Var.h.t();
                        return;
                    default:
                        pa8Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
        addView((View) imageView, zdf.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232413);
        imageView2.setPadding(cm.M(1.0f), cm.M(1.0f), cm.M(1.0f), cm.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final pa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pa8 pa8Var = this.b;
                switch (b) {
                    case 0:
                        pa8Var.h.a();
                        return;
                    case 1:
                        pa8Var.d((pa8Var.a + 1) % 3, true);
                        return;
                    case 2:
                        pa8Var.h.b();
                        return;
                    case 3:
                        pa8Var.h.t();
                        return;
                    default:
                        pa8Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, zdf.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232056);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(j6c.c0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final pa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pa8 pa8Var = this.b;
                switch (b) {
                    case 0:
                        pa8Var.h.a();
                        return;
                    case 1:
                        pa8Var.d((pa8Var.a + 1) % 3, true);
                        return;
                    case 2:
                        pa8Var.h.b();
                        return;
                    case 3:
                        pa8Var.h.t();
                        return;
                    default:
                        pa8Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
        addView(imageView3, zdf.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        oa8 oa8Var = new oa8(context);
        this.f = oa8Var;
        oa8Var.setCurrent(true);
        oa8Var.setOnClickListener(new View.OnClickListener(this) {
            public final pa8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pa8 pa8Var = this.b;
                switch (b) {
                    case 0:
                        pa8Var.h.a();
                        return;
                    case 1:
                        pa8Var.d((pa8Var.a + 1) % 3, true);
                        return;
                    case 2:
                        pa8Var.h.b();
                        return;
                    case 3:
                        pa8Var.h.t();
                        return;
                    default:
                        pa8Var.h.D();
                        return;
                }
            }
        });
        addView(oa8Var, zdf.p(-2, -2, 0.0f, 21));
    }

    public final void a(int i) {
        if (i == 0) {
            i = 2131232056;
        }
        if (this.s != i) {
            this.s = i;
            cm.O3(this.d, i);
        }
    }

    public final void b(RectF rectF) {
        oa8 oa8Var = this.f;
        rectF.set(cm.M(8.0f) + oa8Var.getLeft(), oa8Var.getTop(), cm.M(8.0f) + oa8Var.getRight(), oa8Var.getBottom());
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
        ei9 ei9Var = this.b;
        if (i2 == i) {
            bi9 animatedDrawable = ei9Var.getAnimatedDrawable();
            ma8 ma8Var = (ma8) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ma8 ma8Var2 = (ma8) it.next();
                if (this.a == ma8Var2.b) {
                    ma8Var = ma8Var2;
                    break;
                }
            }
            animatedDrawable.I(ma8Var.d);
            animatedDrawable.L(ma8Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        ma8 ma8Var3 = (ma8) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            ma8 ma8Var4 = (ma8) it2.next();
            if (i2 == ma8Var4.a && this.a == ma8Var4.b) {
                ma8Var3 = ma8Var4;
                break;
            }
        }
        bi9 animatedDrawable2 = ei9Var.getAnimatedDrawable();
        animatedDrawable2.I(ma8Var3.c);
        animatedDrawable2.L(ma8Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == v18.H5 && (str = this.w) != null) {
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
            cm.O3(imageView, i2);
        } else {
            imageView.setImageResource(i2);
        }
    }

    public View getColorClickableView() {
        return this.e;
    }

    public r12 getEmojiButton() {
        return null;
    }

    public oa8 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        oa8 oa8Var = this.f;
        oa8Var.layout(measuredWidth - oa8Var.getMeasuredWidth(), (getMeasuredHeight() - oa8Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (oa8Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            oa8 oa8Var = this.f;
            if (childAt == oa8Var) {
                oa8Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(na8 na8Var) {
        this.h = na8Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        oa8 oa8Var = this.f;
        if (oa8Var != null) {
            for (za8 za8Var : za8.a()) {
                if (za8Var.a.equals(str)) {
                    oa8Var.setTypeface(za8Var.b());
                    String str2 = za8Var.c;
                    if (str2 == null) {
                        str2 = on6.N0(za8Var.b);
                    }
                    oa8Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(bb8 bb8Var) {
    }
}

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
public final class v38 extends FrameLayout implements kv7 {
    public static final List x = Arrays.asList(new s38(0, 1, 20, 0), new s38(0, 2, 20, 40), new s38(1, 0, 0, 20), new s38(1, 2, 60, 40), new s38(2, 0, 40, 20), new s38(2, 1, 40, 60));
    public int a;
    public final db9 b;
    public final ImageView c;
    public final ImageView d;
    public final View e;
    public final u38 f;
    public t38 h;
    public int n;
    public int r;
    public int s;
    public String w;

    public v38(Context context) {
        super(context);
        this.a = 0;
        setWillNotDraw(false);
        View view = new View(context);
        this.e = view;
        view.setOnClickListener(new View.OnClickListener(this) {
            public final v38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                v38 v38Var = this.b;
                switch (b) {
                    case 0:
                        v38Var.h.a();
                        return;
                    case 1:
                        v38Var.d((v38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        v38Var.h.b();
                        return;
                    case 3:
                        v38Var.h.t();
                        return;
                    default:
                        v38Var.h.D();
                        return;
                }
            }
        });
        addView(view, x2f.d(24, 24.0f, 48, 0.0f, 0.0f, 16.0f, 0.0f));
        ?? imageView = new ImageView(context);
        this.b = imageView;
        imageView.f(2131624137, 24, 24, null);
        ab9 animatedDrawable = imageView.getAnimatedDrawable();
        animatedDrawable.h = true;
        animatedDrawable.L(20);
        animatedDrawable.I(20);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final v38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                v38 v38Var = this.b;
                switch (b) {
                    case 0:
                        v38Var.h.a();
                        return;
                    case 1:
                        v38Var.d((v38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        v38Var.h.b();
                        return;
                    case 3:
                        v38Var.h.t();
                        return;
                    default:
                        v38Var.h.D();
                        return;
                }
            }
        });
        imageView.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        addView((View) imageView, x2f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.c = imageView2;
        imageView2.setImageResource(2131232409);
        imageView2.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final v38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                v38 v38Var = this.b;
                switch (b) {
                    case 0:
                        v38Var.h.a();
                        return;
                    case 1:
                        v38Var.d((v38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        v38Var.h.b();
                        return;
                    case 3:
                        v38Var.h.t();
                        return;
                    default:
                        v38Var.h.D();
                        return;
                }
            }
        });
        addView(imageView2, x2f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setImageResource(2131232052);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1, mode));
        imageView3.setBackground(vxb.c0(1090519039, 1, -1));
        imageView3.setOnClickListener(new View.OnClickListener(this) {
            public final v38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                v38 v38Var = this.b;
                switch (b) {
                    case 0:
                        v38Var.h.a();
                        return;
                    case 1:
                        v38Var.d((v38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        v38Var.h.b();
                        return;
                    case 3:
                        v38Var.h.t();
                        return;
                    default:
                        v38Var.h.D();
                        return;
                }
            }
        });
        imageView3.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        addView(imageView3, x2f.d(28, 28.0f, 16, 0.0f, 0.0f, 16.0f, 0.0f));
        u38 u38Var = new u38(context);
        this.f = u38Var;
        u38Var.setCurrent(true);
        u38Var.setOnClickListener(new View.OnClickListener(this) {
            public final v38 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                v38 v38Var = this.b;
                switch (b) {
                    case 0:
                        v38Var.h.a();
                        return;
                    case 1:
                        v38Var.d((v38Var.a + 1) % 3, true);
                        return;
                    case 2:
                        v38Var.h.b();
                        return;
                    case 3:
                        v38Var.h.t();
                        return;
                    default:
                        v38Var.h.D();
                        return;
                }
            }
        });
        addView(u38Var, x2f.p(-2, -2, 0.0f, 21));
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
        u38 u38Var = this.f;
        rectF.set(bm.M(8.0f) + u38Var.getLeft(), u38Var.getTop(), bm.M(8.0f) + u38Var.getRight(), u38Var.getBottom());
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
        db9 db9Var = this.b;
        if (i2 == i) {
            ab9 animatedDrawable = db9Var.getAnimatedDrawable();
            s38 s38Var = (s38) list.get(0);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                s38 s38Var2 = (s38) it.next();
                if (this.a == s38Var2.b) {
                    s38Var = s38Var2;
                    break;
                }
            }
            animatedDrawable.I(s38Var.d);
            animatedDrawable.L(s38Var.d);
            if (z) {
                this.h.c(i);
                return;
            }
            return;
        }
        s38 s38Var3 = (s38) list.get(0);
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            s38 s38Var4 = (s38) it2.next();
            if (i2 == s38Var4.a && this.a == s38Var4.b) {
                s38Var3 = s38Var4;
                break;
            }
        }
        ab9 animatedDrawable2 = db9Var.getAnimatedDrawable();
        animatedDrawable2.I(s38Var3.c);
        animatedDrawable2.L(s38Var3.d);
        animatedDrawable2.start();
        if (z) {
            this.h.c(i);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == ov7.H5 && (str = this.w) != null) {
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

    public u38 getTypefaceCell() {
        return this.f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.e().b(this, ov7.H5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.e().n(this, ov7.H5);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.r = getPaddingLeft();
        c(this.e);
        c(this.b);
        c(this.c);
        c(this.d);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        u38 u38Var = this.f;
        u38Var.layout(measuredWidth - u38Var.getMeasuredWidth(), (getMeasuredHeight() - u38Var.getMeasuredHeight()) / 2, getMeasuredWidth() - getPaddingRight(), (u38Var.getMeasuredHeight() + getMeasuredHeight()) / 2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            u38 u38Var = this.f;
            if (childAt == u38Var) {
                u38Var.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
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

    public void setDelegate(t38 t38Var) {
        this.h = t38Var;
    }

    public void setOutlineType(int i) {
        e(i, false);
    }

    public void setTypeface(String str) {
        this.w = str;
        u38 u38Var = this.f;
        if (u38Var != null) {
            for (f48 f48Var : f48.a()) {
                if (f48Var.a.equals(str)) {
                    u38Var.setTypeface(f48Var.b());
                    String str2 = f48Var.c;
                    if (str2 == null) {
                        str2 = fi6.N0(f48Var.b);
                    }
                    u38Var.setText(str2);
                    return;
                }
            }
        }
    }

    public void setTypefaceListView(h48 h48Var) {
    }
}

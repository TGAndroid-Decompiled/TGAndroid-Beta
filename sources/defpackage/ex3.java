package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class ex3 extends FrameLayout implements qrb {
    public final trb a;
    public final FrameLayout b;
    public final ImageView c;
    public final uz9 d;
    public final l7 e;
    public final int f;
    public dx3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public ggc x;

    public ex3(Context context, trb trbVar) {
        super(context);
        this.f = -1;
        this.a = trbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = hl.M(18.0f);
        int i = xrb.Af;
        Drawable b0 = xrb.b0(M, xrb.v0(i, trbVar));
        rsb M2 = vsb.M(i);
        frameLayout.setBackground(b0);
        vsb.j(frameLayout, b0, M2, null, trbVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new yi((byte) 3));
        addView(frameLayout, rwe.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, rwe.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        uz9 uz9Var = new uz9();
        this.d = uz9Var;
        uz9Var.c(0, false, false);
        int i2 = xrb.Bf;
        uz9Var.a(xrb.v0(i2, trbVar));
        imageView.setImageDrawable(uz9Var);
        frameLayout.addView(imageView, rwe.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        vsb.D(l7Var, i2, trbVar);
        vsb.X(l7Var, xrb.G6, trbVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(xd6.M0(2131745556, null));
        int i3 = xrb.Di;
        vsb.l(l7Var, 30, i3, trbVar);
        vsb.l(l7Var, 36, i3, trbVar);
        l7Var.setCursorSize(hl.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(hl.M(-2.0f));
        frameLayout2.addView(l7Var, rwe.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new b7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(trbVar));
        int i4 = xrb.i6;
        hf0 f0 = xrb.f0(xrb.v0(i4, trbVar), 1, hl.M(15.0f));
        rsb M3 = vsb.M(i4);
        imageView2.setBackground(f0);
        vsb.j(imageView2, f0, null, M3, trbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final ex3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ex3 ex3Var = this.b;
                switch (b) {
                    case 0:
                        ex3Var.b();
                        return;
                    default:
                        byte b2 = ex3Var.d.k;
                        if (b2 == 1) {
                            ex3Var.b();
                            dx3 dx3Var = ex3Var.h;
                            if (dx3Var != null) {
                                dx3Var.J1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            ex3Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, rwe.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ex3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ex3 ex3Var = this.b;
                switch (b) {
                    case 0:
                        ex3Var.b();
                        return;
                    default:
                        byte b2 = ex3Var.d.k;
                        if (b2 == 1) {
                            ex3Var.b();
                            dx3 dx3Var = ex3Var.h;
                            if (dx3Var != null) {
                                dx3Var.J1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            ex3Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
    }

    public final void a(int i, boolean z) {
        int i2;
        l7 l7Var;
        if (this.f == i && this.h != null) {
            return;
        }
        dx3 dx3Var = this.h;
        FrameLayout frameLayout = this.b;
        if (dx3Var != null) {
            frameLayout.removeView(dx3Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        dx3 dx3Var2 = new dx3(this, context, i2, this.a, z);
        this.h = dx3Var2;
        dx3Var2.setDontOccupyWidth(hl.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) l7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new ngc(this) {
            public final ex3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                ex3 ex3Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = ex3Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        ex3Var.d(false);
                        return;
                    default:
                        l6b l6bVar = (l6b) obj;
                        dx3 dx3Var3 = ex3Var.h;
                        if (dx3Var3 != null) {
                            l6b selectedCategory = dx3Var3.getSelectedCategory();
                            dx3 dx3Var4 = ex3Var.h;
                            if (selectedCategory == l6bVar) {
                                dx3Var4.L1(null);
                                ggc ggcVar = ex3Var.x;
                                if (ggcVar != null) {
                                    ggcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            dx3Var4.L1(l6bVar);
                            String str = l6bVar.a;
                            int categoryIndex = ex3Var.h.getCategoryIndex();
                            ggc ggcVar2 = ex3Var.x;
                            if (ggcVar2 != null) {
                                ggcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new ngc(this) {
            public final ex3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                ex3 ex3Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = ex3Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        ex3Var.d(false);
                        return;
                    default:
                        l6b l6bVar = (l6b) obj;
                        dx3 dx3Var3 = ex3Var.h;
                        if (dx3Var3 != null) {
                            l6b selectedCategory = dx3Var3.getSelectedCategory();
                            dx3 dx3Var4 = ex3Var.h;
                            if (selectedCategory == l6bVar) {
                                dx3Var4.L1(null);
                                ggc ggcVar = ex3Var.x;
                                if (ggcVar != null) {
                                    ggcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            dx3Var4.L1(l6bVar);
                            String str = l6bVar.a;
                            int categoryIndex = ex3Var.h.getCategoryIndex();
                            ggc ggcVar2 = ex3Var.x;
                            if (ggcVar2 != null) {
                                ggcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), rwe.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        ggc ggcVar = this.x;
        if (ggcVar != null) {
            ggcVar.a(null, -1);
        }
        dx3 dx3Var = this.h;
        if (dx3Var != null) {
            dx3Var.L1(null);
        }
    }

    public final void c(boolean z) {
        this.w = z;
        if (z) {
            this.d.b(2);
        } else {
            d(true);
        }
    }

    public final void d(boolean z) {
        int i;
        dx3 dx3Var;
        dx3 dx3Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (z2 && ((l7Var.length() != 0 || ((dx3Var2 = this.h) != null && dx3Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (l7Var.length() <= 0 && ((dx3Var = this.h) == null || dx3Var.w3 <= 0.5f || ((dx3Var == null || !dx3Var.r3) && dx3Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.d.b(i);
        this.w = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            uz9 uz9Var = this.d;
            trb trbVar = this.a;
            if (uz9Var != null) {
                uz9Var.a(xrb.v0(xrb.Bf, trbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = xrb.Di;
                l7Var.setCursorColor(xrb.v0(i, trbVar));
                l7Var.setHandlesColor(xrb.v0(i, trbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

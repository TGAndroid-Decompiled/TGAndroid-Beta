package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class cy3 extends FrameLayout implements vsb {
    public final ysb a;
    public final FrameLayout b;
    public final ImageView c;
    public final x0a d;
    public final l7 e;
    public final int f;
    public by3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public lhc x;

    public cy3(Context context, ysb ysbVar) {
        super(context);
        this.f = -1;
        this.a = ysbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = gl.M(18.0f);
        int i = ctb.Af;
        Drawable b0 = ctb.b0(M, ctb.v0(i, ysbVar));
        wtb M2 = aub.M(i);
        frameLayout.setBackground(b0);
        aub.j(frameLayout, b0, M2, null, ysbVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new xi((byte) 3));
        addView(frameLayout, uxe.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, uxe.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        x0a x0aVar = new x0a();
        this.d = x0aVar;
        x0aVar.c(0, false, false);
        int i2 = ctb.Bf;
        x0aVar.a(ctb.v0(i2, ysbVar));
        imageView.setImageDrawable(x0aVar);
        frameLayout.addView(imageView, uxe.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        aub.D(l7Var, i2, ysbVar);
        aub.X(l7Var, ctb.G6, ysbVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(ve6.M0(2131745556, null));
        int i3 = ctb.Di;
        aub.l(l7Var, 30, i3, ysbVar);
        aub.l(l7Var, 36, i3, ysbVar);
        l7Var.setCursorSize(gl.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(gl.M(-2.0f));
        frameLayout2.addView(l7Var, uxe.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new b7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(ysbVar));
        int i4 = ctb.i6;
        rf0 f0 = ctb.f0(ctb.v0(i4, ysbVar), 1, gl.M(15.0f));
        wtb M3 = aub.M(i4);
        imageView2.setBackground(f0);
        aub.j(imageView2, f0, null, M3, ysbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final cy3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                cy3 cy3Var = this.b;
                switch (b) {
                    case 0:
                        cy3Var.b();
                        return;
                    default:
                        byte b2 = cy3Var.d.k;
                        if (b2 == 1) {
                            cy3Var.b();
                            by3 by3Var = cy3Var.h;
                            if (by3Var != null) {
                                by3Var.M1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            cy3Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, uxe.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final cy3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                cy3 cy3Var = this.b;
                switch (b) {
                    case 0:
                        cy3Var.b();
                        return;
                    default:
                        byte b2 = cy3Var.d.k;
                        if (b2 == 1) {
                            cy3Var.b();
                            by3 by3Var = cy3Var.h;
                            if (by3Var != null) {
                                by3Var.M1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            cy3Var.e.requestFocus();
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
        by3 by3Var = this.h;
        FrameLayout frameLayout = this.b;
        if (by3Var != null) {
            frameLayout.removeView(by3Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        by3 by3Var2 = new by3(this, context, i2, this.a, z);
        this.h = by3Var2;
        by3Var2.setDontOccupyWidth(gl.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) l7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new shc(this) {
            public final cy3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                cy3 cy3Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = cy3Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        cy3Var.d(false);
                        return;
                    default:
                        q7b q7bVar = (q7b) obj;
                        by3 by3Var3 = cy3Var.h;
                        if (by3Var3 != null) {
                            q7b selectedCategory = by3Var3.getSelectedCategory();
                            by3 by3Var4 = cy3Var.h;
                            if (selectedCategory == q7bVar) {
                                by3Var4.O1(null);
                                lhc lhcVar = cy3Var.x;
                                if (lhcVar != null) {
                                    lhcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            by3Var4.O1(q7bVar);
                            String str = q7bVar.a;
                            int categoryIndex = cy3Var.h.getCategoryIndex();
                            lhc lhcVar2 = cy3Var.x;
                            if (lhcVar2 != null) {
                                lhcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new shc(this) {
            public final cy3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                cy3 cy3Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = cy3Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        cy3Var.d(false);
                        return;
                    default:
                        q7b q7bVar = (q7b) obj;
                        by3 by3Var3 = cy3Var.h;
                        if (by3Var3 != null) {
                            q7b selectedCategory = by3Var3.getSelectedCategory();
                            by3 by3Var4 = cy3Var.h;
                            if (selectedCategory == q7bVar) {
                                by3Var4.O1(null);
                                lhc lhcVar = cy3Var.x;
                                if (lhcVar != null) {
                                    lhcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            by3Var4.O1(q7bVar);
                            String str = q7bVar.a;
                            int categoryIndex = cy3Var.h.getCategoryIndex();
                            lhc lhcVar2 = cy3Var.x;
                            if (lhcVar2 != null) {
                                lhcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), uxe.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        lhc lhcVar = this.x;
        if (lhcVar != null) {
            lhcVar.a(null, -1);
        }
        by3 by3Var = this.h;
        if (by3Var != null) {
            by3Var.O1(null);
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
        by3 by3Var;
        by3 by3Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (z2 && ((l7Var.length() != 0 || ((by3Var2 = this.h) != null && by3Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (l7Var.length() <= 0 && ((by3Var = this.h) == null || by3Var.w3 <= 0.5f || ((by3Var == null || !by3Var.r3) && by3Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.d.b(i);
        this.w = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            x0a x0aVar = this.d;
            ysb ysbVar = this.a;
            if (x0aVar != null) {
                x0aVar.a(ctb.v0(ctb.Bf, ysbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = ctb.Di;
                l7Var.setCursorColor(ctb.v0(i, ysbVar));
                l7Var.setHandlesColor(ctb.v0(i, ysbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

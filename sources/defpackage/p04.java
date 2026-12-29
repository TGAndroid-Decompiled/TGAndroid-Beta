package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class p04 extends FrameLayout implements rle {
    public final ule a;
    public final FrameLayout b;
    public final ImageView c;
    public final c6a d;
    public final l7 e;
    public final int f;
    public o04 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public nbf x;

    public p04(Context context, ule uleVar) {
        super(context);
        this.f = -1;
        this.a = uleVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = nm.M(18.0f);
        int i = yle.uf;
        Drawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        frameLayout.setBackground(Z);
        ane.j(frameLayout, Z, M2, null, uleVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new hk((byte) 3));
        addView(frameLayout, euh.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, euh.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        c6a c6aVar = new c6a();
        this.d = c6aVar;
        c6aVar.c(0, false, false);
        int i2 = yle.vf;
        c6aVar.a(yle.u0(i2, uleVar));
        imageView.setImageDrawable(c6aVar);
        frameLayout.addView(imageView, euh.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        ane.D(l7Var, i2, uleVar);
        ane.X(l7Var, yle.A6, uleVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(fj6.M0(2131745365, null));
        int i3 = yle.vi;
        ane.l(l7Var, 30, i3, uleVar);
        ane.l(l7Var, 36, i3, uleVar);
        l7Var.setCursorSize(nm.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(nm.M(-2.0f));
        frameLayout2.addView(l7Var, euh.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new u(this, (byte) 24));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(uleVar));
        int i4 = yle.c6;
        qw9 d0 = yle.d0(yle.u0(i4, uleVar), 1, nm.M(15.0f));
        wme M3 = ane.M(i4);
        imageView2.setBackground(d0);
        ane.j(imageView2, d0, null, M3, uleVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final p04 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p04 p04Var = this.b;
                switch (b) {
                    case 0:
                        p04Var.b();
                        return;
                    default:
                        byte b2 = p04Var.d.k;
                        if (b2 == 1) {
                            p04Var.b();
                            o04 o04Var = p04Var.h;
                            if (o04Var != null) {
                                o04Var.P1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            p04Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, euh.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final p04 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p04 p04Var = this.b;
                switch (b) {
                    case 0:
                        p04Var.b();
                        return;
                    default:
                        byte b2 = p04Var.d.k;
                        if (b2 == 1) {
                            p04Var.b();
                            o04 o04Var = p04Var.h;
                            if (o04Var != null) {
                                o04Var.P1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            p04Var.e.requestFocus();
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
        o04 o04Var = this.h;
        FrameLayout frameLayout = this.b;
        if (o04Var != null) {
            frameLayout.removeView(o04Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        o04 o04Var2 = new o04(this, context, i2, this.a, z);
        this.h = o04Var2;
        o04Var2.setDontOccupyWidth(nm.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) l7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new ubf(this) {
            public final p04 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                p04 p04Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = p04Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        p04Var.d(false);
                        return;
                    default:
                        jcb jcbVar = (jcb) obj;
                        o04 o04Var3 = p04Var.h;
                        if (o04Var3 != null) {
                            jcb selectedCategory = o04Var3.getSelectedCategory();
                            o04 o04Var4 = p04Var.h;
                            if (selectedCategory == jcbVar) {
                                o04Var4.R1(null);
                                nbf nbfVar = p04Var.x;
                                if (nbfVar != null) {
                                    nbfVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            o04Var4.R1(jcbVar);
                            String str = jcbVar.a;
                            int categoryIndex = p04Var.h.getCategoryIndex();
                            nbf nbfVar2 = p04Var.x;
                            if (nbfVar2 != null) {
                                nbfVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new ubf(this) {
            public final p04 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                p04 p04Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = p04Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        p04Var.d(false);
                        return;
                    default:
                        jcb jcbVar = (jcb) obj;
                        o04 o04Var3 = p04Var.h;
                        if (o04Var3 != null) {
                            jcb selectedCategory = o04Var3.getSelectedCategory();
                            o04 o04Var4 = p04Var.h;
                            if (selectedCategory == jcbVar) {
                                o04Var4.R1(null);
                                nbf nbfVar = p04Var.x;
                                if (nbfVar != null) {
                                    nbfVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            o04Var4.R1(jcbVar);
                            String str = jcbVar.a;
                            int categoryIndex = p04Var.h.getCategoryIndex();
                            nbf nbfVar2 = p04Var.x;
                            if (nbfVar2 != null) {
                                nbfVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), euh.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        nbf nbfVar = this.x;
        if (nbfVar != null) {
            nbfVar.a(null, -1);
        }
        o04 o04Var = this.h;
        if (o04Var != null) {
            o04Var.R1(null);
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
        o04 o04Var;
        o04 o04Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (z2 && ((l7Var.length() != 0 || ((o04Var2 = this.h) != null && o04Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (l7Var.length() <= 0 && ((o04Var = this.h) == null || o04Var.z3 <= 0.5f || ((o04Var == null || !o04Var.u3) && o04Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.d.b(i);
        this.w = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            c6a c6aVar = this.d;
            ule uleVar = this.a;
            if (c6aVar != null) {
                c6aVar.a(yle.u0(yle.vf, uleVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = yle.vi;
                l7Var.setCursorColor(yle.u0(i, uleVar));
                l7Var.setHandlesColor(yle.u0(i, uleVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

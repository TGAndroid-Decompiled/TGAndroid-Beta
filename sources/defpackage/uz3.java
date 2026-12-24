package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class uz3 extends FrameLayout implements h0c {
    public final k0c a;
    public final FrameLayout b;
    public final ImageView c;
    public final z6a d;
    public final n7 e;
    public final int f;
    public tz3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public vpc x;

    public uz3(Context context, k0c k0cVar) {
        super(context);
        this.f = -1;
        this.a = k0cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = bm.M(18.0f);
        int i = p0c.uf;
        Drawable Z = p0c.Z(M, p0c.u0(i, k0cVar));
        n1c M2 = r1c.M(i);
        frameLayout.setBackground(Z);
        r1c.j(frameLayout, Z, M2, null, k0cVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new sj((byte) 3));
        addView(frameLayout, n6f.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, n6f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        z6a z6aVar = new z6a();
        this.d = z6aVar;
        z6aVar.c(0, false, false);
        int i2 = p0c.vf;
        z6aVar.a(p0c.u0(i2, k0cVar));
        imageView.setImageDrawable(z6aVar);
        frameLayout.addView(imageView, n6f.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        r1c.D(n7Var, i2, k0cVar);
        r1c.X(n7Var, p0c.A6, k0cVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(wi6.M0(2131745426, null));
        int i3 = p0c.vi;
        r1c.l(n7Var, 30, i3, k0cVar);
        r1c.l(n7Var, 36, i3, k0cVar);
        n7Var.setCursorSize(bm.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(bm.M(-2.0f));
        frameLayout2.addView(n7Var, n6f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new d7(this, (byte) 19));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(k0cVar));
        int i4 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i4, k0cVar), 1, bm.M(15.0f));
        n1c M3 = r1c.M(i4);
        imageView2.setBackground(d0);
        r1c.j(imageView2, d0, null, M3, k0cVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final uz3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uz3 uz3Var = this.b;
                switch (b) {
                    case 0:
                        uz3Var.b();
                        return;
                    default:
                        byte b2 = uz3Var.d.k;
                        if (b2 == 1) {
                            uz3Var.b();
                            tz3 tz3Var = uz3Var.h;
                            if (tz3Var != null) {
                                tz3Var.O1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            uz3Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, n6f.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final uz3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                uz3 uz3Var = this.b;
                switch (b) {
                    case 0:
                        uz3Var.b();
                        return;
                    default:
                        byte b2 = uz3Var.d.k;
                        if (b2 == 1) {
                            uz3Var.b();
                            tz3 tz3Var = uz3Var.h;
                            if (tz3Var != null) {
                                tz3Var.O1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            uz3Var.e.requestFocus();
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
        n7 n7Var;
        if (this.f == i && this.h != null) {
            return;
        }
        tz3 tz3Var = this.h;
        FrameLayout frameLayout = this.b;
        if (tz3Var != null) {
            frameLayout.removeView(tz3Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        tz3 tz3Var2 = new tz3(this, context, i2, this.a, z);
        this.h = tz3Var2;
        tz3Var2.setDontOccupyWidth(bm.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) n7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new cqc(this) {
            public final uz3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                uz3 uz3Var = this.b;
                switch (b) {
                    case 0:
                        n7 n7Var2 = uz3Var.e;
                        n7Var2.animate().cancel();
                        n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        uz3Var.d(false);
                        return;
                    default:
                        keb kebVar = (keb) obj;
                        tz3 tz3Var3 = uz3Var.h;
                        if (tz3Var3 != null) {
                            keb selectedCategory = tz3Var3.getSelectedCategory();
                            tz3 tz3Var4 = uz3Var.h;
                            if (selectedCategory == kebVar) {
                                tz3Var4.Q1(null);
                                vpc vpcVar = uz3Var.x;
                                if (vpcVar != null) {
                                    vpcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            tz3Var4.Q1(kebVar);
                            String str = kebVar.a;
                            int categoryIndex = uz3Var.h.getCategoryIndex();
                            vpc vpcVar2 = uz3Var.x;
                            if (vpcVar2 != null) {
                                vpcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new cqc(this) {
            public final uz3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                uz3 uz3Var = this.b;
                switch (b) {
                    case 0:
                        n7 n7Var2 = uz3Var.e;
                        n7Var2.animate().cancel();
                        n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        uz3Var.d(false);
                        return;
                    default:
                        keb kebVar = (keb) obj;
                        tz3 tz3Var3 = uz3Var.h;
                        if (tz3Var3 != null) {
                            keb selectedCategory = tz3Var3.getSelectedCategory();
                            tz3 tz3Var4 = uz3Var.h;
                            if (selectedCategory == kebVar) {
                                tz3Var4.Q1(null);
                                vpc vpcVar = uz3Var.x;
                                if (vpcVar != null) {
                                    vpcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            tz3Var4.Q1(kebVar);
                            String str = kebVar.a;
                            int categoryIndex = uz3Var.h.getCategoryIndex();
                            vpc vpcVar2 = uz3Var.x;
                            if (vpcVar2 != null) {
                                vpcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), n6f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        vpc vpcVar = this.x;
        if (vpcVar != null) {
            vpcVar.a(null, -1);
        }
        tz3 tz3Var = this.h;
        if (tz3Var != null) {
            tz3Var.Q1(null);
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
        tz3 tz3Var;
        tz3 tz3Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (z2 && ((n7Var.length() != 0 || ((tz3Var2 = this.h) != null && tz3Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (n7Var.length() <= 0 && ((tz3Var = this.h) == null || tz3Var.w3 <= 0.5f || ((tz3Var == null || !tz3Var.r3) && tz3Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.d.b(i);
        this.w = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            z6a z6aVar = this.d;
            k0c k0cVar = this.a;
            if (z6aVar != null) {
                z6aVar.a(p0c.u0(p0c.vf, k0cVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = p0c.vi;
                n7Var.setCursorColor(p0c.u0(i, k0cVar));
                n7Var.setHandlesColor(p0c.u0(i, k0cVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

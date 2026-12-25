package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class u34 extends FrameLayout implements w6c {
    public final z6c a;
    public final FrameLayout b;
    public final ImageView c;
    public final jda d;
    public final n7 e;
    public final int f;
    public t34 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public vwc x;

    public u34(Context context, z6c z6cVar) {
        super(context);
        this.f = -1;
        this.a = z6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = cn.M(18.0f);
        int i = d7c.uf;
        Drawable Z = d7c.Z(M, d7c.u0(i, z6cVar));
        b8c M2 = f8c.M(i);
        frameLayout.setBackground(Z);
        f8c.j(frameLayout, Z, M2, null, z6cVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new tk((byte) 3));
        addView(frameLayout, eff.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, eff.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        jda jdaVar = new jda();
        this.d = jdaVar;
        jdaVar.c(0, false, false);
        int i2 = d7c.vf;
        jdaVar.a(d7c.u0(i2, z6cVar));
        imageView.setImageDrawable(jdaVar);
        frameLayout.addView(imageView, eff.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        f8c.D(n7Var, i2, z6cVar);
        f8c.X(n7Var, d7c.A6, z6cVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(uo6.M0(2131745398, null));
        int i3 = d7c.vi;
        f8c.l(n7Var, 30, i3, z6cVar);
        f8c.l(n7Var, 36, i3, z6cVar);
        n7Var.setCursorSize(cn.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(cn.M(-2.0f));
        frameLayout2.addView(n7Var, eff.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new d7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(z6cVar));
        int i4 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i4, z6cVar), 1, cn.M(15.0f));
        b8c M3 = f8c.M(i4);
        imageView2.setBackground(d0);
        f8c.j(imageView2, d0, null, M3, z6cVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final u34 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u34 u34Var = this.b;
                switch (b) {
                    case 0:
                        u34Var.b();
                        return;
                    default:
                        byte b2 = u34Var.d.k;
                        if (b2 == 1) {
                            u34Var.b();
                            t34 t34Var = u34Var.h;
                            if (t34Var != null) {
                                t34Var.P1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            u34Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, eff.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final u34 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u34 u34Var = this.b;
                switch (b) {
                    case 0:
                        u34Var.b();
                        return;
                    default:
                        byte b2 = u34Var.d.k;
                        if (b2 == 1) {
                            u34Var.b();
                            t34 t34Var = u34Var.h;
                            if (t34Var != null) {
                                t34Var.P1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            u34Var.e.requestFocus();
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
        t34 t34Var = this.h;
        FrameLayout frameLayout = this.b;
        if (t34Var != null) {
            frameLayout.removeView(t34Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        t34 t34Var2 = new t34(this, context, i2, this.a, z);
        this.h = t34Var2;
        t34Var2.setDontOccupyWidth(cn.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) n7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new cxc(this) {
            public final u34 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                u34 u34Var = this.b;
                switch (b) {
                    case 0:
                        n7 n7Var2 = u34Var.e;
                        n7Var2.animate().cancel();
                        n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        u34Var.d(false);
                        return;
                    default:
                        glb glbVar = (glb) obj;
                        t34 t34Var3 = u34Var.h;
                        if (t34Var3 != null) {
                            glb selectedCategory = t34Var3.getSelectedCategory();
                            t34 t34Var4 = u34Var.h;
                            if (selectedCategory == glbVar) {
                                t34Var4.R1(null);
                                vwc vwcVar = u34Var.x;
                                if (vwcVar != null) {
                                    vwcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            t34Var4.R1(glbVar);
                            String str = glbVar.a;
                            int categoryIndex = u34Var.h.getCategoryIndex();
                            vwc vwcVar2 = u34Var.x;
                            if (vwcVar2 != null) {
                                vwcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new cxc(this) {
            public final u34 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                u34 u34Var = this.b;
                switch (b) {
                    case 0:
                        n7 n7Var2 = u34Var.e;
                        n7Var2.animate().cancel();
                        n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        u34Var.d(false);
                        return;
                    default:
                        glb glbVar = (glb) obj;
                        t34 t34Var3 = u34Var.h;
                        if (t34Var3 != null) {
                            glb selectedCategory = t34Var3.getSelectedCategory();
                            t34 t34Var4 = u34Var.h;
                            if (selectedCategory == glbVar) {
                                t34Var4.R1(null);
                                vwc vwcVar = u34Var.x;
                                if (vwcVar != null) {
                                    vwcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            t34Var4.R1(glbVar);
                            String str = glbVar.a;
                            int categoryIndex = u34Var.h.getCategoryIndex();
                            vwc vwcVar2 = u34Var.x;
                            if (vwcVar2 != null) {
                                vwcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), eff.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        vwc vwcVar = this.x;
        if (vwcVar != null) {
            vwcVar.a(null, -1);
        }
        t34 t34Var = this.h;
        if (t34Var != null) {
            t34Var.R1(null);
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
        t34 t34Var;
        t34 t34Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (z2 && ((n7Var.length() != 0 || ((t34Var2 = this.h) != null && t34Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (n7Var.length() <= 0 && ((t34Var = this.h) == null || t34Var.z3 <= 0.5f || ((t34Var == null || !t34Var.u3) && t34Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.d.b(i);
        this.w = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            jda jdaVar = this.d;
            z6c z6cVar = this.a;
            if (jdaVar != null) {
                jdaVar.a(d7c.u0(d7c.vf, z6cVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = d7c.vi;
                n7Var.setCursorColor(d7c.u0(i, z6cVar));
                n7Var.setHandlesColor(d7c.u0(i, z6cVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

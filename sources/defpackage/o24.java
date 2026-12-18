package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class o24 extends FrameLayout implements c6c {
    public final f6c a;
    public final FrameLayout b;
    public final ImageView c;
    public final uca d;
    public final n7 e;
    public final int f;
    public n24 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public rvc x;

    public o24(Context context, f6c f6cVar) {
        super(context);
        this.f = -1;
        this.a = f6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = cm.M(18.0f);
        int i = j6c.uf;
        Drawable Y = j6c.Y(M, j6c.u0(i, f6cVar));
        i7c M2 = m7c.M(i);
        frameLayout.setBackground(Y);
        m7c.j(frameLayout, Y, M2, null, f6cVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new tj((byte) 3));
        addView(frameLayout, zdf.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, zdf.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        uca ucaVar = new uca();
        this.d = ucaVar;
        ucaVar.c(0, false, false);
        int i2 = j6c.vf;
        ucaVar.a(j6c.u0(i2, f6cVar));
        imageView.setImageDrawable(ucaVar);
        frameLayout.addView(imageView, zdf.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        m7c.D(n7Var, i2, f6cVar);
        m7c.X(n7Var, j6c.A6, f6cVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(on6.M0(2131745440, null));
        int i3 = j6c.vi;
        m7c.l(n7Var, 30, i3, f6cVar);
        m7c.l(n7Var, 36, i3, f6cVar);
        n7Var.setCursorSize(cm.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(cm.M(-2.0f));
        frameLayout2.addView(n7Var, zdf.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new d7(this, (byte) 19));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(f6cVar));
        int i4 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i4, f6cVar), 1, cm.M(15.0f));
        i7c M3 = m7c.M(i4);
        imageView2.setBackground(c0);
        m7c.j(imageView2, c0, null, M3, f6cVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final o24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                o24 o24Var = this.b;
                switch (b) {
                    case 0:
                        o24Var.b();
                        return;
                    default:
                        byte b2 = o24Var.d.k;
                        if (b2 == 1) {
                            o24Var.b();
                            n24 n24Var = o24Var.h;
                            if (n24Var != null) {
                                n24Var.N1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            o24Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, zdf.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final o24 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                o24 o24Var = this.b;
                switch (b) {
                    case 0:
                        o24Var.b();
                        return;
                    default:
                        byte b2 = o24Var.d.k;
                        if (b2 == 1) {
                            o24Var.b();
                            n24 n24Var = o24Var.h;
                            if (n24Var != null) {
                                n24Var.N1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            o24Var.e.requestFocus();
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
        n24 n24Var = this.h;
        FrameLayout frameLayout = this.b;
        if (n24Var != null) {
            frameLayout.removeView(n24Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        n24 n24Var2 = new n24(this, context, i2, this.a, z);
        this.h = n24Var2;
        n24Var2.setDontOccupyWidth(cm.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) n7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new yvc(this) {
            public final o24 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                o24 o24Var = this.b;
                switch (b) {
                    case 0:
                        n7 n7Var2 = o24Var.e;
                        n7Var2.animate().cancel();
                        n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        o24Var.d(false);
                        return;
                    default:
                        ikb ikbVar = (ikb) obj;
                        n24 n24Var3 = o24Var.h;
                        if (n24Var3 != null) {
                            ikb selectedCategory = n24Var3.getSelectedCategory();
                            n24 n24Var4 = o24Var.h;
                            if (selectedCategory == ikbVar) {
                                n24Var4.P1(null);
                                rvc rvcVar = o24Var.x;
                                if (rvcVar != null) {
                                    rvcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            n24Var4.P1(ikbVar);
                            String str = ikbVar.a;
                            int categoryIndex = o24Var.h.getCategoryIndex();
                            rvc rvcVar2 = o24Var.x;
                            if (rvcVar2 != null) {
                                rvcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new yvc(this) {
            public final o24 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                o24 o24Var = this.b;
                switch (b) {
                    case 0:
                        n7 n7Var2 = o24Var.e;
                        n7Var2.animate().cancel();
                        n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        o24Var.d(false);
                        return;
                    default:
                        ikb ikbVar = (ikb) obj;
                        n24 n24Var3 = o24Var.h;
                        if (n24Var3 != null) {
                            ikb selectedCategory = n24Var3.getSelectedCategory();
                            n24 n24Var4 = o24Var.h;
                            if (selectedCategory == ikbVar) {
                                n24Var4.P1(null);
                                rvc rvcVar = o24Var.x;
                                if (rvcVar != null) {
                                    rvcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            n24Var4.P1(ikbVar);
                            String str = ikbVar.a;
                            int categoryIndex = o24Var.h.getCategoryIndex();
                            rvc rvcVar2 = o24Var.x;
                            if (rvcVar2 != null) {
                                rvcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), zdf.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        rvc rvcVar = this.x;
        if (rvcVar != null) {
            rvcVar.a(null, -1);
        }
        n24 n24Var = this.h;
        if (n24Var != null) {
            n24Var.P1(null);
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
        n24 n24Var;
        n24 n24Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (z2 && ((n7Var.length() != 0 || ((n24Var2 = this.h) != null && n24Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (n7Var.length() <= 0 && ((n24Var = this.h) == null || n24Var.A3 <= 0.5f || ((n24Var == null || !n24Var.v3) && n24Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.d.b(i);
        this.w = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            uca ucaVar = this.d;
            f6c f6cVar = this.a;
            if (ucaVar != null) {
                ucaVar.a(j6c.u0(j6c.vf, f6cVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = j6c.vi;
                n7Var.setCursorColor(j6c.u0(i, f6cVar));
                n7Var.setHandlesColor(j6c.u0(i, f6cVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

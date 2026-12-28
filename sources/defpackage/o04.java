package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class o04 extends FrameLayout implements tie {
    public final wie a;
    public final FrameLayout b;
    public final ImageView c;
    public final h4a d;
    public final l7 e;
    public final int f;
    public n04 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public w7f x;

    public o04(Context context, wie wieVar) {
        super(context);
        this.f = -1;
        this.a = wieVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = nm.M(18.0f);
        int i = aje.uf;
        Drawable Z = aje.Z(M, aje.u0(i, wieVar));
        yje M2 = cke.M(i);
        frameLayout.setBackground(Z);
        cke.j(frameLayout, Z, M2, null, wieVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new hk((byte) 3));
        addView(frameLayout, nqh.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, nqh.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        h4a h4aVar = new h4a();
        this.d = h4aVar;
        h4aVar.c(0, false, false);
        int i2 = aje.vf;
        h4aVar.a(aje.u0(i2, wieVar));
        imageView.setImageDrawable(h4aVar);
        frameLayout.addView(imageView, nqh.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        cke.D(l7Var, i2, wieVar);
        cke.X(l7Var, aje.A6, wieVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(ki6.M0(2131745398, null));
        int i3 = aje.vi;
        cke.l(l7Var, 30, i3, wieVar);
        cke.l(l7Var, 36, i3, wieVar);
        l7Var.setCursorSize(nm.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(nm.M(-2.0f));
        frameLayout2.addView(l7Var, nqh.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new u(this, (byte) 24));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(wieVar));
        int i4 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i4, wieVar), 1, nm.M(15.0f));
        yje M3 = cke.M(i4);
        imageView2.setBackground(d0);
        cke.j(imageView2, d0, null, M3, wieVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final o04 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                o04 o04Var = this.b;
                switch (b) {
                    case 0:
                        o04Var.b();
                        return;
                    default:
                        byte b2 = o04Var.d.k;
                        if (b2 == 1) {
                            o04Var.b();
                            n04 n04Var = o04Var.h;
                            if (n04Var != null) {
                                n04Var.P1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            o04Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, nqh.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final o04 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                o04 o04Var = this.b;
                switch (b) {
                    case 0:
                        o04Var.b();
                        return;
                    default:
                        byte b2 = o04Var.d.k;
                        if (b2 == 1) {
                            o04Var.b();
                            n04 n04Var = o04Var.h;
                            if (n04Var != null) {
                                n04Var.P1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            o04Var.e.requestFocus();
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
        n04 n04Var = this.h;
        FrameLayout frameLayout = this.b;
        if (n04Var != null) {
            frameLayout.removeView(n04Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        n04 n04Var2 = new n04(this, context, i2, this.a, z);
        this.h = n04Var2;
        n04Var2.setDontOccupyWidth(nm.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) l7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new d8f(this) {
            public final o04 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                o04 o04Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = o04Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        o04Var.d(false);
                        return;
                    default:
                        qab qabVar = (qab) obj;
                        n04 n04Var3 = o04Var.h;
                        if (n04Var3 != null) {
                            qab selectedCategory = n04Var3.getSelectedCategory();
                            n04 n04Var4 = o04Var.h;
                            if (selectedCategory == qabVar) {
                                n04Var4.R1(null);
                                w7f w7fVar = o04Var.x;
                                if (w7fVar != null) {
                                    w7fVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            n04Var4.R1(qabVar);
                            String str = qabVar.a;
                            int categoryIndex = o04Var.h.getCategoryIndex();
                            w7f w7fVar2 = o04Var.x;
                            if (w7fVar2 != null) {
                                w7fVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new d8f(this) {
            public final o04 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                o04 o04Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = o04Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        o04Var.d(false);
                        return;
                    default:
                        qab qabVar = (qab) obj;
                        n04 n04Var3 = o04Var.h;
                        if (n04Var3 != null) {
                            qab selectedCategory = n04Var3.getSelectedCategory();
                            n04 n04Var4 = o04Var.h;
                            if (selectedCategory == qabVar) {
                                n04Var4.R1(null);
                                w7f w7fVar = o04Var.x;
                                if (w7fVar != null) {
                                    w7fVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            n04Var4.R1(qabVar);
                            String str = qabVar.a;
                            int categoryIndex = o04Var.h.getCategoryIndex();
                            w7f w7fVar2 = o04Var.x;
                            if (w7fVar2 != null) {
                                w7fVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), nqh.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        w7f w7fVar = this.x;
        if (w7fVar != null) {
            w7fVar.a(null, -1);
        }
        n04 n04Var = this.h;
        if (n04Var != null) {
            n04Var.R1(null);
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
        n04 n04Var;
        n04 n04Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (z2 && ((l7Var.length() != 0 || ((n04Var2 = this.h) != null && n04Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (l7Var.length() <= 0 && ((n04Var = this.h) == null || n04Var.z3 <= 0.5f || ((n04Var == null || !n04Var.u3) && n04Var.getSelectedCategory() == null))) {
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
            h4a h4aVar = this.d;
            wie wieVar = this.a;
            if (h4aVar != null) {
                h4aVar.a(aje.u0(aje.vf, wieVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = aje.vi;
                l7Var.setCursorColor(aje.u0(i, wieVar));
                l7Var.setHandlesColor(aje.u0(i, wieVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

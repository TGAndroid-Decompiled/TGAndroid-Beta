package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class rz3 extends FrameLayout implements oxb {
    public final rxb a;
    public final FrameLayout b;
    public final ImageView c;
    public final x4a d;
    public final n7 e;
    public final int f;
    public qz3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public jmc x;

    public rz3(Context context, rxb rxbVar) {
        super(context);
        this.f = -1;
        this.a = rxbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = bm.M(18.0f);
        int i = vxb.uf;
        Drawable Y = vxb.Y(M, vxb.u0(i, rxbVar));
        tyb M2 = xyb.M(i);
        frameLayout.setBackground(Y);
        xyb.j(frameLayout, Y, M2, null, rxbVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new sj((byte) 3));
        addView(frameLayout, x2f.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, x2f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        x4a x4aVar = new x4a();
        this.d = x4aVar;
        x4aVar.c(0, false, false);
        int i2 = vxb.vf;
        x4aVar.a(vxb.u0(i2, rxbVar));
        imageView.setImageDrawable(x4aVar);
        frameLayout.addView(imageView, x2f.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        xyb.D(n7Var, i2, rxbVar);
        xyb.X(n7Var, vxb.A6, rxbVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(fi6.M0(2131745476, null));
        int i3 = vxb.vi;
        xyb.l(n7Var, 30, i3, rxbVar);
        xyb.l(n7Var, 36, i3, rxbVar);
        n7Var.setCursorSize(bm.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(bm.M(-2.0f));
        frameLayout2.addView(n7Var, x2f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new d7(this, (byte) 19));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(rxbVar));
        int i4 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.u0(i4, rxbVar), 1, bm.M(15.0f));
        tyb M3 = xyb.M(i4);
        imageView2.setBackground(c0);
        xyb.j(imageView2, c0, null, M3, rxbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final rz3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                rz3 rz3Var = this.b;
                switch (b) {
                    case 0:
                        rz3Var.b();
                        return;
                    default:
                        byte b2 = rz3Var.d.k;
                        if (b2 == 1) {
                            rz3Var.b();
                            qz3 qz3Var = rz3Var.h;
                            if (qz3Var != null) {
                                qz3Var.N1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            rz3Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, x2f.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final rz3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                rz3 rz3Var = this.b;
                switch (b) {
                    case 0:
                        rz3Var.b();
                        return;
                    default:
                        byte b2 = rz3Var.d.k;
                        if (b2 == 1) {
                            rz3Var.b();
                            qz3 qz3Var = rz3Var.h;
                            if (qz3Var != null) {
                                qz3Var.N1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            rz3Var.e.requestFocus();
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
        qz3 qz3Var = this.h;
        FrameLayout frameLayout = this.b;
        if (qz3Var != null) {
            frameLayout.removeView(qz3Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        qz3 qz3Var2 = new qz3(this, context, i2, this.a, z);
        this.h = qz3Var2;
        qz3Var2.setDontOccupyWidth(bm.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) n7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new qmc(this) {
            public final rz3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                rz3 rz3Var = this.b;
                switch (b) {
                    case 0:
                        n7 n7Var2 = rz3Var.e;
                        n7Var2.animate().cancel();
                        n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        rz3Var.d(false);
                        return;
                    default:
                        kcb kcbVar = (kcb) obj;
                        qz3 qz3Var3 = rz3Var.h;
                        if (qz3Var3 != null) {
                            kcb selectedCategory = qz3Var3.getSelectedCategory();
                            qz3 qz3Var4 = rz3Var.h;
                            if (selectedCategory == kcbVar) {
                                qz3Var4.P1(null);
                                jmc jmcVar = rz3Var.x;
                                if (jmcVar != null) {
                                    jmcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            qz3Var4.P1(kcbVar);
                            String str = kcbVar.a;
                            int categoryIndex = rz3Var.h.getCategoryIndex();
                            jmc jmcVar2 = rz3Var.x;
                            if (jmcVar2 != null) {
                                jmcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new qmc(this) {
            public final rz3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                rz3 rz3Var = this.b;
                switch (b) {
                    case 0:
                        n7 n7Var2 = rz3Var.e;
                        n7Var2.animate().cancel();
                        n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        rz3Var.d(false);
                        return;
                    default:
                        kcb kcbVar = (kcb) obj;
                        qz3 qz3Var3 = rz3Var.h;
                        if (qz3Var3 != null) {
                            kcb selectedCategory = qz3Var3.getSelectedCategory();
                            qz3 qz3Var4 = rz3Var.h;
                            if (selectedCategory == kcbVar) {
                                qz3Var4.P1(null);
                                jmc jmcVar = rz3Var.x;
                                if (jmcVar != null) {
                                    jmcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            qz3Var4.P1(kcbVar);
                            String str = kcbVar.a;
                            int categoryIndex = rz3Var.h.getCategoryIndex();
                            jmc jmcVar2 = rz3Var.x;
                            if (jmcVar2 != null) {
                                jmcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), x2f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        jmc jmcVar = this.x;
        if (jmcVar != null) {
            jmcVar.a(null, -1);
        }
        qz3 qz3Var = this.h;
        if (qz3Var != null) {
            qz3Var.P1(null);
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
        qz3 qz3Var;
        qz3 qz3Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (z2 && ((n7Var.length() != 0 || ((qz3Var2 = this.h) != null && qz3Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (n7Var.length() <= 0 && ((qz3Var = this.h) == null || qz3Var.x3 <= 0.5f || ((qz3Var == null || !qz3Var.s3) && qz3Var.getSelectedCategory() == null))) {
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
            x4a x4aVar = this.d;
            rxb rxbVar = this.a;
            if (x4aVar != null) {
                x4aVar.a(vxb.u0(vxb.vf, rxbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = vxb.vi;
                n7Var.setCursorColor(vxb.u0(i, rxbVar));
                n7Var.setHandlesColor(vxb.u0(i, rxbVar));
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

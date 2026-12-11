package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class dz3 extends FrameLayout implements bwb {
    public final ewb a;
    public final FrameLayout b;
    public final ImageView c;
    public final s3a d;
    public final n7 e;
    public final int f;
    public cz3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public qkc x;

    public dz3(Context context, ewb ewbVar) {
        super(context);
        this.f = -1;
        this.a = ewbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = am.M(18.0f);
        int i = jwb.Af;
        Drawable b0 = jwb.b0(M, jwb.w0(i, ewbVar));
        dxb M2 = hxb.M(i);
        frameLayout.setBackground(b0);
        hxb.j(frameLayout, b0, M2, null, ewbVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new rj((byte) 3));
        addView(frameLayout, b1f.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, b1f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        s3a s3aVar = new s3a();
        this.d = s3aVar;
        s3aVar.c(0, false, false);
        int i2 = jwb.Bf;
        s3aVar.a(jwb.w0(i2, ewbVar));
        imageView.setImageDrawable(s3aVar);
        frameLayout.addView(imageView, b1f.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        hxb.D(n7Var, i2, ewbVar);
        hxb.X(n7Var, jwb.G6, ewbVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(jh6.M0(2131745492, null));
        int i3 = jwb.Bi;
        hxb.l(n7Var, 30, i3, ewbVar);
        hxb.l(n7Var, 36, i3, ewbVar);
        n7Var.setCursorSize(am.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(am.M(-2.0f));
        frameLayout2.addView(n7Var, b1f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new d7(this, (byte) 19));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(ewbVar));
        int i4 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i4, ewbVar), 1, am.M(15.0f));
        dxb M3 = hxb.M(i4);
        imageView2.setBackground(f0);
        hxb.j(imageView2, f0, null, M3, ewbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final dz3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dz3 dz3Var = this.b;
                switch (b) {
                    case 0:
                        dz3Var.b();
                        return;
                    default:
                        byte b2 = dz3Var.d.k;
                        if (b2 == 1) {
                            dz3Var.b();
                            cz3 cz3Var = dz3Var.h;
                            if (cz3Var != null) {
                                cz3Var.N1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            dz3Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, b1f.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final dz3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dz3 dz3Var = this.b;
                switch (b) {
                    case 0:
                        dz3Var.b();
                        return;
                    default:
                        byte b2 = dz3Var.d.k;
                        if (b2 == 1) {
                            dz3Var.b();
                            cz3 cz3Var = dz3Var.h;
                            if (cz3Var != null) {
                                cz3Var.N1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            dz3Var.e.requestFocus();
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
        cz3 cz3Var = this.h;
        FrameLayout frameLayout = this.b;
        if (cz3Var != null) {
            frameLayout.removeView(cz3Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        cz3 cz3Var2 = new cz3(this, context, i2, this.a, z);
        this.h = cz3Var2;
        cz3Var2.setDontOccupyWidth(am.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) n7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new xkc(this) {
            public final dz3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                dz3 dz3Var = this.b;
                switch (b) {
                    case 0:
                        n7 n7Var2 = dz3Var.e;
                        n7Var2.animate().cancel();
                        n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        dz3Var.d(false);
                        return;
                    default:
                        xab xabVar = (xab) obj;
                        cz3 cz3Var3 = dz3Var.h;
                        if (cz3Var3 != null) {
                            xab selectedCategory = cz3Var3.getSelectedCategory();
                            cz3 cz3Var4 = dz3Var.h;
                            if (selectedCategory == xabVar) {
                                cz3Var4.P1(null);
                                qkc qkcVar = dz3Var.x;
                                if (qkcVar != null) {
                                    qkcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            cz3Var4.P1(xabVar);
                            String str = xabVar.a;
                            int categoryIndex = dz3Var.h.getCategoryIndex();
                            qkc qkcVar2 = dz3Var.x;
                            if (qkcVar2 != null) {
                                qkcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new xkc(this) {
            public final dz3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                dz3 dz3Var = this.b;
                switch (b) {
                    case 0:
                        n7 n7Var2 = dz3Var.e;
                        n7Var2.animate().cancel();
                        n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        dz3Var.d(false);
                        return;
                    default:
                        xab xabVar = (xab) obj;
                        cz3 cz3Var3 = dz3Var.h;
                        if (cz3Var3 != null) {
                            xab selectedCategory = cz3Var3.getSelectedCategory();
                            cz3 cz3Var4 = dz3Var.h;
                            if (selectedCategory == xabVar) {
                                cz3Var4.P1(null);
                                qkc qkcVar = dz3Var.x;
                                if (qkcVar != null) {
                                    qkcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            cz3Var4.P1(xabVar);
                            String str = xabVar.a;
                            int categoryIndex = dz3Var.h.getCategoryIndex();
                            qkc qkcVar2 = dz3Var.x;
                            if (qkcVar2 != null) {
                                qkcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), b1f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        qkc qkcVar = this.x;
        if (qkcVar != null) {
            qkcVar.a(null, -1);
        }
        cz3 cz3Var = this.h;
        if (cz3Var != null) {
            cz3Var.P1(null);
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
        cz3 cz3Var;
        cz3 cz3Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (z2 && ((n7Var.length() != 0 || ((cz3Var2 = this.h) != null && cz3Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (n7Var.length() <= 0 && ((cz3Var = this.h) == null || cz3Var.x3 <= 0.5f || ((cz3Var == null || !cz3Var.s3) && cz3Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.d.b(i);
        this.w = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            s3a s3aVar = this.d;
            ewb ewbVar = this.a;
            if (s3aVar != null) {
                s3aVar.a(jwb.w0(jwb.Bf, ewbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = jwb.Bi;
                n7Var.setCursorColor(jwb.w0(i, ewbVar));
                n7Var.setHandlesColor(jwb.w0(i, ewbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

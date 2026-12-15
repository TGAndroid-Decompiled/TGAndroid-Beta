package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class uz3 extends FrameLayout implements zxb {
    public final cyb a;
    public final FrameLayout b;
    public final ImageView c;
    public final d5a d;
    public final n7 e;
    public final int f;
    public tz3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public vmc x;

    public uz3(Context context, cyb cybVar) {
        super(context);
        this.f = -1;
        this.a = cybVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = bm.M(18.0f);
        int i = gyb.uf;
        Drawable Y = gyb.Y(M, gyb.u0(i, cybVar));
        ezb M2 = izb.M(i);
        frameLayout.setBackground(Y);
        izb.j(frameLayout, Y, M2, null, cybVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new sj((byte) 3));
        addView(frameLayout, l3f.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, l3f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        d5a d5aVar = new d5a();
        this.d = d5aVar;
        d5aVar.c(0, false, false);
        int i2 = gyb.vf;
        d5aVar.a(gyb.u0(i2, cybVar));
        imageView.setImageDrawable(d5aVar);
        frameLayout.addView(imageView, l3f.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        izb.D(n7Var, i2, cybVar);
        izb.X(n7Var, gyb.A6, cybVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(ki6.M0(2131745476, null));
        int i3 = gyb.vi;
        izb.l(n7Var, 30, i3, cybVar);
        izb.l(n7Var, 36, i3, cybVar);
        n7Var.setCursorSize(bm.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(bm.M(-2.0f));
        frameLayout2.addView(n7Var, l3f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new d7(this, (byte) 19));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(cybVar));
        int i4 = gyb.c6;
        zv9 c0 = gyb.c0(gyb.u0(i4, cybVar), 1, bm.M(15.0f));
        ezb M3 = izb.M(i4);
        imageView2.setBackground(c0);
        izb.j(imageView2, c0, null, M3, cybVar);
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
                                tz3Var.N1();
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
        frameLayout.addView(imageView2, l3f.e(36, 36, 53));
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
                                tz3Var.N1();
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
        this.h.setOnScrollIntoOccupiedWidth(new cnc(this) {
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
                        qcb qcbVar = (qcb) obj;
                        tz3 tz3Var3 = uz3Var.h;
                        if (tz3Var3 != null) {
                            qcb selectedCategory = tz3Var3.getSelectedCategory();
                            tz3 tz3Var4 = uz3Var.h;
                            if (selectedCategory == qcbVar) {
                                tz3Var4.P1(null);
                                vmc vmcVar = uz3Var.x;
                                if (vmcVar != null) {
                                    vmcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            tz3Var4.P1(qcbVar);
                            String str = qcbVar.a;
                            int categoryIndex = uz3Var.h.getCategoryIndex();
                            vmc vmcVar2 = uz3Var.x;
                            if (vmcVar2 != null) {
                                vmcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new cnc(this) {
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
                        qcb qcbVar = (qcb) obj;
                        tz3 tz3Var3 = uz3Var.h;
                        if (tz3Var3 != null) {
                            qcb selectedCategory = tz3Var3.getSelectedCategory();
                            tz3 tz3Var4 = uz3Var.h;
                            if (selectedCategory == qcbVar) {
                                tz3Var4.P1(null);
                                vmc vmcVar = uz3Var.x;
                                if (vmcVar != null) {
                                    vmcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            tz3Var4.P1(qcbVar);
                            String str = qcbVar.a;
                            int categoryIndex = uz3Var.h.getCategoryIndex();
                            vmc vmcVar2 = uz3Var.x;
                            if (vmcVar2 != null) {
                                vmcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), l3f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        vmc vmcVar = this.x;
        if (vmcVar != null) {
            vmcVar.a(null, -1);
        }
        tz3 tz3Var = this.h;
        if (tz3Var != null) {
            tz3Var.P1(null);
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
        if (n7Var.length() <= 0 && ((tz3Var = this.h) == null || tz3Var.x3 <= 0.5f || ((tz3Var == null || !tz3Var.s3) && tz3Var.getSelectedCategory() == null))) {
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
            d5a d5aVar = this.d;
            cyb cybVar = this.a;
            if (d5aVar != null) {
                d5aVar.a(gyb.u0(gyb.vf, cybVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = gyb.vi;
                n7Var.setCursorColor(gyb.u0(i, cybVar));
                n7Var.setHandlesColor(gyb.u0(i, cybVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

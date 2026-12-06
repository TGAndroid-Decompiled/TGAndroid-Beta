package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class bz3 extends FrameLayout implements kvb {
    public final nvb a;
    public final FrameLayout b;
    public final ImageView c;
    public final f3a d;
    public final n7 e;
    public final int f;
    public az3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public fkc x;

    public bz3(Context context, nvb nvbVar) {
        super(context);
        this.f = -1;
        this.a = nvbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = ul.M(18.0f);
        int i = svb.Af;
        Drawable b0 = svb.b0(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        frameLayout.setBackground(b0);
        qwb.j(frameLayout, b0, M2, null, nvbVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new mj((byte) 3));
        addView(frameLayout, n0f.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, n0f.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        f3a f3aVar = new f3a();
        this.d = f3aVar;
        f3aVar.c(0, false, false);
        int i2 = svb.Bf;
        f3aVar.a(svb.w0(i2, nvbVar));
        imageView.setImageDrawable(f3aVar);
        frameLayout.addView(imageView, n0f.e(36, 36, 51));
        n7 n7Var = new n7((byte) 2, context, this);
        this.e = n7Var;
        n7Var.setTextSize(1, 16.0f);
        qwb.D(n7Var, i2, nvbVar);
        qwb.X(n7Var, svb.G6, nvbVar);
        n7Var.setBackgroundDrawable(null);
        n7Var.setPadding(0, 0, 0, 0);
        n7Var.setMaxLines(1);
        n7Var.setLines(1);
        n7Var.setSingleLine(true);
        n7Var.setImeOptions(268435459);
        n7Var.setHint(fg6.M0(2131745509, null));
        int i3 = svb.Bi;
        qwb.l(n7Var, 30, i3, nvbVar);
        qwb.l(n7Var, 36, i3, nvbVar);
        n7Var.setCursorSize(ul.M(20.0f));
        n7Var.setCursorWidth(1.5f);
        n7Var.setTranslationY(ul.M(-2.0f));
        frameLayout2.addView(n7Var, n0f.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        n7Var.addTextChangedListener(new d7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new f7(nvbVar));
        int i4 = svb.i6;
        kg0 f0 = svb.f0(svb.w0(i4, nvbVar), 1, ul.M(15.0f));
        mwb M3 = qwb.M(i4);
        imageView2.setBackground(f0);
        qwb.j(imageView2, f0, null, M3, nvbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final bz3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bz3 bz3Var = this.b;
                switch (b) {
                    case 0:
                        bz3Var.b();
                        return;
                    default:
                        byte b2 = bz3Var.d.k;
                        if (b2 == 1) {
                            bz3Var.b();
                            az3 az3Var = bz3Var.h;
                            if (az3Var != null) {
                                az3Var.N1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            bz3Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, n0f.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final bz3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bz3 bz3Var = this.b;
                switch (b) {
                    case 0:
                        bz3Var.b();
                        return;
                    default:
                        byte b2 = bz3Var.d.k;
                        if (b2 == 1) {
                            bz3Var.b();
                            az3 az3Var = bz3Var.h;
                            if (az3Var != null) {
                                az3Var.N1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            bz3Var.e.requestFocus();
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
        az3 az3Var = this.h;
        FrameLayout frameLayout = this.b;
        if (az3Var != null) {
            frameLayout.removeView(az3Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        az3 az3Var2 = new az3(this, context, i2, this.a, z);
        this.h = az3Var2;
        az3Var2.setDontOccupyWidth(ul.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) n7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new mkc(this) {
            public final bz3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                bz3 bz3Var = this.b;
                switch (b) {
                    case 0:
                        n7 n7Var2 = bz3Var.e;
                        n7Var2.animate().cancel();
                        n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        bz3Var.d(false);
                        return;
                    default:
                        gab gabVar = (gab) obj;
                        az3 az3Var3 = bz3Var.h;
                        if (az3Var3 != null) {
                            gab selectedCategory = az3Var3.getSelectedCategory();
                            az3 az3Var4 = bz3Var.h;
                            if (selectedCategory == gabVar) {
                                az3Var4.P1(null);
                                fkc fkcVar = bz3Var.x;
                                if (fkcVar != null) {
                                    fkcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            az3Var4.P1(gabVar);
                            String str = gabVar.a;
                            int categoryIndex = bz3Var.h.getCategoryIndex();
                            fkc fkcVar2 = bz3Var.x;
                            if (fkcVar2 != null) {
                                fkcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new mkc(this) {
            public final bz3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                bz3 bz3Var = this.b;
                switch (b) {
                    case 0:
                        n7 n7Var2 = bz3Var.e;
                        n7Var2.animate().cancel();
                        n7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        bz3Var.d(false);
                        return;
                    default:
                        gab gabVar = (gab) obj;
                        az3 az3Var3 = bz3Var.h;
                        if (az3Var3 != null) {
                            gab selectedCategory = az3Var3.getSelectedCategory();
                            az3 az3Var4 = bz3Var.h;
                            if (selectedCategory == gabVar) {
                                az3Var4.P1(null);
                                fkc fkcVar = bz3Var.x;
                                if (fkcVar != null) {
                                    fkcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            az3Var4.P1(gabVar);
                            String str = gabVar.a;
                            int categoryIndex = bz3Var.h.getCategoryIndex();
                            fkc fkcVar2 = bz3Var.x;
                            if (fkcVar2 != null) {
                                fkcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), n0f.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        fkc fkcVar = this.x;
        if (fkcVar != null) {
            fkcVar.a(null, -1);
        }
        az3 az3Var = this.h;
        if (az3Var != null) {
            az3Var.P1(null);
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
        az3 az3Var;
        az3 az3Var2;
        boolean z2 = this.w;
        n7 n7Var = this.e;
        if (z2 && ((n7Var.length() != 0 || ((az3Var2 = this.h) != null && az3Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (n7Var.length() <= 0 && ((az3Var = this.h) == null || az3Var.x3 <= 0.5f || ((az3Var == null || !az3Var.s3) && az3Var.getSelectedCategory() == null))) {
            i = 0;
        } else {
            i = 1;
        }
        this.d.b(i);
        this.w = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        try {
            f3a f3aVar = this.d;
            nvb nvbVar = this.a;
            if (f3aVar != null) {
                f3aVar.a(svb.w0(svb.Bf, nvbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            n7 n7Var = this.e;
            if (n7Var != null) {
                int i = svb.Bi;
                n7Var.setCursorColor(svb.w0(i, nvbVar));
                n7Var.setHandlesColor(svb.w0(i, nvbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

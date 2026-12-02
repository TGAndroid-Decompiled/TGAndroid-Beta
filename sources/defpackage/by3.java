package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class by3 extends FrameLayout implements xsb {
    public final atb a;
    public final FrameLayout b;
    public final ImageView c;
    public final y0a d;
    public final l7 e;
    public final int f;
    public ay3 h;
    public boolean n;
    public final ImageView r;
    public boolean s;
    public boolean w;
    public ohc x;

    public by3(Context context, atb atbVar) {
        super(context);
        this.f = -1;
        this.a = atbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        int M = gl.M(18.0f);
        int i = etb.Af;
        Drawable b0 = etb.b0(M, etb.v0(i, atbVar));
        ytb M2 = cub.M(i);
        frameLayout.setBackground(b0);
        cub.j(frameLayout, b0, M2, null, atbVar);
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(new xi((byte) 3));
        addView(frameLayout, vxe.d(-1, 36.0f, 119, 10.0f, 6.0f, 10.0f, 8.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout.addView(frameLayout2, vxe.d(-1, 40.0f, 51, 38.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        y0a y0aVar = new y0a();
        this.d = y0aVar;
        y0aVar.c(0, false, false);
        int i2 = etb.Bf;
        y0aVar.a(etb.v0(i2, atbVar));
        imageView.setImageDrawable(y0aVar);
        frameLayout.addView(imageView, vxe.e(36, 36, 51));
        l7 l7Var = new l7((byte) 2, context, this);
        this.e = l7Var;
        l7Var.setTextSize(1, 16.0f);
        cub.D(l7Var, i2, atbVar);
        cub.X(l7Var, etb.G6, atbVar);
        l7Var.setBackgroundDrawable(null);
        l7Var.setPadding(0, 0, 0, 0);
        l7Var.setMaxLines(1);
        l7Var.setLines(1);
        l7Var.setSingleLine(true);
        l7Var.setImeOptions(268435459);
        l7Var.setHint(ue6.M0(2131745551, null));
        int i3 = etb.Di;
        cub.l(l7Var, 30, i3, atbVar);
        cub.l(l7Var, 36, i3, atbVar);
        l7Var.setCursorSize(gl.M(20.0f));
        l7Var.setCursorWidth(1.5f);
        l7Var.setTranslationY(gl.M(-2.0f));
        frameLayout2.addView(l7Var, vxe.d(-1, 40.0f, 51, 0.0f, 0.0f, 28.0f, 0.0f));
        l7Var.addTextChangedListener(new b7(this, (byte) 20));
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageDrawable(new d7(atbVar));
        int i4 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i4, atbVar), 1, gl.M(15.0f));
        ytb M3 = cub.M(i4);
        imageView2.setBackground(f0);
        cub.j(imageView2, f0, null, M3, atbVar);
        imageView2.setAlpha(0.0f);
        imageView2.setScaleX(0.7f);
        imageView2.setScaleY(0.7f);
        imageView2.setVisibility(8);
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final by3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                by3 by3Var = this.b;
                switch (b) {
                    case 0:
                        by3Var.b();
                        return;
                    default:
                        byte b2 = by3Var.d.k;
                        if (b2 == 1) {
                            by3Var.b();
                            ay3 ay3Var = by3Var.h;
                            if (ay3Var != null) {
                                ay3Var.M1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            by3Var.e.requestFocus();
                            return;
                        } else {
                            return;
                        }
                }
            }
        });
        frameLayout.addView(imageView2, vxe.e(36, 36, 53));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final by3 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                by3 by3Var = this.b;
                switch (b) {
                    case 0:
                        by3Var.b();
                        return;
                    default:
                        byte b2 = by3Var.d.k;
                        if (b2 == 1) {
                            by3Var.b();
                            ay3 ay3Var = by3Var.h;
                            if (ay3Var != null) {
                                ay3Var.M1();
                                return;
                            }
                            return;
                        } else if (b2 == 0) {
                            by3Var.e.requestFocus();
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
        ay3 ay3Var = this.h;
        FrameLayout frameLayout = this.b;
        if (ay3Var != null) {
            frameLayout.removeView(ay3Var);
        }
        Context context = getContext();
        if (i == 1) {
            i2 = 3;
        } else {
            i2 = 0;
        }
        ay3 ay3Var2 = new ay3(this, context, i2, this.a, z);
        this.h = ay3Var2;
        ay3Var2.setDontOccupyWidth(gl.M(16.0f) + ((int) this.e.getPaint().measureText(((Object) l7Var.getHint()) + "")));
        this.h.setOnScrollIntoOccupiedWidth(new vhc(this) {
            public final by3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                by3 by3Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = by3Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        by3Var.d(false);
                        return;
                    default:
                        r7b r7bVar = (r7b) obj;
                        ay3 ay3Var3 = by3Var.h;
                        if (ay3Var3 != null) {
                            r7b selectedCategory = ay3Var3.getSelectedCategory();
                            ay3 ay3Var4 = by3Var.h;
                            if (selectedCategory == r7bVar) {
                                ay3Var4.O1(null);
                                ohc ohcVar = by3Var.x;
                                if (ohcVar != null) {
                                    ohcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            ay3Var4.O1(r7bVar);
                            String str = r7bVar.a;
                            int categoryIndex = by3Var.h.getCategoryIndex();
                            ohc ohcVar2 = by3Var.x;
                            if (ohcVar2 != null) {
                                ohcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        this.h.setOnCategoryClick(new vhc(this) {
            public final by3 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj) {
                byte b = r2;
                by3 by3Var = this.b;
                switch (b) {
                    case 0:
                        l7 l7Var2 = by3Var.e;
                        l7Var2.animate().cancel();
                        l7Var2.setTranslationX(-Math.max(0, ((Integer) obj).intValue()));
                        by3Var.d(false);
                        return;
                    default:
                        r7b r7bVar = (r7b) obj;
                        ay3 ay3Var3 = by3Var.h;
                        if (ay3Var3 != null) {
                            r7b selectedCategory = ay3Var3.getSelectedCategory();
                            ay3 ay3Var4 = by3Var.h;
                            if (selectedCategory == r7bVar) {
                                ay3Var4.O1(null);
                                ohc ohcVar = by3Var.x;
                                if (ohcVar != null) {
                                    ohcVar.a(null, -1);
                                    return;
                                }
                                return;
                            }
                            ay3Var4.O1(r7bVar);
                            String str = r7bVar.a;
                            int categoryIndex = by3Var.h.getCategoryIndex();
                            ohc ohcVar2 = by3Var.x;
                            if (ohcVar2 != null) {
                                ohcVar2.a(str, Integer.valueOf(categoryIndex));
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        frameLayout.addView(this.h, Math.max(0, frameLayout.getChildCount() - 1), vxe.d(-1, 36.0f, 51, 36.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void b() {
        this.e.setText("");
        ohc ohcVar = this.x;
        if (ohcVar != null) {
            ohcVar.a(null, -1);
        }
        ay3 ay3Var = this.h;
        if (ay3Var != null) {
            ay3Var.O1(null);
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
        ay3 ay3Var;
        ay3 ay3Var2;
        boolean z2 = this.w;
        l7 l7Var = this.e;
        if (z2 && ((l7Var.length() != 0 || ((ay3Var2 = this.h) != null && ay3Var2.getSelectedCategory() != null)) && !z)) {
            return;
        }
        if (l7Var.length() <= 0 && ((ay3Var = this.h) == null || ay3Var.w3 <= 0.5f || ((ay3Var == null || !ay3Var.r3) && ay3Var.getSelectedCategory() == null))) {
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
            y0a y0aVar = this.d;
            atb atbVar = this.a;
            if (y0aVar != null) {
                y0aVar.a(etb.v0(etb.Bf, atbVar));
            }
            ImageView imageView = this.c;
            if (imageView != null) {
                imageView.invalidate();
            }
            l7 l7Var = this.e;
            if (l7Var != null) {
                int i = etb.Di;
                l7Var.setCursorColor(etb.v0(i, atbVar));
                l7Var.setHandlesColor(etb.v0(i, atbVar));
            }
            ImageView imageView2 = this.r;
            if (imageView2 != null) {
                imageView2.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

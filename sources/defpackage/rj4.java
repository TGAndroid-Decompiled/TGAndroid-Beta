package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class rj4 extends oa {
    public final Context d;
    public final FiltersSetupActivity e;

    public rj4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 3 && i != 0 && i != 5 && i != 1) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.e.n.size();
    }

    @Override
    public final int d(int i) {
        pj4 pj4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (pj4Var = (pj4) arrayList.get(i)) != null) {
            return pj4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.rc9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rj4.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        nj4 nj4Var;
        int i2;
        int i3;
        int i4;
        int i5;
        Context context = this.d;
        if (i != 0) {
            if (i != 1) {
                int i6 = 5;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                ?? frameLayout = new FrameLayout(context);
                                TextView textView = new TextView(context);
                                frameLayout.a = textView;
                                bwe.X(textView, ave.A6, null);
                                qp8.x(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (rf6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (rf6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, g2i.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                bwe.X(textView2, ave.t6, null);
                                qp8.x(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (rf6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (rf6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, g2i.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                w09 w09Var = new w09(context);
                                frameLayout.c = w09Var;
                                w09Var.setText(rf6.M0(2131754479, null));
                                bwe.X(w09Var, ave.Bi, null);
                                w09Var.setProgressColor(ave.v0(null, ave.wi, false));
                                int i7 = ave.xi;
                                int v0 = ave.v0(null, i7, false);
                                ave.v0(null, ave.zi, false);
                                w09Var.setBackground(sue.e(v0, 14.0f));
                                Drawable background = w09Var.getBackground();
                                xve M = bwe.M(i7);
                                w09Var.setBackground(background);
                                bwe.j(w09Var, background, M, null, null);
                                frameLayout.addView(w09Var, g2i.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new ug3(this, frameLayout, (byte) 12));
                                nj4Var = frameLayout;
                            } else {
                                nj4Var = new vre(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            kpa kpaVar = new kpa(context);
                            frameLayout2.a = kpaVar;
                            kpaVar.setTextSize(16);
                            if (!rf6.a0) {
                                i6 = 3;
                            }
                            kpaVar.setGravity(i6);
                            int i8 = ave.i6;
                            bwe.W(kpaVar, i8, null);
                            kpaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(kpaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            nj4Var = frameLayout2;
                        }
                    } else {
                        nj4Var = new hse(context);
                    }
                } else {
                    nj4 nj4Var2 = new nj4(this.e, context);
                    nj4Var2.setOnReorderButtonTouchListener(new h8(this, nj4Var2, (byte) 5));
                    nj4Var2.setOnOptionsClick(new dg3(this, (byte) 20));
                    nj4Var = nj4Var2;
                }
            } else {
                SpannableStringBuilder X2 = pm.X2(rf6.a0(null, null, 2131751638, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, g2i.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new dg3(frameLayout3, (byte) 19));
                TextView textView3 = new TextView(context);
                bwe.X(textView3, ave.v6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(X2);
                frameLayout3.addView(textView3, g2i.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                nj4Var = frameLayout3;
            }
        } else {
            nj4Var = new xi5(context);
        }
        return new rc9(nj4Var);
    }
}

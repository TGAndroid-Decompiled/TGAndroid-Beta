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
public final class gq4 extends oa {
    public final Context d;
    public final FiltersSetupActivity e;

    public gq4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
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
        eq4 eq4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (eq4Var = (eq4) arrayList.get(i)) != null) {
            return eq4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.vp9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq4.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        cq4 cq4Var;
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
                                n9c.X(textView, l8c.A6, null);
                                j19.x(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (xo6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (xo6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, mgf.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                n9c.X(textView2, l8c.t6, null);
                                j19.x(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (xo6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (xo6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, mgf.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                md9 md9Var = new md9(context);
                                frameLayout.c = md9Var;
                                md9Var.setText(xo6.M0(2131754479, null));
                                n9c.X(md9Var, l8c.Bi, null);
                                md9Var.setProgressColor(l8c.v0(null, l8c.wi, false));
                                int i7 = l8c.xi;
                                int v0 = l8c.v0(null, i7, false);
                                l8c.v0(null, l8c.zi, false);
                                md9Var.setBackground(d8c.e(v0, 14.0f));
                                Drawable background = md9Var.getBackground();
                                j9c M = n9c.M(i7);
                                md9Var.setBackground(background);
                                n9c.j(md9Var, background, M, null, null);
                                frameLayout.addView(md9Var, mgf.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new yk3(this, frameLayout, (byte) 13));
                                cq4Var = frameLayout;
                            } else {
                                cq4Var = new g5c(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            p5b p5bVar = new p5b(context);
                            frameLayout2.a = p5bVar;
                            p5bVar.setTextSize(16);
                            if (!xo6.a0) {
                                i6 = 3;
                            }
                            p5bVar.setGravity(i6);
                            int i8 = l8c.i6;
                            n9c.W(p5bVar, i8, null);
                            p5bVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(p5bVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            cq4Var = frameLayout2;
                        }
                    } else {
                        cq4Var = new s5c(context);
                    }
                } else {
                    cq4 cq4Var2 = new cq4(this.e, context);
                    cq4Var2.setOnReorderButtonTouchListener(new h8(this, cq4Var2, (byte) 5));
                    cq4Var2.setOnOptionsClick(new xk3(this, (byte) 20));
                    cq4Var = cq4Var2;
                }
            } else {
                SpannableStringBuilder W2 = cn.W2(xo6.a0(null, null, 2131751638, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, mgf.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new xk3(frameLayout3, (byte) 19));
                TextView textView3 = new TextView(context);
                n9c.X(textView3, l8c.v6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(W2);
                frameLayout3.addView(textView3, mgf.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                cq4Var = frameLayout3;
            }
        } else {
            cq4Var = new xr5(context);
        }
        return new vp9(cq4Var);
    }
}

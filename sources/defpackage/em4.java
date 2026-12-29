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
public final class em4 extends ma {
    public final Context d;
    public final FiltersSetupActivity e;

    public em4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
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
        cm4 cm4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (cm4Var = (cm4) arrayList.get(i)) != null) {
            return cm4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.ci9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.em4.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        am4 am4Var;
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
                                ane.X(textView, yle.A6, null);
                                nu8.x(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (fj6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (fj6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, euh.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                ane.X(textView2, yle.t6, null);
                                nu8.x(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (fj6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (fj6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, euh.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                d69 d69Var = new d69(context);
                                frameLayout.c = d69Var;
                                d69Var.setText(fj6.M0(2131754479, null));
                                ane.X(d69Var, yle.Bi, null);
                                d69Var.setProgressColor(yle.v0(null, yle.wi, false));
                                int i7 = yle.xi;
                                int v0 = yle.v0(null, i7, false);
                                yle.v0(null, yle.zi, false);
                                d69Var.setBackground(qle.e(v0, 14.0f));
                                Drawable background = d69Var.getBackground();
                                wme M = ane.M(i7);
                                d69Var.setBackground(background);
                                ane.j(d69Var, background, M, null, null);
                                frameLayout.addView(d69Var, euh.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new vh3(this, frameLayout, (byte) 13));
                                am4Var = frameLayout;
                            } else {
                                am4Var = new tie(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            bwa bwaVar = new bwa(context);
                            frameLayout2.a = bwaVar;
                            bwaVar.setTextSize(16);
                            if (!fj6.a0) {
                                i6 = 3;
                            }
                            bwaVar.setGravity(i6);
                            int i8 = yle.i6;
                            ane.W(bwaVar, i8, null);
                            bwaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(bwaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            am4Var = frameLayout2;
                        }
                    } else {
                        am4Var = new fje(context);
                    }
                } else {
                    am4 am4Var2 = new am4(this.e, context);
                    am4Var2.setOnReorderButtonTouchListener(new f8(this, am4Var2, (byte) 5));
                    am4Var2.setOnOptionsClick(new uh3(this, (byte) 20));
                    am4Var = am4Var2;
                }
            } else {
                SpannableStringBuilder X2 = nm.X2(fj6.a0(null, null, 2131751638, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, euh.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new uh3(frameLayout3, (byte) 19));
                TextView textView3 = new TextView(context);
                ane.X(textView3, yle.v6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(X2);
                frameLayout3.addView(textView3, euh.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                am4Var = frameLayout3;
            }
        } else {
            am4Var = new bm5(context);
        }
        return new ci9(am4Var);
    }
}

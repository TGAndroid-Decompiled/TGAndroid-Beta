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
public final class eq4 extends oa {
    public final Context d;
    public final FiltersSetupActivity e;

    public eq4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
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
        cq4 cq4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (cq4Var = (cq4) arrayList.get(i)) != null) {
            return cq4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.vo9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eq4.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        aq4 aq4Var;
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
                                f8c.X(textView, d7c.A6, null);
                                k09.x(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (uo6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (uo6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, eff.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                f8c.X(textView2, d7c.t6, null);
                                k09.x(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (uo6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (uo6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, eff.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                mc9 mc9Var = new mc9(context);
                                frameLayout.c = mc9Var;
                                mc9Var.setText(uo6.M0(2131754479, null));
                                f8c.X(mc9Var, d7c.Bi, null);
                                mc9Var.setProgressColor(d7c.v0(null, d7c.wi, false));
                                int i7 = d7c.xi;
                                int v0 = d7c.v0(null, i7, false);
                                d7c.v0(null, d7c.zi, false);
                                mc9Var.setBackground(v6c.e(v0, 14.0f));
                                Drawable background = mc9Var.getBackground();
                                b8c M = f8c.M(i7);
                                mc9Var.setBackground(background);
                                f8c.j(mc9Var, background, M, null, null);
                                frameLayout.addView(mc9Var, eff.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new wk3(this, frameLayout, (byte) 13));
                                aq4Var = frameLayout;
                            } else {
                                aq4Var = new a4c(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            q4b q4bVar = new q4b(context);
                            frameLayout2.a = q4bVar;
                            q4bVar.setTextSize(16);
                            if (!uo6.a0) {
                                i6 = 3;
                            }
                            q4bVar.setGravity(i6);
                            int i8 = d7c.i6;
                            f8c.W(q4bVar, i8, null);
                            q4bVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(q4bVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            aq4Var = frameLayout2;
                        }
                    } else {
                        aq4Var = new m4c(context);
                    }
                } else {
                    aq4 aq4Var2 = new aq4(this.e, context);
                    aq4Var2.setOnReorderButtonTouchListener(new h8(this, aq4Var2, (byte) 5));
                    aq4Var2.setOnOptionsClick(new vk3(this, (byte) 20));
                    aq4Var = aq4Var2;
                }
            } else {
                SpannableStringBuilder W2 = cn.W2(uo6.a0(null, null, 2131751638, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, eff.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new vk3(frameLayout3, (byte) 19));
                TextView textView3 = new TextView(context);
                f8c.X(textView3, d7c.v6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(W2);
                frameLayout3.addView(textView3, eff.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                aq4Var = frameLayout3;
            }
        } else {
            aq4Var = new tr5(context);
        }
        return new vo9(aq4Var);
    }
}

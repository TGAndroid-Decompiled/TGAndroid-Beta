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
public final class il4 extends oa {
    public final Context d;
    public final FiltersSetupActivity e;

    public il4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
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
        gl4 gl4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (gl4Var = (gl4) arrayList.get(i)) != null) {
            return gl4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.hh9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.il4.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        el4 el4Var;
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
                                izb.X(textView, gyb.A6, null);
                                ft8.x(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (ki6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (ki6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, l3f.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                izb.X(textView2, gyb.t6, null);
                                ft8.x(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (ki6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (ki6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, l3f.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                c59 c59Var = new c59(context);
                                frameLayout.c = c59Var;
                                c59Var.setText(ki6.M0(2131754479, null));
                                izb.X(c59Var, gyb.Bi, null);
                                c59Var.setProgressColor(gyb.v0(null, gyb.wi, false));
                                int i7 = gyb.xi;
                                int v0 = gyb.v0(null, i7, false);
                                gyb.v0(null, gyb.zi, false);
                                c59Var.setBackground(yxb.e(v0, 14.0f));
                                Drawable background = c59Var.getBackground();
                                ezb M = izb.M(i7);
                                c59Var.setBackground(background);
                                izb.j(c59Var, background, M, null, null);
                                frameLayout.addView(c59Var, l3f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new eh3(this, frameLayout, (byte) 13));
                                el4Var = frameLayout;
                            } else {
                                el4Var = new evb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            yva yvaVar = new yva(context);
                            frameLayout2.a = yvaVar;
                            yvaVar.setTextSize(16);
                            if (!ki6.a0) {
                                i6 = 3;
                            }
                            yvaVar.setGravity(i6);
                            int i8 = gyb.i6;
                            izb.W(yvaVar, i8, null);
                            yvaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(yvaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            el4Var = frameLayout2;
                        }
                    } else {
                        el4Var = new qvb(context);
                    }
                } else {
                    el4 el4Var2 = new el4(this.e, context);
                    el4Var2.setOnReorderButtonTouchListener(new h8(this, el4Var2, (byte) 5));
                    el4Var2.setOnOptionsClick(new vh3(this, (byte) 19));
                    el4Var = el4Var2;
                }
            } else {
                SpannableStringBuilder V2 = bm.V2(ki6.a0(null, null, 2131751674, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, l3f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new vh3(frameLayout3, (byte) 18));
                TextView textView3 = new TextView(context);
                izb.X(textView3, gyb.v6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(V2);
                frameLayout3.addView(textView3, l3f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                el4Var = frameLayout3;
            }
        } else {
            el4Var = new yl5(context);
        }
        return new hh9(el4Var);
    }
}

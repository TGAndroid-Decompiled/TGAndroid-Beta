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
public final class fl4 extends oa {
    public final Context d;
    public final FiltersSetupActivity e;

    public fl4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
        dl4 dl4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (dl4Var = (dl4) arrayList.get(i)) != null) {
            return dl4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.bh9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl4.t(bh9, int):void");
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        bl4 bl4Var;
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
                                xyb.X(textView, vxb.A6, null);
                                zs8.x(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (fi6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (fi6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, x2f.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                xyb.X(textView2, vxb.t6, null);
                                zs8.x(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (fi6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (fi6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, x2f.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                w49 w49Var = new w49(context);
                                frameLayout.c = w49Var;
                                w49Var.setText(fi6.M0(2131754479, null));
                                xyb.X(w49Var, vxb.Bi, null);
                                w49Var.setProgressColor(vxb.v0(null, vxb.wi, false));
                                int i7 = vxb.xi;
                                int v0 = vxb.v0(null, i7, false);
                                vxb.v0(null, vxb.zi, false);
                                w49Var.setBackground(nxb.e(v0, 14.0f));
                                Drawable background = w49Var.getBackground();
                                tyb M = xyb.M(i7);
                                w49Var.setBackground(background);
                                xyb.j(w49Var, background, M, null, null);
                                frameLayout.addView(w49Var, x2f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new eh3(this, frameLayout, (byte) 13));
                                bl4Var = frameLayout;
                            } else {
                                bl4Var = new tub(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            sva svaVar = new sva(context);
                            frameLayout2.a = svaVar;
                            svaVar.setTextSize(16);
                            if (!fi6.a0) {
                                i6 = 3;
                            }
                            svaVar.setGravity(i6);
                            int i8 = vxb.i6;
                            xyb.W(svaVar, i8, null);
                            svaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(svaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            bl4Var = frameLayout2;
                        }
                    } else {
                        bl4Var = new fvb(context);
                    }
                } else {
                    bl4 bl4Var2 = new bl4(this.e, context);
                    bl4Var2.setOnReorderButtonTouchListener(new h8(this, bl4Var2, (byte) 5));
                    bl4Var2.setOnOptionsClick(new vh3(this, (byte) 19));
                    bl4Var = bl4Var2;
                }
            } else {
                SpannableStringBuilder V2 = bm.V2(fi6.a0(null, null, 2131751674, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, x2f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new vh3(frameLayout3, (byte) 18));
                TextView textView3 = new TextView(context);
                xyb.X(textView3, vxb.v6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(V2);
                frameLayout3.addView(textView3, x2f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                bl4Var = frameLayout3;
            }
        } else {
            bl4Var = new tl5(context);
        }
        return new bh9(bl4Var);
    }
}

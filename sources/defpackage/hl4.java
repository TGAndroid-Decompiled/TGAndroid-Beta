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
public final class hl4 extends oa {
    public final Context d;
    public final FiltersSetupActivity e;

    public hl4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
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
        fl4 fl4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (fl4Var = (fl4) arrayList.get(i)) != null) {
            return fl4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.eh9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl4.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        dl4 dl4Var;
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
                                ezb.X(textView, cyb.A6, null);
                                ct8.x(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (hi6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (hi6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, h3f.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                ezb.X(textView2, cyb.t6, null);
                                ct8.x(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (hi6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (hi6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, h3f.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                z49 z49Var = new z49(context);
                                frameLayout.c = z49Var;
                                z49Var.setText(hi6.M0(2131754479, null));
                                ezb.X(z49Var, cyb.Bi, null);
                                z49Var.setProgressColor(cyb.v0(null, cyb.wi, false));
                                int i7 = cyb.xi;
                                int v0 = cyb.v0(null, i7, false);
                                cyb.v0(null, cyb.zi, false);
                                z49Var.setBackground(uxb.e(v0, 14.0f));
                                Drawable background = z49Var.getBackground();
                                azb M = ezb.M(i7);
                                z49Var.setBackground(background);
                                ezb.j(z49Var, background, M, null, null);
                                frameLayout.addView(z49Var, h3f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new eh3(this, frameLayout, (byte) 13));
                                dl4Var = frameLayout;
                            } else {
                                dl4Var = new avb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            vva vvaVar = new vva(context);
                            frameLayout2.a = vvaVar;
                            vvaVar.setTextSize(16);
                            if (!hi6.a0) {
                                i6 = 3;
                            }
                            vvaVar.setGravity(i6);
                            int i8 = cyb.i6;
                            ezb.W(vvaVar, i8, null);
                            vvaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(vvaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            dl4Var = frameLayout2;
                        }
                    } else {
                        dl4Var = new mvb(context);
                    }
                } else {
                    dl4 dl4Var2 = new dl4(this.e, context);
                    dl4Var2.setOnReorderButtonTouchListener(new h8(this, dl4Var2, (byte) 5));
                    dl4Var2.setOnOptionsClick(new vh3(this, (byte) 19));
                    dl4Var = dl4Var2;
                }
            } else {
                SpannableStringBuilder V2 = bm.V2(hi6.a0(null, null, 2131751674, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, h3f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new vh3(frameLayout3, (byte) 18));
                TextView textView3 = new TextView(context);
                ezb.X(textView3, cyb.v6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(V2);
                frameLayout3.addView(textView3, h3f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                dl4Var = frameLayout3;
            }
        } else {
            dl4Var = new vl5(context);
        }
        return new eh9(dl4Var);
    }
}

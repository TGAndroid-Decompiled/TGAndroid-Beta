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
public final class dm4 extends ma {
    public final Context d;
    public final FiltersSetupActivity e;

    public dm4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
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
        bm4 bm4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (bm4Var = (bm4) arrayList.get(i)) != null) {
            return bm4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.kg9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dm4.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        zl4 zl4Var;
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
                                cke.X(textView, aje.A6, null);
                                vs8.x(textView, 1, 16.0f, 1, 1);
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
                                frameLayout.addView(textView, nqh.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                cke.X(textView2, aje.t6, null);
                                vs8.x(textView2, 1, 13.0f, 1, 1);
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
                                frameLayout.addView(textView2, nqh.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                l49 l49Var = new l49(context);
                                frameLayout.c = l49Var;
                                l49Var.setText(ki6.M0(2131754479, null));
                                cke.X(l49Var, aje.Bi, null);
                                l49Var.setProgressColor(aje.v0(null, aje.wi, false));
                                int i7 = aje.xi;
                                int v0 = aje.v0(null, i7, false);
                                aje.v0(null, aje.zi, false);
                                l49Var.setBackground(sie.e(v0, 14.0f));
                                Drawable background = l49Var.getBackground();
                                yje M = cke.M(i7);
                                l49Var.setBackground(background);
                                cke.j(l49Var, background, M, null, null);
                                frameLayout.addView(l49Var, nqh.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new uh3(this, frameLayout, (byte) 13));
                                zl4Var = frameLayout;
                            } else {
                                zl4Var = new xfe(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            hua huaVar = new hua(context);
                            frameLayout2.a = huaVar;
                            huaVar.setTextSize(16);
                            if (!ki6.a0) {
                                i6 = 3;
                            }
                            huaVar.setGravity(i6);
                            int i8 = aje.i6;
                            cke.W(huaVar, i8, null);
                            huaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(huaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            zl4Var = frameLayout2;
                        }
                    } else {
                        zl4Var = new jge(context);
                    }
                } else {
                    zl4 zl4Var2 = new zl4(this.e, context);
                    zl4Var2.setOnReorderButtonTouchListener(new f8(this, zl4Var2, (byte) 5));
                    zl4Var2.setOnOptionsClick(new th3(this, (byte) 20));
                    zl4Var = zl4Var2;
                }
            } else {
                SpannableStringBuilder X2 = nm.X2(ki6.a0(null, null, 2131751638, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, nqh.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new th3(frameLayout3, (byte) 19));
                TextView textView3 = new TextView(context);
                cke.X(textView3, aje.v6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(X2);
                frameLayout3.addView(textView3, nqh.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                zl4Var = frameLayout3;
            }
        } else {
            zl4Var = new zl5(context);
        }
        return new kg9(zl4Var);
    }
}

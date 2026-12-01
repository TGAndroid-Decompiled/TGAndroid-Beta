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
public final class ij4 extends ka {
    public final Context d;
    public final FiltersSetupActivity e;

    public ij4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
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
        gj4 gj4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (gj4Var = (gj4) arrayList.get(i)) != null) {
            return gj4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.vc9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij4.t(vc9, int):void");
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        ej4 ej4Var;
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
                                xtb.X(textView, zsb.G6, null);
                                vo8.w(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (ue6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (ue6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, rxe.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                xtb.X(textView2, zsb.z6, null);
                                vo8.w(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (ue6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (ue6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, rxe.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                j09 j09Var = new j09(context);
                                frameLayout.c = j09Var;
                                j09Var.setText(ue6.M0(2131754479, null));
                                xtb.X(j09Var, zsb.Ji, null);
                                j09Var.setProgressColor(zsb.w0(null, zsb.Ei, false));
                                int i7 = zsb.Fi;
                                int w0 = zsb.w0(null, i7, false);
                                zsb.w0(null, zsb.Hi, false);
                                j09Var.setBackground(rsb.e(w0, 14.0f));
                                Drawable background = j09Var.getBackground();
                                ttb M = xtb.M(i7);
                                j09Var.setBackground(background);
                                xtb.j(j09Var, background, M, null, null);
                                frameLayout.addView(j09Var, rxe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new pf3(this, frameLayout, (byte) 12));
                                ej4Var = frameLayout;
                            } else {
                                ej4Var = new wpb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            ara araVar = new ara(context);
                            frameLayout2.a = araVar;
                            araVar.setTextSize(16);
                            if (!ue6.a0) {
                                i6 = 3;
                            }
                            araVar.setGravity(i6);
                            int i8 = zsb.o6;
                            xtb.W(araVar, i8, null);
                            araVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(araVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            ej4Var = frameLayout2;
                        }
                    } else {
                        ej4Var = new iqb(context);
                    }
                } else {
                    ej4 ej4Var2 = new ej4(this.e, context);
                    ej4Var2.setOnReorderButtonTouchListener(new f8(this, ej4Var2, (byte) 5));
                    ej4Var2.setOnOptionsClick(new ri3(this, (byte) 18));
                    ej4Var = ej4Var2;
                }
            } else {
                SpannableStringBuilder T2 = gl.T2(ue6.a0(null, null, 2131751672, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, rxe.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new ri3(frameLayout3, (byte) 17));
                TextView textView3 = new TextView(context);
                xtb.X(textView3, zsb.B6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(T2);
                frameLayout3.addView(textView3, rxe.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                ej4Var = frameLayout3;
            }
        } else {
            ej4Var = new li5(context);
        }
        return new vc9(ej4Var);
    }
}

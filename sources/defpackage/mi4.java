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
public final class mi4 extends la {
    public final Context d;
    public final FiltersSetupActivity e;

    public mi4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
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
        ki4 ki4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (ki4Var = (ki4) arrayList.get(i)) != null) {
            return ki4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.ub9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mi4.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        ii4 ii4Var;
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
                                vsb.X(textView, xrb.G6, null);
                                tn8.w(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (xd6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (xd6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, rwe.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                vsb.X(textView2, xrb.z6, null);
                                tn8.w(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (xd6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (xd6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, rwe.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                jz8 jz8Var = new jz8(context);
                                frameLayout.c = jz8Var;
                                jz8Var.setText(xd6.M0(2131754479, null));
                                vsb.X(jz8Var, xrb.Ji, null);
                                jz8Var.setProgressColor(xrb.w0(null, xrb.Ei, false));
                                int i7 = xrb.Fi;
                                int w0 = xrb.w0(null, i7, false);
                                xrb.w0(null, xrb.Hi, false);
                                jz8Var.setBackground(prb.e(w0, 14.0f));
                                Drawable background = jz8Var.getBackground();
                                rsb M = vsb.M(i7);
                                jz8Var.setBackground(background);
                                vsb.j(jz8Var, background, M, null, null);
                                frameLayout.addView(jz8Var, rwe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new ve3(this, frameLayout, (byte) 12));
                                ii4Var = frameLayout;
                            } else {
                                ii4Var = new tob(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            xpa xpaVar = new xpa(context);
                            frameLayout2.a = xpaVar;
                            xpaVar.setTextSize(16);
                            if (!xd6.a0) {
                                i6 = 3;
                            }
                            xpaVar.setGravity(i6);
                            int i8 = xrb.o6;
                            vsb.W(xpaVar, i8, null);
                            xpaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(xpaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            ii4Var = frameLayout2;
                        }
                    } else {
                        ii4Var = new fpb(context);
                    }
                } else {
                    ii4 ii4Var2 = new ii4(this.e, context);
                    ii4Var2.setOnReorderButtonTouchListener(new f8(this, ii4Var2, (byte) 5));
                    ii4Var2.setOnOptionsClick(new yh3(this, (byte) 18));
                    ii4Var = ii4Var2;
                }
            } else {
                SpannableStringBuilder T2 = hl.T2(xd6.a0(null, null, 2131751672, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, rwe.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new yh3(frameLayout3, (byte) 17));
                TextView textView3 = new TextView(context);
                vsb.X(textView3, xrb.B6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(T2);
                frameLayout3.addView(textView3, rwe.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                ii4Var = frameLayout3;
            }
        } else {
            ii4Var = new oh5(context);
        }
        return new ub9(ii4Var);
    }
}

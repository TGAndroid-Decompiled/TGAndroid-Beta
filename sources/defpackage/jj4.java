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
public final class jj4 extends ka {
    public final Context d;
    public final FiltersSetupActivity e;

    public jj4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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
        hj4 hj4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (hj4Var = (hj4) arrayList.get(i)) != null) {
            return hj4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.yc9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj4.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        fj4 fj4Var;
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
                                aub.X(textView, ctb.G6, null);
                                yo8.w(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (ve6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (ve6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, uxe.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                aub.X(textView2, ctb.z6, null);
                                yo8.w(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (ve6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (ve6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, uxe.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                m09 m09Var = new m09(context);
                                frameLayout.c = m09Var;
                                m09Var.setText(ve6.M0(2131754479, null));
                                aub.X(m09Var, ctb.Ji, null);
                                m09Var.setProgressColor(ctb.w0(null, ctb.Ei, false));
                                int i7 = ctb.Fi;
                                int w0 = ctb.w0(null, i7, false);
                                ctb.w0(null, ctb.Hi, false);
                                m09Var.setBackground(usb.e(w0, 14.0f));
                                Drawable background = m09Var.getBackground();
                                wtb M = aub.M(i7);
                                m09Var.setBackground(background);
                                aub.j(m09Var, background, M, null, null);
                                frameLayout.addView(m09Var, uxe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new pf3(this, frameLayout, (byte) 12));
                                fj4Var = frameLayout;
                            } else {
                                fj4Var = new zpb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            dra draVar = new dra(context);
                            frameLayout2.a = draVar;
                            draVar.setTextSize(16);
                            if (!ve6.a0) {
                                i6 = 3;
                            }
                            draVar.setGravity(i6);
                            int i8 = ctb.o6;
                            aub.W(draVar, i8, null);
                            draVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(draVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            fj4Var = frameLayout2;
                        }
                    } else {
                        fj4Var = new lqb(context);
                    }
                } else {
                    fj4 fj4Var2 = new fj4(this.e, context);
                    fj4Var2.setOnReorderButtonTouchListener(new f8(this, fj4Var2, (byte) 5));
                    fj4Var2.setOnOptionsClick(new ri3(this, (byte) 18));
                    fj4Var = fj4Var2;
                }
            } else {
                SpannableStringBuilder T2 = gl.T2(ve6.a0(null, null, 2131751672, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, uxe.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new ri3(frameLayout3, (byte) 17));
                TextView textView3 = new TextView(context);
                aub.X(textView3, ctb.B6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(T2);
                frameLayout3.addView(textView3, uxe.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                fj4Var = frameLayout3;
            }
        } else {
            fj4Var = new mi5(context);
        }
        return new yc9(fj4Var);
    }
}

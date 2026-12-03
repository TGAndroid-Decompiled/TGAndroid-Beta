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
public final class ck4 extends la {
    public final Context d;
    public final FiltersSetupActivity e;

    public ck4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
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
        ak4 ak4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (ak4Var = (ak4) arrayList.get(i)) != null) {
            return ak4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.od9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck4.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        yj4 yj4Var;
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
                                uub.X(textView, wtb.G6, null);
                                np8.w(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (of6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (of6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, sye.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                uub.X(textView2, wtb.z6, null);
                                np8.w(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (of6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (of6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, sye.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                d19 d19Var = new d19(context);
                                frameLayout.c = d19Var;
                                d19Var.setText(of6.M0(2131754479, null));
                                uub.X(d19Var, wtb.Ji, null);
                                d19Var.setProgressColor(wtb.w0(null, wtb.Ei, false));
                                int i7 = wtb.Fi;
                                int w0 = wtb.w0(null, i7, false);
                                wtb.w0(null, wtb.Hi, false);
                                d19Var.setBackground(ntb.e(w0, 14.0f));
                                Drawable background = d19Var.getBackground();
                                qub M = uub.M(i7);
                                d19Var.setBackground(background);
                                uub.j(d19Var, background, M, null, null);
                                frameLayout.addView(d19Var, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new ig3(this, frameLayout, (byte) 12));
                                yj4Var = frameLayout;
                            } else {
                                yj4Var = new tqb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            tra traVar = new tra(context);
                            frameLayout2.a = traVar;
                            traVar.setTextSize(16);
                            if (!of6.a0) {
                                i6 = 3;
                            }
                            traVar.setGravity(i6);
                            int i8 = wtb.o6;
                            uub.W(traVar, i8, null);
                            traVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(traVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            yj4Var = frameLayout2;
                        }
                    } else {
                        yj4Var = new frb(context);
                    }
                } else {
                    yj4 yj4Var2 = new yj4(this.e, context);
                    yj4Var2.setOnReorderButtonTouchListener(new f8(this, yj4Var2, (byte) 5));
                    yj4Var2.setOnOptionsClick(new kj3(this, (byte) 18));
                    yj4Var = yj4Var2;
                }
            } else {
                SpannableStringBuilder T2 = ol.T2(of6.a0(null, null, 2131751672, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, sye.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new kj3(frameLayout3, (byte) 17));
                TextView textView3 = new TextView(context);
                uub.X(textView3, wtb.B6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(T2);
                frameLayout3.addView(textView3, sye.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                yj4Var = frameLayout3;
            }
        } else {
            yj4Var = new fj5(context);
        }
        return new od9(yj4Var);
    }
}

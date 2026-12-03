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
public final class dk4 extends la {
    public final Context d;
    public final FiltersSetupActivity e;

    public dk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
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
        bk4 bk4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (bk4Var = (bk4) arrayList.get(i)) != null) {
            return bk4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.pd9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk4.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        zj4 zj4Var;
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
                                op8.w(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (qf6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (qf6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, sye.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                uub.X(textView2, wtb.z6, null);
                                op8.w(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (qf6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (qf6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, sye.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                e19 e19Var = new e19(context);
                                frameLayout.c = e19Var;
                                e19Var.setText(qf6.M0(2131754479, null));
                                uub.X(e19Var, wtb.Ji, null);
                                e19Var.setProgressColor(wtb.w0(null, wtb.Ei, false));
                                int i7 = wtb.Fi;
                                int w0 = wtb.w0(null, i7, false);
                                wtb.w0(null, wtb.Hi, false);
                                e19Var.setBackground(otb.e(w0, 14.0f));
                                Drawable background = e19Var.getBackground();
                                qub M = uub.M(i7);
                                e19Var.setBackground(background);
                                uub.j(e19Var, background, M, null, null);
                                frameLayout.addView(e19Var, sye.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new jg3(this, frameLayout, (byte) 12));
                                zj4Var = frameLayout;
                            } else {
                                zj4Var = new uqb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            ura uraVar = new ura(context);
                            frameLayout2.a = uraVar;
                            uraVar.setTextSize(16);
                            if (!qf6.a0) {
                                i6 = 3;
                            }
                            uraVar.setGravity(i6);
                            int i8 = wtb.o6;
                            uub.W(uraVar, i8, null);
                            uraVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(uraVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            zj4Var = frameLayout2;
                        }
                    } else {
                        zj4Var = new grb(context);
                    }
                } else {
                    zj4 zj4Var2 = new zj4(this.e, context);
                    zj4Var2.setOnReorderButtonTouchListener(new f8(this, zj4Var2, (byte) 5));
                    zj4Var2.setOnOptionsClick(new lj3(this, (byte) 18));
                    zj4Var = zj4Var2;
                }
            } else {
                SpannableStringBuilder U2 = pl.U2(qf6.a0(null, null, 2131751672, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, sye.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new lj3(frameLayout3, (byte) 17));
                TextView textView3 = new TextView(context);
                uub.X(textView3, wtb.B6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(U2);
                frameLayout3.addView(textView3, sye.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                zj4Var = frameLayout3;
            }
        } else {
            zj4Var = new hj5(context);
        }
        return new pd9(zj4Var);
    }
}

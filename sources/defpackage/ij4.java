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
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
    public final void t(defpackage.zc9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ij4.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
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
                                cub.X(textView, etb.G6, null);
                                zo8.w(textView, 1, 16.0f, 1, 1);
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
                                frameLayout.addView(textView, vxe.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                cub.X(textView2, etb.z6, null);
                                zo8.w(textView2, 1, 13.0f, 1, 1);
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
                                frameLayout.addView(textView2, vxe.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                n09 n09Var = new n09(context);
                                frameLayout.c = n09Var;
                                n09Var.setText(ue6.M0(2131754479, null));
                                cub.X(n09Var, etb.Ji, null);
                                n09Var.setProgressColor(etb.w0(null, etb.Ei, false));
                                int i7 = etb.Fi;
                                int w0 = etb.w0(null, i7, false);
                                etb.w0(null, etb.Hi, false);
                                n09Var.setBackground(wsb.e(w0, 14.0f));
                                Drawable background = n09Var.getBackground();
                                ytb M = cub.M(i7);
                                n09Var.setBackground(background);
                                cub.j(n09Var, background, M, null, null);
                                frameLayout.addView(n09Var, vxe.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new pf3(this, frameLayout, (byte) 12));
                                ej4Var = frameLayout;
                            } else {
                                ej4Var = new bqb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            era eraVar = new era(context);
                            frameLayout2.a = eraVar;
                            eraVar.setTextSize(16);
                            if (!ue6.a0) {
                                i6 = 3;
                            }
                            eraVar.setGravity(i6);
                            int i8 = etb.o6;
                            cub.W(eraVar, i8, null);
                            eraVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(eraVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            ej4Var = frameLayout2;
                        }
                    } else {
                        ej4Var = new nqb(context);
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
                frameLayout3.addView(imageView2, vxe.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new ri3(frameLayout3, (byte) 17));
                TextView textView3 = new TextView(context);
                cub.X(textView3, etb.B6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(T2);
                frameLayout3.addView(textView3, vxe.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                ej4Var = frameLayout3;
            }
        } else {
            ej4Var = new li5(context);
        }
        return new zc9(ej4Var);
    }
}

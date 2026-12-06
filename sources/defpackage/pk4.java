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
public final class pk4 extends na {
    public final Context d;
    public final FiltersSetupActivity e;

    public pk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        int i = ef9Var.f;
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
        nk4 nk4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (nk4Var = (nk4) arrayList.get(i)) != null) {
            return nk4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.ef9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk4.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        lk4 lk4Var;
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
                                qwb.X(textView, svb.G6, null);
                                er8.w(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (fg6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (fg6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, n0f.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                qwb.X(textView2, svb.z6, null);
                                er8.w(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (fg6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (fg6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, n0f.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                u29 u29Var = new u29(context);
                                frameLayout.c = u29Var;
                                u29Var.setText(fg6.M0(2131754479, null));
                                qwb.X(u29Var, svb.Hi, null);
                                u29Var.setProgressColor(svb.x0(null, svb.Ci, false));
                                int i7 = svb.Di;
                                int x0 = svb.x0(null, i7, false);
                                svb.x0(null, svb.Fi, false);
                                u29Var.setBackground(jvb.e(x0, 14.0f));
                                Drawable background = u29Var.getBackground();
                                mwb M = qwb.M(i7);
                                u29Var.setBackground(background);
                                qwb.j(u29Var, background, M, null, null);
                                frameLayout.addView(u29Var, n0f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new og3(this, frameLayout, (byte) 13));
                                lk4Var = frameLayout;
                            } else {
                                lk4Var = new osb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            tta ttaVar = new tta(context);
                            frameLayout2.a = ttaVar;
                            ttaVar.setTextSize(16);
                            if (!fg6.a0) {
                                i6 = 3;
                            }
                            ttaVar.setGravity(i6);
                            int i8 = svb.o6;
                            qwb.W(ttaVar, i8, null);
                            ttaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(ttaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            lk4Var = frameLayout2;
                        }
                    } else {
                        lk4Var = new atb(context);
                    }
                } else {
                    lk4 lk4Var2 = new lk4(this.e, context);
                    lk4Var2.setOnReorderButtonTouchListener(new h8(this, lk4Var2, (byte) 5));
                    lk4Var2.setOnOptionsClick(new qj3(this, (byte) 18));
                    lk4Var = lk4Var2;
                }
            } else {
                SpannableStringBuilder U2 = ul.U2(fg6.a0(null, null, 2131751673, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, n0f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new qj3(frameLayout3, (byte) 17));
                TextView textView3 = new TextView(context);
                qwb.X(textView3, svb.B6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(U2);
                frameLayout3.addView(textView3, n0f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                lk4Var = frameLayout3;
            }
        } else {
            lk4Var = new vj5(context);
        }
        return new ef9(lk4Var);
    }
}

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
public final class nk4 extends la {
    public final Context d;
    public final FiltersSetupActivity e;

    public nk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        lk4 lk4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (lk4Var = (lk4) arrayList.get(i)) != null) {
            return lk4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.ue9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nk4.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        jk4 jk4Var;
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
                                jwb.X(textView, lvb.G6, null);
                                xq8.w(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (ag6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (ag6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, j0f.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                jwb.X(textView2, lvb.z6, null);
                                xq8.w(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (ag6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (ag6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, j0f.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                l29 l29Var = new l29(context);
                                frameLayout.c = l29Var;
                                l29Var.setText(ag6.M0(2131754479, null));
                                jwb.X(l29Var, lvb.Ji, null);
                                l29Var.setProgressColor(lvb.w0(null, lvb.Ei, false));
                                int i7 = lvb.Fi;
                                int w0 = lvb.w0(null, i7, false);
                                lvb.w0(null, lvb.Hi, false);
                                l29Var.setBackground(dvb.e(w0, 14.0f));
                                Drawable background = l29Var.getBackground();
                                fwb M = jwb.M(i7);
                                l29Var.setBackground(background);
                                jwb.j(l29Var, background, M, null, null);
                                frameLayout.addView(l29Var, j0f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new ig3(this, frameLayout, (byte) 13));
                                jk4Var = frameLayout;
                            } else {
                                jk4Var = new hsb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            gta gtaVar = new gta(context);
                            frameLayout2.a = gtaVar;
                            gtaVar.setTextSize(16);
                            if (!ag6.a0) {
                                i6 = 3;
                            }
                            gtaVar.setGravity(i6);
                            int i8 = lvb.o6;
                            jwb.W(gtaVar, i8, null);
                            gtaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(gtaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            jk4Var = frameLayout2;
                        }
                    } else {
                        jk4Var = new tsb(context);
                    }
                } else {
                    jk4 jk4Var2 = new jk4(this.e, context);
                    jk4Var2.setOnReorderButtonTouchListener(new g8(this, jk4Var2, (byte) 5));
                    jk4Var2.setOnOptionsClick(new kj3(this, (byte) 18));
                    jk4Var = jk4Var2;
                }
            } else {
                SpannableStringBuilder U2 = pl.U2(ag6.a0(null, null, 2131751672, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, j0f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new kj3(frameLayout3, (byte) 17));
                TextView textView3 = new TextView(context);
                jwb.X(textView3, lvb.B6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(U2);
                frameLayout3.addView(textView3, j0f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                jk4Var = frameLayout3;
            }
        } else {
            jk4Var = new pj5(context);
        }
        return new ue9(jk4Var);
    }
}

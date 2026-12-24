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
public final class fl4 extends oa {
    public final Context d;
    public final FiltersSetupActivity e;

    public fl4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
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
        dl4 dl4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (dl4Var = (dl4) arrayList.get(i)) != null) {
            return dl4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.cj9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl4.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        bl4 bl4Var;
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
                                r1c.X(textView, p0c.A6, null);
                                vu8.x(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (wi6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (wi6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, n6f.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                r1c.X(textView2, p0c.t6, null);
                                vu8.x(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (wi6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (wi6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, n6f.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                w69 w69Var = new w69(context);
                                frameLayout.c = w69Var;
                                w69Var.setText(wi6.M0(2131754479, null));
                                r1c.X(w69Var, p0c.Bi, null);
                                w69Var.setProgressColor(p0c.v0(null, p0c.wi, false));
                                int i7 = p0c.xi;
                                int v0 = p0c.v0(null, i7, false);
                                p0c.v0(null, p0c.zi, false);
                                w69Var.setBackground(g0c.e(v0, 14.0f));
                                Drawable background = w69Var.getBackground();
                                n1c M = r1c.M(i7);
                                w69Var.setBackground(background);
                                r1c.j(w69Var, background, M, null, null);
                                frameLayout.addView(w69Var, n6f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new bh3(this, frameLayout, (byte) 13));
                                bl4Var = frameLayout;
                            } else {
                                bl4Var = new kxb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            xxa xxaVar = new xxa(context);
                            frameLayout2.a = xxaVar;
                            xxaVar.setTextSize(16);
                            if (!wi6.a0) {
                                i6 = 3;
                            }
                            xxaVar.setGravity(i6);
                            int i8 = p0c.i6;
                            r1c.W(xxaVar, i8, null);
                            xxaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(xxaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            bl4Var = frameLayout2;
                        }
                    } else {
                        bl4Var = new wxb(context);
                    }
                } else {
                    bl4 bl4Var2 = new bl4(this.e, context);
                    bl4Var2.setOnReorderButtonTouchListener(new h8(this, bl4Var2, (byte) 5));
                    bl4Var2.setOnOptionsClick(new th3(this, (byte) 19));
                    bl4Var = bl4Var2;
                }
            } else {
                SpannableStringBuilder W2 = bm.W2(wi6.a0(null, null, 2131751671, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, n6f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new th3(frameLayout3, (byte) 18));
                TextView textView3 = new TextView(context);
                r1c.X(textView3, p0c.v6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(W2);
                frameLayout3.addView(textView3, n6f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                bl4Var = frameLayout3;
            }
        } else {
            bl4Var = new jm5(context);
        }
        return new cj9(bl4Var);
    }
}

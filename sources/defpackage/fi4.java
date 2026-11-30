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
public final class fi4 extends ka {
    public final Context d;
    public final FiltersSetupActivity e;

    public fi4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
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
        di4 di4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (di4Var = (di4) arrayList.get(i)) != null) {
            return di4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.na9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi4.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        bi4 bi4Var;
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
                                nrb.X(textView, pqb.G6, null);
                                km8.w(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (sc6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (sc6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, que.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                nrb.X(textView2, pqb.z6, null);
                                km8.w(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (sc6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (sc6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, que.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                ay8 ay8Var = new ay8(context);
                                frameLayout.c = ay8Var;
                                ay8Var.setText(sc6.M0(2131754479, null));
                                nrb.X(ay8Var, pqb.Ji, null);
                                ay8Var.setProgressColor(pqb.w0(null, pqb.Ei, false));
                                int i7 = pqb.Fi;
                                int w0 = pqb.w0(null, i7, false);
                                pqb.w0(null, pqb.Hi, false);
                                ay8Var.setBackground(gqb.e(w0, 14.0f));
                                Drawable background = ay8Var.getBackground();
                                jrb M = nrb.M(i7);
                                ay8Var.setBackground(background);
                                nrb.j(ay8Var, background, M, null, null);
                                frameLayout.addView(ay8Var, que.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new se3(this, frameLayout, (byte) 12));
                                bi4Var = frameLayout;
                            } else {
                                bi4Var = new lnb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            qoa qoaVar = new qoa(context);
                            frameLayout2.a = qoaVar;
                            qoaVar.setTextSize(16);
                            if (!sc6.a0) {
                                i6 = 3;
                            }
                            qoaVar.setGravity(i6);
                            int i8 = pqb.o6;
                            nrb.W(qoaVar, i8, null);
                            qoaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(qoaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            bi4Var = frameLayout2;
                        }
                    } else {
                        bi4Var = new xnb(context);
                    }
                } else {
                    bi4 bi4Var2 = new bi4(this.e, context);
                    bi4Var2.setOnReorderButtonTouchListener(new f8(this, bi4Var2, (byte) 5));
                    bi4Var2.setOnOptionsClick(new vh3(this, (byte) 18));
                    bi4Var = bi4Var2;
                }
            } else {
                SpannableStringBuilder T2 = gl.T2(sc6.a0(null, null, 2131751672, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, que.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new vh3(frameLayout3, (byte) 17));
                TextView textView3 = new TextView(context);
                nrb.X(textView3, pqb.B6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(T2);
                frameLayout3.addView(textView3, que.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                bi4Var = frameLayout3;
            }
        } else {
            bi4Var = new kg5(context);
        }
        return new na9(bi4Var);
    }
}

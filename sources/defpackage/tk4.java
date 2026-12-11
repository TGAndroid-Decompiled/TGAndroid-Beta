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
public final class tk4 extends na {
    public final Context d;
    public final FiltersSetupActivity e;

    public tk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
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
        rk4 rk4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (rk4Var = (rk4) arrayList.get(i)) != null) {
            return rk4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.zf9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk4.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        pk4 pk4Var;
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
                                hxb.X(textView, jwb.G6, null);
                                zr8.w(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (jh6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (jh6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, b1f.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                hxb.X(textView2, jwb.z6, null);
                                zr8.w(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (jh6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (jh6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, b1f.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                u39 u39Var = new u39(context);
                                frameLayout.c = u39Var;
                                u39Var.setText(jh6.M0(2131754479, null));
                                hxb.X(u39Var, jwb.Hi, null);
                                u39Var.setProgressColor(jwb.x0(null, jwb.Ci, false));
                                int i7 = jwb.Di;
                                int x0 = jwb.x0(null, i7, false);
                                jwb.x0(null, jwb.Fi, false);
                                u39Var.setBackground(awb.e(x0, 14.0f));
                                Drawable background = u39Var.getBackground();
                                dxb M = hxb.M(i7);
                                u39Var.setBackground(background);
                                hxb.j(u39Var, background, M, null, null);
                                frameLayout.addView(u39Var, b1f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new sg3(this, frameLayout, (byte) 13));
                                pk4Var = frameLayout;
                            } else {
                                pk4Var = new ftb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            kua kuaVar = new kua(context);
                            frameLayout2.a = kuaVar;
                            kuaVar.setTextSize(16);
                            if (!jh6.a0) {
                                i6 = 3;
                            }
                            kuaVar.setGravity(i6);
                            int i8 = jwb.o6;
                            hxb.W(kuaVar, i8, null);
                            kuaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(kuaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            pk4Var = frameLayout2;
                        }
                    } else {
                        pk4Var = new rtb(context);
                    }
                } else {
                    pk4 pk4Var2 = new pk4(this.e, context);
                    pk4Var2.setOnReorderButtonTouchListener(new h8(this, pk4Var2, (byte) 5));
                    pk4Var2.setOnOptionsClick(new jh3(this, (byte) 19));
                    pk4Var = pk4Var2;
                }
            } else {
                SpannableStringBuilder V2 = am.V2(jh6.a0(null, null, 2131751674, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, b1f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new jh3(frameLayout3, (byte) 18));
                TextView textView3 = new TextView(context);
                hxb.X(textView3, jwb.B6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(V2);
                frameLayout3.addView(textView3, b1f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                pk4Var = frameLayout3;
            }
        } else {
            pk4Var = new yk5(context);
        }
        return new zf9(pk4Var);
    }
}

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
public final class ni4 extends la {
    public final Context d;
    public final FiltersSetupActivity e;

    public ni4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        li4 li4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (li4Var = (li4) arrayList.get(i)) != null) {
            return li4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.xa9 r19, int r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni4.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        ji4 ji4Var;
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
                                asb.X(textView, brb.G6, null);
                                um8.w(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (nd6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (nd6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, dve.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                asb.X(textView2, brb.z6, null);
                                um8.w(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (nd6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (nd6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, dve.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                jy8 jy8Var = new jy8(context);
                                frameLayout.c = jy8Var;
                                jy8Var.setText(nd6.M0(2131754479, null));
                                asb.X(jy8Var, brb.Ji, null);
                                jy8Var.setProgressColor(brb.w0(null, brb.Ei, false));
                                int i7 = brb.Fi;
                                int w0 = brb.w0(null, i7, false);
                                brb.w0(null, brb.Hi, false);
                                jy8Var.setBackground(sqb.e(w0, 14.0f));
                                Drawable background = jy8Var.getBackground();
                                wrb M = asb.M(i7);
                                jy8Var.setBackground(background);
                                asb.j(jy8Var, background, M, null, null);
                                frameLayout.addView(jy8Var, dve.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new sf3(this, frameLayout, (byte) 12));
                                ji4Var = frameLayout;
                            } else {
                                ji4Var = new xnb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            yoa yoaVar = new yoa(context);
                            frameLayout2.a = yoaVar;
                            yoaVar.setTextSize(16);
                            if (!nd6.a0) {
                                i6 = 3;
                            }
                            yoaVar.setGravity(i6);
                            int i8 = brb.o6;
                            asb.W(yoaVar, i8, null);
                            yoaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(yoaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            ji4Var = frameLayout2;
                        }
                    } else {
                        ji4Var = new job(context);
                    }
                } else {
                    ji4 ji4Var2 = new ji4(this.e, context);
                    ji4Var2.setOnReorderButtonTouchListener(new f8(this, ji4Var2, (byte) 5));
                    ji4Var2.setOnOptionsClick(new jg3(this, (byte) 19));
                    ji4Var = ji4Var2;
                }
            } else {
                SpannableStringBuilder S2 = hm.S2(nd6.a0(null, null, 2131751648, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, dve.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new jg3(frameLayout3, (byte) 18));
                TextView textView3 = new TextView(context);
                asb.X(textView3, brb.B6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(S2);
                frameLayout3.addView(textView3, dve.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                ji4Var = frameLayout3;
            }
        } else {
            ji4Var = new fh5(context);
        }
        return new xa9(ji4Var);
    }
}

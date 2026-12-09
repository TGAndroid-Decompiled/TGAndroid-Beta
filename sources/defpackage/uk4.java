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
public final class uk4 extends oa {
    public final Context d;
    public final FiltersSetupActivity e;

    public uk4(FiltersSetupActivity filtersSetupActivity, Context context) {
        this.e = filtersSetupActivity;
        this.d = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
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
        sk4 sk4Var;
        ArrayList arrayList = this.e.n;
        if (i >= 0 && i < arrayList.size() && (sk4Var = (sk4) arrayList.get(i)) != null) {
            return sk4Var.a;
        }
        return 3;
    }

    @Override
    public final void t(defpackage.ig9 r20, int r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk4.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        qk4 qk4Var;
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
                                lxb.X(textView, nwb.G6, null);
                                js8.w(textView, 1, 16.0f, 1, 1);
                                textView.setSingleLine(true);
                                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                                textView.setEllipsize(truncateAt);
                                if (kh6.a0) {
                                    i2 = 5;
                                } else {
                                    i2 = 3;
                                }
                                textView.setGravity(i2);
                                if (kh6.a0) {
                                    i3 = 5;
                                } else {
                                    i3 = 3;
                                }
                                frameLayout.addView(textView, k1f.d(-2, -2.0f, i3, 22.0f, 10.0f, 22.0f, 0.0f));
                                TextView textView2 = new TextView(context);
                                frameLayout.b = textView2;
                                lxb.X(textView2, nwb.z6, null);
                                js8.w(textView2, 1, 13.0f, 1, 1);
                                textView2.setSingleLine(true);
                                textView2.setEllipsize(truncateAt);
                                if (kh6.a0) {
                                    i4 = 5;
                                } else {
                                    i4 = 3;
                                }
                                textView2.setGravity(i4);
                                if (kh6.a0) {
                                    i5 = 5;
                                } else {
                                    i5 = 3;
                                }
                                frameLayout.addView(textView2, k1f.d(-2, -2.0f, i5, 22.0f, 35.0f, 22.0f, 0.0f));
                                f49 f49Var = new f49(context);
                                frameLayout.c = f49Var;
                                f49Var.setText(kh6.M0(2131754479, null));
                                lxb.X(f49Var, nwb.Hi, null);
                                f49Var.setProgressColor(nwb.x0(null, nwb.Ci, false));
                                int i7 = nwb.Di;
                                int x0 = nwb.x0(null, i7, false);
                                nwb.x0(null, nwb.Fi, false);
                                f49Var.setBackground(ewb.e(x0, 14.0f));
                                Drawable background = f49Var.getBackground();
                                hxb M = lxb.M(i7);
                                f49Var.setBackground(background);
                                lxb.j(f49Var, background, M, null, null);
                                frameLayout.addView(f49Var, k1f.i(-2.0f, 28.0f, 8388661, 0.0f, 18.0f, 14.0f, 0.0f));
                                frameLayout.setAddOnClickListener(new tg3(this, frameLayout, (byte) 13));
                                qk4Var = frameLayout;
                            } else {
                                qk4Var = new ktb(context);
                            }
                        } else {
                            ?? frameLayout2 = new FrameLayout(context);
                            qua quaVar = new qua(context);
                            frameLayout2.a = quaVar;
                            quaVar.setTextSize(16);
                            if (!kh6.a0) {
                                i6 = 3;
                            }
                            quaVar.setGravity(i6);
                            int i8 = nwb.o6;
                            lxb.W(quaVar, i8, null);
                            quaVar.setTag(Integer.valueOf(i8));
                            frameLayout2.addView(quaVar);
                            ImageView imageView = new ImageView(context);
                            frameLayout2.b = imageView;
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            frameLayout2.addView(imageView);
                            qk4Var = frameLayout2;
                        }
                    } else {
                        qk4Var = new wtb(context);
                    }
                } else {
                    qk4 qk4Var2 = new qk4(this.e, context);
                    qk4Var2.setOnReorderButtonTouchListener(new h8(this, qk4Var2, (byte) 5));
                    qk4Var2.setOnOptionsClick(new kh3(this, (byte) 19));
                    qk4Var = qk4Var2;
                }
            } else {
                SpannableStringBuilder V2 = bm.V2(kh6.a0(null, null, 2131751673, new Object[0]));
                ?? frameLayout3 = new FrameLayout(context);
                ?? imageView2 = new ImageView(context);
                frameLayout3.a = imageView2;
                imageView2.f(2131624019, 90, 90, null);
                imageView2.setScaleType(ImageView.ScaleType.CENTER);
                imageView2.d();
                imageView2.setImportantForAccessibility(2);
                frameLayout3.addView(imageView2, k1f.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                imageView2.setOnClickListener(new kh3(frameLayout3, (byte) 18));
                TextView textView3 = new TextView(context);
                lxb.X(textView3, nwb.B6, null);
                textView3.setTextSize(1, 14.0f);
                textView3.setGravity(17);
                textView3.setText(V2);
                frameLayout3.addView(textView3, k1f.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                qk4Var = frameLayout3;
            }
        } else {
            qk4Var = new zk5(context);
        }
        return new ig9(qk4Var);
    }
}

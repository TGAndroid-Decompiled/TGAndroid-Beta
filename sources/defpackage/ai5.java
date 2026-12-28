package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.a;
public final class ai5 extends p38 {
    public final byte c;
    public final Object d;

    public ai5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(dff dffVar, Object obj) {
        switch (this.c) {
            case 0:
                dffVar.removeView((View) obj);
                return;
            case 1:
                dffVar.removeView((View) obj);
                return;
            case 2:
                dffVar.removeView((View) obj);
                return;
            case 3:
                dffVar.removeView((View) obj);
                return;
            default:
                dffVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((nf5) obj).n1.length;
            case 1:
                return ((az5) obj).J.length;
            case 2:
                return ((lt8) obj).m1.size();
            case 3:
                return ((lw8) obj).f.length;
            default:
                if (((ple) obj).b != 0) {
                    return 1;
                }
                return 2;
        }
    }

    @Override
    public final int c(Object obj) {
        switch (this.c) {
            case 4:
                return -1;
            default:
                return super.c(obj);
        }
    }

    @Override
    public final Object e(dff dffVar, int i) {
        int i2;
        boolean z;
        float f;
        ImageView imageView;
        View view;
        byte b = this.c;
        int i3 = 2;
        int i4 = 0;
        Bitmap bitmap = null;
        Object obj = this.d;
        switch (b) {
            case 0:
                yl4 yl4Var = new yl4(this, ((nf5) obj).getContext(), i, (byte) 1);
                yl4Var.setOnClickListener(new v0(this, i, (byte) 10));
                yl4Var.setFocusable(true);
                yl4Var.setTag(Integer.valueOf(i));
                yl4Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                yl4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                yl4Var.setLayoutParams(new ViewGroup.LayoutParams(nm.M(200.0f), -1));
                if (i == 0) {
                    yl4Var.setContentDescription(ki6.M0(2131742697, null));
                } else if (i == 1) {
                    yl4Var.setContentDescription(ki6.M0(2131742695, null));
                } else {
                    yl4Var.setContentDescription(ki6.M0(2131742696, null));
                }
                if (i == 0) {
                    i2 = 2131624195;
                } else if (i == 1) {
                    i2 = 2131624197;
                } else {
                    i2 = 2131624196;
                }
                lob h = mob.h(nm.z2(null, i2));
                h.r = false;
                yl4Var.setImageDrawable(h);
                if (yl4Var.getParent() != null) {
                    ((ViewGroup) yl4Var.getParent()).removeView(yl4Var);
                }
                dffVar.addView(yl4Var, 0);
                return yl4Var;
            case 1:
                TextView textView = new TextView(dffVar.getContext());
                az5 az5Var = (az5) obj;
                textView.setTag(az5Var.a);
                TextView textView2 = new TextView(dffVar.getContext());
                textView2.setTag(az5Var.b);
                u6a u6aVar = new u6a(dffVar.getContext(), textView, textView2);
                int i5 = aje.A6;
                rh4.w(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                u6aVar.addView(textView, nqh.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                cke.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(nm.O(2.33f), 1.0f);
                textView2.setGravity(17);
                u6aVar.addView(textView2, nqh.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                dffVar.addView(u6aVar, 0);
                textView.setText(az5Var.J[i]);
                textView2.setText(nm.X2(az5Var.K[i]));
                return u6aVar;
            case 2:
                lt8 lt8Var = (lt8) obj;
                kt8 kt8Var = new kt8(lt8Var, lt8Var.getContext(), i);
                dffVar.addView(kt8Var);
                kt8Var.a = i;
                gu8 gu8Var = (gu8) lt8Var.m1.get(i);
                byte b2 = gu8Var.a;
                String str = gu8Var.d;
                String str2 = gu8Var.c;
                TextView textView3 = kt8Var.b;
                kd6 kd6Var = kt8Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (lt8Var.x1) {
                        byte b3 = lt8Var.w1;
                        if (b3 == 4) {
                            textView3.setText(ki6.M0(2131754346, null));
                            kd6Var.setText(nm.X2(ki6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(ki6.M0(2131746558, null));
                            kd6Var.setText(nm.X2(ki6.M0(2131746556, null)));
                        } else if (b3 == 24) {
                            textView3.setText(ki6.M0(2131746538, null));
                            kd6Var.setText(nm.X2(ki6.M0(2131746536, null)));
                        } else if (b3 == 10) {
                            textView3.setText(ki6.M0(2131746586, null));
                            kd6Var.setText(nm.X2(ki6.M0(2131746584, null)));
                        } else if (b3 == 2) {
                            textView3.setText(ki6.M0(2131746578, null));
                            kd6Var.setText(nm.X2(ki6.M0(2131746576, null)));
                        } else if (b3 == 9) {
                            textView3.setText(ki6.M0(2131746591, null));
                            kd6Var.setText(nm.X2(ki6.M0(2131746589, null)));
                        } else if (b3 == 8) {
                            textView3.setText(ki6.M0(2131746528, null));
                            kd6Var.setText(nm.X2(ki6.M0(2131746526, null)));
                        } else if (b3 == 13) {
                            textView3.setText(ki6.M0(2131746532, null));
                            kd6Var.setText(nm.X2(ki6.M0(2131746531, null)));
                        } else if (b3 == 38) {
                            textView3.setText(ki6.M0(2131746575, null));
                            kd6Var.setText(nm.X2(ki6.M0(2131746574, null)));
                        } else if (b3 == 22) {
                            textView3.setText(ki6.M0(2131746525, null));
                            kd6Var.setText(nm.X2(ki6.M0(2131746524, null)));
                        } else if (b3 == 23) {
                            textView3.setText(ki6.M0(2131746551, null));
                            kd6Var.setText(nm.X2(ki6.M0(2131746550, null)));
                        } else if (b3 == 41) {
                            textView3.setText(ki6.M0(2131746544, null));
                            kd6Var.setText(nm.X2(ki6.M0(2131746543, null)));
                        } else {
                            textView3.setText(str2);
                            kd6Var.setText(nm.X2(str));
                        }
                        kt8Var.h = false;
                    } else {
                        textView3.setText(str2);
                        kd6Var.setText(nm.X2(str));
                        kt8Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    kd6Var.setText("");
                    kt8Var.h = true;
                }
                kd6Var.setMaxWidth(ym5.a(kd6Var.getText(), kd6Var.getPaint()));
                kt8Var.requestLayout();
                if (gu8Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && kt8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(kt8Var.getContext());
                    kt8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = kt8Var.getContext();
                    int i6 = lt8.H1;
                    cc ccVar = new cc(lt8Var.K0, context, true);
                    ccVar.a(2131231834, ki6.M0(2131749233, null), ki6.M0(2131749234, null));
                    kt8Var.d.addView(r2[0], nqh.o(-1, -2));
                    cc ccVar2 = new cc(lt8Var.K0, kt8Var.getContext(), true);
                    ccVar2.a(2131231830, ki6.M0(2131749231, null), ki6.M0(2131749232, null));
                    kt8Var.d.addView(r2[1], nqh.o(-1, -2));
                    cc ccVar3 = new cc(lt8Var.K0, kt8Var.getContext(), true);
                    cc[] ccVarArr = {ccVar, ccVar2, ccVar3};
                    ccVar3.a(2131231937, ki6.M0(2131749229, null), ki6.M0(2131749230, null));
                    kt8Var.d.addView(ccVarArr[2], nqh.o(-1, -2));
                    kt8Var.addView(kt8Var.d, nqh.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = kt8Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kd6Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = nm.M(f);
                return kt8Var;
            case 3:
                lw8 lw8Var = (lw8) obj;
                boolean z2 = lw8Var.H;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(lw8Var.getContext());
                    frameLayout.setBackground(new wn7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(lw8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232710);
                    frameLayout.addView(imageView2, nqh.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(lw8Var.getContext());
                    textView4.setText(ki6.M0(2131742668, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(nm.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(nm.o());
                    frameLayout.addView(textView4, nqh.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(lw8Var.getContext());
                    imageView3.setTag(Integer.valueOf(i));
                    try {
                        File h2 = a.h();
                        StringBuilder sb = new StringBuilder("cthumb");
                        if (i == 0 || (i == 1 && z2)) {
                            i3 = 1;
                        }
                        sb.append(i3);
                        sb.append(".jpg");
                        bitmap = BitmapFactory.decodeFile(new File(h2, sb.toString()).getAbsolutePath());
                    } catch (Throwable unused) {
                    }
                    if (bitmap != null) {
                        imageView3.setImageBitmap(bitmap);
                    } else {
                        imageView3.setImageResource(2131231501);
                    }
                    imageView3.setScaleType(ImageView.ScaleType.FIT_XY);
                    imageView = imageView3;
                }
                if (imageView.getParent() != null) {
                    ((ViewGroup) imageView.getParent()).removeView(imageView);
                }
                dffVar.addView(imageView, 0);
                return imageView;
            default:
                ple pleVar = (ple) obj;
                if (i == 0) {
                    view = pleVar.y0;
                } else {
                    view = pleVar.r0;
                }
                dffVar.addView(view);
                return view;
        }
    }

    @Override
    public final boolean f(View view, Object obj) {
        switch (this.c) {
            case 0:
                return view.equals(obj);
            case 1:
                return view.equals(obj);
            case 2:
                if (view != obj) {
                    return false;
                }
                return true;
            case 3:
                return view.equals(obj);
            default:
                if (obj != view) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final void h(int i) {
        switch (this.c) {
            case 0:
                return;
            case 1:
                az5 az5Var = (az5) this.d;
                az5Var.e.setCurrentPage(i);
                az5Var.L = i;
                return;
            case 2:
            case 3:
            default:
                return;
        }
    }

    private final void j(int i) {
    }

    private final void k(int i) {
    }
}

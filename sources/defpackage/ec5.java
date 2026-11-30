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
public final class ec5 extends rw7 {
    public final byte c;
    public final Object d;

    public ec5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(wkc wkcVar, Object obj) {
        switch (this.c) {
            case 0:
                wkcVar.removeView((View) obj);
                return;
            case 1:
                wkcVar.removeView((View) obj);
                return;
            case 2:
                wkcVar.removeView((View) obj);
                return;
            case 3:
                wkcVar.removeView((View) obj);
                return;
            default:
                wkcVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((e95) obj).o1.length;
            case 1:
                return ((ys5) obj).G.length;
            case 2:
                return ((an8) obj).n1.size();
            case 3:
                return ((fq8) obj).f.length;
            default:
                if (((ftb) obj).b != 0) {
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
    public final Object e(wkc wkcVar, int i) {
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
                ai4 ai4Var = new ai4(this, ((e95) obj).getContext(), i, (byte) 1);
                ai4Var.setOnClickListener(new w0(this, i, (byte) 9));
                ai4Var.setFocusable(true);
                ai4Var.setTag(Integer.valueOf(i));
                ai4Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                ai4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                ai4Var.setLayoutParams(new ViewGroup.LayoutParams(gl.M(200.0f), -1));
                if (i == 0) {
                    ai4Var.setContentDescription(sc6.M0(2131742896, null));
                } else if (i == 1) {
                    ai4Var.setContentDescription(sc6.M0(2131742894, null));
                } else {
                    ai4Var.setContentDescription(sc6.M0(2131742895, null));
                }
                if (i == 0) {
                    i2 = 2131624177;
                } else if (i == 1) {
                    i2 = 2131624179;
                } else {
                    i2 = 2131624178;
                }
                wib h = xib.h(gl.w2(null, i2));
                h.s = false;
                ai4Var.setImageDrawable(h);
                if (ai4Var.getParent() != null) {
                    ((ViewGroup) ai4Var.getParent()).removeView(ai4Var);
                }
                wkcVar.addView(ai4Var, 0);
                return ai4Var;
            case 1:
                TextView textView = new TextView(wkcVar.getContext());
                ys5 ys5Var = (ys5) obj;
                textView.setTag(ys5Var.a);
                TextView textView2 = new TextView(wkcVar.getContext());
                textView2.setTag(ys5Var.b);
                st stVar = new st(wkcVar.getContext(), textView, textView2);
                int i5 = pqb.G6;
                me4.w(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                stVar.addView(textView, que.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                nrb.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(gl.O(2.33f), 1.0f);
                textView2.setGravity(17);
                stVar.addView(textView2, que.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                wkcVar.addView(stVar, 0);
                textView.setText(ys5Var.G[i]);
                textView2.setText(gl.T2(ys5Var.H[i]));
                return stVar;
            case 2:
                an8 an8Var = (an8) obj;
                zm8 zm8Var = new zm8(an8Var, an8Var.getContext(), i);
                wkcVar.addView(zm8Var);
                zm8Var.a = i;
                xn8 xn8Var = (xn8) an8Var.n1.get(i);
                byte b2 = xn8Var.a;
                String str = xn8Var.d;
                String str2 = xn8Var.c;
                TextView textView3 = zm8Var.b;
                s76 s76Var = zm8Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (an8Var.y1) {
                        byte b3 = an8Var.x1;
                        if (b3 == 4) {
                            textView3.setText(sc6.M0(2131754346, null));
                            s76Var.setText(gl.T2(sc6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(sc6.M0(2131746713, null));
                            s76Var.setText(gl.T2(sc6.M0(2131746711, null)));
                        } else if (b3 == 24) {
                            textView3.setText(sc6.M0(2131746693, null));
                            s76Var.setText(gl.T2(sc6.M0(2131746691, null)));
                        } else if (b3 == 10) {
                            textView3.setText(sc6.M0(2131746741, null));
                            s76Var.setText(gl.T2(sc6.M0(2131746739, null)));
                        } else if (b3 == 2) {
                            textView3.setText(sc6.M0(2131746733, null));
                            s76Var.setText(gl.T2(sc6.M0(2131746731, null)));
                        } else if (b3 == 9) {
                            textView3.setText(sc6.M0(2131746746, null));
                            s76Var.setText(gl.T2(sc6.M0(2131746744, null)));
                        } else if (b3 == 8) {
                            textView3.setText(sc6.M0(2131746683, null));
                            s76Var.setText(gl.T2(sc6.M0(2131746681, null)));
                        } else if (b3 == 13) {
                            textView3.setText(sc6.M0(2131746687, null));
                            s76Var.setText(gl.T2(sc6.M0(2131746686, null)));
                        } else if (b3 == 38) {
                            textView3.setText(sc6.M0(2131746730, null));
                            s76Var.setText(gl.T2(sc6.M0(2131746729, null)));
                        } else if (b3 == 22) {
                            textView3.setText(sc6.M0(2131746680, null));
                            s76Var.setText(gl.T2(sc6.M0(2131746679, null)));
                        } else if (b3 == 23) {
                            textView3.setText(sc6.M0(2131746706, null));
                            s76Var.setText(gl.T2(sc6.M0(2131746705, null)));
                        } else if (b3 == 41) {
                            textView3.setText(sc6.M0(2131746699, null));
                            s76Var.setText(gl.T2(sc6.M0(2131746698, null)));
                        } else {
                            textView3.setText(str2);
                            s76Var.setText(gl.T2(str));
                        }
                        zm8Var.h = false;
                    } else {
                        textView3.setText(str2);
                        s76Var.setText(gl.T2(str));
                        zm8Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    s76Var.setText("");
                    zm8Var.h = true;
                }
                s76Var.setMaxWidth(jh5.a(s76Var.getText(), s76Var.getPaint()));
                zm8Var.requestLayout();
                if (xn8Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && zm8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(zm8Var.getContext());
                    zm8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = zm8Var.getContext();
                    int i6 = an8.I1;
                    ac acVar = new ac(an8Var.J0, context, true);
                    acVar.a(2131231828, sc6.M0(2131749337, null), sc6.M0(2131749338, null));
                    zm8Var.d.addView(r2[0], que.o(-1, -2));
                    ac acVar2 = new ac(an8Var.J0, zm8Var.getContext(), true);
                    acVar2.a(2131231824, sc6.M0(2131749335, null), sc6.M0(2131749336, null));
                    zm8Var.d.addView(r2[1], que.o(-1, -2));
                    ac acVar3 = new ac(an8Var.J0, zm8Var.getContext(), true);
                    ac[] acVarArr = {acVar, acVar2, acVar3};
                    acVar3.a(2131231931, sc6.M0(2131749333, null), sc6.M0(2131749334, null));
                    zm8Var.d.addView(acVarArr[2], que.o(-1, -2));
                    zm8Var.addView(zm8Var.d, que.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = zm8Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) s76Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = gl.M(f);
                return zm8Var;
            case 3:
                fq8 fq8Var = (fq8) obj;
                boolean z2 = fq8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(fq8Var.getContext());
                    frameLayout.setBackground(new pi7(-14602694, -13935795, -14395293, -14203560, true, false));
                    ImageView imageView2 = new ImageView(fq8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232698);
                    frameLayout.addView(imageView2, que.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(fq8Var.getContext());
                    textView4.setText(sc6.M0(2131742867, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(gl.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(gl.o());
                    frameLayout.addView(textView4, que.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(fq8Var.getContext());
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
                        imageView3.setImageResource(2131231498);
                    }
                    imageView3.setScaleType(ImageView.ScaleType.FIT_XY);
                    imageView = imageView3;
                }
                if (imageView.getParent() != null) {
                    ((ViewGroup) imageView.getParent()).removeView(imageView);
                }
                wkcVar.addView(imageView, 0);
                return imageView;
            default:
                ftb ftbVar = (ftb) obj;
                if (i == 0) {
                    view = ftbVar.v0;
                } else {
                    view = ftbVar.o0;
                }
                wkcVar.addView(view);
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
                ys5 ys5Var = (ys5) this.d;
                ys5Var.e.setCurrentPage(i);
                ys5Var.I = i;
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

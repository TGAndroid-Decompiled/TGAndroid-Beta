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
public final class tg5 extends b28 {
    public final byte c;
    public final Object d;

    public tg5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(mqc mqcVar, Object obj) {
        switch (this.c) {
            case 0:
                mqcVar.removeView((View) obj);
                return;
            case 1:
                mqcVar.removeView((View) obj);
                return;
            case 2:
                mqcVar.removeView((View) obj);
                return;
            case 3:
                mqcVar.removeView((View) obj);
                return;
            default:
                mqcVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ud5) obj).k1.length;
            case 1:
                return ((kx5) obj).G.length;
            case 2:
                return ((os8) obj).j1.size();
            case 3:
                return ((sv8) obj).f.length;
            default:
                if (((zyb) obj).b != 0) {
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
    public final Object e(mqc mqcVar, int i) {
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
                ok4 ok4Var = new ok4(this, ((ud5) obj).getContext(), i, (byte) 1);
                ok4Var.setOnClickListener(new w0(this, i, (byte) 10));
                ok4Var.setFocusable(true);
                ok4Var.setTag(Integer.valueOf(i));
                ok4Var.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
                ok4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                ok4Var.setLayoutParams(new ViewGroup.LayoutParams(am.M(200.0f), -1));
                if (i == 0) {
                    ok4Var.setContentDescription(jh6.M0(2131742823, null));
                } else if (i == 1) {
                    ok4Var.setContentDescription(jh6.M0(2131742821, null));
                } else {
                    ok4Var.setContentDescription(jh6.M0(2131742822, null));
                }
                if (i == 0) {
                    i2 = 2131624178;
                } else if (i == 1) {
                    i2 = 2131624180;
                } else {
                    i2 = 2131624179;
                }
                pob h = qob.h(am.y2(null, i2));
                h.s = false;
                ok4Var.setImageDrawable(h);
                if (ok4Var.getParent() != null) {
                    ((ViewGroup) ok4Var.getParent()).removeView(ok4Var);
                }
                mqcVar.addView(ok4Var, 0);
                return ok4Var;
            case 1:
                TextView textView = new TextView(mqcVar.getContext());
                kx5 kx5Var = (kx5) obj;
                textView.setTag(kx5Var.a);
                TextView textView2 = new TextView(mqcVar.getContext());
                textView2.setTag(kx5Var.b);
                f6a f6aVar = new f6a(mqcVar.getContext(), textView, textView2);
                int i5 = jwb.G6;
                ah4.w(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                f6aVar.addView(textView, b1f.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                hxb.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(am.O(2.33f), 1.0f);
                textView2.setGravity(17);
                f6aVar.addView(textView2, b1f.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                mqcVar.addView(f6aVar, 0);
                textView.setText(kx5Var.G[i]);
                textView2.setText(am.V2(kx5Var.H[i]));
                return f6aVar;
            case 2:
                os8 os8Var = (os8) obj;
                ns8 ns8Var = new ns8(os8Var, os8Var.getContext(), i);
                mqcVar.addView(ns8Var);
                ns8Var.a = i;
                kt8 kt8Var = (kt8) os8Var.j1.get(i);
                byte b2 = kt8Var.a;
                String str = kt8Var.d;
                String str2 = kt8Var.c;
                TextView textView3 = ns8Var.b;
                hc6 hc6Var = ns8Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (os8Var.u1) {
                        byte b3 = os8Var.t1;
                        if (b3 == 4) {
                            textView3.setText(jh6.M0(2131754346, null));
                            hc6Var.setText(am.V2(jh6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(jh6.M0(2131746652, null));
                            hc6Var.setText(am.V2(jh6.M0(2131746650, null)));
                        } else if (b3 == 24) {
                            textView3.setText(jh6.M0(2131746632, null));
                            hc6Var.setText(am.V2(jh6.M0(2131746630, null)));
                        } else if (b3 == 10) {
                            textView3.setText(jh6.M0(2131746680, null));
                            hc6Var.setText(am.V2(jh6.M0(2131746678, null)));
                        } else if (b3 == 2) {
                            textView3.setText(jh6.M0(2131746672, null));
                            hc6Var.setText(am.V2(jh6.M0(2131746670, null)));
                        } else if (b3 == 9) {
                            textView3.setText(jh6.M0(2131746685, null));
                            hc6Var.setText(am.V2(jh6.M0(2131746683, null)));
                        } else if (b3 == 8) {
                            textView3.setText(jh6.M0(2131746622, null));
                            hc6Var.setText(am.V2(jh6.M0(2131746620, null)));
                        } else if (b3 == 13) {
                            textView3.setText(jh6.M0(2131746626, null));
                            hc6Var.setText(am.V2(jh6.M0(2131746625, null)));
                        } else if (b3 == 38) {
                            textView3.setText(jh6.M0(2131746669, null));
                            hc6Var.setText(am.V2(jh6.M0(2131746668, null)));
                        } else if (b3 == 22) {
                            textView3.setText(jh6.M0(2131746619, null));
                            hc6Var.setText(am.V2(jh6.M0(2131746618, null)));
                        } else if (b3 == 23) {
                            textView3.setText(jh6.M0(2131746645, null));
                            hc6Var.setText(am.V2(jh6.M0(2131746644, null)));
                        } else if (b3 == 41) {
                            textView3.setText(jh6.M0(2131746638, null));
                            hc6Var.setText(am.V2(jh6.M0(2131746637, null)));
                        } else {
                            textView3.setText(str2);
                            hc6Var.setText(am.V2(str));
                        }
                        ns8Var.h = false;
                    } else {
                        textView3.setText(str2);
                        hc6Var.setText(am.V2(str));
                        ns8Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    hc6Var.setText("");
                    ns8Var.h = true;
                }
                hc6Var.setMaxWidth(xl5.a(hc6Var.getText(), hc6Var.getPaint()));
                ns8Var.requestLayout();
                if (kt8Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && ns8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(ns8Var.getContext());
                    ns8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = ns8Var.getContext();
                    int i6 = os8.E1;
                    dc dcVar = new dc(os8Var.H0, context, true);
                    dcVar.a(2131231829, jh6.M0(2131749321, null), jh6.M0(2131749322, null));
                    ns8Var.d.addView(r2[0], b1f.o(-1, -2));
                    dc dcVar2 = new dc(os8Var.H0, ns8Var.getContext(), true);
                    dcVar2.a(2131231825, jh6.M0(2131749319, null), jh6.M0(2131749320, null));
                    ns8Var.d.addView(r2[1], b1f.o(-1, -2));
                    dc dcVar3 = new dc(os8Var.H0, ns8Var.getContext(), true);
                    dc[] dcVarArr = {dcVar, dcVar2, dcVar3};
                    dcVar3.a(2131231932, jh6.M0(2131749317, null), jh6.M0(2131749318, null));
                    ns8Var.d.addView(dcVarArr[2], b1f.o(-1, -2));
                    ns8Var.addView(ns8Var.d, b1f.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = ns8Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hc6Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = am.M(f);
                return ns8Var;
            case 3:
                sv8 sv8Var = (sv8) obj;
                boolean z2 = sv8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(sv8Var.getContext());
                    frameLayout.setBackground(new xm7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(sv8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232705);
                    frameLayout.addView(imageView2, b1f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(sv8Var.getContext());
                    textView4.setText(jh6.M0(2131742794, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(am.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(am.o());
                    frameLayout.addView(textView4, b1f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(sv8Var.getContext());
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
                mqcVar.addView(imageView, 0);
                return imageView;
            default:
                zyb zybVar = (zyb) obj;
                if (i == 0) {
                    view = zybVar.v0;
                } else {
                    view = zybVar.o0;
                }
                mqcVar.addView(view);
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
                kx5 kx5Var = (kx5) this.d;
                kx5Var.e.setCurrentPage(i);
                kx5Var.I = i;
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

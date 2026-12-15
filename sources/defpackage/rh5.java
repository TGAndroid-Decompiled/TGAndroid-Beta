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
public final class rh5 extends h38 {
    public final byte c;
    public final Object d;

    public rh5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(psc pscVar, Object obj) {
        switch (this.c) {
            case 0:
                pscVar.removeView((View) obj);
                return;
            case 1:
                pscVar.removeView((View) obj);
                return;
            case 2:
                pscVar.removeView((View) obj);
                return;
            case 3:
                pscVar.removeView((View) obj);
                return;
            default:
                pscVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((se5) obj).k1.length;
            case 1:
                return ((jy5) obj).G.length;
            case 2:
                return ((st8) obj).j1.size();
            case 3:
                return ((vw8) obj).f.length;
            default:
                if (((y0c) obj).b != 0) {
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
    public final Object e(psc pscVar, int i) {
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
                dl4 dl4Var = new dl4(this, ((se5) obj).getContext(), i, (byte) 1);
                dl4Var.setOnClickListener(new w0(this, i, (byte) 10));
                dl4Var.setFocusable(true);
                dl4Var.setTag(Integer.valueOf(i));
                dl4Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                dl4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                dl4Var.setLayoutParams(new ViewGroup.LayoutParams(bm.M(200.0f), -1));
                if (i == 0) {
                    dl4Var.setContentDescription(ii6.M0(2131742806, null));
                } else if (i == 1) {
                    dl4Var.setContentDescription(ii6.M0(2131742804, null));
                } else {
                    dl4Var.setContentDescription(ii6.M0(2131742805, null));
                }
                if (i == 0) {
                    i2 = 2131624178;
                } else if (i == 1) {
                    i2 = 2131624180;
                } else {
                    i2 = 2131624179;
                }
                lqb h = mqb.h(bm.y2(null, i2));
                h.s = false;
                dl4Var.setImageDrawable(h);
                if (dl4Var.getParent() != null) {
                    ((ViewGroup) dl4Var.getParent()).removeView(dl4Var);
                }
                pscVar.addView(dl4Var, 0);
                return dl4Var;
            case 1:
                TextView textView = new TextView(pscVar.getContext());
                jy5 jy5Var = (jy5) obj;
                textView.setTag(jy5Var.a);
                TextView textView2 = new TextView(pscVar.getContext());
                textView2.setTag(jy5Var.b);
                n7a n7aVar = new n7a(pscVar.getContext(), textView, textView2);
                int i5 = eyb.A6;
                zu2.s(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                n7aVar.addView(textView, j3f.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                gzb.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(bm.O(2.33f), 1.0f);
                textView2.setGravity(17);
                n7aVar.addView(textView2, j3f.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                pscVar.addView(n7aVar, 0);
                textView.setText(jy5Var.G[i]);
                textView2.setText(bm.V2(jy5Var.H[i]));
                return n7aVar;
            case 2:
                st8 st8Var = (st8) obj;
                rt8 rt8Var = new rt8(st8Var, st8Var.getContext(), i);
                pscVar.addView(rt8Var);
                rt8Var.a = i;
                ou8 ou8Var = (ou8) st8Var.j1.get(i);
                byte b2 = ou8Var.a;
                String str = ou8Var.d;
                String str2 = ou8Var.c;
                TextView textView3 = rt8Var.b;
                gd6 gd6Var = rt8Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (st8Var.u1) {
                        byte b3 = st8Var.t1;
                        if (b3 == 4) {
                            textView3.setText(ii6.M0(2131754346, null));
                            gd6Var.setText(bm.V2(ii6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(ii6.M0(2131746636, null));
                            gd6Var.setText(bm.V2(ii6.M0(2131746634, null)));
                        } else if (b3 == 24) {
                            textView3.setText(ii6.M0(2131746616, null));
                            gd6Var.setText(bm.V2(ii6.M0(2131746614, null)));
                        } else if (b3 == 10) {
                            textView3.setText(ii6.M0(2131746664, null));
                            gd6Var.setText(bm.V2(ii6.M0(2131746662, null)));
                        } else if (b3 == 2) {
                            textView3.setText(ii6.M0(2131746656, null));
                            gd6Var.setText(bm.V2(ii6.M0(2131746654, null)));
                        } else if (b3 == 9) {
                            textView3.setText(ii6.M0(2131746669, null));
                            gd6Var.setText(bm.V2(ii6.M0(2131746667, null)));
                        } else if (b3 == 8) {
                            textView3.setText(ii6.M0(2131746606, null));
                            gd6Var.setText(bm.V2(ii6.M0(2131746604, null)));
                        } else if (b3 == 13) {
                            textView3.setText(ii6.M0(2131746610, null));
                            gd6Var.setText(bm.V2(ii6.M0(2131746609, null)));
                        } else if (b3 == 38) {
                            textView3.setText(ii6.M0(2131746653, null));
                            gd6Var.setText(bm.V2(ii6.M0(2131746652, null)));
                        } else if (b3 == 22) {
                            textView3.setText(ii6.M0(2131746603, null));
                            gd6Var.setText(bm.V2(ii6.M0(2131746602, null)));
                        } else if (b3 == 23) {
                            textView3.setText(ii6.M0(2131746629, null));
                            gd6Var.setText(bm.V2(ii6.M0(2131746628, null)));
                        } else if (b3 == 41) {
                            textView3.setText(ii6.M0(2131746622, null));
                            gd6Var.setText(bm.V2(ii6.M0(2131746621, null)));
                        } else {
                            textView3.setText(str2);
                            gd6Var.setText(bm.V2(str));
                        }
                        rt8Var.h = false;
                    } else {
                        textView3.setText(str2);
                        gd6Var.setText(bm.V2(str));
                        rt8Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    gd6Var.setText("");
                    rt8Var.h = true;
                }
                gd6Var.setMaxWidth(vm5.a(gd6Var.getText(), gd6Var.getPaint()));
                rt8Var.requestLayout();
                if (ou8Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && rt8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(rt8Var.getContext());
                    rt8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = rt8Var.getContext();
                    int i6 = st8.E1;
                    ec ecVar = new ec(st8Var.H0, context, true);
                    ecVar.a(2131231829, ii6.M0(2131749312, null), ii6.M0(2131749313, null));
                    rt8Var.d.addView(r2[0], j3f.o(-1, -2));
                    ec ecVar2 = new ec(st8Var.H0, rt8Var.getContext(), true);
                    ecVar2.a(2131231825, ii6.M0(2131749310, null), ii6.M0(2131749311, null));
                    rt8Var.d.addView(r2[1], j3f.o(-1, -2));
                    ec ecVar3 = new ec(st8Var.H0, rt8Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(2131231932, ii6.M0(2131749308, null), ii6.M0(2131749309, null));
                    rt8Var.d.addView(ecVarArr[2], j3f.o(-1, -2));
                    rt8Var.addView(rt8Var.d, j3f.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = rt8Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gd6Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = bm.M(f);
                return rt8Var;
            case 3:
                vw8 vw8Var = (vw8) obj;
                boolean z2 = vw8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(vw8Var.getContext());
                    frameLayout.setBackground(new yn7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(vw8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232705);
                    frameLayout.addView(imageView2, j3f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(vw8Var.getContext());
                    textView4.setText(ii6.M0(2131742777, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(bm.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(bm.o());
                    frameLayout.addView(textView4, j3f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(vw8Var.getContext());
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
                pscVar.addView(imageView, 0);
                return imageView;
            default:
                y0c y0cVar = (y0c) obj;
                if (i == 0) {
                    view = y0cVar.v0;
                } else {
                    view = y0cVar.o0;
                }
                pscVar.addView(view);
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
                jy5 jy5Var = (jy5) this.d;
                jy5Var.e.setCurrentPage(i);
                jy5Var.I = i;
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

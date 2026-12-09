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
public final class tg5 extends m28 {
    public final byte c;
    public final Object d;

    public tg5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(wqc wqcVar, Object obj) {
        switch (this.c) {
            case 0:
                wqcVar.removeView((View) obj);
                return;
            case 1:
                wqcVar.removeView((View) obj);
                return;
            case 2:
                wqcVar.removeView((View) obj);
                return;
            case 3:
                wqcVar.removeView((View) obj);
                return;
            default:
                wqcVar.removeView((View) obj);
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
                return ((mx5) obj).G.length;
            case 2:
                return ((ys8) obj).j1.size();
            case 3:
                return ((bw8) obj).f.length;
            default:
                if (((dzb) obj).b != 0) {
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
    public final Object e(wqc wqcVar, int i) {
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
                pk4 pk4Var = new pk4(this, ((ud5) obj).getContext(), i, (byte) 1);
                pk4Var.setOnClickListener(new w0(this, i, (byte) 10));
                pk4Var.setFocusable(true);
                pk4Var.setTag(Integer.valueOf(i));
                pk4Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                pk4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                pk4Var.setLayoutParams(new ViewGroup.LayoutParams(bm.M(200.0f), -1));
                if (i == 0) {
                    pk4Var.setContentDescription(kh6.M0(2131742837, null));
                } else if (i == 1) {
                    pk4Var.setContentDescription(kh6.M0(2131742835, null));
                } else {
                    pk4Var.setContentDescription(kh6.M0(2131742836, null));
                }
                if (i == 0) {
                    i2 = 2131624178;
                } else if (i == 1) {
                    i2 = 2131624180;
                } else {
                    i2 = 2131624179;
                }
                tob h = uob.h(bm.y2(null, i2));
                h.s = false;
                pk4Var.setImageDrawable(h);
                if (pk4Var.getParent() != null) {
                    ((ViewGroup) pk4Var.getParent()).removeView(pk4Var);
                }
                wqcVar.addView(pk4Var, 0);
                return pk4Var;
            case 1:
                TextView textView = new TextView(wqcVar.getContext());
                mx5 mx5Var = (mx5) obj;
                textView.setTag(mx5Var.a);
                TextView textView2 = new TextView(wqcVar.getContext());
                textView2.setTag(mx5Var.b);
                pu puVar = new pu(wqcVar.getContext(), textView, textView2);
                int i5 = nwb.G6;
                bh4.w(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                puVar.addView(textView, k1f.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                lxb.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(bm.O(2.33f), 1.0f);
                textView2.setGravity(17);
                puVar.addView(textView2, k1f.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                wqcVar.addView(puVar, 0);
                textView.setText(mx5Var.G[i]);
                textView2.setText(bm.V2(mx5Var.H[i]));
                return puVar;
            case 2:
                ys8 ys8Var = (ys8) obj;
                xs8 xs8Var = new xs8(ys8Var, ys8Var.getContext(), i);
                wqcVar.addView(xs8Var);
                xs8Var.a = i;
                ut8 ut8Var = (ut8) ys8Var.j1.get(i);
                byte b2 = ut8Var.a;
                String str = ut8Var.d;
                String str2 = ut8Var.c;
                TextView textView3 = xs8Var.b;
                ic6 ic6Var = xs8Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (ys8Var.u1) {
                        byte b3 = ys8Var.t1;
                        if (b3 == 4) {
                            textView3.setText(kh6.M0(2131754346, null));
                            ic6Var.setText(bm.V2(kh6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(kh6.M0(2131746660, null));
                            ic6Var.setText(bm.V2(kh6.M0(2131746658, null)));
                        } else if (b3 == 24) {
                            textView3.setText(kh6.M0(2131746640, null));
                            ic6Var.setText(bm.V2(kh6.M0(2131746638, null)));
                        } else if (b3 == 10) {
                            textView3.setText(kh6.M0(2131746688, null));
                            ic6Var.setText(bm.V2(kh6.M0(2131746686, null)));
                        } else if (b3 == 2) {
                            textView3.setText(kh6.M0(2131746680, null));
                            ic6Var.setText(bm.V2(kh6.M0(2131746678, null)));
                        } else if (b3 == 9) {
                            textView3.setText(kh6.M0(2131746693, null));
                            ic6Var.setText(bm.V2(kh6.M0(2131746691, null)));
                        } else if (b3 == 8) {
                            textView3.setText(kh6.M0(2131746630, null));
                            ic6Var.setText(bm.V2(kh6.M0(2131746628, null)));
                        } else if (b3 == 13) {
                            textView3.setText(kh6.M0(2131746634, null));
                            ic6Var.setText(bm.V2(kh6.M0(2131746633, null)));
                        } else if (b3 == 38) {
                            textView3.setText(kh6.M0(2131746677, null));
                            ic6Var.setText(bm.V2(kh6.M0(2131746676, null)));
                        } else if (b3 == 22) {
                            textView3.setText(kh6.M0(2131746627, null));
                            ic6Var.setText(bm.V2(kh6.M0(2131746626, null)));
                        } else if (b3 == 23) {
                            textView3.setText(kh6.M0(2131746653, null));
                            ic6Var.setText(bm.V2(kh6.M0(2131746652, null)));
                        } else if (b3 == 41) {
                            textView3.setText(kh6.M0(2131746646, null));
                            ic6Var.setText(bm.V2(kh6.M0(2131746645, null)));
                        } else {
                            textView3.setText(str2);
                            ic6Var.setText(bm.V2(str));
                        }
                        xs8Var.h = false;
                    } else {
                        textView3.setText(str2);
                        ic6Var.setText(bm.V2(str));
                        xs8Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    ic6Var.setText("");
                    xs8Var.h = true;
                }
                ic6Var.setMaxWidth(yl5.a(ic6Var.getText(), ic6Var.getPaint()));
                xs8Var.requestLayout();
                if (ut8Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && xs8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(xs8Var.getContext());
                    xs8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = xs8Var.getContext();
                    int i6 = ys8.E1;
                    ec ecVar = new ec(ys8Var.H0, context, true);
                    ecVar.a(2131231829, kh6.M0(2131749329, null), kh6.M0(2131749330, null));
                    xs8Var.d.addView(r2[0], k1f.o(-1, -2));
                    ec ecVar2 = new ec(ys8Var.H0, xs8Var.getContext(), true);
                    ecVar2.a(2131231825, kh6.M0(2131749327, null), kh6.M0(2131749328, null));
                    xs8Var.d.addView(r2[1], k1f.o(-1, -2));
                    ec ecVar3 = new ec(ys8Var.H0, xs8Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(2131231932, kh6.M0(2131749325, null), kh6.M0(2131749326, null));
                    xs8Var.d.addView(ecVarArr[2], k1f.o(-1, -2));
                    xs8Var.addView(xs8Var.d, k1f.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = xs8Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ic6Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = bm.M(f);
                return xs8Var;
            case 3:
                bw8 bw8Var = (bw8) obj;
                boolean z2 = bw8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(bw8Var.getContext());
                    frameLayout.setBackground(new kn7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(bw8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232705);
                    frameLayout.addView(imageView2, k1f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(bw8Var.getContext());
                    textView4.setText(kh6.M0(2131742808, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(bm.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(bm.o());
                    frameLayout.addView(textView4, k1f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(bw8Var.getContext());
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
                wqcVar.addView(imageView, 0);
                return imageView;
            default:
                dzb dzbVar = (dzb) obj;
                if (i == 0) {
                    view = dzbVar.v0;
                } else {
                    view = dzbVar.o0;
                }
                wqcVar.addView(view);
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
                mx5 mx5Var = (mx5) this.d;
                mx5Var.e.setCurrentPage(i);
                mx5Var.I = i;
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

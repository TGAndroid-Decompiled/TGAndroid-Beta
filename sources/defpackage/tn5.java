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
public final class tn5 extends mb8 {
    public final byte c;
    public final Object d;

    public tn5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(j5d j5dVar, Object obj) {
        switch (this.c) {
            case 0:
                j5dVar.removeView((View) obj);
                return;
            case 1:
                j5dVar.removeView((View) obj);
                return;
            case 2:
                j5dVar.removeView((View) obj);
                return;
            case 3:
                j5dVar.removeView((View) obj);
                return;
            default:
                j5dVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((vk5) obj).n1.length;
            case 1:
                return ((w46) obj).J.length;
            case 2:
                return ((z19) obj).m1.size();
            case 3:
                return ((d59) obj).f.length;
            default:
                if (((hbc) obj).b != 0) {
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
    public final Object e(j5d j5dVar, int i) {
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
                bq4 bq4Var = new bq4(this, ((vk5) obj).getContext(), i, (byte) 1);
                bq4Var.setOnClickListener(new v0(this, i, (byte) 10));
                bq4Var.setFocusable(true);
                bq4Var.setTag(Integer.valueOf(i));
                bq4Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                bq4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                bq4Var.setLayoutParams(new ViewGroup.LayoutParams(cn.M(200.0f), -1));
                if (i == 0) {
                    bq4Var.setContentDescription(xo6.M0(2131742694, null));
                } else if (i == 1) {
                    bq4Var.setContentDescription(xo6.M0(2131742692, null));
                } else {
                    bq4Var.setContentDescription(xo6.M0(2131742693, null));
                }
                if (i == 0) {
                    i2 = 2131624195;
                } else if (i == 1) {
                    i2 = 2131624197;
                } else {
                    i2 = 2131624196;
                }
                q0c h = r0c.h(cn.z2(null, i2));
                h.r = false;
                bq4Var.setImageDrawable(h);
                if (bq4Var.getParent() != null) {
                    ((ViewGroup) bq4Var.getParent()).removeView(bq4Var);
                }
                j5dVar.addView(bq4Var, 0);
                return bq4Var;
            case 1:
                TextView textView = new TextView(j5dVar.getContext());
                w46 w46Var = (w46) obj;
                textView.setTag(w46Var.a);
                TextView textView2 = new TextView(j5dVar.getContext());
                textView2.setTag(w46Var.b);
                wga wgaVar = new wga(j5dVar.getContext(), textView, textView2);
                int i5 = l8c.A6;
                rl4.w(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                wgaVar.addView(textView, mgf.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                n9c.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(cn.O(2.33f), 1.0f);
                textView2.setGravity(17);
                wgaVar.addView(textView2, mgf.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                j5dVar.addView(wgaVar, 0);
                textView.setText(w46Var.J[i]);
                textView2.setText(cn.W2(w46Var.K[i]));
                return wgaVar;
            case 2:
                z19 z19Var = (z19) obj;
                y19 y19Var = new y19(z19Var, z19Var.getContext(), i);
                j5dVar.addView(y19Var);
                y19Var.a = i;
                w29 w29Var = (w29) z19Var.m1.get(i);
                byte b2 = w29Var.a;
                String str = w29Var.d;
                String str2 = w29Var.c;
                TextView textView3 = y19Var.b;
                vj6 vj6Var = y19Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (z19Var.x1) {
                        byte b3 = z19Var.w1;
                        if (b3 == 4) {
                            textView3.setText(xo6.M0(2131754346, null));
                            vj6Var.setText(cn.W2(xo6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(xo6.M0(2131746555, null));
                            vj6Var.setText(cn.W2(xo6.M0(2131746553, null)));
                        } else if (b3 == 24) {
                            textView3.setText(xo6.M0(2131746535, null));
                            vj6Var.setText(cn.W2(xo6.M0(2131746533, null)));
                        } else if (b3 == 10) {
                            textView3.setText(xo6.M0(2131746583, null));
                            vj6Var.setText(cn.W2(xo6.M0(2131746581, null)));
                        } else if (b3 == 2) {
                            textView3.setText(xo6.M0(2131746575, null));
                            vj6Var.setText(cn.W2(xo6.M0(2131746573, null)));
                        } else if (b3 == 9) {
                            textView3.setText(xo6.M0(2131746588, null));
                            vj6Var.setText(cn.W2(xo6.M0(2131746586, null)));
                        } else if (b3 == 8) {
                            textView3.setText(xo6.M0(2131746525, null));
                            vj6Var.setText(cn.W2(xo6.M0(2131746523, null)));
                        } else if (b3 == 13) {
                            textView3.setText(xo6.M0(2131746529, null));
                            vj6Var.setText(cn.W2(xo6.M0(2131746528, null)));
                        } else if (b3 == 38) {
                            textView3.setText(xo6.M0(2131746572, null));
                            vj6Var.setText(cn.W2(xo6.M0(2131746571, null)));
                        } else if (b3 == 22) {
                            textView3.setText(xo6.M0(2131746522, null));
                            vj6Var.setText(cn.W2(xo6.M0(2131746521, null)));
                        } else if (b3 == 23) {
                            textView3.setText(xo6.M0(2131746548, null));
                            vj6Var.setText(cn.W2(xo6.M0(2131746547, null)));
                        } else if (b3 == 41) {
                            textView3.setText(xo6.M0(2131746541, null));
                            vj6Var.setText(cn.W2(xo6.M0(2131746540, null)));
                        } else {
                            textView3.setText(str2);
                            vj6Var.setText(cn.W2(str));
                        }
                        y19Var.h = false;
                    } else {
                        textView3.setText(str2);
                        vj6Var.setText(cn.W2(str));
                        y19Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    vj6Var.setText("");
                    y19Var.h = true;
                }
                vj6Var.setMaxWidth(ws5.a(vj6Var.getText(), vj6Var.getPaint()));
                y19Var.requestLayout();
                if (w29Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && y19Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(y19Var.getContext());
                    y19Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = y19Var.getContext();
                    int i6 = z19.H1;
                    ec ecVar = new ec(z19Var.K0, context, true);
                    ecVar.a(2131231834, xo6.M0(2131749230, null), xo6.M0(2131749231, null));
                    y19Var.d.addView(r2[0], mgf.o(-1, -2));
                    ec ecVar2 = new ec(z19Var.K0, y19Var.getContext(), true);
                    ecVar2.a(2131231830, xo6.M0(2131749228, null), xo6.M0(2131749229, null));
                    y19Var.d.addView(r2[1], mgf.o(-1, -2));
                    ec ecVar3 = new ec(z19Var.K0, y19Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(2131231937, xo6.M0(2131749226, null), xo6.M0(2131749227, null));
                    y19Var.d.addView(ecVarArr[2], mgf.o(-1, -2));
                    y19Var.addView(y19Var.d, mgf.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = y19Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vj6Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = cn.M(f);
                return y19Var;
            case 3:
                d59 d59Var = (d59) obj;
                boolean z2 = d59Var.H;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(d59Var.getContext());
                    frameLayout.setBackground(new dv7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(d59Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232710);
                    frameLayout.addView(imageView2, mgf.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(d59Var.getContext());
                    textView4.setText(xo6.M0(2131742665, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(cn.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(cn.o());
                    frameLayout.addView(textView4, mgf.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(d59Var.getContext());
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
                j5dVar.addView(imageView, 0);
                return imageView;
            default:
                hbc hbcVar = (hbc) obj;
                if (i == 0) {
                    view = hbcVar.y0;
                } else {
                    view = hbcVar.r0;
                }
                j5dVar.addView(view);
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
                w46 w46Var = (w46) this.d;
                w46Var.e.setCurrentPage(i);
                w46Var.L = i;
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

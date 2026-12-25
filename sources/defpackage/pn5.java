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
public final class pn5 extends na8 {
    public final byte c;
    public final Object d;

    public pn5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(y3d y3dVar, Object obj) {
        switch (this.c) {
            case 0:
                y3dVar.removeView((View) obj);
                return;
            case 1:
                y3dVar.removeView((View) obj);
                return;
            case 2:
                y3dVar.removeView((View) obj);
                return;
            case 3:
                y3dVar.removeView((View) obj);
                return;
            default:
                y3dVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((rk5) obj).n1.length;
            case 1:
                return ((t46) obj).J.length;
            case 2:
                return ((a19) obj).m1.size();
            case 3:
                return ((e49) obj).f.length;
            default:
                if (((y9c) obj).b != 0) {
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
    public final Object e(y3d y3dVar, int i) {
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
                zp4 zp4Var = new zp4(this, ((rk5) obj).getContext(), i, (byte) 1);
                zp4Var.setOnClickListener(new v0(this, i, (byte) 10));
                zp4Var.setFocusable(true);
                zp4Var.setTag(Integer.valueOf(i));
                zp4Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                zp4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                zp4Var.setLayoutParams(new ViewGroup.LayoutParams(cn.M(200.0f), -1));
                if (i == 0) {
                    zp4Var.setContentDescription(uo6.M0(2131742697, null));
                } else if (i == 1) {
                    zp4Var.setContentDescription(uo6.M0(2131742695, null));
                } else {
                    zp4Var.setContentDescription(uo6.M0(2131742696, null));
                }
                if (i == 0) {
                    i2 = 2131624195;
                } else if (i == 1) {
                    i2 = 2131624197;
                } else {
                    i2 = 2131624196;
                }
                jzb h = kzb.h(cn.z2(null, i2));
                h.r = false;
                zp4Var.setImageDrawable(h);
                if (zp4Var.getParent() != null) {
                    ((ViewGroup) zp4Var.getParent()).removeView(zp4Var);
                }
                y3dVar.addView(zp4Var, 0);
                return zp4Var;
            case 1:
                TextView textView = new TextView(y3dVar.getContext());
                t46 t46Var = (t46) obj;
                textView.setTag(t46Var.a);
                TextView textView2 = new TextView(y3dVar.getContext());
                textView2.setTag(t46Var.b);
                xfa xfaVar = new xfa(y3dVar.getContext(), textView, textView2);
                int i5 = d7c.A6;
                pl4.w(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                xfaVar.addView(textView, eff.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                f8c.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(cn.O(2.33f), 1.0f);
                textView2.setGravity(17);
                xfaVar.addView(textView2, eff.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                y3dVar.addView(xfaVar, 0);
                textView.setText(t46Var.J[i]);
                textView2.setText(cn.W2(t46Var.K[i]));
                return xfaVar;
            case 2:
                a19 a19Var = (a19) obj;
                z09 z09Var = new z09(a19Var, a19Var.getContext(), i);
                y3dVar.addView(z09Var);
                z09Var.a = i;
                w19 w19Var = (w19) a19Var.m1.get(i);
                byte b2 = w19Var.a;
                String str = w19Var.d;
                String str2 = w19Var.c;
                TextView textView3 = z09Var.b;
                tj6 tj6Var = z09Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (a19Var.x1) {
                        byte b3 = a19Var.w1;
                        if (b3 == 4) {
                            textView3.setText(uo6.M0(2131754346, null));
                            tj6Var.setText(cn.W2(uo6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(uo6.M0(2131746558, null));
                            tj6Var.setText(cn.W2(uo6.M0(2131746556, null)));
                        } else if (b3 == 24) {
                            textView3.setText(uo6.M0(2131746538, null));
                            tj6Var.setText(cn.W2(uo6.M0(2131746536, null)));
                        } else if (b3 == 10) {
                            textView3.setText(uo6.M0(2131746586, null));
                            tj6Var.setText(cn.W2(uo6.M0(2131746584, null)));
                        } else if (b3 == 2) {
                            textView3.setText(uo6.M0(2131746578, null));
                            tj6Var.setText(cn.W2(uo6.M0(2131746576, null)));
                        } else if (b3 == 9) {
                            textView3.setText(uo6.M0(2131746591, null));
                            tj6Var.setText(cn.W2(uo6.M0(2131746589, null)));
                        } else if (b3 == 8) {
                            textView3.setText(uo6.M0(2131746528, null));
                            tj6Var.setText(cn.W2(uo6.M0(2131746526, null)));
                        } else if (b3 == 13) {
                            textView3.setText(uo6.M0(2131746532, null));
                            tj6Var.setText(cn.W2(uo6.M0(2131746531, null)));
                        } else if (b3 == 38) {
                            textView3.setText(uo6.M0(2131746575, null));
                            tj6Var.setText(cn.W2(uo6.M0(2131746574, null)));
                        } else if (b3 == 22) {
                            textView3.setText(uo6.M0(2131746525, null));
                            tj6Var.setText(cn.W2(uo6.M0(2131746524, null)));
                        } else if (b3 == 23) {
                            textView3.setText(uo6.M0(2131746551, null));
                            tj6Var.setText(cn.W2(uo6.M0(2131746550, null)));
                        } else if (b3 == 41) {
                            textView3.setText(uo6.M0(2131746544, null));
                            tj6Var.setText(cn.W2(uo6.M0(2131746543, null)));
                        } else {
                            textView3.setText(str2);
                            tj6Var.setText(cn.W2(str));
                        }
                        z09Var.h = false;
                    } else {
                        textView3.setText(str2);
                        tj6Var.setText(cn.W2(str));
                        z09Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    tj6Var.setText("");
                    z09Var.h = true;
                }
                tj6Var.setMaxWidth(ss5.a(tj6Var.getText(), tj6Var.getPaint()));
                z09Var.requestLayout();
                if (w19Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && z09Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(z09Var.getContext());
                    z09Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = z09Var.getContext();
                    int i6 = a19.H1;
                    ec ecVar = new ec(a19Var.K0, context, true);
                    ecVar.a(2131231834, uo6.M0(2131749233, null), uo6.M0(2131749234, null));
                    z09Var.d.addView(r2[0], eff.o(-1, -2));
                    ec ecVar2 = new ec(a19Var.K0, z09Var.getContext(), true);
                    ecVar2.a(2131231830, uo6.M0(2131749231, null), uo6.M0(2131749232, null));
                    z09Var.d.addView(r2[1], eff.o(-1, -2));
                    ec ecVar3 = new ec(a19Var.K0, z09Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(2131231937, uo6.M0(2131749229, null), uo6.M0(2131749230, null));
                    z09Var.d.addView(ecVarArr[2], eff.o(-1, -2));
                    z09Var.addView(z09Var.d, eff.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = z09Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tj6Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = cn.M(f);
                return z09Var;
            case 3:
                e49 e49Var = (e49) obj;
                boolean z2 = e49Var.H;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(e49Var.getContext());
                    frameLayout.setBackground(new pu7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(e49Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232710);
                    frameLayout.addView(imageView2, eff.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(e49Var.getContext());
                    textView4.setText(uo6.M0(2131742668, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(cn.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(cn.o());
                    frameLayout.addView(textView4, eff.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(e49Var.getContext());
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
                y3dVar.addView(imageView, 0);
                return imageView;
            default:
                y9c y9cVar = (y9c) obj;
                if (i == 0) {
                    view = y9cVar.y0;
                } else {
                    view = y9cVar.r0;
                }
                y3dVar.addView(view);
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
                t46 t46Var = (t46) this.d;
                t46Var.e.setCurrentPage(i);
                t46Var.L = i;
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

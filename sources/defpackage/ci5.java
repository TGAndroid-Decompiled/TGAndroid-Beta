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
public final class ci5 extends i58 {
    public final byte c;
    public final Object d;

    public ci5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(ajf ajfVar, Object obj) {
        switch (this.c) {
            case 0:
                ajfVar.removeView((View) obj);
                return;
            case 1:
                ajfVar.removeView((View) obj);
                return;
            case 2:
                ajfVar.removeView((View) obj);
                return;
            case 3:
                ajfVar.removeView((View) obj);
                return;
            default:
                ajfVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((pf5) obj).n1.length;
            case 1:
                return ((bz5) obj).J.length;
            case 2:
                return ((dv8) obj).m1.size();
            case 3:
                return ((cy8) obj).f.length;
            default:
                if (((ooe) obj).b != 0) {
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
    public final Object e(ajf ajfVar, int i) {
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
                zl4 zl4Var = new zl4(this, ((pf5) obj).getContext(), i, (byte) 1);
                zl4Var.setOnClickListener(new v0(this, i, (byte) 10));
                zl4Var.setFocusable(true);
                zl4Var.setTag(Integer.valueOf(i));
                zl4Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                zl4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                zl4Var.setLayoutParams(new ViewGroup.LayoutParams(nm.M(200.0f), -1));
                if (i == 0) {
                    zl4Var.setContentDescription(fj6.M0(2131742662, null));
                } else if (i == 1) {
                    zl4Var.setContentDescription(fj6.M0(2131742660, null));
                } else {
                    zl4Var.setContentDescription(fj6.M0(2131742661, null));
                }
                if (i == 0) {
                    i2 = 2131624195;
                } else if (i == 1) {
                    i2 = 2131624197;
                } else {
                    i2 = 2131624196;
                }
                tqb h = uqb.h(nm.z2(null, i2));
                h.r = false;
                zl4Var.setImageDrawable(h);
                if (zl4Var.getParent() != null) {
                    ((ViewGroup) zl4Var.getParent()).removeView(zl4Var);
                }
                ajfVar.addView(zl4Var, 0);
                return zl4Var;
            case 1:
                TextView textView = new TextView(ajfVar.getContext());
                bz5 bz5Var = (bz5) obj;
                textView.setTag(bz5Var.a);
                TextView textView2 = new TextView(ajfVar.getContext());
                textView2.setTag(bz5Var.b);
                p8a p8aVar = new p8a(ajfVar.getContext(), textView, textView2);
                int i5 = yle.A6;
                sh4.w(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                p8aVar.addView(textView, euh.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                ane.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(nm.O(2.33f), 1.0f);
                textView2.setGravity(17);
                p8aVar.addView(textView2, euh.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                ajfVar.addView(p8aVar, 0);
                textView.setText(bz5Var.J[i]);
                textView2.setText(nm.X2(bz5Var.K[i]));
                return p8aVar;
            case 2:
                dv8 dv8Var = (dv8) obj;
                cv8 cv8Var = new cv8(dv8Var, dv8Var.getContext(), i);
                ajfVar.addView(cv8Var);
                cv8Var.a = i;
                zv8 zv8Var = (zv8) dv8Var.m1.get(i);
                byte b2 = zv8Var.a;
                String str = zv8Var.d;
                String str2 = zv8Var.c;
                TextView textView3 = cv8Var.b;
                od6 od6Var = cv8Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (dv8Var.x1) {
                        byte b3 = dv8Var.w1;
                        if (b3 == 4) {
                            textView3.setText(fj6.M0(2131754346, null));
                            od6Var.setText(nm.X2(fj6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(fj6.M0(2131746525, null));
                            od6Var.setText(nm.X2(fj6.M0(2131746523, null)));
                        } else if (b3 == 24) {
                            textView3.setText(fj6.M0(2131746505, null));
                            od6Var.setText(nm.X2(fj6.M0(2131746503, null)));
                        } else if (b3 == 10) {
                            textView3.setText(fj6.M0(2131746553, null));
                            od6Var.setText(nm.X2(fj6.M0(2131746551, null)));
                        } else if (b3 == 2) {
                            textView3.setText(fj6.M0(2131746545, null));
                            od6Var.setText(nm.X2(fj6.M0(2131746543, null)));
                        } else if (b3 == 9) {
                            textView3.setText(fj6.M0(2131746558, null));
                            od6Var.setText(nm.X2(fj6.M0(2131746556, null)));
                        } else if (b3 == 8) {
                            textView3.setText(fj6.M0(2131746495, null));
                            od6Var.setText(nm.X2(fj6.M0(2131746493, null)));
                        } else if (b3 == 13) {
                            textView3.setText(fj6.M0(2131746499, null));
                            od6Var.setText(nm.X2(fj6.M0(2131746498, null)));
                        } else if (b3 == 38) {
                            textView3.setText(fj6.M0(2131746542, null));
                            od6Var.setText(nm.X2(fj6.M0(2131746541, null)));
                        } else if (b3 == 22) {
                            textView3.setText(fj6.M0(2131746492, null));
                            od6Var.setText(nm.X2(fj6.M0(2131746491, null)));
                        } else if (b3 == 23) {
                            textView3.setText(fj6.M0(2131746518, null));
                            od6Var.setText(nm.X2(fj6.M0(2131746517, null)));
                        } else if (b3 == 41) {
                            textView3.setText(fj6.M0(2131746511, null));
                            od6Var.setText(nm.X2(fj6.M0(2131746510, null)));
                        } else {
                            textView3.setText(str2);
                            od6Var.setText(nm.X2(str));
                        }
                        cv8Var.h = false;
                    } else {
                        textView3.setText(str2);
                        od6Var.setText(nm.X2(str));
                        cv8Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    od6Var.setText("");
                    cv8Var.h = true;
                }
                od6Var.setMaxWidth(an5.a(od6Var.getText(), od6Var.getPaint()));
                cv8Var.requestLayout();
                if (zv8Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && cv8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(cv8Var.getContext());
                    cv8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = cv8Var.getContext();
                    int i6 = dv8.H1;
                    cc ccVar = new cc(dv8Var.K0, context, true);
                    ccVar.a(2131231834, fj6.M0(2131749233, null), fj6.M0(2131749234, null));
                    cv8Var.d.addView(r2[0], euh.o(-1, -2));
                    cc ccVar2 = new cc(dv8Var.K0, cv8Var.getContext(), true);
                    ccVar2.a(2131231830, fj6.M0(2131749231, null), fj6.M0(2131749232, null));
                    cv8Var.d.addView(r2[1], euh.o(-1, -2));
                    cc ccVar3 = new cc(dv8Var.K0, cv8Var.getContext(), true);
                    cc[] ccVarArr = {ccVar, ccVar2, ccVar3};
                    ccVar3.a(2131231937, fj6.M0(2131749229, null), fj6.M0(2131749230, null));
                    cv8Var.d.addView(ccVarArr[2], euh.o(-1, -2));
                    cv8Var.addView(cv8Var.d, euh.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = cv8Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) od6Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = nm.M(f);
                return cv8Var;
            case 3:
                cy8 cy8Var = (cy8) obj;
                boolean z2 = cy8Var.H;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(cy8Var.getContext());
                    frameLayout.setBackground(new bp7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(cy8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232710);
                    frameLayout.addView(imageView2, euh.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(cy8Var.getContext());
                    textView4.setText(fj6.M0(2131742633, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(nm.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(nm.o());
                    frameLayout.addView(textView4, euh.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(cy8Var.getContext());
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
                ajfVar.addView(imageView, 0);
                return imageView;
            default:
                ooe ooeVar = (ooe) obj;
                if (i == 0) {
                    view = ooeVar.y0;
                } else {
                    view = ooeVar.r0;
                }
                ajfVar.addView(view);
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
                bz5 bz5Var = (bz5) this.d;
                bz5Var.e.setCurrentPage(i);
                bz5Var.L = i;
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

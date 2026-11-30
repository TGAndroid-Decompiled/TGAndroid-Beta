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
public final class id5 extends yx7 {
    public final byte c;
    public final Object d;

    public id5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(emc emcVar, Object obj) {
        switch (this.c) {
            case 0:
                emcVar.removeView((View) obj);
                return;
            case 1:
                emcVar.removeView((View) obj);
                return;
            case 2:
                emcVar.removeView((View) obj);
                return;
            case 3:
                emcVar.removeView((View) obj);
                return;
            default:
                emcVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ia5) obj).o1.length;
            case 1:
                return ((bu5) obj).G.length;
            case 2:
                return ((io8) obj).n1.size();
            case 3:
                return ((nr8) obj).f.length;
            default:
                if (((nub) obj).b != 0) {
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
    public final Object e(emc emcVar, int i) {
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
                hi4 hi4Var = new hi4(this, ((ia5) obj).getContext(), i, (byte) 1);
                hi4Var.setOnClickListener(new w0(this, i, (byte) 9));
                hi4Var.setFocusable(true);
                hi4Var.setTag(Integer.valueOf(i));
                hi4Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
                hi4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                hi4Var.setLayoutParams(new ViewGroup.LayoutParams(hl.M(200.0f), -1));
                if (i == 0) {
                    hi4Var.setContentDescription(xd6.M0(2131742896, null));
                } else if (i == 1) {
                    hi4Var.setContentDescription(xd6.M0(2131742894, null));
                } else {
                    hi4Var.setContentDescription(xd6.M0(2131742895, null));
                }
                if (i == 0) {
                    i2 = 2131624177;
                } else if (i == 1) {
                    i2 = 2131624179;
                } else {
                    i2 = 2131624178;
                }
                dkb h = ekb.h(hl.w2(null, i2));
                h.s = false;
                hi4Var.setImageDrawable(h);
                if (hi4Var.getParent() != null) {
                    ((ViewGroup) hi4Var.getParent()).removeView(hi4Var);
                }
                emcVar.addView(hi4Var, 0);
                return hi4Var;
            case 1:
                TextView textView = new TextView(emcVar.getContext());
                bu5 bu5Var = (bu5) obj;
                textView.setTag(bu5Var.a);
                TextView textView2 = new TextView(emcVar.getContext());
                textView2.setTag(bu5Var.b);
                st stVar = new st(emcVar.getContext(), textView, textView2);
                int i5 = xrb.G6;
                se4.x(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                stVar.addView(textView, rwe.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                vsb.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(hl.O(2.33f), 1.0f);
                textView2.setGravity(17);
                stVar.addView(textView2, rwe.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                emcVar.addView(stVar, 0);
                textView.setText(bu5Var.G[i]);
                textView2.setText(hl.T2(bu5Var.H[i]));
                return stVar;
            case 2:
                io8 io8Var = (io8) obj;
                ho8 ho8Var = new ho8(io8Var, io8Var.getContext(), i);
                emcVar.addView(ho8Var);
                ho8Var.a = i;
                fp8 fp8Var = (fp8) io8Var.n1.get(i);
                byte b2 = fp8Var.a;
                String str = fp8Var.d;
                String str2 = fp8Var.c;
                TextView textView3 = ho8Var.b;
                v86 v86Var = ho8Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (io8Var.y1) {
                        byte b3 = io8Var.x1;
                        if (b3 == 4) {
                            textView3.setText(xd6.M0(2131754346, null));
                            v86Var.setText(hl.T2(xd6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(xd6.M0(2131746713, null));
                            v86Var.setText(hl.T2(xd6.M0(2131746711, null)));
                        } else if (b3 == 24) {
                            textView3.setText(xd6.M0(2131746693, null));
                            v86Var.setText(hl.T2(xd6.M0(2131746691, null)));
                        } else if (b3 == 10) {
                            textView3.setText(xd6.M0(2131746741, null));
                            v86Var.setText(hl.T2(xd6.M0(2131746739, null)));
                        } else if (b3 == 2) {
                            textView3.setText(xd6.M0(2131746733, null));
                            v86Var.setText(hl.T2(xd6.M0(2131746731, null)));
                        } else if (b3 == 9) {
                            textView3.setText(xd6.M0(2131746746, null));
                            v86Var.setText(hl.T2(xd6.M0(2131746744, null)));
                        } else if (b3 == 8) {
                            textView3.setText(xd6.M0(2131746683, null));
                            v86Var.setText(hl.T2(xd6.M0(2131746681, null)));
                        } else if (b3 == 13) {
                            textView3.setText(xd6.M0(2131746687, null));
                            v86Var.setText(hl.T2(xd6.M0(2131746686, null)));
                        } else if (b3 == 38) {
                            textView3.setText(xd6.M0(2131746730, null));
                            v86Var.setText(hl.T2(xd6.M0(2131746729, null)));
                        } else if (b3 == 22) {
                            textView3.setText(xd6.M0(2131746680, null));
                            v86Var.setText(hl.T2(xd6.M0(2131746679, null)));
                        } else if (b3 == 23) {
                            textView3.setText(xd6.M0(2131746706, null));
                            v86Var.setText(hl.T2(xd6.M0(2131746705, null)));
                        } else if (b3 == 41) {
                            textView3.setText(xd6.M0(2131746699, null));
                            v86Var.setText(hl.T2(xd6.M0(2131746698, null)));
                        } else {
                            textView3.setText(str2);
                            v86Var.setText(hl.T2(str));
                        }
                        ho8Var.h = false;
                    } else {
                        textView3.setText(str2);
                        v86Var.setText(hl.T2(str));
                        ho8Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    v86Var.setText("");
                    ho8Var.h = true;
                }
                v86Var.setMaxWidth(ni5.a(v86Var.getText(), v86Var.getPaint()));
                ho8Var.requestLayout();
                if (fp8Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && ho8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(ho8Var.getContext());
                    ho8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = ho8Var.getContext();
                    int i6 = io8.I1;
                    bc bcVar = new bc(io8Var.J0, context, true);
                    bcVar.a(2131231828, xd6.M0(2131749337, null), xd6.M0(2131749338, null));
                    ho8Var.d.addView(r2[0], rwe.o(-1, -2));
                    bc bcVar2 = new bc(io8Var.J0, ho8Var.getContext(), true);
                    bcVar2.a(2131231824, xd6.M0(2131749335, null), xd6.M0(2131749336, null));
                    ho8Var.d.addView(r2[1], rwe.o(-1, -2));
                    bc bcVar3 = new bc(io8Var.J0, ho8Var.getContext(), true);
                    bc[] bcVarArr = {bcVar, bcVar2, bcVar3};
                    bcVar3.a(2131231931, xd6.M0(2131749333, null), xd6.M0(2131749334, null));
                    ho8Var.d.addView(bcVarArr[2], rwe.o(-1, -2));
                    ho8Var.addView(ho8Var.d, rwe.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = ho8Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v86Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = hl.M(f);
                return ho8Var;
            case 3:
                nr8 nr8Var = (nr8) obj;
                boolean z2 = nr8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(nr8Var.getContext());
                    frameLayout.setBackground(new sj7(-14602694, -13935795, -14395293, -14203560, true, false));
                    ImageView imageView2 = new ImageView(nr8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232698);
                    frameLayout.addView(imageView2, rwe.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(nr8Var.getContext());
                    textView4.setText(xd6.M0(2131742867, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(hl.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(hl.o());
                    frameLayout.addView(textView4, rwe.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(nr8Var.getContext());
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
                emcVar.addView(imageView, 0);
                return imageView;
            default:
                nub nubVar = (nub) obj;
                if (i == 0) {
                    view = nubVar.v0;
                } else {
                    view = nubVar.o0;
                }
                emcVar.addView(view);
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
                bu5 bu5Var = (bu5) this.d;
                bu5Var.e.setCurrentPage(i);
                bu5Var.I = i;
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

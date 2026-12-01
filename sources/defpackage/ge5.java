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
public final class ge5 extends dz7 {
    public final byte c;
    public final Object d;

    public ge5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(lnc lncVar, Object obj) {
        switch (this.c) {
            case 0:
                lncVar.removeView((View) obj);
                return;
            case 1:
                lncVar.removeView((View) obj);
                return;
            case 2:
                lncVar.removeView((View) obj);
                return;
            case 3:
                lncVar.removeView((View) obj);
                return;
            default:
                lncVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((fb5) obj).k1.length;
            case 1:
                return ((yu5) obj).G.length;
            case 2:
                return ((op8) obj).j1.size();
            case 3:
                return ((ss8) obj).f.length;
            default:
                if (((uvb) obj).b != 0) {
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
    public final Object e(lnc lncVar, int i) {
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
                dj4 dj4Var = new dj4(this, ((fb5) obj).getContext(), i, (byte) 1);
                dj4Var.setOnClickListener(new w0(this, i, (byte) 9));
                dj4Var.setFocusable(true);
                dj4Var.setTag(Integer.valueOf(i));
                dj4Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                dj4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                dj4Var.setLayoutParams(new ViewGroup.LayoutParams(gl.M(200.0f), -1));
                if (i == 0) {
                    dj4Var.setContentDescription(ue6.M0(2131742894, null));
                } else if (i == 1) {
                    dj4Var.setContentDescription(ue6.M0(2131742892, null));
                } else {
                    dj4Var.setContentDescription(ue6.M0(2131742893, null));
                }
                if (i == 0) {
                    i2 = 2131624177;
                } else if (i == 1) {
                    i2 = 2131624179;
                } else {
                    i2 = 2131624178;
                }
                jlb h = klb.h(gl.w2(null, i2));
                h.s = false;
                dj4Var.setImageDrawable(h);
                if (dj4Var.getParent() != null) {
                    ((ViewGroup) dj4Var.getParent()).removeView(dj4Var);
                }
                lncVar.addView(dj4Var, 0);
                return dj4Var;
            case 1:
                TextView textView = new TextView(lncVar.getContext());
                yu5 yu5Var = (yu5) obj;
                textView.setTag(yu5Var.a);
                TextView textView2 = new TextView(lncVar.getContext());
                textView2.setTag(yu5Var.b);
                rt rtVar = new rt(lncVar.getContext(), textView, textView2);
                int i5 = etb.G6;
                nf4.x(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                rtVar.addView(textView, vxe.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                cub.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(gl.O(2.33f), 1.0f);
                textView2.setGravity(17);
                rtVar.addView(textView2, vxe.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                lncVar.addView(rtVar, 0);
                textView.setText(yu5Var.G[i]);
                textView2.setText(gl.T2(yu5Var.H[i]));
                return rtVar;
            case 2:
                op8 op8Var = (op8) obj;
                np8 np8Var = new np8(op8Var, op8Var.getContext(), i);
                lncVar.addView(np8Var);
                np8Var.a = i;
                kq8 kq8Var = (kq8) op8Var.j1.get(i);
                byte b2 = kq8Var.a;
                String str = kq8Var.d;
                String str2 = kq8Var.c;
                TextView textView3 = np8Var.b;
                t96 t96Var = np8Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (op8Var.u1) {
                        byte b3 = op8Var.t1;
                        if (b3 == 4) {
                            textView3.setText(ue6.M0(2131754346, null));
                            t96Var.setText(gl.T2(ue6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(ue6.M0(2131746711, null));
                            t96Var.setText(gl.T2(ue6.M0(2131746709, null)));
                        } else if (b3 == 24) {
                            textView3.setText(ue6.M0(2131746691, null));
                            t96Var.setText(gl.T2(ue6.M0(2131746689, null)));
                        } else if (b3 == 10) {
                            textView3.setText(ue6.M0(2131746739, null));
                            t96Var.setText(gl.T2(ue6.M0(2131746737, null)));
                        } else if (b3 == 2) {
                            textView3.setText(ue6.M0(2131746731, null));
                            t96Var.setText(gl.T2(ue6.M0(2131746729, null)));
                        } else if (b3 == 9) {
                            textView3.setText(ue6.M0(2131746744, null));
                            t96Var.setText(gl.T2(ue6.M0(2131746742, null)));
                        } else if (b3 == 8) {
                            textView3.setText(ue6.M0(2131746681, null));
                            t96Var.setText(gl.T2(ue6.M0(2131746679, null)));
                        } else if (b3 == 13) {
                            textView3.setText(ue6.M0(2131746685, null));
                            t96Var.setText(gl.T2(ue6.M0(2131746684, null)));
                        } else if (b3 == 38) {
                            textView3.setText(ue6.M0(2131746728, null));
                            t96Var.setText(gl.T2(ue6.M0(2131746727, null)));
                        } else if (b3 == 22) {
                            textView3.setText(ue6.M0(2131746678, null));
                            t96Var.setText(gl.T2(ue6.M0(2131746677, null)));
                        } else if (b3 == 23) {
                            textView3.setText(ue6.M0(2131746704, null));
                            t96Var.setText(gl.T2(ue6.M0(2131746703, null)));
                        } else if (b3 == 41) {
                            textView3.setText(ue6.M0(2131746697, null));
                            t96Var.setText(gl.T2(ue6.M0(2131746696, null)));
                        } else {
                            textView3.setText(str2);
                            t96Var.setText(gl.T2(str));
                        }
                        np8Var.h = false;
                    } else {
                        textView3.setText(str2);
                        t96Var.setText(gl.T2(str));
                        np8Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    t96Var.setText("");
                    np8Var.h = true;
                }
                t96Var.setMaxWidth(kj5.a(t96Var.getText(), t96Var.getPaint()));
                np8Var.requestLayout();
                if (kq8Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && np8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(np8Var.getContext());
                    np8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = np8Var.getContext();
                    int i6 = op8.E1;
                    ac acVar = new ac(op8Var.H0, context, true);
                    acVar.a(2131231828, ue6.M0(2131749337, null), ue6.M0(2131749338, null));
                    np8Var.d.addView(r2[0], vxe.o(-1, -2));
                    ac acVar2 = new ac(op8Var.H0, np8Var.getContext(), true);
                    acVar2.a(2131231824, ue6.M0(2131749335, null), ue6.M0(2131749336, null));
                    np8Var.d.addView(r2[1], vxe.o(-1, -2));
                    ac acVar3 = new ac(op8Var.H0, np8Var.getContext(), true);
                    ac[] acVarArr = {acVar, acVar2, acVar3};
                    acVar3.a(2131231931, ue6.M0(2131749333, null), ue6.M0(2131749334, null));
                    np8Var.d.addView(acVarArr[2], vxe.o(-1, -2));
                    np8Var.addView(np8Var.d, vxe.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = np8Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) t96Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = gl.M(f);
                return np8Var;
            case 3:
                ss8 ss8Var = (ss8) obj;
                boolean z2 = ss8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(ss8Var.getContext());
                    frameLayout.setBackground(new tk7(-14602694, -13935795, -14395293, -14203560, true, false));
                    ImageView imageView2 = new ImageView(ss8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232699);
                    frameLayout.addView(imageView2, vxe.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(ss8Var.getContext());
                    textView4.setText(ue6.M0(2131742865, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(gl.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(gl.o());
                    frameLayout.addView(textView4, vxe.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(ss8Var.getContext());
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
                lncVar.addView(imageView, 0);
                return imageView;
            default:
                uvb uvbVar = (uvb) obj;
                if (i == 0) {
                    view = uvbVar.v0;
                } else {
                    view = uvbVar.o0;
                }
                lncVar.addView(view);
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
                yu5 yu5Var = (yu5) this.d;
                yu5Var.e.setCurrentPage(i);
                yu5Var.I = i;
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

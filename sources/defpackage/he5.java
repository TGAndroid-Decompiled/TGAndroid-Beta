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
public final class he5 extends cz7 {
    public final byte c;
    public final Object d;

    public he5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(hnc hncVar, Object obj) {
        switch (this.c) {
            case 0:
                hncVar.removeView((View) obj);
                return;
            case 1:
                hncVar.removeView((View) obj);
                return;
            case 2:
                hncVar.removeView((View) obj);
                return;
            case 3:
                hncVar.removeView((View) obj);
                return;
            default:
                hncVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((gb5) obj).k1.length;
            case 1:
                return ((zu5) obj).G.length;
            case 2:
                return ((np8) obj).j1.size();
            case 3:
                return ((rs8) obj).f.length;
            default:
                if (((svb) obj).b != 0) {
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
    public final Object e(hnc hncVar, int i) {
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
                ej4 ej4Var = new ej4(this, ((gb5) obj).getContext(), i, (byte) 1);
                ej4Var.setOnClickListener(new w0(this, i, (byte) 9));
                ej4Var.setFocusable(true);
                ej4Var.setTag(Integer.valueOf(i));
                ej4Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                ej4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                ej4Var.setLayoutParams(new ViewGroup.LayoutParams(gl.M(200.0f), -1));
                if (i == 0) {
                    ej4Var.setContentDescription(ve6.M0(2131742896, null));
                } else if (i == 1) {
                    ej4Var.setContentDescription(ve6.M0(2131742894, null));
                } else {
                    ej4Var.setContentDescription(ve6.M0(2131742895, null));
                }
                if (i == 0) {
                    i2 = 2131624177;
                } else if (i == 1) {
                    i2 = 2131624179;
                } else {
                    i2 = 2131624178;
                }
                ilb h = jlb.h(gl.w2(null, i2));
                h.s = false;
                ej4Var.setImageDrawable(h);
                if (ej4Var.getParent() != null) {
                    ((ViewGroup) ej4Var.getParent()).removeView(ej4Var);
                }
                hncVar.addView(ej4Var, 0);
                return ej4Var;
            case 1:
                TextView textView = new TextView(hncVar.getContext());
                zu5 zu5Var = (zu5) obj;
                textView.setTag(zu5Var.a);
                TextView textView2 = new TextView(hncVar.getContext());
                textView2.setTag(zu5Var.b);
                rt rtVar = new rt(hncVar.getContext(), textView, textView2);
                int i5 = ctb.G6;
                of4.x(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                rtVar.addView(textView, uxe.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                aub.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(gl.O(2.33f), 1.0f);
                textView2.setGravity(17);
                rtVar.addView(textView2, uxe.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                hncVar.addView(rtVar, 0);
                textView.setText(zu5Var.G[i]);
                textView2.setText(gl.T2(zu5Var.H[i]));
                return rtVar;
            case 2:
                np8 np8Var = (np8) obj;
                mp8 mp8Var = new mp8(np8Var, np8Var.getContext(), i);
                hncVar.addView(mp8Var);
                mp8Var.a = i;
                jq8 jq8Var = (jq8) np8Var.j1.get(i);
                byte b2 = jq8Var.a;
                String str = jq8Var.d;
                String str2 = jq8Var.c;
                TextView textView3 = mp8Var.b;
                t96 t96Var = mp8Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (np8Var.u1) {
                        byte b3 = np8Var.t1;
                        if (b3 == 4) {
                            textView3.setText(ve6.M0(2131754346, null));
                            t96Var.setText(gl.T2(ve6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(ve6.M0(2131746713, null));
                            t96Var.setText(gl.T2(ve6.M0(2131746711, null)));
                        } else if (b3 == 24) {
                            textView3.setText(ve6.M0(2131746693, null));
                            t96Var.setText(gl.T2(ve6.M0(2131746691, null)));
                        } else if (b3 == 10) {
                            textView3.setText(ve6.M0(2131746741, null));
                            t96Var.setText(gl.T2(ve6.M0(2131746739, null)));
                        } else if (b3 == 2) {
                            textView3.setText(ve6.M0(2131746733, null));
                            t96Var.setText(gl.T2(ve6.M0(2131746731, null)));
                        } else if (b3 == 9) {
                            textView3.setText(ve6.M0(2131746746, null));
                            t96Var.setText(gl.T2(ve6.M0(2131746744, null)));
                        } else if (b3 == 8) {
                            textView3.setText(ve6.M0(2131746683, null));
                            t96Var.setText(gl.T2(ve6.M0(2131746681, null)));
                        } else if (b3 == 13) {
                            textView3.setText(ve6.M0(2131746687, null));
                            t96Var.setText(gl.T2(ve6.M0(2131746686, null)));
                        } else if (b3 == 38) {
                            textView3.setText(ve6.M0(2131746730, null));
                            t96Var.setText(gl.T2(ve6.M0(2131746729, null)));
                        } else if (b3 == 22) {
                            textView3.setText(ve6.M0(2131746680, null));
                            t96Var.setText(gl.T2(ve6.M0(2131746679, null)));
                        } else if (b3 == 23) {
                            textView3.setText(ve6.M0(2131746706, null));
                            t96Var.setText(gl.T2(ve6.M0(2131746705, null)));
                        } else if (b3 == 41) {
                            textView3.setText(ve6.M0(2131746699, null));
                            t96Var.setText(gl.T2(ve6.M0(2131746698, null)));
                        } else {
                            textView3.setText(str2);
                            t96Var.setText(gl.T2(str));
                        }
                        mp8Var.h = false;
                    } else {
                        textView3.setText(str2);
                        t96Var.setText(gl.T2(str));
                        mp8Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    t96Var.setText("");
                    mp8Var.h = true;
                }
                t96Var.setMaxWidth(lj5.a(t96Var.getText(), t96Var.getPaint()));
                mp8Var.requestLayout();
                if (jq8Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && mp8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(mp8Var.getContext());
                    mp8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = mp8Var.getContext();
                    int i6 = np8.E1;
                    ac acVar = new ac(np8Var.H0, context, true);
                    acVar.a(2131231828, ve6.M0(2131749337, null), ve6.M0(2131749338, null));
                    mp8Var.d.addView(r2[0], uxe.o(-1, -2));
                    ac acVar2 = new ac(np8Var.H0, mp8Var.getContext(), true);
                    acVar2.a(2131231824, ve6.M0(2131749335, null), ve6.M0(2131749336, null));
                    mp8Var.d.addView(r2[1], uxe.o(-1, -2));
                    ac acVar3 = new ac(np8Var.H0, mp8Var.getContext(), true);
                    ac[] acVarArr = {acVar, acVar2, acVar3};
                    acVar3.a(2131231931, ve6.M0(2131749333, null), ve6.M0(2131749334, null));
                    mp8Var.d.addView(acVarArr[2], uxe.o(-1, -2));
                    mp8Var.addView(mp8Var.d, uxe.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = mp8Var.d;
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
                return mp8Var;
            case 3:
                rs8 rs8Var = (rs8) obj;
                boolean z2 = rs8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(rs8Var.getContext());
                    frameLayout.setBackground(new tk7(-14602694, -13935795, -14395293, -14203560, true, false));
                    ImageView imageView2 = new ImageView(rs8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232698);
                    frameLayout.addView(imageView2, uxe.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(rs8Var.getContext());
                    textView4.setText(ve6.M0(2131742867, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(gl.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(gl.o());
                    frameLayout.addView(textView4, uxe.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(rs8Var.getContext());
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
                hncVar.addView(imageView, 0);
                return imageView;
            default:
                svb svbVar = (svb) obj;
                if (i == 0) {
                    view = svbVar.v0;
                } else {
                    view = svbVar.o0;
                }
                hncVar.addView(view);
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
                zu5 zu5Var = (zu5) this.d;
                zu5Var.e.setCurrentPage(i);
                zu5Var.I = i;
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

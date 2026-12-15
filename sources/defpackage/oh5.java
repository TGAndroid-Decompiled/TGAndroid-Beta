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
public final class oh5 extends c38 {
    public final byte c;
    public final Object d;

    public oh5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(fsc fscVar, Object obj) {
        switch (this.c) {
            case 0:
                fscVar.removeView((View) obj);
                return;
            case 1:
                fscVar.removeView((View) obj);
                return;
            case 2:
                fscVar.removeView((View) obj);
                return;
            case 3:
                fscVar.removeView((View) obj);
                return;
            default:
                fscVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((pe5) obj).k1.length;
            case 1:
                return ((gy5) obj).G.length;
            case 2:
                return ((ot8) obj).j1.size();
            case 3:
                return ((rw8) obj).f.length;
            default:
                if (((p0c) obj).b != 0) {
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
    public final Object e(fsc fscVar, int i) {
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
                al4 al4Var = new al4(this, ((pe5) obj).getContext(), i, (byte) 1);
                al4Var.setOnClickListener(new w0(this, i, (byte) 10));
                al4Var.setFocusable(true);
                al4Var.setTag(Integer.valueOf(i));
                al4Var.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                al4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                al4Var.setLayoutParams(new ViewGroup.LayoutParams(bm.M(200.0f), -1));
                if (i == 0) {
                    al4Var.setContentDescription(fi6.M0(2131742806, null));
                } else if (i == 1) {
                    al4Var.setContentDescription(fi6.M0(2131742804, null));
                } else {
                    al4Var.setContentDescription(fi6.M0(2131742805, null));
                }
                if (i == 0) {
                    i2 = 2131624178;
                } else if (i == 1) {
                    i2 = 2131624180;
                } else {
                    i2 = 2131624179;
                }
                aqb h = bqb.h(bm.y2(null, i2));
                h.s = false;
                al4Var.setImageDrawable(h);
                if (al4Var.getParent() != null) {
                    ((ViewGroup) al4Var.getParent()).removeView(al4Var);
                }
                fscVar.addView(al4Var, 0);
                return al4Var;
            case 1:
                TextView textView = new TextView(fscVar.getContext());
                gy5 gy5Var = (gy5) obj;
                textView.setTag(gy5Var.a);
                TextView textView2 = new TextView(fscVar.getContext());
                textView2.setTag(gy5Var.b);
                j7a j7aVar = new j7a(fscVar.getContext(), textView, textView2);
                int i5 = vxb.A6;
                zu2.s(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                j7aVar.addView(textView, x2f.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                xyb.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(bm.O(2.33f), 1.0f);
                textView2.setGravity(17);
                j7aVar.addView(textView2, x2f.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                fscVar.addView(j7aVar, 0);
                textView.setText(gy5Var.G[i]);
                textView2.setText(bm.V2(gy5Var.H[i]));
                return j7aVar;
            case 2:
                ot8 ot8Var = (ot8) obj;
                nt8 nt8Var = new nt8(ot8Var, ot8Var.getContext(), i);
                fscVar.addView(nt8Var);
                nt8Var.a = i;
                ku8 ku8Var = (ku8) ot8Var.j1.get(i);
                byte b2 = ku8Var.a;
                String str = ku8Var.d;
                String str2 = ku8Var.c;
                TextView textView3 = nt8Var.b;
                dd6 dd6Var = nt8Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (ot8Var.u1) {
                        byte b3 = ot8Var.t1;
                        if (b3 == 4) {
                            textView3.setText(fi6.M0(2131754346, null));
                            dd6Var.setText(bm.V2(fi6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(fi6.M0(2131746636, null));
                            dd6Var.setText(bm.V2(fi6.M0(2131746634, null)));
                        } else if (b3 == 24) {
                            textView3.setText(fi6.M0(2131746616, null));
                            dd6Var.setText(bm.V2(fi6.M0(2131746614, null)));
                        } else if (b3 == 10) {
                            textView3.setText(fi6.M0(2131746664, null));
                            dd6Var.setText(bm.V2(fi6.M0(2131746662, null)));
                        } else if (b3 == 2) {
                            textView3.setText(fi6.M0(2131746656, null));
                            dd6Var.setText(bm.V2(fi6.M0(2131746654, null)));
                        } else if (b3 == 9) {
                            textView3.setText(fi6.M0(2131746669, null));
                            dd6Var.setText(bm.V2(fi6.M0(2131746667, null)));
                        } else if (b3 == 8) {
                            textView3.setText(fi6.M0(2131746606, null));
                            dd6Var.setText(bm.V2(fi6.M0(2131746604, null)));
                        } else if (b3 == 13) {
                            textView3.setText(fi6.M0(2131746610, null));
                            dd6Var.setText(bm.V2(fi6.M0(2131746609, null)));
                        } else if (b3 == 38) {
                            textView3.setText(fi6.M0(2131746653, null));
                            dd6Var.setText(bm.V2(fi6.M0(2131746652, null)));
                        } else if (b3 == 22) {
                            textView3.setText(fi6.M0(2131746603, null));
                            dd6Var.setText(bm.V2(fi6.M0(2131746602, null)));
                        } else if (b3 == 23) {
                            textView3.setText(fi6.M0(2131746629, null));
                            dd6Var.setText(bm.V2(fi6.M0(2131746628, null)));
                        } else if (b3 == 41) {
                            textView3.setText(fi6.M0(2131746622, null));
                            dd6Var.setText(bm.V2(fi6.M0(2131746621, null)));
                        } else {
                            textView3.setText(str2);
                            dd6Var.setText(bm.V2(str));
                        }
                        nt8Var.h = false;
                    } else {
                        textView3.setText(str2);
                        dd6Var.setText(bm.V2(str));
                        nt8Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    dd6Var.setText("");
                    nt8Var.h = true;
                }
                dd6Var.setMaxWidth(sm5.a(dd6Var.getText(), dd6Var.getPaint()));
                nt8Var.requestLayout();
                if (ku8Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && nt8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(nt8Var.getContext());
                    nt8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = nt8Var.getContext();
                    int i6 = ot8.E1;
                    ec ecVar = new ec(ot8Var.H0, context, true);
                    ecVar.a(2131231829, fi6.M0(2131749312, null), fi6.M0(2131749313, null));
                    nt8Var.d.addView(r2[0], x2f.o(-1, -2));
                    ec ecVar2 = new ec(ot8Var.H0, nt8Var.getContext(), true);
                    ecVar2.a(2131231825, fi6.M0(2131749310, null), fi6.M0(2131749311, null));
                    nt8Var.d.addView(r2[1], x2f.o(-1, -2));
                    ec ecVar3 = new ec(ot8Var.H0, nt8Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(2131231932, fi6.M0(2131749308, null), fi6.M0(2131749309, null));
                    nt8Var.d.addView(ecVarArr[2], x2f.o(-1, -2));
                    nt8Var.addView(nt8Var.d, x2f.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = nt8Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dd6Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = bm.M(f);
                return nt8Var;
            case 3:
                rw8 rw8Var = (rw8) obj;
                boolean z2 = rw8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(rw8Var.getContext());
                    frameLayout.setBackground(new un7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(rw8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232705);
                    frameLayout.addView(imageView2, x2f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(rw8Var.getContext());
                    textView4.setText(fi6.M0(2131742777, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(bm.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(bm.o());
                    frameLayout.addView(textView4, x2f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(rw8Var.getContext());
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
                fscVar.addView(imageView, 0);
                return imageView;
            default:
                p0c p0cVar = (p0c) obj;
                if (i == 0) {
                    view = p0cVar.v0;
                } else {
                    view = p0cVar.o0;
                }
                fscVar.addView(view);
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
                gy5 gy5Var = (gy5) this.d;
                gy5Var.e.setCurrentPage(i);
                gy5Var.I = i;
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

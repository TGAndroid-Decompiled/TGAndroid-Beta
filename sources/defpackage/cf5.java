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
public final class cf5 extends tz7 {
    public final byte c;
    public final Object d;

    public cf5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(goc gocVar, Object obj) {
        switch (this.c) {
            case 0:
                gocVar.removeView((View) obj);
                return;
            case 1:
                gocVar.removeView((View) obj);
                return;
            case 2:
                gocVar.removeView((View) obj);
                return;
            case 3:
                gocVar.removeView((View) obj);
                return;
            default:
                gocVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((bc5) obj).k1.length;
            case 1:
                return ((uv5) obj).G.length;
            case 2:
                return ((dq8) obj).j1.size();
            case 3:
                return ((ht8) obj).f.length;
            default:
                if (((mwb) obj).b != 0) {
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
    public final Object e(goc gocVar, int i) {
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
                yj4 yj4Var = new yj4(this, ((bc5) obj).getContext(), i, (byte) 1);
                yj4Var.setOnClickListener(new w0(this, i, (byte) 9));
                yj4Var.setFocusable(true);
                yj4Var.setTag(Integer.valueOf(i));
                yj4Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                yj4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                yj4Var.setLayoutParams(new ViewGroup.LayoutParams(pl.M(200.0f), -1));
                if (i == 0) {
                    yj4Var.setContentDescription(qf6.M0(2131742887, null));
                } else if (i == 1) {
                    yj4Var.setContentDescription(qf6.M0(2131742885, null));
                } else {
                    yj4Var.setContentDescription(qf6.M0(2131742886, null));
                }
                if (i == 0) {
                    i2 = 2131624177;
                } else if (i == 1) {
                    i2 = 2131624179;
                } else {
                    i2 = 2131624178;
                }
                cmb h = dmb.h(pl.x2(null, i2));
                h.s = false;
                yj4Var.setImageDrawable(h);
                if (yj4Var.getParent() != null) {
                    ((ViewGroup) yj4Var.getParent()).removeView(yj4Var);
                }
                gocVar.addView(yj4Var, 0);
                return yj4Var;
            case 1:
                TextView textView = new TextView(gocVar.getContext());
                uv5 uv5Var = (uv5) obj;
                textView.setTag(uv5Var.a);
                TextView textView2 = new TextView(gocVar.getContext());
                textView2.setTag(uv5Var.b);
                fu fuVar = new fu(gocVar.getContext(), textView, textView2);
                int i5 = wtb.G6;
                zt2.t(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                fuVar.addView(textView, sye.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                uub.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(pl.O(2.33f), 1.0f);
                textView2.setGravity(17);
                fuVar.addView(textView2, sye.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                gocVar.addView(fuVar, 0);
                textView.setText(uv5Var.G[i]);
                textView2.setText(pl.U2(uv5Var.H[i]));
                return fuVar;
            case 2:
                dq8 dq8Var = (dq8) obj;
                cq8 cq8Var = new cq8(dq8Var, dq8Var.getContext(), i);
                gocVar.addView(cq8Var);
                cq8Var.a = i;
                zq8 zq8Var = (zq8) dq8Var.j1.get(i);
                byte b2 = zq8Var.a;
                String str = zq8Var.d;
                String str2 = zq8Var.c;
                TextView textView3 = cq8Var.b;
                oa6 oa6Var = cq8Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (dq8Var.u1) {
                        byte b3 = dq8Var.t1;
                        if (b3 == 4) {
                            textView3.setText(qf6.M0(2131754346, null));
                            oa6Var.setText(pl.U2(qf6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(qf6.M0(2131746708, null));
                            oa6Var.setText(pl.U2(qf6.M0(2131746706, null)));
                        } else if (b3 == 24) {
                            textView3.setText(qf6.M0(2131746688, null));
                            oa6Var.setText(pl.U2(qf6.M0(2131746686, null)));
                        } else if (b3 == 10) {
                            textView3.setText(qf6.M0(2131746736, null));
                            oa6Var.setText(pl.U2(qf6.M0(2131746734, null)));
                        } else if (b3 == 2) {
                            textView3.setText(qf6.M0(2131746728, null));
                            oa6Var.setText(pl.U2(qf6.M0(2131746726, null)));
                        } else if (b3 == 9) {
                            textView3.setText(qf6.M0(2131746741, null));
                            oa6Var.setText(pl.U2(qf6.M0(2131746739, null)));
                        } else if (b3 == 8) {
                            textView3.setText(qf6.M0(2131746678, null));
                            oa6Var.setText(pl.U2(qf6.M0(2131746676, null)));
                        } else if (b3 == 13) {
                            textView3.setText(qf6.M0(2131746682, null));
                            oa6Var.setText(pl.U2(qf6.M0(2131746681, null)));
                        } else if (b3 == 38) {
                            textView3.setText(qf6.M0(2131746725, null));
                            oa6Var.setText(pl.U2(qf6.M0(2131746724, null)));
                        } else if (b3 == 22) {
                            textView3.setText(qf6.M0(2131746675, null));
                            oa6Var.setText(pl.U2(qf6.M0(2131746674, null)));
                        } else if (b3 == 23) {
                            textView3.setText(qf6.M0(2131746701, null));
                            oa6Var.setText(pl.U2(qf6.M0(2131746700, null)));
                        } else if (b3 == 41) {
                            textView3.setText(qf6.M0(2131746694, null));
                            oa6Var.setText(pl.U2(qf6.M0(2131746693, null)));
                        } else {
                            textView3.setText(str2);
                            oa6Var.setText(pl.U2(str));
                        }
                        cq8Var.h = false;
                    } else {
                        textView3.setText(str2);
                        oa6Var.setText(pl.U2(str));
                        cq8Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    oa6Var.setText("");
                    cq8Var.h = true;
                }
                oa6Var.setMaxWidth(gk5.a(oa6Var.getText(), oa6Var.getPaint()));
                cq8Var.requestLayout();
                if (zq8Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && cq8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(cq8Var.getContext());
                    cq8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = cq8Var.getContext();
                    int i6 = dq8.E1;
                    bc bcVar = new bc(dq8Var.H0, context, true);
                    bcVar.a(2131231828, qf6.M0(2131749337, null), qf6.M0(2131749338, null));
                    cq8Var.d.addView(r2[0], sye.o(-1, -2));
                    bc bcVar2 = new bc(dq8Var.H0, cq8Var.getContext(), true);
                    bcVar2.a(2131231824, qf6.M0(2131749335, null), qf6.M0(2131749336, null));
                    cq8Var.d.addView(r2[1], sye.o(-1, -2));
                    bc bcVar3 = new bc(dq8Var.H0, cq8Var.getContext(), true);
                    bc[] bcVarArr = {bcVar, bcVar2, bcVar3};
                    bcVar3.a(2131231931, qf6.M0(2131749333, null), qf6.M0(2131749334, null));
                    cq8Var.d.addView(bcVarArr[2], sye.o(-1, -2));
                    cq8Var.addView(cq8Var.d, sye.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = cq8Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) oa6Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = pl.M(f);
                return cq8Var;
            case 3:
                ht8 ht8Var = (ht8) obj;
                boolean z2 = ht8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(ht8Var.getContext());
                    frameLayout.setBackground(new nl7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(ht8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232699);
                    frameLayout.addView(imageView2, sye.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(ht8Var.getContext());
                    textView4.setText(qf6.M0(2131742858, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(pl.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(pl.o());
                    frameLayout.addView(textView4, sye.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(ht8Var.getContext());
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
                gocVar.addView(imageView, 0);
                return imageView;
            default:
                mwb mwbVar = (mwb) obj;
                if (i == 0) {
                    view = mwbVar.v0;
                } else {
                    view = mwbVar.o0;
                }
                gocVar.addView(view);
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
                uv5 uv5Var = (uv5) this.d;
                uv5Var.e.setCurrentPage(i);
                uv5Var.I = i;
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

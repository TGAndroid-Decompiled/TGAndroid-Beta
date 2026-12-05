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
public final class jf5 extends a18 {
    public final byte c;
    public final Object d;

    public jf5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(vpc vpcVar, Object obj) {
        switch (this.c) {
            case 0:
                vpcVar.removeView((View) obj);
                return;
            case 1:
                vpcVar.removeView((View) obj);
                return;
            case 2:
                vpcVar.removeView((View) obj);
                return;
            case 3:
                vpcVar.removeView((View) obj);
                return;
            default:
                vpcVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((jc5) obj).k1.length;
            case 1:
                return ((cw5) obj).G.length;
            case 2:
                return ((mr8) obj).j1.size();
            case 3:
                return ((qu8) obj).f.length;
            default:
                if (((cyb) obj).b != 0) {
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
    public final Object e(vpc vpcVar, int i) {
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
                ik4 ik4Var = new ik4(this, ((jc5) obj).getContext(), i, (byte) 1);
                ik4Var.setOnClickListener(new w0(this, i, (byte) 10));
                ik4Var.setFocusable(true);
                ik4Var.setTag(Integer.valueOf(i));
                ik4Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                ik4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                ik4Var.setLayoutParams(new ViewGroup.LayoutParams(pl.M(200.0f), -1));
                if (i == 0) {
                    ik4Var.setContentDescription(ag6.M0(2131742845, null));
                } else if (i == 1) {
                    ik4Var.setContentDescription(ag6.M0(2131742843, null));
                } else {
                    ik4Var.setContentDescription(ag6.M0(2131742844, null));
                }
                if (i == 0) {
                    i2 = 2131624177;
                } else if (i == 1) {
                    i2 = 2131624179;
                } else {
                    i2 = 2131624178;
                }
                pnb h = qnb.h(pl.x2(null, i2));
                h.s = false;
                ik4Var.setImageDrawable(h);
                if (ik4Var.getParent() != null) {
                    ((ViewGroup) ik4Var.getParent()).removeView(ik4Var);
                }
                vpcVar.addView(ik4Var, 0);
                return ik4Var;
            case 1:
                TextView textView = new TextView(vpcVar.getContext());
                cw5 cw5Var = (cw5) obj;
                textView.setTag(cw5Var.a);
                TextView textView2 = new TextView(vpcVar.getContext());
                textView2.setTag(cw5Var.b);
                fu fuVar = new fu(vpcVar.getContext(), textView, textView2);
                int i5 = lvb.G6;
                tg4.x(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                fuVar.addView(textView, j0f.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                jwb.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(pl.O(2.33f), 1.0f);
                textView2.setGravity(17);
                fuVar.addView(textView2, j0f.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                vpcVar.addView(fuVar, 0);
                textView.setText(cw5Var.G[i]);
                textView2.setText(pl.U2(cw5Var.H[i]));
                return fuVar;
            case 2:
                mr8 mr8Var = (mr8) obj;
                lr8 lr8Var = new lr8(mr8Var, mr8Var.getContext(), i);
                vpcVar.addView(lr8Var);
                lr8Var.a = i;
                is8 is8Var = (is8) mr8Var.j1.get(i);
                byte b2 = is8Var.a;
                String str = is8Var.d;
                String str2 = is8Var.c;
                TextView textView3 = lr8Var.b;
                ya6 ya6Var = lr8Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (mr8Var.u1) {
                        byte b3 = mr8Var.t1;
                        if (b3 == 4) {
                            textView3.setText(ag6.M0(2131754346, null));
                            ya6Var.setText(pl.U2(ag6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(ag6.M0(2131746668, null));
                            ya6Var.setText(pl.U2(ag6.M0(2131746666, null)));
                        } else if (b3 == 24) {
                            textView3.setText(ag6.M0(2131746648, null));
                            ya6Var.setText(pl.U2(ag6.M0(2131746646, null)));
                        } else if (b3 == 10) {
                            textView3.setText(ag6.M0(2131746696, null));
                            ya6Var.setText(pl.U2(ag6.M0(2131746694, null)));
                        } else if (b3 == 2) {
                            textView3.setText(ag6.M0(2131746688, null));
                            ya6Var.setText(pl.U2(ag6.M0(2131746686, null)));
                        } else if (b3 == 9) {
                            textView3.setText(ag6.M0(2131746701, null));
                            ya6Var.setText(pl.U2(ag6.M0(2131746699, null)));
                        } else if (b3 == 8) {
                            textView3.setText(ag6.M0(2131746638, null));
                            ya6Var.setText(pl.U2(ag6.M0(2131746636, null)));
                        } else if (b3 == 13) {
                            textView3.setText(ag6.M0(2131746642, null));
                            ya6Var.setText(pl.U2(ag6.M0(2131746641, null)));
                        } else if (b3 == 38) {
                            textView3.setText(ag6.M0(2131746685, null));
                            ya6Var.setText(pl.U2(ag6.M0(2131746684, null)));
                        } else if (b3 == 22) {
                            textView3.setText(ag6.M0(2131746635, null));
                            ya6Var.setText(pl.U2(ag6.M0(2131746634, null)));
                        } else if (b3 == 23) {
                            textView3.setText(ag6.M0(2131746661, null));
                            ya6Var.setText(pl.U2(ag6.M0(2131746660, null)));
                        } else if (b3 == 41) {
                            textView3.setText(ag6.M0(2131746654, null));
                            ya6Var.setText(pl.U2(ag6.M0(2131746653, null)));
                        } else {
                            textView3.setText(str2);
                            ya6Var.setText(pl.U2(str));
                        }
                        lr8Var.h = false;
                    } else {
                        textView3.setText(str2);
                        ya6Var.setText(pl.U2(str));
                        lr8Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    ya6Var.setText("");
                    lr8Var.h = true;
                }
                ya6Var.setMaxWidth(ok5.a(ya6Var.getText(), ya6Var.getPaint()));
                lr8Var.requestLayout();
                if (is8Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && lr8Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(lr8Var.getContext());
                    lr8Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = lr8Var.getContext();
                    int i6 = mr8.E1;
                    bc bcVar = new bc(mr8Var.H0, context, true);
                    bcVar.a(2131231828, ag6.M0(2131749337, null), ag6.M0(2131749338, null));
                    lr8Var.d.addView(r2[0], j0f.o(-1, -2));
                    bc bcVar2 = new bc(mr8Var.H0, lr8Var.getContext(), true);
                    bcVar2.a(2131231824, ag6.M0(2131749335, null), ag6.M0(2131749336, null));
                    lr8Var.d.addView(r2[1], j0f.o(-1, -2));
                    bc bcVar3 = new bc(mr8Var.H0, lr8Var.getContext(), true);
                    bc[] bcVarArr = {bcVar, bcVar2, bcVar3};
                    bcVar3.a(2131231931, ag6.M0(2131749333, null), ag6.M0(2131749334, null));
                    lr8Var.d.addView(bcVarArr[2], j0f.o(-1, -2));
                    lr8Var.addView(lr8Var.d, j0f.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = lr8Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ya6Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = pl.M(f);
                return lr8Var;
            case 3:
                qu8 qu8Var = (qu8) obj;
                boolean z2 = qu8Var.E;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(qu8Var.getContext());
                    frameLayout.setBackground(new yl7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(qu8Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232703);
                    frameLayout.addView(imageView2, j0f.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(qu8Var.getContext());
                    textView4.setText(ag6.M0(2131742816, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(pl.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(pl.o());
                    frameLayout.addView(textView4, j0f.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(qu8Var.getContext());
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
                vpcVar.addView(imageView, 0);
                return imageView;
            default:
                cyb cybVar = (cyb) obj;
                if (i == 0) {
                    view = cybVar.v0;
                } else {
                    view = cybVar.o0;
                }
                vpcVar.addView(view);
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
                cw5 cw5Var = (cw5) this.d;
                cw5Var.e.setCurrentPage(i);
                cw5Var.I = i;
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

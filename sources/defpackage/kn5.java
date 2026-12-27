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
public final class kn5 extends ib8 {
    public final byte c;
    public final Object d;

    public kn5(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final void a(poe poeVar, Object obj) {
        switch (this.c) {
            case 0:
                poeVar.removeView((View) obj);
                return;
            case 1:
                poeVar.removeView((View) obj);
                return;
            case 2:
                poeVar.removeView((View) obj);
                return;
            case 3:
                poeVar.removeView((View) obj);
                return;
            default:
                poeVar.removeView((View) obj);
                return;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((mk5) obj).n1.length;
            case 1:
                return ((o46) obj).J.length;
            case 2:
                return ((w19) obj).m1.size();
            case 3:
                return ((y49) obj).f.length;
            default:
                if (((jud) obj).b != 0) {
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
    public final Object e(poe poeVar, int i) {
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
                sp4 sp4Var = new sp4(this, ((mk5) obj).getContext(), i, (byte) 1);
                sp4Var.setOnClickListener(new v0(this, i, (byte) 10));
                sp4Var.setFocusable(true);
                sp4Var.setTag(Integer.valueOf(i));
                sp4Var.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
                sp4Var.setScaleType(ImageView.ScaleType.FIT_XY);
                sp4Var.setLayoutParams(new ViewGroup.LayoutParams(an.M(200.0f), -1));
                if (i == 0) {
                    sp4Var.setContentDescription(qo6.M0(2131742697, null));
                } else if (i == 1) {
                    sp4Var.setContentDescription(qo6.M0(2131742695, null));
                } else {
                    sp4Var.setContentDescription(qo6.M0(2131742696, null));
                }
                if (i == 0) {
                    i2 = 2131624195;
                } else if (i == 1) {
                    i2 = 2131624197;
                } else {
                    i2 = 2131624196;
                }
                j0c h = k0c.h(an.z2(null, i2));
                h.r = false;
                sp4Var.setImageDrawable(h);
                if (sp4Var.getParent() != null) {
                    ((ViewGroup) sp4Var.getParent()).removeView(sp4Var);
                }
                poeVar.addView(sp4Var, 0);
                return sp4Var;
            case 1:
                TextView textView = new TextView(poeVar.getContext());
                o46 o46Var = (o46) obj;
                textView.setTag(o46Var.a);
                TextView textView2 = new TextView(poeVar.getContext());
                textView2.setTag(o46Var.b);
                pga pgaVar = new pga(poeVar.getContext(), textView, textView2);
                int i5 = ord.A6;
                kl4.w(textView, i5, null, 1, 26.0f);
                textView.setGravity(17);
                pgaVar.addView(textView, tzg.d(-1, -2.0f, 51, 18.0f, 244.0f, 18.0f, 0.0f));
                qsd.X(textView2, i5, null);
                textView2.setTextSize(1, 15.0f);
                textView2.setLineSpacing(an.O(2.33f), 1.0f);
                textView2.setGravity(17);
                pgaVar.addView(textView2, tzg.d(-1, -2.0f, 51, 16.0f, 286.0f, 16.0f, 0.0f));
                poeVar.addView(pgaVar, 0);
                textView.setText(o46Var.J[i]);
                textView2.setText(an.X2(o46Var.K[i]));
                return pgaVar;
            case 2:
                w19 w19Var = (w19) obj;
                v19 v19Var = new v19(w19Var, w19Var.getContext(), i);
                poeVar.addView(v19Var);
                v19Var.a = i;
                s29 s29Var = (s29) w19Var.m1.get(i);
                byte b2 = s29Var.a;
                String str = s29Var.d;
                String str2 = s29Var.c;
                TextView textView3 = v19Var.b;
                pj6 pj6Var = v19Var.c;
                if (b2 != 0 && b2 != 14 && b2 != 28) {
                    if (w19Var.x1) {
                        byte b3 = w19Var.w1;
                        if (b3 == 4) {
                            textView3.setText(qo6.M0(2131754346, null));
                            pj6Var.setText(an.X2(qo6.M0(2131754345, null)));
                        } else if (b3 == 3) {
                            textView3.setText(qo6.M0(2131746558, null));
                            pj6Var.setText(an.X2(qo6.M0(2131746556, null)));
                        } else if (b3 == 24) {
                            textView3.setText(qo6.M0(2131746538, null));
                            pj6Var.setText(an.X2(qo6.M0(2131746536, null)));
                        } else if (b3 == 10) {
                            textView3.setText(qo6.M0(2131746586, null));
                            pj6Var.setText(an.X2(qo6.M0(2131746584, null)));
                        } else if (b3 == 2) {
                            textView3.setText(qo6.M0(2131746578, null));
                            pj6Var.setText(an.X2(qo6.M0(2131746576, null)));
                        } else if (b3 == 9) {
                            textView3.setText(qo6.M0(2131746591, null));
                            pj6Var.setText(an.X2(qo6.M0(2131746589, null)));
                        } else if (b3 == 8) {
                            textView3.setText(qo6.M0(2131746528, null));
                            pj6Var.setText(an.X2(qo6.M0(2131746526, null)));
                        } else if (b3 == 13) {
                            textView3.setText(qo6.M0(2131746532, null));
                            pj6Var.setText(an.X2(qo6.M0(2131746531, null)));
                        } else if (b3 == 38) {
                            textView3.setText(qo6.M0(2131746575, null));
                            pj6Var.setText(an.X2(qo6.M0(2131746574, null)));
                        } else if (b3 == 22) {
                            textView3.setText(qo6.M0(2131746525, null));
                            pj6Var.setText(an.X2(qo6.M0(2131746524, null)));
                        } else if (b3 == 23) {
                            textView3.setText(qo6.M0(2131746551, null));
                            pj6Var.setText(an.X2(qo6.M0(2131746550, null)));
                        } else if (b3 == 41) {
                            textView3.setText(qo6.M0(2131746544, null));
                            pj6Var.setText(an.X2(qo6.M0(2131746543, null)));
                        } else {
                            textView3.setText(str2);
                            pj6Var.setText(an.X2(str));
                        }
                        v19Var.h = false;
                    } else {
                        textView3.setText(str2);
                        pj6Var.setText(an.X2(str));
                        v19Var.h = false;
                    }
                } else {
                    textView3.setText("");
                    pj6Var.setText("");
                    v19Var.h = true;
                }
                pj6Var.setMaxWidth(ns5.a(pj6Var.getText(), pj6Var.getPaint()));
                v19Var.requestLayout();
                if (s29Var.a == 40) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && v19Var.d == null) {
                    LinearLayout linearLayout = new LinearLayout(v19Var.getContext());
                    v19Var.d = linearLayout;
                    linearLayout.setOrientation(1);
                    Context context = v19Var.getContext();
                    int i6 = w19.H1;
                    ec ecVar = new ec(w19Var.K0, context, true);
                    ecVar.a(2131231834, qo6.M0(2131749233, null), qo6.M0(2131749234, null));
                    v19Var.d.addView(r2[0], tzg.o(-1, -2));
                    ec ecVar2 = new ec(w19Var.K0, v19Var.getContext(), true);
                    ecVar2.a(2131231830, qo6.M0(2131749231, null), qo6.M0(2131749232, null));
                    v19Var.d.addView(r2[1], tzg.o(-1, -2));
                    ec ecVar3 = new ec(w19Var.K0, v19Var.getContext(), true);
                    ec[] ecVarArr = {ecVar, ecVar2, ecVar3};
                    ecVar3.a(2131231937, qo6.M0(2131749229, null), qo6.M0(2131749230, null));
                    v19Var.d.addView(ecVarArr[2], tzg.o(-1, -2));
                    v19Var.addView(v19Var.d, tzg.k(0.0f, -4.0f, 0.0f, 0.0f, -1, -2));
                }
                LinearLayout linearLayout2 = v19Var.d;
                if (linearLayout2 != null) {
                    if (!z) {
                        i4 = 8;
                    }
                    linearLayout2.setVisibility(i4);
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pj6Var.getLayoutParams();
                if (z) {
                    f = 6.0f;
                } else {
                    f = 10.0f;
                }
                marginLayoutParams.topMargin = an.M(f);
                return v19Var;
            case 3:
                y49 y49Var = (y49) obj;
                boolean z2 = y49Var.H;
                if (z2 && i == 0) {
                    ?? frameLayout = new FrameLayout(y49Var.getContext());
                    frameLayout.setBackground(new zu7(false, -14602694, -13935795, -14395293, -14203560));
                    ImageView imageView2 = new ImageView(y49Var.getContext());
                    imageView2.setScaleType(ImageView.ScaleType.CENTER);
                    imageView2.setImageResource(2131232710);
                    frameLayout.addView(imageView2, tzg.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
                    TextView textView4 = new TextView(y49Var.getContext());
                    textView4.setText(qo6.M0(2131742668, null));
                    textView4.setGravity(17);
                    textView4.setLineSpacing(an.M(2.0f), 1.0f);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(1, 15.0f);
                    textView4.setTypeface(an.o());
                    frameLayout.addView(textView4, tzg.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
                    imageView = frameLayout;
                } else {
                    ImageView imageView3 = new ImageView(y49Var.getContext());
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
                poeVar.addView(imageView, 0);
                return imageView;
            default:
                jud judVar = (jud) obj;
                if (i == 0) {
                    view = judVar.y0;
                } else {
                    view = judVar.r0;
                }
                poeVar.addView(view);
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
                o46 o46Var = (o46) this.d;
                o46Var.e.setCurrentPage(i);
                o46Var.L = i;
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

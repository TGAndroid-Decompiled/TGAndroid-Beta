package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.Switch;
public final class qb3 extends oa {
    public final byte d;
    public final Object e;

    public qb3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        switch (this.d) {
            case 0:
                nb3 nb3Var = (nb3) ((sb3) this.e).l3.get(bh9Var.b());
                int i = nb3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && nb3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = bh9Var.f;
                if (i2 == 4 || i2 == 3 || i2 == 5) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    @Override
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((sb3) obj).l3.size();
            case 1:
                return ((ef6) obj).s.size();
            default:
                return ((gd9) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((nb3) ((sb3) obj).l3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ef6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((ye6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((xc9) ((gd9) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        boolean z;
        float f;
        boolean z2;
        float f2;
        float f3;
        int i2;
        boolean z3;
        boolean z4;
        byte b = this.d;
        Boolean bool = null;
        boolean z5 = true;
        Object obj = this.e;
        switch (b) {
            case 0:
                sb3 sb3Var = (sb3) obj;
                ArrayList arrayList = sb3Var.l3;
                int b2 = bh9Var.b();
                View view = bh9Var.a;
                nb3 nb3Var = (nb3) arrayList.get(b2);
                int i3 = bh9Var.f;
                if (i3 == 0) {
                    l71 l71Var = (l71) view;
                    if (sb3Var.p3 != null) {
                        l71Var.e(sb3Var.s3, sb3Var.g3, sb3Var.q3);
                    }
                    sb3Var.g3 = false;
                    return;
                } else if (i3 == 1) {
                    ((ub3) view).a.setText(nb3Var.f);
                    return;
                } else if (i3 == 2) {
                    lb3 lb3Var = (lb3) view;
                    int i4 = nb3Var.d;
                    int i5 = nb3Var.e;
                    int i6 = nb3Var.c;
                    CharSequence charSequence = nb3Var.f;
                    String str = nb3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((nb3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = lb3Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = vxb.I.o();
                        tb7 tb7Var = new tb7((byte) 1);
                        tb7Var.b(i4, i5);
                        tb7Var.b = o;
                        imageView.setBackground(tb7Var);
                        imageView.setImageResource(i6);
                    }
                    lb3Var.b.setText(charSequence);
                    lb3Var.d.setText(str);
                    lb3Var.e = z;
                    lb3Var.setWillNotDraw(!z);
                    int i8 = nb3Var.h;
                    if (i8 >= 0) {
                        rb3[] rb3VarArr = sb3Var.p3;
                        if (i8 >= rb3VarArr.length || rb3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(sb3Var.r3[i8]);
                        }
                    }
                    ImageView imageView2 = lb3Var.c;
                    if (bool == null) {
                        imageView2.setVisibility(8);
                        return;
                    }
                    imageView2.setVisibility(0);
                    ViewPropertyAnimator animate = imageView2.animate();
                    if (bool.booleanValue()) {
                        f = 0.0f;
                    } else {
                        f = 180.0f;
                    }
                    animate.rotation(f).setDuration(360L).setInterpolator(f73.h).start();
                    return;
                } else if (i3 == 3) {
                    ((fvb) view).setText(nb3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((tl5) view).setText(nb3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((pub) view).k(nb3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((tb3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((ef6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ye6 ye6Var = (ye6) arrayList2.get(i);
                    int i9 = bh9Var.f;
                    View view2 = bh9Var.a;
                    if (i9 == 0) {
                        ((tl5) view2).setText(ye6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((cf6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        fvb fvbVar = (fvb) view2;
                        String str2 = ye6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            fvbVar.setFixedSize(12);
                        } else {
                            fvbVar.setFixedSize(0);
                        }
                        fvbVar.setText(str2);
                        fvbVar.setContentDescription(str2);
                        fvbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            pub pubVar = (pub) view2;
                            if (ye6Var.f) {
                                pubVar.l(ye6Var.c, ij7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((ye6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        df6 df6Var = (df6) view2;
                        Switch r2 = df6Var.f;
                        ImageView imageView3 = df6Var.e;
                        jo joVar = df6Var.d;
                        ImageView imageView4 = df6Var.a;
                        ac acVar = df6Var.c;
                        int i11 = ye6Var.a;
                        String str3 = ye6Var.c;
                        int i12 = ye6Var.e;
                        yi2 yi2Var = df6Var.h;
                        if (i11 == 3) {
                            yi2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(ye6Var.d);
                            acVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            df6Var.w = z3;
                            if (z3) {
                                df6Var.c(ye6Var, false);
                                joVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                joVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            acVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(we6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            df6Var.r = z4;
                        } else {
                            yi2Var.setVisibility(0);
                            yi2Var.a(we6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            joVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            acVar.setText(str3);
                            float M = bm.M(41.0f);
                            if (fi6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            acVar.setTranslationX(M * f2);
                            df6Var.w = false;
                            df6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) df6Var.b.getLayoutParams();
                        if (ye6Var.a == 3) {
                            if (fi6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = bm.M(f3);
                        df6Var.n = z2;
                        if (z2 || df6Var.r) {
                            z5 = false;
                        }
                        df6Var.setWillNotDraw(z5);
                        df6Var.b(we6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = bh9Var.f;
                if (i13 == 0 || i13 == 3) {
                    ed9 ed9Var = (ed9) bh9Var.a;
                    ed9Var.setScaleX(1.0f);
                    ed9Var.setScaleY(1.0f);
                    ed9Var.d(i, ((xc9) ((gd9) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        pub pubVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                sb3 sb3Var = (sb3) obj;
                rxb rxbVar = sb3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            pubVar = new lb3(sb3Var.x3, sb3Var.getContext());
                                        } else {
                                            View n82Var = new n82(sb3Var.getContext(), (byte) 6);
                                            int i2 = vxb.X5;
                                            int i3 = sb3.y3;
                                            xyb.h(i2, sb3Var.o2, n82Var);
                                            pubVar = n82Var;
                                        }
                                    } else {
                                        ?? view3 = new View(sb3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(-0.66f), 251658240);
                                        paint.setColor(vxb.v0(null, vxb.X5, false));
                                        pubVar = view3;
                                    }
                                } else {
                                    pub pubVar2 = new pub(sb3Var.getContext());
                                    xyb.W(pubVar2.getTextView(), vxb.j7, rxbVar);
                                    xyb.h(vxb.X5, rxbVar, pubVar2);
                                    pubVar = pubVar2;
                                }
                            } else {
                                View tl5Var = new tl5(sb3Var.getContext());
                                xyb.h(vxb.X5, rxbVar, tl5Var);
                                pubVar = tl5Var;
                            }
                        } else {
                            pubVar = new fvb(sb3Var.getContext());
                        }
                    } else {
                        Context context = sb3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        xyb.X(textView, vxb.s6, null);
                        frameLayout.addView(textView, x2f.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        pubVar = frameLayout;
                    }
                } else {
                    Context context2 = sb3Var.getContext();
                    int[] iArr = vb3.s;
                    pb3 pb3Var = new pb3(this, context2, iArr.length, iArr, vb3.w);
                    sb3Var.w3 = pb3Var;
                    pb3Var.setInterceptTouch(false);
                    View view4 = sb3Var.w3;
                    view4.setTag(-33024);
                    pubVar = view4;
                }
                return new bh9(pubVar);
            case 1:
                ef6 ef6Var = (ef6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new tl5(context3);
                } else if (i == 1) {
                    view2 = new cf6(ef6Var, context3);
                } else if (i == 2) {
                    view2 = new fvb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new pub(23, null, context3, false, true);
                    }
                } else {
                    view2 = new df6(ef6Var, context3);
                }
                return new bh9(view2);
            default:
                gd9 gd9Var = (gd9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new ed9(gd9Var, gd9Var.getContext());
                    } else {
                        gd9Var.T = new j7a(gd9Var, gd9Var.getContext());
                        d83 d83Var = new d83(gd9Var, gd9Var.getContext());
                        gd9Var.w0 = d83Var;
                        d83Var.setImageResource(2131232335);
                        gd9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = gd9Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            xyb.s(gd9Var.w0, vxb.b5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            gd9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        d83 d83Var2 = gd9Var.w0;
                        int M = bm.M(28.0f);
                        int i4 = vxb.c6;
                        xyb.R(d83Var2, vxb.f0(M, 0, hp2.o(vxb.v0(null, i4, false), 40)), null, xyb.g(i4, 40), null);
                        gd9Var.w0.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
                        gd9Var.w0.setContentDescription(fi6.M0(2131754879, null));
                        gd9Var.T.addView(gd9Var.w0, x2f.e(30, 30, 17));
                        gd9Var.w0.setOnClickListener(new View.OnClickListener(this) {
                            public final qb3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                qb3 qb3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new ot8(((gd9) qb3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((gd9) qb3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = gd9Var.T;
                    }
                } else {
                    gd9Var.S = new FrameLayout(gd9Var.getContext());
                    tt8 tt8Var = new tt8(0, null, gd9Var.getContext());
                    gd9Var.v0 = tt8Var;
                    int v0 = vxb.v0(null, vxb.z8, false);
                    int i5 = vxb.b5;
                    tt8Var.setColor(hp2.f(0.7f, v0, vxb.v0(null, i5, false)));
                    xyb.s(gd9Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    gd9Var.v0.setScaleX(0.0f);
                    gd9Var.v0.setScaleY(0.0f);
                    gd9Var.v0.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                    gd9Var.S.addView(gd9Var.v0, x2f.e(26, 26, 17));
                    gd9Var.v0.setOnClickListener(new View.OnClickListener(this) {
                        public final qb3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            qb3 qb3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new ot8(((gd9) qb3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((gd9) qb3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = gd9Var.S;
                }
                int topOffset = ((gd9Var.getLayoutParams().height - ((int) gd9Var.getTopOffset())) - gd9Var.getPaddingTop()) - gd9Var.getPaddingBottom();
                view.setLayoutParams(new ng9(topOffset - bm.M(12.0f), topOffset));
                return new bh9(view);
        }
    }

    @Override
    public final void y(bh9 bh9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((gd9) this.e).d;
                int i = bh9Var.f;
                if ((i == 0 || i == 3) && (b = bh9Var.b()) >= 0 && b < arrayList.size()) {
                    ((ed9) bh9Var.a).f(((xc9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

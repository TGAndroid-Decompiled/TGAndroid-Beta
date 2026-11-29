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
public final class da3 extends la {
    public final byte d;
    public final Object e;

    public da3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        switch (this.d) {
            case 0:
                aa3 aa3Var = (aa3) ((fa3) this.e).k3.get(xa9Var.b());
                int i = aa3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && aa3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = xa9Var.f;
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
                return ((fa3) obj).k3.size();
            case 1:
                return ((oa6) obj).s.size();
            default:
                return ((x69) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((aa3) ((fa3) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((oa6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((ia6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((n69) ((x69) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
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
                fa3 fa3Var = (fa3) obj;
                ArrayList arrayList = fa3Var.k3;
                int b2 = xa9Var.b();
                View view = xa9Var.a;
                aa3 aa3Var = (aa3) arrayList.get(b2);
                int i3 = xa9Var.f;
                if (i3 == 0) {
                    z61 z61Var = (z61) view;
                    if (fa3Var.o3 != null) {
                        z61Var.e(fa3Var.r3, fa3Var.f3, fa3Var.p3);
                    }
                    fa3Var.f3 = false;
                    return;
                } else if (i3 == 1) {
                    ((ha3) view).a.setText(aa3Var.f);
                    return;
                } else if (i3 == 2) {
                    y93 y93Var = (y93) view;
                    int i4 = aa3Var.d;
                    int i5 = aa3Var.e;
                    int i6 = aa3Var.c;
                    CharSequence charSequence = aa3Var.f;
                    String str = aa3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((aa3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = y93Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = brb.I.o();
                        o77 o77Var = new o77((byte) 1);
                        o77Var.b(i4, i5);
                        o77Var.b = o;
                        imageView.setBackground(o77Var);
                        imageView.setImageResource(i6);
                    }
                    y93Var.b.setText(charSequence);
                    y93Var.d.setText(str);
                    y93Var.e = z;
                    y93Var.setWillNotDraw(!z);
                    int i8 = aa3Var.h;
                    if (i8 >= 0) {
                        ea3[] ea3VarArr = fa3Var.o3;
                        if (i8 >= ea3VarArr.length || ea3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(fa3Var.q3[i8]);
                        }
                    }
                    ImageView imageView2 = y93Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(r53.h).start();
                    return;
                } else if (i3 == 3) {
                    ((job) view).setText(aa3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((fh5) view).setText(aa3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((tnb) view).k(aa3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((ga3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((oa6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ia6 ia6Var = (ia6) arrayList2.get(i);
                    int i9 = xa9Var.f;
                    View view2 = xa9Var.a;
                    if (i9 == 0) {
                        ((fh5) view2).setText(ia6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((ma6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        job jobVar = (job) view2;
                        String str2 = ia6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            jobVar.setFixedSize(12);
                        } else {
                            jobVar.setFixedSize(0);
                        }
                        jobVar.setText(str2);
                        jobVar.setContentDescription(str2);
                        jobVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            tnb tnbVar = (tnb) view2;
                            if (ia6Var.f) {
                                tnbVar.l(ia6Var.c, ye7.f1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((ia6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        na6 na6Var = (na6) view2;
                        Switch r2 = na6Var.f;
                        ImageView imageView3 = na6Var.e;
                        jo joVar = na6Var.d;
                        ImageView imageView4 = na6Var.a;
                        xb xbVar = na6Var.c;
                        int i11 = ia6Var.a;
                        String str3 = ia6Var.c;
                        int i12 = ia6Var.e;
                        vh2 vh2Var = na6Var.h;
                        if (i11 == 3) {
                            vh2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(ia6Var.d);
                            xbVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            na6Var.w = z3;
                            if (z3) {
                                na6Var.c(ia6Var, false);
                                joVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                joVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            xbVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(ga6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            na6Var.r = z4;
                        } else {
                            vh2Var.setVisibility(0);
                            vh2Var.a(ga6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            joVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            xbVar.setText(str3);
                            float L = hm.L(41.0f);
                            if (nd6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            xbVar.setTranslationX(L * f2);
                            na6Var.w = false;
                            na6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) na6Var.b.getLayoutParams();
                        if (ia6Var.a == 3) {
                            if (nd6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = hm.L(f3);
                        na6Var.n = z2;
                        if (z2 || na6Var.r) {
                            z5 = false;
                        }
                        na6Var.setWillNotDraw(z5);
                        na6Var.b(ga6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = xa9Var.f;
                if (i13 == 0 || i13 == 3) {
                    v69 v69Var = (v69) xa9Var.a;
                    v69Var.setScaleX(1.0f);
                    v69Var.setScaleY(1.0f);
                    v69Var.d(i, ((n69) ((x69) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        tnb tnbVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                fa3 fa3Var = (fa3) obj;
                wqb wqbVar = fa3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            tnbVar = new y93(fa3Var.w3, fa3Var.getContext());
                                        } else {
                                            View w72Var = new w72(fa3Var.getContext(), (byte) 6);
                                            int i2 = brb.d6;
                                            int i3 = fa3.x3;
                                            asb.h(i2, fa3Var.o2, w72Var);
                                            tnbVar = w72Var;
                                        }
                                    } else {
                                        ?? view3 = new View(fa3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(hm.L(1.0f), 0.0f, hm.L(-0.66f), 251658240);
                                        paint.setColor(brb.w0(null, brb.d6, false));
                                        tnbVar = view3;
                                    }
                                } else {
                                    tnb tnbVar2 = new tnb(fa3Var.getContext());
                                    asb.W(tnbVar2.getTextView(), brb.p7, wqbVar);
                                    asb.h(brb.d6, wqbVar, tnbVar2);
                                    tnbVar = tnbVar2;
                                }
                            } else {
                                View fh5Var = new fh5(fa3Var.getContext());
                                asb.h(brb.d6, wqbVar, fh5Var);
                                tnbVar = fh5Var;
                            }
                        } else {
                            tnbVar = new job(fa3Var.getContext());
                        }
                    } else {
                        Context context = fa3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        asb.X(textView, brb.y6, null);
                        frameLayout.addView(textView, dve.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        tnbVar = frameLayout;
                    }
                } else {
                    Context context2 = fa3Var.getContext();
                    int[] iArr = ia3.s;
                    ca3 ca3Var = new ca3(this, context2, iArr.length, iArr, ia3.w);
                    fa3Var.v3 = ca3Var;
                    ca3Var.setInterceptTouch(false);
                    View view4 = fa3Var.v3;
                    view4.setTag(-33024);
                    tnbVar = view4;
                }
                return new xa9(tnbVar);
            case 1:
                oa6 oa6Var = (oa6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new fh5(context3);
                } else if (i == 1) {
                    view2 = new ma6(oa6Var, context3);
                } else if (i == 2) {
                    view2 = new job(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new tnb(23, null, context3, false, true);
                    }
                } else {
                    view2 = new na6(oa6Var, context3);
                }
                return new xa9(view2);
            default:
                x69 x69Var = (x69) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new v69(x69Var, x69Var.getContext());
                    } else {
                        x69Var.T = new su(x69Var, x69Var.getContext());
                        p63 p63Var = new p63(x69Var, x69Var.getContext());
                        x69Var.w0 = p63Var;
                        p63Var.setImageResource(2131232331);
                        x69Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = x69Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            asb.s(x69Var.w0, brb.h5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            x69Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        p63 p63Var2 = x69Var.w0;
                        int L = hm.L(28.0f);
                        int i4 = brb.i6;
                        asb.R(p63Var2, brb.h0(L, 0, co2.p(brb.w0(null, i4, false), 40)), null, asb.g(i4, 40), null);
                        x69Var.w0.setPadding(hm.L(2.0f), hm.L(2.0f), hm.L(2.0f), hm.L(2.0f));
                        x69Var.w0.setContentDescription(nd6.M0(2131754879, null));
                        x69Var.T.addView(x69Var.w0, dve.e(30, 30, 17));
                        x69Var.w0.setOnClickListener(new View.OnClickListener(this) {
                            public final da3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                da3 da3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new jn8(((x69) da3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((x69) da3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = x69Var.T;
                    }
                } else {
                    x69Var.S = new FrameLayout(x69Var.getContext());
                    on8 on8Var = new on8(0, null, x69Var.getContext());
                    x69Var.v0 = on8Var;
                    int w0 = brb.w0(null, brb.F8, false);
                    int i5 = brb.h5;
                    on8Var.setColor(co2.f(0.7f, w0, brb.w0(null, i5, false)));
                    asb.s(x69Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    x69Var.v0.setScaleX(0.0f);
                    x69Var.v0.setScaleY(0.0f);
                    x69Var.v0.setPadding(hm.L(1.0f), hm.L(1.0f), hm.L(1.0f), hm.L(1.0f));
                    x69Var.S.addView(x69Var.v0, dve.e(26, 26, 17));
                    x69Var.v0.setOnClickListener(new View.OnClickListener(this) {
                        public final da3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            da3 da3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new jn8(((x69) da3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((x69) da3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = x69Var.S;
                }
                int topOffset = ((x69Var.getLayoutParams().height - ((int) x69Var.getTopOffset())) - x69Var.getPaddingTop()) - x69Var.getPaddingBottom();
                view.setLayoutParams(new ja9(topOffset - hm.L(12.0f), topOffset));
                return new xa9(view);
        }
    }

    @Override
    public final void y(xa9 xa9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((x69) this.e).d;
                int i = xa9Var.f;
                if ((i == 0 || i == 3) && (b = xa9Var.b()) >= 0 && b < arrayList.size()) {
                    ((v69) xa9Var.a).f(((n69) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

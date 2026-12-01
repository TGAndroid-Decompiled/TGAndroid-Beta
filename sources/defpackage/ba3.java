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
public final class ba3 extends ka {
    public final byte d;
    public final Object e;

    public ba3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        switch (this.d) {
            case 0:
                y93 y93Var = (y93) ((da3) this.e).k3.get(yc9Var.b());
                int i = y93Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && y93Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = yc9Var.f;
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
                return ((da3) obj).k3.size();
            case 1:
                return ((ub6) obj).s.size();
            default:
                return ((y89) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((y93) ((da3) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ub6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((ob6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((p89) ((y89) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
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
                da3 da3Var = (da3) obj;
                ArrayList arrayList = da3Var.k3;
                int b2 = yc9Var.b();
                View view = yc9Var.a;
                y93 y93Var = (y93) arrayList.get(b2);
                int i3 = yc9Var.f;
                if (i3 == 0) {
                    l61 l61Var = (l61) view;
                    if (da3Var.o3 != null) {
                        l61Var.e(da3Var.r3, da3Var.f3, da3Var.p3);
                    }
                    da3Var.f3 = false;
                    return;
                } else if (i3 == 1) {
                    ((fa3) view).a.setText(y93Var.f);
                    return;
                } else if (i3 == 2) {
                    w93 w93Var = (w93) view;
                    int i4 = y93Var.d;
                    int i5 = y93Var.e;
                    int i6 = y93Var.c;
                    CharSequence charSequence = y93Var.f;
                    String str = y93Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((y93) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = w93Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = ctb.I.o();
                        x87 x87Var = new x87((byte) 1);
                        x87Var.b(i4, i5);
                        x87Var.b = o;
                        imageView.setBackground(x87Var);
                        imageView.setImageResource(i6);
                    }
                    w93Var.b.setText(charSequence);
                    w93Var.d.setText(str);
                    w93Var.e = z;
                    w93Var.setWillNotDraw(!z);
                    int i8 = y93Var.h;
                    if (i8 >= 0) {
                        ca3[] ca3VarArr = da3Var.o3;
                        if (i8 >= ca3VarArr.length || ca3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(da3Var.q3[i8]);
                        }
                    }
                    ImageView imageView2 = w93Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(q53.h).start();
                    return;
                } else if (i3 == 3) {
                    ((lqb) view).setText(y93Var.f);
                    return;
                } else if (i3 == 4) {
                    ((mi5) view).setText(y93Var.f);
                    return;
                } else if (i3 == 5) {
                    ((vpb) view).k(y93Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((ea3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((ub6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ob6 ob6Var = (ob6) arrayList2.get(i);
                    int i9 = yc9Var.f;
                    View view2 = yc9Var.a;
                    if (i9 == 0) {
                        ((mi5) view2).setText(ob6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((sb6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        lqb lqbVar = (lqb) view2;
                        String str2 = ob6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            lqbVar.setFixedSize(12);
                        } else {
                            lqbVar.setFixedSize(0);
                        }
                        lqbVar.setText(str2);
                        lqbVar.setContentDescription(str2);
                        lqbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            vpb vpbVar = (vpb) view2;
                            if (ob6Var.f) {
                                vpbVar.l(ob6Var.c, fg7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((ob6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        tb6 tb6Var = (tb6) view2;
                        Switch r2 = tb6Var.f;
                        ImageView imageView3 = tb6Var.e;
                        hn hnVar = tb6Var.d;
                        ImageView imageView4 = tb6Var.a;
                        wb wbVar = tb6Var.c;
                        int i11 = ob6Var.a;
                        String str3 = ob6Var.c;
                        int i12 = ob6Var.e;
                        qh2 qh2Var = tb6Var.h;
                        if (i11 == 3) {
                            qh2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(ob6Var.d);
                            wbVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            tb6Var.w = z3;
                            if (z3) {
                                tb6Var.c(ob6Var, false);
                                hnVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                hnVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            wbVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(mb6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            tb6Var.r = z4;
                        } else {
                            qh2Var.setVisibility(0);
                            qh2Var.a(mb6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            hnVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            wbVar.setText(str3);
                            float M = gl.M(41.0f);
                            if (ve6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            wbVar.setTranslationX(M * f2);
                            tb6Var.w = false;
                            tb6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tb6Var.b.getLayoutParams();
                        if (ob6Var.a == 3) {
                            if (ve6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = gl.M(f3);
                        tb6Var.n = z2;
                        if (z2 || tb6Var.r) {
                            z5 = false;
                        }
                        tb6Var.setWillNotDraw(z5);
                        tb6Var.b(mb6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = yc9Var.f;
                if (i13 == 0 || i13 == 3) {
                    w89 w89Var = (w89) yc9Var.a;
                    w89Var.setScaleX(1.0f);
                    w89Var.setScaleY(1.0f);
                    w89Var.d(i, ((p89) ((y89) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        vpb vpbVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                da3 da3Var = (da3) obj;
                ysb ysbVar = da3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            vpbVar = new w93(da3Var.w3, da3Var.getContext());
                                        } else {
                                            View u72Var = new u72(da3Var.getContext(), (byte) 6);
                                            int i2 = ctb.d6;
                                            int i3 = da3.x3;
                                            aub.h(i2, da3Var.o2, u72Var);
                                            vpbVar = u72Var;
                                        }
                                    } else {
                                        ?? view3 = new View(da3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(gl.M(1.0f), 0.0f, gl.M(-0.66f), 251658240);
                                        paint.setColor(ctb.w0(null, ctb.d6, false));
                                        vpbVar = view3;
                                    }
                                } else {
                                    vpb vpbVar2 = new vpb(da3Var.getContext());
                                    aub.W(vpbVar2.getTextView(), ctb.p7, ysbVar);
                                    aub.h(ctb.d6, ysbVar, vpbVar2);
                                    vpbVar = vpbVar2;
                                }
                            } else {
                                View mi5Var = new mi5(da3Var.getContext());
                                aub.h(ctb.d6, ysbVar, mi5Var);
                                vpbVar = mi5Var;
                            }
                        } else {
                            vpbVar = new lqb(da3Var.getContext());
                        }
                    } else {
                        Context context = da3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        aub.X(textView, ctb.y6, null);
                        frameLayout.addView(textView, uxe.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        vpbVar = frameLayout;
                    }
                } else {
                    Context context2 = da3Var.getContext();
                    int[] iArr = ga3.s;
                    aa3 aa3Var = new aa3(this, context2, iArr.length, iArr, ga3.w);
                    da3Var.v3 = aa3Var;
                    aa3Var.setInterceptTouch(false);
                    View view4 = da3Var.v3;
                    view4.setTag(-33024);
                    vpbVar = view4;
                }
                return new yc9(vpbVar);
            case 1:
                ub6 ub6Var = (ub6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new mi5(context3);
                } else if (i == 1) {
                    view2 = new sb6(ub6Var, context3);
                } else if (i == 2) {
                    view2 = new lqb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new vpb(23, null, context3, false, true);
                    }
                } else {
                    view2 = new tb6(ub6Var, context3);
                }
                return new yc9(view2);
            default:
                y89 y89Var = (y89) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new w89(y89Var, y89Var.getContext());
                    } else {
                        y89Var.T = new rt(y89Var, y89Var.getContext());
                        o63 o63Var = new o63(y89Var, y89Var.getContext());
                        y89Var.w0 = o63Var;
                        o63Var.setImageResource(2131232333);
                        y89Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = y89Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            aub.s(y89Var.w0, ctb.h5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            y89Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        o63 o63Var2 = y89Var.w0;
                        int M = gl.M(28.0f);
                        int i4 = ctb.i6;
                        aub.R(o63Var2, ctb.h0(M, 0, yn2.o(ctb.w0(null, i4, false), 40)), null, aub.g(i4, 40), null);
                        y89Var.w0.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
                        y89Var.w0.setContentDescription(ve6.M0(2131754879, null));
                        y89Var.T.addView(y89Var.w0, uxe.e(30, 30, 17));
                        y89Var.w0.setOnClickListener(new View.OnClickListener(this) {
                            public final ba3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                ba3 ba3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new np8(((y89) ba3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((y89) ba3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = y89Var.T;
                    }
                } else {
                    y89Var.S = new FrameLayout(y89Var.getContext());
                    sp8 sp8Var = new sp8(0, null, y89Var.getContext());
                    y89Var.v0 = sp8Var;
                    int w0 = ctb.w0(null, ctb.F8, false);
                    int i5 = ctb.h5;
                    sp8Var.setColor(yn2.f(0.7f, w0, ctb.w0(null, i5, false)));
                    aub.s(y89Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    y89Var.v0.setScaleX(0.0f);
                    y89Var.v0.setScaleY(0.0f);
                    y89Var.v0.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
                    y89Var.S.addView(y89Var.v0, uxe.e(26, 26, 17));
                    y89Var.v0.setOnClickListener(new View.OnClickListener(this) {
                        public final ba3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            ba3 ba3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new np8(((y89) ba3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((y89) ba3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = y89Var.S;
                }
                int topOffset = ((y89Var.getLayoutParams().height - ((int) y89Var.getTopOffset())) - y89Var.getPaddingTop()) - y89Var.getPaddingBottom();
                view.setLayoutParams(new kc9(topOffset - gl.M(12.0f), topOffset));
                return new yc9(view);
        }
    }

    @Override
    public final void y(yc9 yc9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((y89) this.e).d;
                int i = yc9Var.f;
                if ((i == 0 || i == 3) && (b = yc9Var.b()) >= 0 && b < arrayList.size()) {
                    ((w89) yc9Var.a).f(((p89) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

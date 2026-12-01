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
    public final boolean D(zc9 zc9Var) {
        switch (this.d) {
            case 0:
                y93 y93Var = (y93) ((da3) this.e).k3.get(zc9Var.b());
                int i = y93Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && y93Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = zc9Var.f;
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
                return ((a99) obj).d.size();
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
                return ((q89) ((a99) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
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
                int b2 = zc9Var.b();
                View view = zc9Var.a;
                y93 y93Var = (y93) arrayList.get(b2);
                int i3 = zc9Var.f;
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
                        boolean o = etb.I.o();
                        w87 w87Var = new w87((byte) 1);
                        w87Var.b(i4, i5);
                        w87Var.b = o;
                        imageView.setBackground(w87Var);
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
                    ((nqb) view).setText(y93Var.f);
                    return;
                } else if (i3 == 4) {
                    ((li5) view).setText(y93Var.f);
                    return;
                } else if (i3 == 5) {
                    ((xpb) view).k(y93Var.f.toString(), false);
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
                    int i9 = zc9Var.f;
                    View view2 = zc9Var.a;
                    if (i9 == 0) {
                        ((li5) view2).setText(ob6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((sb6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        nqb nqbVar = (nqb) view2;
                        String str2 = ob6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            nqbVar.setFixedSize(12);
                        } else {
                            nqbVar.setFixedSize(0);
                        }
                        nqbVar.setText(str2);
                        nqbVar.setContentDescription(str2);
                        nqbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            xpb xpbVar = (xpb) view2;
                            if (ob6Var.f) {
                                xpbVar.l(ob6Var.c, fg7.e1().getBoolean("view_animations", true), false);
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
                            if (ue6.a0) {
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
                            if (ue6.a0) {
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
                int i13 = zc9Var.f;
                if (i13 == 0 || i13 == 3) {
                    y89 y89Var = (y89) zc9Var.a;
                    y89Var.setScaleX(1.0f);
                    y89Var.setScaleY(1.0f);
                    y89Var.d(i, ((q89) ((a99) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        xpb xpbVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                da3 da3Var = (da3) obj;
                atb atbVar = da3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            xpbVar = new w93(da3Var.w3, da3Var.getContext());
                                        } else {
                                            View u72Var = new u72(da3Var.getContext(), (byte) 6);
                                            int i2 = etb.d6;
                                            int i3 = da3.x3;
                                            cub.h(i2, da3Var.o2, u72Var);
                                            xpbVar = u72Var;
                                        }
                                    } else {
                                        ?? view3 = new View(da3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(gl.M(1.0f), 0.0f, gl.M(-0.66f), 251658240);
                                        paint.setColor(etb.w0(null, etb.d6, false));
                                        xpbVar = view3;
                                    }
                                } else {
                                    xpb xpbVar2 = new xpb(da3Var.getContext());
                                    cub.W(xpbVar2.getTextView(), etb.p7, atbVar);
                                    cub.h(etb.d6, atbVar, xpbVar2);
                                    xpbVar = xpbVar2;
                                }
                            } else {
                                View li5Var = new li5(da3Var.getContext());
                                cub.h(etb.d6, atbVar, li5Var);
                                xpbVar = li5Var;
                            }
                        } else {
                            xpbVar = new nqb(da3Var.getContext());
                        }
                    } else {
                        Context context = da3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        cub.X(textView, etb.y6, null);
                        frameLayout.addView(textView, vxe.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        xpbVar = frameLayout;
                    }
                } else {
                    Context context2 = da3Var.getContext();
                    int[] iArr = ga3.s;
                    aa3 aa3Var = new aa3(this, context2, iArr.length, iArr, ga3.w);
                    da3Var.v3 = aa3Var;
                    aa3Var.setInterceptTouch(false);
                    View view4 = da3Var.v3;
                    view4.setTag(-33024);
                    xpbVar = view4;
                }
                return new zc9(xpbVar);
            case 1:
                ub6 ub6Var = (ub6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new li5(context3);
                } else if (i == 1) {
                    view2 = new sb6(ub6Var, context3);
                } else if (i == 2) {
                    view2 = new nqb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new xpb(23, null, context3, false, true);
                    }
                } else {
                    view2 = new tb6(ub6Var, context3);
                }
                return new zc9(view2);
            default:
                a99 a99Var = (a99) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new y89(a99Var, a99Var.getContext());
                    } else {
                        a99Var.T = new rt(a99Var, a99Var.getContext());
                        o63 o63Var = new o63(a99Var, a99Var.getContext());
                        a99Var.w0 = o63Var;
                        o63Var.setImageResource(2131232333);
                        a99Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = a99Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            cub.s(a99Var.w0, etb.h5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            a99Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        o63 o63Var2 = a99Var.w0;
                        int M = gl.M(28.0f);
                        int i4 = etb.i6;
                        cub.R(o63Var2, etb.h0(M, 0, yn2.o(etb.w0(null, i4, false), 40)), null, cub.g(i4, 40), null);
                        a99Var.w0.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
                        a99Var.w0.setContentDescription(ue6.M0(2131754879, null));
                        a99Var.T.addView(a99Var.w0, vxe.e(30, 30, 17));
                        a99Var.w0.setOnClickListener(new View.OnClickListener(this) {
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
                                        new op8(((a99) ba3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((a99) ba3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = a99Var.T;
                    }
                } else {
                    a99Var.S = new FrameLayout(a99Var.getContext());
                    tp8 tp8Var = new tp8(0, null, a99Var.getContext());
                    a99Var.v0 = tp8Var;
                    int w0 = etb.w0(null, etb.F8, false);
                    int i5 = etb.h5;
                    tp8Var.setColor(yn2.f(0.7f, w0, etb.w0(null, i5, false)));
                    cub.s(a99Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    a99Var.v0.setScaleX(0.0f);
                    a99Var.v0.setScaleY(0.0f);
                    a99Var.v0.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
                    a99Var.S.addView(a99Var.v0, vxe.e(26, 26, 17));
                    a99Var.v0.setOnClickListener(new View.OnClickListener(this) {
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
                                    new op8(((a99) ba3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((a99) ba3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = a99Var.S;
                }
                int topOffset = ((a99Var.getLayoutParams().height - ((int) a99Var.getTopOffset())) - a99Var.getPaddingTop()) - a99Var.getPaddingBottom();
                view.setLayoutParams(new lc9(topOffset - gl.M(12.0f), topOffset));
                return new zc9(view);
        }
    }

    @Override
    public final void y(zc9 zc9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((a99) this.e).d;
                int i = zc9Var.f;
                if ((i == 0 || i == 3) && (b = zc9Var.b()) >= 0 && b < arrayList.size()) {
                    ((y89) zc9Var.a).f(((q89) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

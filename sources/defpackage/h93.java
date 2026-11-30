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
public final class h93 extends la {
    public final byte d;
    public final Object e;

    public h93(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        switch (this.d) {
            case 0:
                e93 e93Var = (e93) ((j93) this.e).k3.get(ub9Var.b());
                int i = e93Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && e93Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = ub9Var.f;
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
                return ((j93) obj).k3.size();
            case 1:
                return ((wa6) obj).s.size();
            default:
                return ((w79) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((e93) ((j93) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((wa6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((qa6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((m79) ((w79) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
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
                j93 j93Var = (j93) obj;
                ArrayList arrayList = j93Var.k3;
                int b2 = ub9Var.b();
                View view = ub9Var.a;
                e93 e93Var = (e93) arrayList.get(b2);
                int i3 = ub9Var.f;
                if (i3 == 0) {
                    a61 a61Var = (a61) view;
                    if (j93Var.o3 != null) {
                        a61Var.e(j93Var.r3, j93Var.f3, j93Var.p3);
                    }
                    j93Var.f3 = false;
                    return;
                } else if (i3 == 1) {
                    ((l93) view).a.setText(e93Var.f);
                    return;
                } else if (i3 == 2) {
                    c93 c93Var = (c93) view;
                    int i4 = e93Var.d;
                    int i5 = e93Var.e;
                    int i6 = e93Var.c;
                    CharSequence charSequence = e93Var.f;
                    String str = e93Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((e93) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = c93Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = xrb.I.o();
                        w77 w77Var = new w77((byte) 1);
                        w77Var.b(i4, i5);
                        w77Var.b = o;
                        imageView.setBackground(w77Var);
                        imageView.setImageResource(i6);
                    }
                    c93Var.b.setText(charSequence);
                    c93Var.d.setText(str);
                    c93Var.e = z;
                    c93Var.setWillNotDraw(!z);
                    int i8 = e93Var.h;
                    if (i8 >= 0) {
                        i93[] i93VarArr = j93Var.o3;
                        if (i8 >= i93VarArr.length || i93VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(j93Var.q3[i8]);
                        }
                    }
                    ImageView imageView2 = c93Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(v43.h).start();
                    return;
                } else if (i3 == 3) {
                    ((fpb) view).setText(e93Var.f);
                    return;
                } else if (i3 == 4) {
                    ((oh5) view).setText(e93Var.f);
                    return;
                } else if (i3 == 5) {
                    ((pob) view).k(e93Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((k93) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((wa6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    qa6 qa6Var = (qa6) arrayList2.get(i);
                    int i9 = ub9Var.f;
                    View view2 = ub9Var.a;
                    if (i9 == 0) {
                        ((oh5) view2).setText(qa6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((ua6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        fpb fpbVar = (fpb) view2;
                        String str2 = qa6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            fpbVar.setFixedSize(12);
                        } else {
                            fpbVar.setFixedSize(0);
                        }
                        fpbVar.setText(str2);
                        fpbVar.setContentDescription(str2);
                        fpbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            pob pobVar = (pob) view2;
                            if (qa6Var.f) {
                                pobVar.l(qa6Var.c, ef7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((qa6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        va6 va6Var = (va6) view2;
                        Switch r2 = va6Var.f;
                        ImageView imageView3 = va6Var.e;
                        in inVar = va6Var.d;
                        ImageView imageView4 = va6Var.a;
                        xb xbVar = va6Var.c;
                        int i11 = qa6Var.a;
                        String str3 = qa6Var.c;
                        int i12 = qa6Var.e;
                        yg2 yg2Var = va6Var.h;
                        if (i11 == 3) {
                            yg2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(qa6Var.d);
                            xbVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            va6Var.w = z3;
                            if (z3) {
                                va6Var.c(qa6Var, false);
                                inVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                inVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            xbVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(oa6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            va6Var.r = z4;
                        } else {
                            yg2Var.setVisibility(0);
                            yg2Var.a(oa6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            inVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            xbVar.setText(str3);
                            float M = hl.M(41.0f);
                            if (xd6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            xbVar.setTranslationX(M * f2);
                            va6Var.w = false;
                            va6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) va6Var.b.getLayoutParams();
                        if (qa6Var.a == 3) {
                            if (xd6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = hl.M(f3);
                        va6Var.n = z2;
                        if (z2 || va6Var.r) {
                            z5 = false;
                        }
                        va6Var.setWillNotDraw(z5);
                        va6Var.b(oa6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = ub9Var.f;
                if (i13 == 0 || i13 == 3) {
                    u79 u79Var = (u79) ub9Var.a;
                    u79Var.setScaleX(1.0f);
                    u79Var.setScaleY(1.0f);
                    u79Var.d(i, ((m79) ((w79) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        pob pobVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                j93 j93Var = (j93) obj;
                trb trbVar = j93Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            pobVar = new c93(j93Var.w3, j93Var.getContext());
                                        } else {
                                            View a72Var = new a72(j93Var.getContext(), (byte) 6);
                                            int i2 = xrb.d6;
                                            int i3 = j93.x3;
                                            vsb.h(i2, j93Var.o2, a72Var);
                                            pobVar = a72Var;
                                        }
                                    } else {
                                        ?? view3 = new View(j93Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(hl.M(1.0f), 0.0f, hl.M(-0.66f), 251658240);
                                        paint.setColor(xrb.w0(null, xrb.d6, false));
                                        pobVar = view3;
                                    }
                                } else {
                                    pob pobVar2 = new pob(j93Var.getContext());
                                    vsb.W(pobVar2.getTextView(), xrb.p7, trbVar);
                                    vsb.h(xrb.d6, trbVar, pobVar2);
                                    pobVar = pobVar2;
                                }
                            } else {
                                View oh5Var = new oh5(j93Var.getContext());
                                vsb.h(xrb.d6, trbVar, oh5Var);
                                pobVar = oh5Var;
                            }
                        } else {
                            pobVar = new fpb(j93Var.getContext());
                        }
                    } else {
                        Context context = j93Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        vsb.X(textView, xrb.y6, null);
                        frameLayout.addView(textView, rwe.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        pobVar = frameLayout;
                    }
                } else {
                    Context context2 = j93Var.getContext();
                    int[] iArr = m93.s;
                    g93 g93Var = new g93(this, context2, iArr.length, iArr, m93.w);
                    j93Var.v3 = g93Var;
                    g93Var.setInterceptTouch(false);
                    View view4 = j93Var.v3;
                    view4.setTag(-33024);
                    pobVar = view4;
                }
                return new ub9(pobVar);
            case 1:
                wa6 wa6Var = (wa6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new oh5(context3);
                } else if (i == 1) {
                    view2 = new ua6(wa6Var, context3);
                } else if (i == 2) {
                    view2 = new fpb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new pob(23, null, context3, false, true);
                    }
                } else {
                    view2 = new va6(wa6Var, context3);
                }
                return new ub9(view2);
            default:
                w79 w79Var = (w79) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new u79(w79Var, w79Var.getContext());
                    } else {
                        w79Var.T = new st(w79Var, w79Var.getContext());
                        t53 t53Var = new t53(w79Var, w79Var.getContext());
                        w79Var.w0 = t53Var;
                        t53Var.setImageResource(2131232333);
                        w79Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = w79Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            vsb.s(w79Var.w0, xrb.h5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            w79Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        t53 t53Var2 = w79Var.w0;
                        int M = hl.M(28.0f);
                        int i4 = xrb.i6;
                        vsb.R(t53Var2, xrb.h0(M, 0, fn2.o(xrb.w0(null, i4, false), 40)), null, vsb.g(i4, 40), null);
                        w79Var.w0.setPadding(hl.M(2.0f), hl.M(2.0f), hl.M(2.0f), hl.M(2.0f));
                        w79Var.w0.setContentDescription(xd6.M0(2131754879, null));
                        w79Var.T.addView(w79Var.w0, rwe.e(30, 30, 17));
                        w79Var.w0.setOnClickListener(new View.OnClickListener(this) {
                            public final h93 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                h93 h93Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new io8(((w79) h93Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((w79) h93Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = w79Var.T;
                    }
                } else {
                    w79Var.S = new FrameLayout(w79Var.getContext());
                    no8 no8Var = new no8(0, null, w79Var.getContext());
                    w79Var.v0 = no8Var;
                    int w0 = xrb.w0(null, xrb.F8, false);
                    int i5 = xrb.h5;
                    no8Var.setColor(fn2.f(0.7f, w0, xrb.w0(null, i5, false)));
                    vsb.s(w79Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    w79Var.v0.setScaleX(0.0f);
                    w79Var.v0.setScaleY(0.0f);
                    w79Var.v0.setPadding(hl.M(1.0f), hl.M(1.0f), hl.M(1.0f), hl.M(1.0f));
                    w79Var.S.addView(w79Var.v0, rwe.e(26, 26, 17));
                    w79Var.v0.setOnClickListener(new View.OnClickListener(this) {
                        public final h93 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            h93 h93Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new io8(((w79) h93Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((w79) h93Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = w79Var.S;
                }
                int topOffset = ((w79Var.getLayoutParams().height - ((int) w79Var.getTopOffset())) - w79Var.getPaddingTop()) - w79Var.getPaddingBottom();
                view.setLayoutParams(new gb9(topOffset - hl.M(12.0f), topOffset));
                return new ub9(view);
        }
    }

    @Override
    public final void y(ub9 ub9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((w79) this.e).d;
                int i = ub9Var.f;
                if ((i == 0 || i == 3) && (b = ub9Var.b()) >= 0 && b < arrayList.size()) {
                    ((u79) ub9Var.a).f(((m79) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

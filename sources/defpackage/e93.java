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
public final class e93 extends ka {
    public final byte d;
    public final Object e;

    public e93(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(na9 na9Var) {
        switch (this.d) {
            case 0:
                b93 b93Var = (b93) ((g93) this.e).k3.get(na9Var.b());
                int i = b93Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && b93Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = na9Var.f;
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
                return ((g93) obj).k3.size();
            case 1:
                return ((t96) obj).s.size();
            default:
                return ((q69) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((b93) ((g93) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((t96) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((n96) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((g69) ((q69) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(na9 na9Var, int i) {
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
                g93 g93Var = (g93) obj;
                ArrayList arrayList = g93Var.k3;
                int b2 = na9Var.b();
                View view = na9Var.a;
                b93 b93Var = (b93) arrayList.get(b2);
                int i3 = na9Var.f;
                if (i3 == 0) {
                    a61 a61Var = (a61) view;
                    if (g93Var.o3 != null) {
                        a61Var.e(g93Var.r3, g93Var.f3, g93Var.p3);
                    }
                    g93Var.f3 = false;
                    return;
                } else if (i3 == 1) {
                    ((i93) view).a.setText(b93Var.f);
                    return;
                } else if (i3 == 2) {
                    z83 z83Var = (z83) view;
                    int i4 = b93Var.d;
                    int i5 = b93Var.e;
                    int i6 = b93Var.c;
                    CharSequence charSequence = b93Var.f;
                    String str = b93Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((b93) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = z83Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = pqb.I.o();
                        u67 u67Var = new u67((byte) 1);
                        u67Var.b(i4, i5);
                        u67Var.b = o;
                        imageView.setBackground(u67Var);
                        imageView.setImageResource(i6);
                    }
                    z83Var.b.setText(charSequence);
                    z83Var.d.setText(str);
                    z83Var.e = z;
                    z83Var.setWillNotDraw(!z);
                    int i8 = b93Var.h;
                    if (i8 >= 0) {
                        f93[] f93VarArr = g93Var.o3;
                        if (i8 >= f93VarArr.length || f93VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(g93Var.q3[i8]);
                        }
                    }
                    ImageView imageView2 = z83Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(t43.h).start();
                    return;
                } else if (i3 == 3) {
                    ((xnb) view).setText(b93Var.f);
                    return;
                } else if (i3 == 4) {
                    ((kg5) view).setText(b93Var.f);
                    return;
                } else if (i3 == 5) {
                    ((hnb) view).k(b93Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((h93) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((t96) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    n96 n96Var = (n96) arrayList2.get(i);
                    int i9 = na9Var.f;
                    View view2 = na9Var.a;
                    if (i9 == 0) {
                        ((kg5) view2).setText(n96Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((r96) view2).a();
                        return;
                    } else if (i9 == 2) {
                        xnb xnbVar = (xnb) view2;
                        String str2 = n96Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            xnbVar.setFixedSize(12);
                        } else {
                            xnbVar.setFixedSize(0);
                        }
                        xnbVar.setText(str2);
                        xnbVar.setContentDescription(str2);
                        xnbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            hnb hnbVar = (hnb) view2;
                            if (n96Var.f) {
                                hnbVar.l(n96Var.c, ce7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((n96) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        s96 s96Var = (s96) view2;
                        Switch r2 = s96Var.f;
                        ImageView imageView3 = s96Var.e;
                        hn hnVar = s96Var.d;
                        ImageView imageView4 = s96Var.a;
                        wb wbVar = s96Var.c;
                        int i11 = n96Var.a;
                        String str3 = n96Var.c;
                        int i12 = n96Var.e;
                        xg2 xg2Var = s96Var.h;
                        if (i11 == 3) {
                            xg2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(n96Var.d);
                            wbVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            s96Var.w = z3;
                            if (z3) {
                                s96Var.c(n96Var, false);
                                hnVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                hnVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            wbVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(l96.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            s96Var.r = z4;
                        } else {
                            xg2Var.setVisibility(0);
                            xg2Var.a(l96.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            hnVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            wbVar.setText(str3);
                            float M = gl.M(41.0f);
                            if (sc6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            wbVar.setTranslationX(M * f2);
                            s96Var.w = false;
                            s96Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) s96Var.b.getLayoutParams();
                        if (n96Var.a == 3) {
                            if (sc6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = gl.M(f3);
                        s96Var.n = z2;
                        if (z2 || s96Var.r) {
                            z5 = false;
                        }
                        s96Var.setWillNotDraw(z5);
                        s96Var.b(l96.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = na9Var.f;
                if (i13 == 0 || i13 == 3) {
                    o69 o69Var = (o69) na9Var.a;
                    o69Var.setScaleX(1.0f);
                    o69Var.setScaleY(1.0f);
                    o69Var.d(i, ((g69) ((q69) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        hnb hnbVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                g93 g93Var = (g93) obj;
                kqb kqbVar = g93Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            hnbVar = new z83(g93Var.w3, g93Var.getContext());
                                        } else {
                                            View z62Var = new z62(g93Var.getContext(), (byte) 6);
                                            int i2 = pqb.d6;
                                            int i3 = g93.x3;
                                            nrb.h(i2, g93Var.o2, z62Var);
                                            hnbVar = z62Var;
                                        }
                                    } else {
                                        ?? view3 = new View(g93Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(gl.M(1.0f), 0.0f, gl.M(-0.66f), 251658240);
                                        paint.setColor(pqb.w0(null, pqb.d6, false));
                                        hnbVar = view3;
                                    }
                                } else {
                                    hnb hnbVar2 = new hnb(g93Var.getContext());
                                    nrb.W(hnbVar2.getTextView(), pqb.p7, kqbVar);
                                    nrb.h(pqb.d6, kqbVar, hnbVar2);
                                    hnbVar = hnbVar2;
                                }
                            } else {
                                View kg5Var = new kg5(g93Var.getContext());
                                nrb.h(pqb.d6, kqbVar, kg5Var);
                                hnbVar = kg5Var;
                            }
                        } else {
                            hnbVar = new xnb(g93Var.getContext());
                        }
                    } else {
                        Context context = g93Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        nrb.X(textView, pqb.y6, null);
                        frameLayout.addView(textView, que.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        hnbVar = frameLayout;
                    }
                } else {
                    Context context2 = g93Var.getContext();
                    int[] iArr = j93.s;
                    d93 d93Var = new d93(this, context2, iArr.length, iArr, j93.w);
                    g93Var.v3 = d93Var;
                    d93Var.setInterceptTouch(false);
                    View view4 = g93Var.v3;
                    view4.setTag(-33024);
                    hnbVar = view4;
                }
                return new na9(hnbVar);
            case 1:
                t96 t96Var = (t96) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new kg5(context3);
                } else if (i == 1) {
                    view2 = new r96(t96Var, context3);
                } else if (i == 2) {
                    view2 = new xnb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new hnb(23, null, context3, false, true);
                    }
                } else {
                    view2 = new s96(t96Var, context3);
                }
                return new na9(view2);
            default:
                q69 q69Var = (q69) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new o69(q69Var, q69Var.getContext());
                    } else {
                        q69Var.T = new st(q69Var, q69Var.getContext());
                        r53 r53Var = new r53(q69Var, q69Var.getContext());
                        q69Var.w0 = r53Var;
                        r53Var.setImageResource(2131232333);
                        q69Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = q69Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            nrb.s(q69Var.w0, pqb.h5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            q69Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        r53 r53Var2 = q69Var.w0;
                        int M = gl.M(28.0f);
                        int i4 = pqb.i6;
                        nrb.R(r53Var2, pqb.h0(M, 0, en2.o(pqb.w0(null, i4, false), 40)), null, nrb.g(i4, 40), null);
                        q69Var.w0.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
                        q69Var.w0.setContentDescription(sc6.M0(2131754879, null));
                        q69Var.T.addView(q69Var.w0, que.e(30, 30, 17));
                        q69Var.w0.setOnClickListener(new View.OnClickListener(this) {
                            public final e93 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                e93 e93Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new an8(((q69) e93Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((q69) e93Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = q69Var.T;
                    }
                } else {
                    q69Var.S = new FrameLayout(q69Var.getContext());
                    fn8 fn8Var = new fn8(0, null, q69Var.getContext());
                    q69Var.v0 = fn8Var;
                    int w0 = pqb.w0(null, pqb.F8, false);
                    int i5 = pqb.h5;
                    fn8Var.setColor(en2.f(0.7f, w0, pqb.w0(null, i5, false)));
                    nrb.s(q69Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    q69Var.v0.setScaleX(0.0f);
                    q69Var.v0.setScaleY(0.0f);
                    q69Var.v0.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
                    q69Var.S.addView(q69Var.v0, que.e(26, 26, 17));
                    q69Var.v0.setOnClickListener(new View.OnClickListener(this) {
                        public final e93 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            e93 e93Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new an8(((q69) e93Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((q69) e93Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = q69Var.S;
                }
                int topOffset = ((q69Var.getLayoutParams().height - ((int) q69Var.getTopOffset())) - q69Var.getPaddingTop()) - q69Var.getPaddingBottom();
                view.setLayoutParams(new z99(topOffset - gl.M(12.0f), topOffset));
                return new na9(view);
        }
    }

    @Override
    public final void y(na9 na9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((q69) this.e).d;
                int i = na9Var.f;
                if ((i == 0 || i == 3) && (b = na9Var.b()) >= 0 && b < arrayList.size()) {
                    ((o69) na9Var.a).f(((g69) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

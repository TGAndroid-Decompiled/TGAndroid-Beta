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
public final class lb3 extends oa {
    public final byte d;
    public final Object e;

    public lb3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        switch (this.d) {
            case 0:
                ib3 ib3Var = (ib3) ((nb3) this.e).k3.get(cj9Var.b());
                int i = ib3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && ib3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = cj9Var.f;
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
                return ((nb3) obj).k3.size();
            case 1:
                return ((vf6) obj).s.size();
            default:
                return ((hf9) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ib3) ((nb3) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((vf6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((pf6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((ye9) ((hf9) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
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
                nb3 nb3Var = (nb3) obj;
                ArrayList arrayList = nb3Var.k3;
                int b2 = cj9Var.b();
                View view = cj9Var.a;
                ib3 ib3Var = (ib3) arrayList.get(b2);
                int i3 = cj9Var.f;
                if (i3 == 0) {
                    i71 i71Var = (i71) view;
                    if (nb3Var.o3 != null) {
                        i71Var.e(nb3Var.r3, nb3Var.f3, nb3Var.p3);
                    }
                    nb3Var.f3 = false;
                    return;
                } else if (i3 == 1) {
                    ((pb3) view).a.setText(ib3Var.f);
                    return;
                } else if (i3 == 2) {
                    gb3 gb3Var = (gb3) view;
                    int i4 = ib3Var.d;
                    int i5 = ib3Var.e;
                    int i6 = ib3Var.c;
                    CharSequence charSequence = ib3Var.f;
                    String str = ib3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((ib3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = gb3Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = p0c.I.o();
                        cd7 cd7Var = new cd7((byte) 1);
                        cd7Var.b(i4, i5);
                        cd7Var.b = o;
                        imageView.setBackground(cd7Var);
                        imageView.setImageResource(i6);
                    }
                    gb3Var.b.setText(charSequence);
                    gb3Var.d.setText(str);
                    gb3Var.e = z;
                    gb3Var.setWillNotDraw(!z);
                    int i8 = ib3Var.h;
                    if (i8 >= 0) {
                        mb3[] mb3VarArr = nb3Var.o3;
                        if (i8 >= mb3VarArr.length || mb3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(nb3Var.q3[i8]);
                        }
                    }
                    ImageView imageView2 = gb3Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(a73.h).start();
                    return;
                } else if (i3 == 3) {
                    ((wxb) view).setText(ib3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((jm5) view).setText(ib3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((gxb) view).k(ib3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((ob3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((vf6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    pf6 pf6Var = (pf6) arrayList2.get(i);
                    int i9 = cj9Var.f;
                    View view2 = cj9Var.a;
                    if (i9 == 0) {
                        ((jm5) view2).setText(pf6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((tf6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        wxb wxbVar = (wxb) view2;
                        String str2 = pf6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            wxbVar.setFixedSize(12);
                        } else {
                            wxbVar.setFixedSize(0);
                        }
                        wxbVar.setText(str2);
                        wxbVar.setContentDescription(str2);
                        wxbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            gxb gxbVar = (gxb) view2;
                            if (pf6Var.f) {
                                gxbVar.l(pf6Var.c, pk7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((pf6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        uf6 uf6Var = (uf6) view2;
                        Switch r2 = uf6Var.f;
                        ImageView imageView3 = uf6Var.e;
                        jo joVar = uf6Var.d;
                        ImageView imageView4 = uf6Var.a;
                        ac acVar = uf6Var.c;
                        int i11 = pf6Var.a;
                        String str3 = pf6Var.c;
                        int i12 = pf6Var.e;
                        yi2 yi2Var = uf6Var.h;
                        if (i11 == 3) {
                            yi2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(pf6Var.d);
                            acVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            uf6Var.w = z3;
                            if (z3) {
                                uf6Var.c(pf6Var, false);
                                joVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                joVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            acVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(nf6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            uf6Var.r = z4;
                        } else {
                            yi2Var.setVisibility(0);
                            yi2Var.a(nf6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            joVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            acVar.setText(str3);
                            float M = bm.M(41.0f);
                            if (wi6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            acVar.setTranslationX(M * f2);
                            uf6Var.w = false;
                            uf6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) uf6Var.b.getLayoutParams();
                        if (pf6Var.a == 3) {
                            if (wi6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = bm.M(f3);
                        uf6Var.n = z2;
                        if (z2 || uf6Var.r) {
                            z5 = false;
                        }
                        uf6Var.setWillNotDraw(z5);
                        uf6Var.b(nf6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = cj9Var.f;
                if (i13 == 0 || i13 == 3) {
                    ff9 ff9Var = (ff9) cj9Var.a;
                    ff9Var.setScaleX(1.0f);
                    ff9Var.setScaleY(1.0f);
                    ff9Var.d(i, ((ye9) ((hf9) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        gxb gxbVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                nb3 nb3Var = (nb3) obj;
                k0c k0cVar = nb3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            gxbVar = new gb3(nb3Var.w3, nb3Var.getContext());
                                        } else {
                                            View i82Var = new i82(nb3Var.getContext(), (byte) 6);
                                            int i2 = p0c.X5;
                                            int i3 = nb3.x3;
                                            r1c.h(i2, nb3Var.o2, i82Var);
                                            gxbVar = i82Var;
                                        }
                                    } else {
                                        ?? view3 = new View(nb3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(-0.66f), 251658240);
                                        paint.setColor(p0c.v0(null, p0c.X5, false));
                                        gxbVar = view3;
                                    }
                                } else {
                                    gxb gxbVar2 = new gxb(nb3Var.getContext());
                                    r1c.W(gxbVar2.getTextView(), p0c.j7, k0cVar);
                                    r1c.h(p0c.X5, k0cVar, gxbVar2);
                                    gxbVar = gxbVar2;
                                }
                            } else {
                                View jm5Var = new jm5(nb3Var.getContext());
                                r1c.h(p0c.X5, k0cVar, jm5Var);
                                gxbVar = jm5Var;
                            }
                        } else {
                            gxbVar = new wxb(nb3Var.getContext());
                        }
                    } else {
                        Context context = nb3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        r1c.X(textView, p0c.s6, null);
                        frameLayout.addView(textView, o6f.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        gxbVar = frameLayout;
                    }
                } else {
                    Context context2 = nb3Var.getContext();
                    int[] iArr = qb3.s;
                    kb3 kb3Var = new kb3(this, context2, iArr.length, iArr, qb3.w);
                    nb3Var.v3 = kb3Var;
                    kb3Var.setInterceptTouch(false);
                    View view4 = nb3Var.v3;
                    view4.setTag(-33024);
                    gxbVar = view4;
                }
                return new cj9(gxbVar);
            case 1:
                vf6 vf6Var = (vf6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new jm5(context3);
                } else if (i == 1) {
                    view2 = new tf6(vf6Var, context3);
                } else if (i == 2) {
                    view2 = new wxb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new gxb(23, null, context3, false, true);
                    }
                } else {
                    view2 = new uf6(vf6Var, context3);
                }
                return new cj9(view2);
            default:
                hf9 hf9Var = (hf9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new ff9(hf9Var, hf9Var.getContext());
                    } else {
                        hf9Var.T = new k9a(hf9Var, hf9Var.getContext());
                        y73 y73Var = new y73(hf9Var, hf9Var.getContext());
                        hf9Var.w0 = y73Var;
                        y73Var.setImageResource(2131232339);
                        hf9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = hf9Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            r1c.s(hf9Var.w0, p0c.b5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            hf9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        y73 y73Var2 = hf9Var.w0;
                        int M = bm.M(28.0f);
                        int i4 = p0c.c6;
                        r1c.R(y73Var2, p0c.g0(M, 0, fp2.p(p0c.v0(null, i4, false), 40)), null, r1c.g(i4, 40), null);
                        hf9Var.w0.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
                        hf9Var.w0.setContentDescription(wi6.M0(2131754879, null));
                        hf9Var.T.addView(hf9Var.w0, o6f.e(30, 30, 17));
                        hf9Var.w0.setOnClickListener(new View.OnClickListener(this) {
                            public final lb3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                lb3 lb3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new lv8(((hf9) lb3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((hf9) lb3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = hf9Var.T;
                    }
                } else {
                    hf9Var.S = new FrameLayout(hf9Var.getContext());
                    qv8 qv8Var = new qv8(0, null, hf9Var.getContext());
                    hf9Var.v0 = qv8Var;
                    int v0 = p0c.v0(null, p0c.z8, false);
                    int i5 = p0c.b5;
                    qv8Var.setColor(fp2.f(0.7f, v0, p0c.v0(null, i5, false)));
                    r1c.s(hf9Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    hf9Var.v0.setScaleX(0.0f);
                    hf9Var.v0.setScaleY(0.0f);
                    hf9Var.v0.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                    hf9Var.S.addView(hf9Var.v0, o6f.e(26, 26, 17));
                    hf9Var.v0.setOnClickListener(new View.OnClickListener(this) {
                        public final lb3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            lb3 lb3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new lv8(((hf9) lb3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((hf9) lb3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = hf9Var.S;
                }
                int topOffset = ((hf9Var.getLayoutParams().height - ((int) hf9Var.getTopOffset())) - hf9Var.getPaddingTop()) - hf9Var.getPaddingBottom();
                view.setLayoutParams(new oi9(topOffset - bm.M(12.0f), topOffset));
                return new cj9(view);
        }
    }

    @Override
    public final void y(cj9 cj9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((hf9) this.e).d;
                int i = cj9Var.f;
                if ((i == 0 || i == 3) && (b = cj9Var.b()) >= 0 && b < arrayList.size()) {
                    ((ff9) cj9Var.a).f(((ye9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

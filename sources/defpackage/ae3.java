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
public final class ae3 extends oa {
    public final byte d;
    public final Object e;

    public ae3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        switch (this.d) {
            case 0:
                xd3 xd3Var = (xd3) ((ce3) this.e).n3.get(vp9Var.b());
                int i = xd3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && xd3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = vp9Var.f;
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
                return ((ce3) obj).n3.size();
            case 1:
                return ((wl6) obj).s.size();
            default:
                return ((bm9) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((xd3) ((ce3) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((wl6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((ql6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((sl9) ((bm9) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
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
                ce3 ce3Var = (ce3) obj;
                ArrayList arrayList = ce3Var.n3;
                int b2 = vp9Var.b();
                View view = vp9Var.a;
                xd3 xd3Var = (xd3) arrayList.get(b2);
                int i3 = vp9Var.f;
                if (i3 == 0) {
                    c91 c91Var = (c91) view;
                    if (ce3Var.r3 != null) {
                        c91Var.e(ce3Var.u3, ce3Var.i3, ce3Var.s3);
                    }
                    ce3Var.i3 = false;
                    return;
                } else if (i3 == 1) {
                    ((ee3) view).a.setText(xd3Var.f);
                    return;
                } else if (i3 == 2) {
                    vd3 vd3Var = (vd3) view;
                    int i4 = xd3Var.d;
                    int i5 = xd3Var.e;
                    int i6 = xd3Var.c;
                    CharSequence charSequence = xd3Var.f;
                    String str = xd3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((xd3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = vd3Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = l8c.I.o();
                        bj7 bj7Var = new bj7((byte) 1);
                        bj7Var.b(i4, i5);
                        bj7Var.b = o;
                        imageView.setBackground(bj7Var);
                        imageView.setImageResource(i6);
                    }
                    vd3Var.b.setText(charSequence);
                    vd3Var.d.setText(str);
                    vd3Var.e = z;
                    vd3Var.setWillNotDraw(!z);
                    int i8 = xd3Var.h;
                    if (i8 >= 0) {
                        be3[] be3VarArr = ce3Var.r3;
                        if (i8 >= be3VarArr.length || be3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(ce3Var.t3[i8]);
                        }
                    }
                    ImageView imageView2 = vd3Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(m93.h).start();
                    return;
                } else if (i3 == 3) {
                    ((s5c) view).setText(xd3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((xr5) view).setText(xd3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((c5c) view).k(xd3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((de3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((wl6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ql6 ql6Var = (ql6) arrayList2.get(i);
                    int i9 = vp9Var.f;
                    View view2 = vp9Var.a;
                    if (i9 == 0) {
                        ((xr5) view2).setText(ql6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((ul6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        s5c s5cVar = (s5c) view2;
                        String str2 = ql6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            s5cVar.setFixedSize(12);
                        } else {
                            s5cVar.setFixedSize(0);
                        }
                        s5cVar.setText(str2);
                        s5cVar.setContentDescription(str2);
                        s5cVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            c5c c5cVar = (c5c) view2;
                            if (ql6Var.f) {
                                c5cVar.l(ql6Var.c, pq7.f1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((ql6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        vl6 vl6Var = (vl6) view2;
                        Switch r2 = vl6Var.f;
                        ImageView imageView3 = vl6Var.e;
                        kp kpVar = vl6Var.d;
                        ImageView imageView4 = vl6Var.a;
                        ac acVar = vl6Var.c;
                        int i11 = ql6Var.a;
                        String str3 = ql6Var.c;
                        int i12 = ql6Var.e;
                        fl2 fl2Var = vl6Var.h;
                        if (i11 == 3) {
                            fl2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(ql6Var.d);
                            acVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            vl6Var.w = z3;
                            if (z3) {
                                vl6Var.c(ql6Var, false);
                                kpVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                kpVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            acVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(ol6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            vl6Var.r = z4;
                        } else {
                            fl2Var.setVisibility(0);
                            fl2Var.a(ol6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            kpVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            acVar.setText(str3);
                            float M = cn.M(41.0f);
                            if (xo6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            acVar.setTranslationX(M * f2);
                            vl6Var.w = false;
                            vl6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vl6Var.b.getLayoutParams();
                        if (ql6Var.a == 3) {
                            if (xo6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = cn.M(f3);
                        vl6Var.n = z2;
                        if (z2 || vl6Var.r) {
                            z5 = false;
                        }
                        vl6Var.setWillNotDraw(z5);
                        vl6Var.b(ol6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = vp9Var.f;
                if (i13 == 0 || i13 == 3) {
                    zl9 zl9Var = (zl9) vp9Var.a;
                    zl9Var.setScaleX(1.0f);
                    zl9Var.setScaleY(1.0f);
                    zl9Var.d(i, ((sl9) ((bm9) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        c5c c5cVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                ce3 ce3Var = (ce3) obj;
                h8c h8cVar = ce3Var.r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            c5cVar = new vd3(ce3Var.z3, ce3Var.getContext());
                                        } else {
                                            View na2Var = new na2(ce3Var.getContext(), (byte) 6);
                                            int i2 = l8c.X5;
                                            int i3 = ce3.A3;
                                            n9c.h(i2, ce3Var.r2, na2Var);
                                            c5cVar = na2Var;
                                        }
                                    } else {
                                        ?? view3 = new View(ce3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(cn.M(1.0f), 0.0f, cn.M(-0.66f), 251658240);
                                        paint.setColor(l8c.v0(null, l8c.X5, false));
                                        c5cVar = view3;
                                    }
                                } else {
                                    c5c c5cVar2 = new c5c(ce3Var.getContext());
                                    n9c.W(c5cVar2.getTextView(), l8c.j7, h8cVar);
                                    n9c.h(l8c.X5, h8cVar, c5cVar2);
                                    c5cVar = c5cVar2;
                                }
                            } else {
                                View xr5Var = new xr5(ce3Var.getContext());
                                n9c.h(l8c.X5, h8cVar, xr5Var);
                                c5cVar = xr5Var;
                            }
                        } else {
                            c5cVar = new s5c(ce3Var.getContext());
                        }
                    } else {
                        Context context = ce3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        n9c.X(textView, l8c.s6, null);
                        frameLayout.addView(textView, mgf.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        c5cVar = frameLayout;
                    }
                } else {
                    Context context2 = ce3Var.getContext();
                    int[] iArr = fe3.s;
                    zd3 zd3Var = new zd3(this, context2, iArr.length, iArr, fe3.w);
                    ce3Var.y3 = zd3Var;
                    zd3Var.setInterceptTouch(false);
                    View view4 = ce3Var.y3;
                    view4.setTag(-33024);
                    c5cVar = view4;
                }
                return new vp9(c5cVar);
            case 1:
                wl6 wl6Var = (wl6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new xr5(context3);
                } else if (i == 1) {
                    view2 = new ul6(wl6Var, context3);
                } else if (i == 2) {
                    view2 = new s5c(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new c5c(23, null, context3, false, true);
                    }
                } else {
                    view2 = new vl6(wl6Var, context3);
                }
                return new vp9(view2);
            default:
                bm9 bm9Var = (bm9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new zl9(bm9Var, bm9Var.getContext());
                    } else {
                        bm9Var.W = new wga(bm9Var, bm9Var.getContext());
                        ka3 ka3Var = new ka3(bm9Var, bm9Var.getContext());
                        bm9Var.z0 = ka3Var;
                        ka3Var.setImageResource(2131232340);
                        bm9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = bm9Var.Q0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            n9c.s(bm9Var.z0, l8c.b5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            bm9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        ka3 ka3Var2 = bm9Var.z0;
                        int M = cn.M(28.0f);
                        int i4 = l8c.c6;
                        n9c.R(ka3Var2, l8c.g0(M, 0, or2.p(l8c.v0(null, i4, false), 40)), null, n9c.g(i4, 40), null);
                        bm9Var.z0.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
                        bm9Var.z0.setContentDescription(xo6.M0(2131754879, null));
                        bm9Var.W.addView(bm9Var.z0, mgf.e(30, 30, 17));
                        bm9Var.z0.setOnClickListener(new View.OnClickListener(this) {
                            public final ae3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                ae3 ae3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new z19(((bm9) ae3Var.e).x0, 4, true).show();
                                        return;
                                    default:
                                        ((bm9) ae3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = bm9Var.W;
                    }
                } else {
                    bm9Var.V = new FrameLayout(bm9Var.getContext());
                    e29 e29Var = new e29(0, null, bm9Var.getContext());
                    bm9Var.y0 = e29Var;
                    int v0 = l8c.v0(null, l8c.z8, false);
                    int i5 = l8c.b5;
                    e29Var.setColor(or2.f(0.7f, v0, l8c.v0(null, i5, false)));
                    n9c.s(bm9Var.y0, i5, null, PorterDuff.Mode.MULTIPLY);
                    bm9Var.y0.setScaleX(0.0f);
                    bm9Var.y0.setScaleY(0.0f);
                    bm9Var.y0.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
                    bm9Var.V.addView(bm9Var.y0, mgf.e(26, 26, 17));
                    bm9Var.y0.setOnClickListener(new View.OnClickListener(this) {
                        public final ae3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            ae3 ae3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new z19(((bm9) ae3Var.e).x0, 4, true).show();
                                    return;
                                default:
                                    ((bm9) ae3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = bm9Var.V;
                }
                int topOffset = ((bm9Var.getLayoutParams().height - ((int) bm9Var.getTopOffset())) - bm9Var.getPaddingTop()) - bm9Var.getPaddingBottom();
                view.setLayoutParams(new hp9(topOffset - cn.M(12.0f), topOffset));
                return new vp9(view);
        }
    }

    @Override
    public final void y(vp9 vp9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((bm9) this.e).d;
                int i = vp9Var.f;
                if ((i == 0 || i == 3) && (b = vp9Var.b()) >= 0 && b < arrayList.size()) {
                    ((zl9) vp9Var.a).f(((sl9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

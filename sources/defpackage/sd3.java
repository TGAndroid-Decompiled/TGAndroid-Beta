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
public final class sd3 extends oa {
    public final byte d;
    public final Object e;

    public sd3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        switch (this.d) {
            case 0:
                pd3 pd3Var = (pd3) ((ud3) this.e).n3.get(pp9Var.b());
                int i = pd3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && pd3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = pp9Var.f;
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
                return ((ud3) obj).n3.size();
            case 1:
                return ((ql6) obj).s.size();
            default:
                return ((vl9) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((pd3) ((ud3) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ql6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((kl6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((ml9) ((vl9) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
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
                ud3 ud3Var = (ud3) obj;
                ArrayList arrayList = ud3Var.n3;
                int b2 = pp9Var.b();
                View view = pp9Var.a;
                pd3 pd3Var = (pd3) arrayList.get(b2);
                int i3 = pp9Var.f;
                if (i3 == 0) {
                    w81 w81Var = (w81) view;
                    if (ud3Var.r3 != null) {
                        w81Var.e(ud3Var.u3, ud3Var.i3, ud3Var.s3);
                    }
                    ud3Var.i3 = false;
                    return;
                } else if (i3 == 1) {
                    ((wd3) view).a.setText(pd3Var.f);
                    return;
                } else if (i3 == 2) {
                    nd3 nd3Var = (nd3) view;
                    int i4 = pd3Var.d;
                    int i5 = pd3Var.e;
                    int i6 = pd3Var.c;
                    CharSequence charSequence = pd3Var.f;
                    String str = pd3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((pd3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = nd3Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = ord.I.o();
                        si7 si7Var = new si7((byte) 1);
                        si7Var.b(i4, i5);
                        si7Var.b = o;
                        imageView.setBackground(si7Var);
                        imageView.setImageResource(i6);
                    }
                    nd3Var.b.setText(charSequence);
                    nd3Var.d.setText(str);
                    nd3Var.e = z;
                    nd3Var.setWillNotDraw(!z);
                    int i8 = pd3Var.h;
                    if (i8 >= 0) {
                        td3[] td3VarArr = ud3Var.r3;
                        if (i8 >= td3VarArr.length || td3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(ud3Var.t3[i8]);
                        }
                    }
                    ImageView imageView2 = nd3Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(d93.h).start();
                    return;
                } else if (i3 == 3) {
                    ((xod) view).setText(pd3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((or5) view).setText(pd3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((hod) view).k(pd3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((vd3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((ql6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    kl6 kl6Var = (kl6) arrayList2.get(i);
                    int i9 = pp9Var.f;
                    View view2 = pp9Var.a;
                    if (i9 == 0) {
                        ((or5) view2).setText(kl6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((ol6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        xod xodVar = (xod) view2;
                        String str2 = kl6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            xodVar.setFixedSize(12);
                        } else {
                            xodVar.setFixedSize(0);
                        }
                        xodVar.setText(str2);
                        xodVar.setContentDescription(str2);
                        xodVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            hod hodVar = (hod) view2;
                            if (kl6Var.f) {
                                hodVar.l(kl6Var.c, kq7.g1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((kl6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        pl6 pl6Var = (pl6) view2;
                        Switch r2 = pl6Var.f;
                        ImageView imageView3 = pl6Var.e;
                        ip ipVar = pl6Var.d;
                        ImageView imageView4 = pl6Var.a;
                        ac acVar = pl6Var.c;
                        int i11 = kl6Var.a;
                        String str3 = kl6Var.c;
                        int i12 = kl6Var.e;
                        wk2 wk2Var = pl6Var.h;
                        if (i11 == 3) {
                            wk2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(kl6Var.d);
                            acVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            pl6Var.w = z3;
                            if (z3) {
                                pl6Var.c(kl6Var, false);
                                ipVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                ipVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            acVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(il6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            pl6Var.r = z4;
                        } else {
                            wk2Var.setVisibility(0);
                            wk2Var.a(il6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            ipVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            acVar.setText(str3);
                            float M = an.M(41.0f);
                            if (qo6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            acVar.setTranslationX(M * f2);
                            pl6Var.w = false;
                            pl6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pl6Var.b.getLayoutParams();
                        if (kl6Var.a == 3) {
                            if (qo6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = an.M(f3);
                        pl6Var.n = z2;
                        if (z2 || pl6Var.r) {
                            z5 = false;
                        }
                        pl6Var.setWillNotDraw(z5);
                        pl6Var.b(il6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = pp9Var.f;
                if (i13 == 0 || i13 == 3) {
                    tl9 tl9Var = (tl9) pp9Var.a;
                    tl9Var.setScaleX(1.0f);
                    tl9Var.setScaleY(1.0f);
                    tl9Var.d(i, ((ml9) ((vl9) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        hod hodVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                ud3 ud3Var = (ud3) obj;
                krd krdVar = ud3Var.r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            hodVar = new nd3(ud3Var.z3, ud3Var.getContext());
                                        } else {
                                            View ga2Var = new ga2(ud3Var.getContext(), (byte) 6);
                                            int i2 = ord.X5;
                                            int i3 = ud3.A3;
                                            qsd.h(i2, ud3Var.r2, ga2Var);
                                            hodVar = ga2Var;
                                        }
                                    } else {
                                        ?? view3 = new View(ud3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(an.M(1.0f), 0.0f, an.M(-0.66f), 251658240);
                                        paint.setColor(ord.v0(null, ord.X5, false));
                                        hodVar = view3;
                                    }
                                } else {
                                    hod hodVar2 = new hod(ud3Var.getContext());
                                    qsd.W(hodVar2.getTextView(), ord.j7, krdVar);
                                    qsd.h(ord.X5, krdVar, hodVar2);
                                    hodVar = hodVar2;
                                }
                            } else {
                                View or5Var = new or5(ud3Var.getContext());
                                qsd.h(ord.X5, krdVar, or5Var);
                                hodVar = or5Var;
                            }
                        } else {
                            hodVar = new xod(ud3Var.getContext());
                        }
                    } else {
                        Context context = ud3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        qsd.X(textView, ord.s6, null);
                        frameLayout.addView(textView, tzg.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        hodVar = frameLayout;
                    }
                } else {
                    Context context2 = ud3Var.getContext();
                    int[] iArr = xd3.s;
                    rd3 rd3Var = new rd3(this, context2, iArr.length, iArr, xd3.w);
                    ud3Var.y3 = rd3Var;
                    rd3Var.setInterceptTouch(false);
                    View view4 = ud3Var.y3;
                    view4.setTag(-33024);
                    hodVar = view4;
                }
                return new pp9(hodVar);
            case 1:
                ql6 ql6Var = (ql6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new or5(context3);
                } else if (i == 1) {
                    view2 = new ol6(ql6Var, context3);
                } else if (i == 2) {
                    view2 = new xod(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new hod(23, null, context3, false, true);
                    }
                } else {
                    view2 = new pl6(ql6Var, context3);
                }
                return new pp9(view2);
            default:
                vl9 vl9Var = (vl9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new tl9(vl9Var, vl9Var.getContext());
                    } else {
                        vl9Var.W = new pga(vl9Var, vl9Var.getContext());
                        ba3 ba3Var = new ba3(vl9Var, vl9Var.getContext());
                        vl9Var.z0 = ba3Var;
                        ba3Var.setImageResource(2131232340);
                        vl9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = vl9Var.Q0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            qsd.s(vl9Var.z0, ord.b5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            vl9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        ba3 ba3Var2 = vl9Var.z0;
                        int M = an.M(28.0f);
                        int i4 = ord.c6;
                        qsd.R(ba3Var2, ord.g0(M, 0, gr2.p(ord.v0(null, i4, false), 40)), null, qsd.g(i4, 40), null);
                        vl9Var.z0.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
                        vl9Var.z0.setContentDescription(qo6.M0(2131754879, null));
                        vl9Var.W.addView(vl9Var.z0, tzg.e(30, 30, 17));
                        vl9Var.z0.setOnClickListener(new View.OnClickListener(this) {
                            public final sd3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                sd3 sd3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new w19(((vl9) sd3Var.e).x0, 4, true).show();
                                        return;
                                    default:
                                        ((vl9) sd3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = vl9Var.W;
                    }
                } else {
                    vl9Var.V = new FrameLayout(vl9Var.getContext());
                    b29 b29Var = new b29(0, null, vl9Var.getContext());
                    vl9Var.y0 = b29Var;
                    int v0 = ord.v0(null, ord.z8, false);
                    int i5 = ord.b5;
                    b29Var.setColor(gr2.f(0.7f, v0, ord.v0(null, i5, false)));
                    qsd.s(vl9Var.y0, i5, null, PorterDuff.Mode.MULTIPLY);
                    vl9Var.y0.setScaleX(0.0f);
                    vl9Var.y0.setScaleY(0.0f);
                    vl9Var.y0.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
                    vl9Var.V.addView(vl9Var.y0, tzg.e(26, 26, 17));
                    vl9Var.y0.setOnClickListener(new View.OnClickListener(this) {
                        public final sd3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            sd3 sd3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new w19(((vl9) sd3Var.e).x0, 4, true).show();
                                    return;
                                default:
                                    ((vl9) sd3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = vl9Var.V;
                }
                int topOffset = ((vl9Var.getLayoutParams().height - ((int) vl9Var.getTopOffset())) - vl9Var.getPaddingTop()) - vl9Var.getPaddingBottom();
                view.setLayoutParams(new bp9(topOffset - an.M(12.0f), topOffset));
                return new pp9(view);
        }
    }

    @Override
    public final void y(pp9 pp9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((vl9) this.e).d;
                int i = pp9Var.f;
                if ((i == 0 || i == 3) && (b = pp9Var.b()) >= 0 && b < arrayList.size()) {
                    ((tl9) pp9Var.a).f(((ml9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

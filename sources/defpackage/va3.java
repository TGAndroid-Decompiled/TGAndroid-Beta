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
public final class va3 extends la {
    public final byte d;
    public final Object e;

    public va3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        switch (this.d) {
            case 0:
                sa3 sa3Var = (sa3) ((xa3) this.e).k3.get(pd9Var.b());
                int i = sa3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && sa3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = pd9Var.f;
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
                return ((xa3) obj).k3.size();
            case 1:
                return ((pc6) obj).s.size();
            default:
                return ((s99) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((sa3) ((xa3) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((pc6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((jc6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((i99) ((s99) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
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
                xa3 xa3Var = (xa3) obj;
                ArrayList arrayList = xa3Var.k3;
                int b2 = pd9Var.b();
                View view = pd9Var.a;
                sa3 sa3Var = (sa3) arrayList.get(b2);
                int i3 = pd9Var.f;
                if (i3 == 0) {
                    y61 y61Var = (y61) view;
                    if (xa3Var.o3 != null) {
                        y61Var.e(xa3Var.r3, xa3Var.f3, xa3Var.p3);
                    }
                    xa3Var.f3 = false;
                    return;
                } else if (i3 == 1) {
                    ((za3) view).a.setText(sa3Var.f);
                    return;
                } else if (i3 == 2) {
                    qa3 qa3Var = (qa3) view;
                    int i4 = sa3Var.d;
                    int i5 = sa3Var.e;
                    int i6 = sa3Var.c;
                    CharSequence charSequence = sa3Var.f;
                    String str = sa3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((sa3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = qa3Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = wtb.I.o();
                        r97 r97Var = new r97((byte) 1);
                        r97Var.b(i4, i5);
                        r97Var.b = o;
                        imageView.setBackground(r97Var);
                        imageView.setImageResource(i6);
                    }
                    qa3Var.b.setText(charSequence);
                    qa3Var.d.setText(str);
                    qa3Var.e = z;
                    qa3Var.setWillNotDraw(!z);
                    int i8 = sa3Var.h;
                    if (i8 >= 0) {
                        wa3[] wa3VarArr = xa3Var.o3;
                        if (i8 >= wa3VarArr.length || wa3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(xa3Var.q3[i8]);
                        }
                    }
                    ImageView imageView2 = qa3Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(k63.h).start();
                    return;
                } else if (i3 == 3) {
                    ((grb) view).setText(sa3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((hj5) view).setText(sa3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((qqb) view).k(sa3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((ya3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((pc6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    jc6 jc6Var = (jc6) arrayList2.get(i);
                    int i9 = pd9Var.f;
                    View view2 = pd9Var.a;
                    if (i9 == 0) {
                        ((hj5) view2).setText(jc6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((nc6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        grb grbVar = (grb) view2;
                        String str2 = jc6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            grbVar.setFixedSize(12);
                        } else {
                            grbVar.setFixedSize(0);
                        }
                        grbVar.setText(str2);
                        grbVar.setContentDescription(str2);
                        grbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            qqb qqbVar = (qqb) view2;
                            if (jc6Var.f) {
                                qqbVar.l(jc6Var.c, ah7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((jc6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        oc6 oc6Var = (oc6) view2;
                        Switch r2 = oc6Var.f;
                        ImageView imageView3 = oc6Var.e;
                        vn vnVar = oc6Var.d;
                        ImageView imageView4 = oc6Var.a;
                        xb xbVar = oc6Var.c;
                        int i11 = jc6Var.a;
                        String str3 = jc6Var.c;
                        int i12 = jc6Var.e;
                        ei2 ei2Var = oc6Var.h;
                        if (i11 == 3) {
                            ei2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(jc6Var.d);
                            xbVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            oc6Var.w = z3;
                            if (z3) {
                                oc6Var.c(jc6Var, false);
                                vnVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                vnVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            xbVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(hc6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            oc6Var.r = z4;
                        } else {
                            ei2Var.setVisibility(0);
                            ei2Var.a(hc6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            vnVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            xbVar.setText(str3);
                            float M = pl.M(41.0f);
                            if (qf6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            xbVar.setTranslationX(M * f2);
                            oc6Var.w = false;
                            oc6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) oc6Var.b.getLayoutParams();
                        if (jc6Var.a == 3) {
                            if (qf6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = pl.M(f3);
                        oc6Var.n = z2;
                        if (z2 || oc6Var.r) {
                            z5 = false;
                        }
                        oc6Var.setWillNotDraw(z5);
                        oc6Var.b(hc6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = pd9Var.f;
                if (i13 == 0 || i13 == 3) {
                    q99 q99Var = (q99) pd9Var.a;
                    q99Var.setScaleX(1.0f);
                    q99Var.setScaleY(1.0f);
                    q99Var.d(i, ((i99) ((s99) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        qqb qqbVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                xa3 xa3Var = (xa3) obj;
                stb stbVar = xa3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            qqbVar = new qa3(xa3Var.w3, xa3Var.getContext());
                                        } else {
                                            View i82Var = new i82(xa3Var.getContext(), (byte) 6);
                                            int i2 = wtb.d6;
                                            int i3 = xa3.x3;
                                            uub.h(i2, xa3Var.o2, i82Var);
                                            qqbVar = i82Var;
                                        }
                                    } else {
                                        ?? view3 = new View(xa3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(pl.M(1.0f), 0.0f, pl.M(-0.66f), 251658240);
                                        paint.setColor(wtb.w0(null, wtb.d6, false));
                                        qqbVar = view3;
                                    }
                                } else {
                                    qqb qqbVar2 = new qqb(xa3Var.getContext());
                                    uub.W(qqbVar2.getTextView(), wtb.p7, stbVar);
                                    uub.h(wtb.d6, stbVar, qqbVar2);
                                    qqbVar = qqbVar2;
                                }
                            } else {
                                View hj5Var = new hj5(xa3Var.getContext());
                                uub.h(wtb.d6, stbVar, hj5Var);
                                qqbVar = hj5Var;
                            }
                        } else {
                            qqbVar = new grb(xa3Var.getContext());
                        }
                    } else {
                        Context context = xa3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        uub.X(textView, wtb.y6, null);
                        frameLayout.addView(textView, sye.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        qqbVar = frameLayout;
                    }
                } else {
                    Context context2 = xa3Var.getContext();
                    int[] iArr = ab3.s;
                    ua3 ua3Var = new ua3(this, context2, iArr.length, iArr, ab3.w);
                    xa3Var.v3 = ua3Var;
                    ua3Var.setInterceptTouch(false);
                    View view4 = xa3Var.v3;
                    view4.setTag(-33024);
                    qqbVar = view4;
                }
                return new pd9(qqbVar);
            case 1:
                pc6 pc6Var = (pc6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new hj5(context3);
                } else if (i == 1) {
                    view2 = new nc6(pc6Var, context3);
                } else if (i == 2) {
                    view2 = new grb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new qqb(23, null, context3, false, true);
                    }
                } else {
                    view2 = new oc6(pc6Var, context3);
                }
                return new pd9(view2);
            default:
                s99 s99Var = (s99) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new q99(s99Var, s99Var.getContext());
                    } else {
                        s99Var.T = new fu(s99Var, s99Var.getContext());
                        i73 i73Var = new i73(s99Var, s99Var.getContext());
                        s99Var.w0 = i73Var;
                        i73Var.setImageResource(2131232333);
                        s99Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = s99Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            uub.s(s99Var.w0, wtb.h5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            s99Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        i73 i73Var2 = s99Var.w0;
                        int M = pl.M(28.0f);
                        int i4 = wtb.i6;
                        uub.R(i73Var2, wtb.h0(M, 0, mo2.o(wtb.w0(null, i4, false), 40)), null, uub.g(i4, 40), null);
                        s99Var.w0.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
                        s99Var.w0.setContentDescription(qf6.M0(2131754879, null));
                        s99Var.T.addView(s99Var.w0, sye.e(30, 30, 17));
                        s99Var.w0.setOnClickListener(new View.OnClickListener(this) {
                            public final va3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                va3 va3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new dq8(((s99) va3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((s99) va3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = s99Var.T;
                    }
                } else {
                    s99Var.S = new FrameLayout(s99Var.getContext());
                    iq8 iq8Var = new iq8(0, null, s99Var.getContext());
                    s99Var.v0 = iq8Var;
                    int w0 = wtb.w0(null, wtb.F8, false);
                    int i5 = wtb.h5;
                    iq8Var.setColor(mo2.f(0.7f, w0, wtb.w0(null, i5, false)));
                    uub.s(s99Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    s99Var.v0.setScaleX(0.0f);
                    s99Var.v0.setScaleY(0.0f);
                    s99Var.v0.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
                    s99Var.S.addView(s99Var.v0, sye.e(26, 26, 17));
                    s99Var.v0.setOnClickListener(new View.OnClickListener(this) {
                        public final va3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            va3 va3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new dq8(((s99) va3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((s99) va3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = s99Var.S;
                }
                int topOffset = ((s99Var.getLayoutParams().height - ((int) s99Var.getTopOffset())) - s99Var.getPaddingTop()) - s99Var.getPaddingBottom();
                view.setLayoutParams(new bd9(topOffset - pl.M(12.0f), topOffset));
                return new pd9(view);
        }
    }

    @Override
    public final void y(pd9 pd9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((s99) this.e).d;
                int i = pd9Var.f;
                if ((i == 0 || i == 3) && (b = pd9Var.b()) >= 0 && b < arrayList.size()) {
                    ((q99) pd9Var.a).f(((i99) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

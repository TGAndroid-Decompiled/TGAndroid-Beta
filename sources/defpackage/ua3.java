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
public final class ua3 extends la {
    public final byte d;
    public final Object e;

    public ua3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        switch (this.d) {
            case 0:
                ra3 ra3Var = (ra3) ((wa3) this.e).k3.get(ue9Var.b());
                int i = ra3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && ra3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = ue9Var.f;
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
                return ((wa3) obj).k3.size();
            case 1:
                return ((zc6) obj).s.size();
            default:
                return ((za9) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ra3) ((wa3) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((zc6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((tc6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((qa9) ((za9) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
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
                wa3 wa3Var = (wa3) obj;
                ArrayList arrayList = wa3Var.k3;
                int b2 = ue9Var.b();
                View view = ue9Var.a;
                ra3 ra3Var = (ra3) arrayList.get(b2);
                int i3 = ue9Var.f;
                if (i3 == 0) {
                    y61 y61Var = (y61) view;
                    if (wa3Var.o3 != null) {
                        y61Var.e(wa3Var.r3, wa3Var.f3, wa3Var.p3);
                    }
                    wa3Var.f3 = false;
                    return;
                } else if (i3 == 1) {
                    ((ya3) view).a.setText(ra3Var.f);
                    return;
                } else if (i3 == 2) {
                    pa3 pa3Var = (pa3) view;
                    int i4 = ra3Var.d;
                    int i5 = ra3Var.e;
                    int i6 = ra3Var.c;
                    CharSequence charSequence = ra3Var.f;
                    String str = ra3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((ra3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = pa3Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = lvb.I.o();
                        ba7 ba7Var = new ba7((byte) 1);
                        ba7Var.b(i4, i5);
                        ba7Var.b = o;
                        imageView.setBackground(ba7Var);
                        imageView.setImageResource(i6);
                    }
                    pa3Var.b.setText(charSequence);
                    pa3Var.d.setText(str);
                    pa3Var.e = z;
                    pa3Var.setWillNotDraw(!z);
                    int i8 = ra3Var.h;
                    if (i8 >= 0) {
                        va3[] va3VarArr = wa3Var.o3;
                        if (i8 >= va3VarArr.length || va3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(wa3Var.q3[i8]);
                        }
                    }
                    ImageView imageView2 = pa3Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(j63.h).start();
                    return;
                } else if (i3 == 3) {
                    ((tsb) view).setText(ra3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((pj5) view).setText(ra3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((dsb) view).k(ra3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((xa3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((zc6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    tc6 tc6Var = (tc6) arrayList2.get(i);
                    int i9 = ue9Var.f;
                    View view2 = ue9Var.a;
                    if (i9 == 0) {
                        ((pj5) view2).setText(tc6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((xc6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        tsb tsbVar = (tsb) view2;
                        String str2 = tc6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            tsbVar.setFixedSize(12);
                        } else {
                            tsbVar.setFixedSize(0);
                        }
                        tsbVar.setText(str2);
                        tsbVar.setContentDescription(str2);
                        tsbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            dsb dsbVar = (dsb) view2;
                            if (tc6Var.f) {
                                dsbVar.l(tc6Var.c, kh7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((tc6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        yc6 yc6Var = (yc6) view2;
                        Switch r2 = yc6Var.f;
                        ImageView imageView3 = yc6Var.e;
                        vn vnVar = yc6Var.d;
                        ImageView imageView4 = yc6Var.a;
                        xb xbVar = yc6Var.c;
                        int i11 = tc6Var.a;
                        String str3 = tc6Var.c;
                        int i12 = tc6Var.e;
                        di2 di2Var = yc6Var.h;
                        if (i11 == 3) {
                            di2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(tc6Var.d);
                            xbVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            yc6Var.w = z3;
                            if (z3) {
                                yc6Var.c(tc6Var, false);
                                vnVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                vnVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            xbVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(rc6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            yc6Var.r = z4;
                        } else {
                            di2Var.setVisibility(0);
                            di2Var.a(rc6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            vnVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            xbVar.setText(str3);
                            float M = pl.M(41.0f);
                            if (ag6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            xbVar.setTranslationX(M * f2);
                            yc6Var.w = false;
                            yc6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) yc6Var.b.getLayoutParams();
                        if (tc6Var.a == 3) {
                            if (ag6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = pl.M(f3);
                        yc6Var.n = z2;
                        if (z2 || yc6Var.r) {
                            z5 = false;
                        }
                        yc6Var.setWillNotDraw(z5);
                        yc6Var.b(rc6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = ue9Var.f;
                if (i13 == 0 || i13 == 3) {
                    xa9 xa9Var = (xa9) ue9Var.a;
                    xa9Var.setScaleX(1.0f);
                    xa9Var.setScaleY(1.0f);
                    xa9Var.d(i, ((qa9) ((za9) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        dsb dsbVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                wa3 wa3Var = (wa3) obj;
                hvb hvbVar = wa3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            dsbVar = new pa3(wa3Var.w3, wa3Var.getContext());
                                        } else {
                                            View h82Var = new h82(wa3Var.getContext(), (byte) 6);
                                            int i2 = lvb.d6;
                                            int i3 = wa3.x3;
                                            jwb.h(i2, wa3Var.o2, h82Var);
                                            dsbVar = h82Var;
                                        }
                                    } else {
                                        ?? view3 = new View(wa3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(pl.M(1.0f), 0.0f, pl.M(-0.66f), 251658240);
                                        paint.setColor(lvb.w0(null, lvb.d6, false));
                                        dsbVar = view3;
                                    }
                                } else {
                                    dsb dsbVar2 = new dsb(wa3Var.getContext());
                                    jwb.W(dsbVar2.getTextView(), lvb.p7, hvbVar);
                                    jwb.h(lvb.d6, hvbVar, dsbVar2);
                                    dsbVar = dsbVar2;
                                }
                            } else {
                                View pj5Var = new pj5(wa3Var.getContext());
                                jwb.h(lvb.d6, hvbVar, pj5Var);
                                dsbVar = pj5Var;
                            }
                        } else {
                            dsbVar = new tsb(wa3Var.getContext());
                        }
                    } else {
                        Context context = wa3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        jwb.X(textView, lvb.y6, null);
                        frameLayout.addView(textView, j0f.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        dsbVar = frameLayout;
                    }
                } else {
                    Context context2 = wa3Var.getContext();
                    int[] iArr = za3.s;
                    ta3 ta3Var = new ta3(this, context2, iArr.length, iArr, za3.w);
                    wa3Var.v3 = ta3Var;
                    ta3Var.setInterceptTouch(false);
                    View view4 = wa3Var.v3;
                    view4.setTag(-33024);
                    dsbVar = view4;
                }
                return new ue9(dsbVar);
            case 1:
                zc6 zc6Var = (zc6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new pj5(context3);
                } else if (i == 1) {
                    view2 = new xc6(zc6Var, context3);
                } else if (i == 2) {
                    view2 = new tsb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new dsb(23, null, context3, false, true);
                    }
                } else {
                    view2 = new yc6(zc6Var, context3);
                }
                return new ue9(view2);
            default:
                za9 za9Var = (za9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new xa9(za9Var, za9Var.getContext());
                    } else {
                        za9Var.T = new fu(za9Var, za9Var.getContext());
                        h73 h73Var = new h73(za9Var, za9Var.getContext());
                        za9Var.w0 = h73Var;
                        h73Var.setImageResource(2131232333);
                        za9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = za9Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            jwb.s(za9Var.w0, lvb.h5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            za9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        h73 h73Var2 = za9Var.w0;
                        int M = pl.M(28.0f);
                        int i4 = lvb.i6;
                        jwb.R(h73Var2, lvb.h0(M, 0, mo2.o(lvb.w0(null, i4, false), 40)), null, jwb.g(i4, 40), null);
                        za9Var.w0.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
                        za9Var.w0.setContentDescription(ag6.M0(2131754879, null));
                        za9Var.T.addView(za9Var.w0, j0f.e(30, 30, 17));
                        za9Var.w0.setOnClickListener(new View.OnClickListener(this) {
                            public final ua3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                ua3 ua3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new mr8(((za9) ua3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((za9) ua3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = za9Var.T;
                    }
                } else {
                    za9Var.S = new FrameLayout(za9Var.getContext());
                    rr8 rr8Var = new rr8(0, null, za9Var.getContext());
                    za9Var.v0 = rr8Var;
                    int w0 = lvb.w0(null, lvb.F8, false);
                    int i5 = lvb.h5;
                    rr8Var.setColor(mo2.f(0.7f, w0, lvb.w0(null, i5, false)));
                    jwb.s(za9Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    za9Var.v0.setScaleX(0.0f);
                    za9Var.v0.setScaleY(0.0f);
                    za9Var.v0.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
                    za9Var.S.addView(za9Var.v0, j0f.e(26, 26, 17));
                    za9Var.v0.setOnClickListener(new View.OnClickListener(this) {
                        public final ua3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            ua3 ua3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new mr8(((za9) ua3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((za9) ua3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = za9Var.S;
                }
                int topOffset = ((za9Var.getLayoutParams().height - ((int) za9Var.getTopOffset())) - za9Var.getPaddingTop()) - za9Var.getPaddingBottom();
                view.setLayoutParams(new ge9(topOffset - pl.M(12.0f), topOffset));
                return new ue9(view);
        }
    }

    @Override
    public final void y(ue9 ue9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((za9) this.e).d;
                int i = ue9Var.f;
                if ((i == 0 || i == 3) && (b = ue9Var.b()) >= 0 && b < arrayList.size()) {
                    ((xa9) ue9Var.a).f(((qa9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

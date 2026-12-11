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
public final class cb3 extends na {
    public final byte d;
    public final Object e;

    public cb3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        switch (this.d) {
            case 0:
                za3 za3Var = (za3) ((eb3) this.e).l3.get(zf9Var.b());
                int i = za3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && za3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = zf9Var.f;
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
                return ((eb3) obj).l3.size();
            case 1:
                return ((ie6) obj).s.size();
            default:
                return ((ec9) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((za3) ((eb3) obj).l3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ie6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((ce6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((vb9) ((ec9) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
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
                eb3 eb3Var = (eb3) obj;
                ArrayList arrayList = eb3Var.l3;
                int b2 = zf9Var.b();
                View view = zf9Var.a;
                za3 za3Var = (za3) arrayList.get(b2);
                int i3 = zf9Var.f;
                if (i3 == 0) {
                    i71 i71Var = (i71) view;
                    if (eb3Var.p3 != null) {
                        i71Var.e(eb3Var.s3, eb3Var.g3, eb3Var.q3);
                    }
                    eb3Var.g3 = false;
                    return;
                } else if (i3 == 1) {
                    ((gb3) view).a.setText(za3Var.f);
                    return;
                } else if (i3 == 2) {
                    xa3 xa3Var = (xa3) view;
                    int i4 = za3Var.d;
                    int i5 = za3Var.e;
                    int i6 = za3Var.c;
                    CharSequence charSequence = za3Var.f;
                    String str = za3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((za3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = xa3Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = jwb.I.o();
                        za7 za7Var = new za7((byte) 1);
                        za7Var.b(i4, i5);
                        za7Var.b = o;
                        imageView.setBackground(za7Var);
                        imageView.setImageResource(i6);
                    }
                    xa3Var.b.setText(charSequence);
                    xa3Var.d.setText(str);
                    xa3Var.e = z;
                    xa3Var.setWillNotDraw(!z);
                    int i8 = za3Var.h;
                    if (i8 >= 0) {
                        db3[] db3VarArr = eb3Var.p3;
                        if (i8 >= db3VarArr.length || db3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(eb3Var.r3[i8]);
                        }
                    }
                    ImageView imageView2 = xa3Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(r63.h).start();
                    return;
                } else if (i3 == 3) {
                    ((rtb) view).setText(za3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((yk5) view).setText(za3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((btb) view).k(za3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((fb3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((ie6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ce6 ce6Var = (ce6) arrayList2.get(i);
                    int i9 = zf9Var.f;
                    View view2 = zf9Var.a;
                    if (i9 == 0) {
                        ((yk5) view2).setText(ce6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((ge6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        rtb rtbVar = (rtb) view2;
                        String str2 = ce6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            rtbVar.setFixedSize(12);
                        } else {
                            rtbVar.setFixedSize(0);
                        }
                        rtbVar.setText(str2);
                        rtbVar.setContentDescription(str2);
                        rtbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            btb btbVar = (btb) view2;
                            if (ce6Var.f) {
                                btbVar.l(ce6Var.c, li7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((ce6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        he6 he6Var = (he6) view2;
                        Switch r2 = he6Var.f;
                        ImageView imageView3 = he6Var.e;
                        io ioVar = he6Var.d;
                        ImageView imageView4 = he6Var.a;
                        zb zbVar = he6Var.c;
                        int i11 = ce6Var.a;
                        String str3 = ce6Var.c;
                        int i12 = ce6Var.e;
                        mi2 mi2Var = he6Var.h;
                        if (i11 == 3) {
                            mi2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(ce6Var.d);
                            zbVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            he6Var.w = z3;
                            if (z3) {
                                he6Var.c(ce6Var, false);
                                ioVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                ioVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            zbVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(ae6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            he6Var.r = z4;
                        } else {
                            mi2Var.setVisibility(0);
                            mi2Var.a(ae6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            ioVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            zbVar.setText(str3);
                            float M = am.M(41.0f);
                            if (jh6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            zbVar.setTranslationX(M * f2);
                            he6Var.w = false;
                            he6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) he6Var.b.getLayoutParams();
                        if (ce6Var.a == 3) {
                            if (jh6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = am.M(f3);
                        he6Var.n = z2;
                        if (z2 || he6Var.r) {
                            z5 = false;
                        }
                        he6Var.setWillNotDraw(z5);
                        he6Var.b(ae6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = zf9Var.f;
                if (i13 == 0 || i13 == 3) {
                    cc9 cc9Var = (cc9) zf9Var.a;
                    cc9Var.setScaleX(1.0f);
                    cc9Var.setScaleY(1.0f);
                    cc9Var.d(i, ((vb9) ((ec9) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        btb btbVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                eb3 eb3Var = (eb3) obj;
                ewb ewbVar = eb3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            btbVar = new xa3(eb3Var.x3, eb3Var.getContext());
                                        } else {
                                            View n82Var = new n82(eb3Var.getContext(), (byte) 6);
                                            int i2 = jwb.d6;
                                            int i3 = eb3.y3;
                                            hxb.h(i2, eb3Var.o2, n82Var);
                                            btbVar = n82Var;
                                        }
                                    } else {
                                        ?? view3 = new View(eb3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(am.M(1.0f), 0.0f, am.M(-0.66f), 251658240);
                                        paint.setColor(jwb.x0(null, jwb.d6, false));
                                        btbVar = view3;
                                    }
                                } else {
                                    btb btbVar2 = new btb(eb3Var.getContext());
                                    hxb.W(btbVar2.getTextView(), jwb.p7, ewbVar);
                                    hxb.h(jwb.d6, ewbVar, btbVar2);
                                    btbVar = btbVar2;
                                }
                            } else {
                                View yk5Var = new yk5(eb3Var.getContext());
                                hxb.h(jwb.d6, ewbVar, yk5Var);
                                btbVar = yk5Var;
                            }
                        } else {
                            btbVar = new rtb(eb3Var.getContext());
                        }
                    } else {
                        Context context = eb3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        hxb.X(textView, jwb.y6, null);
                        frameLayout.addView(textView, b1f.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        btbVar = frameLayout;
                    }
                } else {
                    Context context2 = eb3Var.getContext();
                    int[] iArr = hb3.s;
                    bb3 bb3Var = new bb3(this, context2, iArr.length, iArr, hb3.w);
                    eb3Var.w3 = bb3Var;
                    bb3Var.setInterceptTouch(false);
                    View view4 = eb3Var.w3;
                    view4.setTag(-33024);
                    btbVar = view4;
                }
                return new zf9(btbVar);
            case 1:
                ie6 ie6Var = (ie6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new yk5(context3);
                } else if (i == 1) {
                    view2 = new ge6(ie6Var, context3);
                } else if (i == 2) {
                    view2 = new rtb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new btb(23, null, context3, false, true);
                    }
                } else {
                    view2 = new he6(ie6Var, context3);
                }
                return new zf9(view2);
            default:
                ec9 ec9Var = (ec9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new cc9(ec9Var, ec9Var.getContext());
                    } else {
                        ec9Var.T = new f6a(ec9Var, ec9Var.getContext());
                        p73 p73Var = new p73(ec9Var, ec9Var.getContext());
                        ec9Var.w0 = p73Var;
                        p73Var.setImageResource(2131232335);
                        ec9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = ec9Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            hxb.s(ec9Var.w0, jwb.h5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            ec9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        p73 p73Var2 = ec9Var.w0;
                        int M = am.M(28.0f);
                        int i4 = jwb.i6;
                        hxb.R(p73Var2, jwb.h0(M, 0, vo2.o(jwb.x0(null, i4, false), 40)), null, hxb.g(i4, 40), null);
                        ec9Var.w0.setPadding(am.M(2.0f), am.M(2.0f), am.M(2.0f), am.M(2.0f));
                        ec9Var.w0.setContentDescription(jh6.M0(2131754879, null));
                        ec9Var.T.addView(ec9Var.w0, b1f.e(30, 30, 17));
                        ec9Var.w0.setOnClickListener(new View.OnClickListener(this) {
                            public final cb3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                cb3 cb3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new os8(((ec9) cb3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((ec9) cb3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = ec9Var.T;
                    }
                } else {
                    ec9Var.S = new FrameLayout(ec9Var.getContext());
                    ts8 ts8Var = new ts8(0, null, ec9Var.getContext());
                    ec9Var.v0 = ts8Var;
                    int x0 = jwb.x0(null, jwb.F8, false);
                    int i5 = jwb.h5;
                    ts8Var.setColor(vo2.f(0.7f, x0, jwb.x0(null, i5, false)));
                    hxb.s(ec9Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    ec9Var.v0.setScaleX(0.0f);
                    ec9Var.v0.setScaleY(0.0f);
                    ec9Var.v0.setPadding(am.M(1.0f), am.M(1.0f), am.M(1.0f), am.M(1.0f));
                    ec9Var.S.addView(ec9Var.v0, b1f.e(26, 26, 17));
                    ec9Var.v0.setOnClickListener(new View.OnClickListener(this) {
                        public final cb3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            cb3 cb3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new os8(((ec9) cb3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((ec9) cb3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = ec9Var.S;
                }
                int topOffset = ((ec9Var.getLayoutParams().height - ((int) ec9Var.getTopOffset())) - ec9Var.getPaddingTop()) - ec9Var.getPaddingBottom();
                view.setLayoutParams(new lf9(topOffset - am.M(12.0f), topOffset));
                return new zf9(view);
        }
    }

    @Override
    public final void y(zf9 zf9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((ec9) this.e).d;
                int i = zf9Var.f;
                if ((i == 0 || i == 3) && (b = zf9Var.b()) >= 0 && b < arrayList.size()) {
                    ((cc9) zf9Var.a).f(((vb9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

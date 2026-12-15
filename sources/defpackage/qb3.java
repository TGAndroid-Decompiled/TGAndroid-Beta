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
public final class qb3 extends oa {
    public final byte d;
    public final Object e;

    public qb3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        switch (this.d) {
            case 0:
                nb3 nb3Var = (nb3) ((sb3) this.e).l3.get(eh9Var.b());
                int i = nb3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && nb3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = eh9Var.f;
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
                return ((sb3) obj).l3.size();
            case 1:
                return ((gf6) obj).s.size();
            default:
                return ((jd9) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((nb3) ((sb3) obj).l3.get(i)).a;
            case 1:
                ArrayList arrayList = ((gf6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((af6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((ad9) ((jd9) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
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
                sb3 sb3Var = (sb3) obj;
                ArrayList arrayList = sb3Var.l3;
                int b2 = eh9Var.b();
                View view = eh9Var.a;
                nb3 nb3Var = (nb3) arrayList.get(b2);
                int i3 = eh9Var.f;
                if (i3 == 0) {
                    l71 l71Var = (l71) view;
                    if (sb3Var.p3 != null) {
                        l71Var.e(sb3Var.s3, sb3Var.g3, sb3Var.q3);
                    }
                    sb3Var.g3 = false;
                    return;
                } else if (i3 == 1) {
                    ((ub3) view).a.setText(nb3Var.f);
                    return;
                } else if (i3 == 2) {
                    lb3 lb3Var = (lb3) view;
                    int i4 = nb3Var.d;
                    int i5 = nb3Var.e;
                    int i6 = nb3Var.c;
                    CharSequence charSequence = nb3Var.f;
                    String str = nb3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((nb3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = lb3Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = cyb.I.o();
                        xb7 xb7Var = new xb7((byte) 1);
                        xb7Var.b(i4, i5);
                        xb7Var.b = o;
                        imageView.setBackground(xb7Var);
                        imageView.setImageResource(i6);
                    }
                    lb3Var.b.setText(charSequence);
                    lb3Var.d.setText(str);
                    lb3Var.e = z;
                    lb3Var.setWillNotDraw(!z);
                    int i8 = nb3Var.h;
                    if (i8 >= 0) {
                        rb3[] rb3VarArr = sb3Var.p3;
                        if (i8 >= rb3VarArr.length || rb3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(sb3Var.r3[i8]);
                        }
                    }
                    ImageView imageView2 = lb3Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(f73.h).start();
                    return;
                } else if (i3 == 3) {
                    ((mvb) view).setText(nb3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((vl5) view).setText(nb3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((wub) view).k(nb3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((tb3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((gf6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    af6 af6Var = (af6) arrayList2.get(i);
                    int i9 = eh9Var.f;
                    View view2 = eh9Var.a;
                    if (i9 == 0) {
                        ((vl5) view2).setText(af6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((ef6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        mvb mvbVar = (mvb) view2;
                        String str2 = af6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            mvbVar.setFixedSize(12);
                        } else {
                            mvbVar.setFixedSize(0);
                        }
                        mvbVar.setText(str2);
                        mvbVar.setContentDescription(str2);
                        mvbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            wub wubVar = (wub) view2;
                            if (af6Var.f) {
                                wubVar.l(af6Var.c, lj7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((af6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ff6 ff6Var = (ff6) view2;
                        Switch r2 = ff6Var.f;
                        ImageView imageView3 = ff6Var.e;
                        jo joVar = ff6Var.d;
                        ImageView imageView4 = ff6Var.a;
                        ac acVar = ff6Var.c;
                        int i11 = af6Var.a;
                        String str3 = af6Var.c;
                        int i12 = af6Var.e;
                        yi2 yi2Var = ff6Var.h;
                        if (i11 == 3) {
                            yi2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(af6Var.d);
                            acVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            ff6Var.w = z3;
                            if (z3) {
                                ff6Var.c(af6Var, false);
                                joVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                joVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            acVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(ye6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            ff6Var.r = z4;
                        } else {
                            yi2Var.setVisibility(0);
                            yi2Var.a(ye6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            joVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            acVar.setText(str3);
                            float M = bm.M(41.0f);
                            if (hi6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            acVar.setTranslationX(M * f2);
                            ff6Var.w = false;
                            ff6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ff6Var.b.getLayoutParams();
                        if (af6Var.a == 3) {
                            if (hi6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = bm.M(f3);
                        ff6Var.n = z2;
                        if (z2 || ff6Var.r) {
                            z5 = false;
                        }
                        ff6Var.setWillNotDraw(z5);
                        ff6Var.b(ye6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = eh9Var.f;
                if (i13 == 0 || i13 == 3) {
                    hd9 hd9Var = (hd9) eh9Var.a;
                    hd9Var.setScaleX(1.0f);
                    hd9Var.setScaleY(1.0f);
                    hd9Var.d(i, ((ad9) ((jd9) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        wub wubVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                sb3 sb3Var = (sb3) obj;
                yxb yxbVar = sb3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            wubVar = new lb3(sb3Var.x3, sb3Var.getContext());
                                        } else {
                                            View n82Var = new n82(sb3Var.getContext(), (byte) 6);
                                            int i2 = cyb.X5;
                                            int i3 = sb3.y3;
                                            ezb.h(i2, sb3Var.o2, n82Var);
                                            wubVar = n82Var;
                                        }
                                    } else {
                                        ?? view3 = new View(sb3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(-0.66f), 251658240);
                                        paint.setColor(cyb.v0(null, cyb.X5, false));
                                        wubVar = view3;
                                    }
                                } else {
                                    wub wubVar2 = new wub(sb3Var.getContext());
                                    ezb.W(wubVar2.getTextView(), cyb.j7, yxbVar);
                                    ezb.h(cyb.X5, yxbVar, wubVar2);
                                    wubVar = wubVar2;
                                }
                            } else {
                                View vl5Var = new vl5(sb3Var.getContext());
                                ezb.h(cyb.X5, yxbVar, vl5Var);
                                wubVar = vl5Var;
                            }
                        } else {
                            wubVar = new mvb(sb3Var.getContext());
                        }
                    } else {
                        Context context = sb3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        ezb.X(textView, cyb.s6, null);
                        frameLayout.addView(textView, h3f.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        wubVar = frameLayout;
                    }
                } else {
                    Context context2 = sb3Var.getContext();
                    int[] iArr = vb3.s;
                    pb3 pb3Var = new pb3(this, context2, iArr.length, iArr, vb3.w);
                    sb3Var.w3 = pb3Var;
                    pb3Var.setInterceptTouch(false);
                    View view4 = sb3Var.w3;
                    view4.setTag(-33024);
                    wubVar = view4;
                }
                return new eh9(wubVar);
            case 1:
                gf6 gf6Var = (gf6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new vl5(context3);
                } else if (i == 1) {
                    view2 = new ef6(gf6Var, context3);
                } else if (i == 2) {
                    view2 = new mvb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new wub(23, null, context3, false, true);
                    }
                } else {
                    view2 = new ff6(gf6Var, context3);
                }
                return new eh9(view2);
            default:
                jd9 jd9Var = (jd9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new hd9(jd9Var, jd9Var.getContext());
                    } else {
                        jd9Var.T = new m7a(jd9Var, jd9Var.getContext());
                        d83 d83Var = new d83(jd9Var, jd9Var.getContext());
                        jd9Var.w0 = d83Var;
                        d83Var.setImageResource(2131232335);
                        jd9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = jd9Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            ezb.s(jd9Var.w0, cyb.b5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            jd9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        d83 d83Var2 = jd9Var.w0;
                        int M = bm.M(28.0f);
                        int i4 = cyb.c6;
                        ezb.R(d83Var2, cyb.f0(M, 0, hp2.o(cyb.v0(null, i4, false), 40)), null, ezb.g(i4, 40), null);
                        jd9Var.w0.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
                        jd9Var.w0.setContentDescription(hi6.M0(2131754879, null));
                        jd9Var.T.addView(jd9Var.w0, h3f.e(30, 30, 17));
                        jd9Var.w0.setOnClickListener(new View.OnClickListener(this) {
                            public final qb3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                qb3 qb3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new rt8(((jd9) qb3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((jd9) qb3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = jd9Var.T;
                    }
                } else {
                    jd9Var.S = new FrameLayout(jd9Var.getContext());
                    wt8 wt8Var = new wt8(0, null, jd9Var.getContext());
                    jd9Var.v0 = wt8Var;
                    int v0 = cyb.v0(null, cyb.z8, false);
                    int i5 = cyb.b5;
                    wt8Var.setColor(hp2.f(0.7f, v0, cyb.v0(null, i5, false)));
                    ezb.s(jd9Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    jd9Var.v0.setScaleX(0.0f);
                    jd9Var.v0.setScaleY(0.0f);
                    jd9Var.v0.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                    jd9Var.S.addView(jd9Var.v0, h3f.e(26, 26, 17));
                    jd9Var.v0.setOnClickListener(new View.OnClickListener(this) {
                        public final qb3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            qb3 qb3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new rt8(((jd9) qb3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((jd9) qb3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = jd9Var.S;
                }
                int topOffset = ((jd9Var.getLayoutParams().height - ((int) jd9Var.getTopOffset())) - jd9Var.getPaddingTop()) - jd9Var.getPaddingBottom();
                view.setLayoutParams(new qg9(topOffset - bm.M(12.0f), topOffset));
                return new eh9(view);
        }
    }

    @Override
    public final void y(eh9 eh9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((jd9) this.e).d;
                int i = eh9Var.f;
                if ((i == 0 || i == 3) && (b = eh9Var.b()) >= 0 && b < arrayList.size()) {
                    ((hd9) eh9Var.a).f(((ad9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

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
    public final boolean D(hh9 hh9Var) {
        switch (this.d) {
            case 0:
                nb3 nb3Var = (nb3) ((sb3) this.e).l3.get(hh9Var.b());
                int i = nb3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && nb3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = hh9Var.f;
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
                return ((jf6) obj).s.size();
            default:
                return ((md9) obj).d.size();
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
                ArrayList arrayList = ((jf6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((df6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((dd9) ((md9) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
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
                int b2 = hh9Var.b();
                View view = hh9Var.a;
                nb3 nb3Var = (nb3) arrayList.get(b2);
                int i3 = hh9Var.f;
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
                        boolean o = gyb.I.o();
                        ac7 ac7Var = new ac7((byte) 1);
                        ac7Var.b(i4, i5);
                        ac7Var.b = o;
                        imageView.setBackground(ac7Var);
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
                    ((qvb) view).setText(nb3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((yl5) view).setText(nb3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((avb) view).k(nb3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((tb3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((jf6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    df6 df6Var = (df6) arrayList2.get(i);
                    int i9 = hh9Var.f;
                    View view2 = hh9Var.a;
                    if (i9 == 0) {
                        ((yl5) view2).setText(df6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((hf6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        qvb qvbVar = (qvb) view2;
                        String str2 = df6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            qvbVar.setFixedSize(12);
                        } else {
                            qvbVar.setFixedSize(0);
                        }
                        qvbVar.setText(str2);
                        qvbVar.setContentDescription(str2);
                        qvbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            avb avbVar = (avb) view2;
                            if (df6Var.f) {
                                avbVar.l(df6Var.c, oj7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((df6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if6 if6Var = (if6) view2;
                        Switch r2 = if6Var.f;
                        ImageView imageView3 = if6Var.e;
                        jo joVar = if6Var.d;
                        ImageView imageView4 = if6Var.a;
                        ac acVar = if6Var.c;
                        int i11 = df6Var.a;
                        String str3 = df6Var.c;
                        int i12 = df6Var.e;
                        yi2 yi2Var = if6Var.h;
                        if (i11 == 3) {
                            yi2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(df6Var.d);
                            acVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if6Var.w = z3;
                            if (z3) {
                                if6Var.c(df6Var, false);
                                joVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                joVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            acVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(bf6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if6Var.r = z4;
                        } else {
                            yi2Var.setVisibility(0);
                            yi2Var.a(bf6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            joVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            acVar.setText(str3);
                            float M = bm.M(41.0f);
                            if (ki6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            acVar.setTranslationX(M * f2);
                            if6Var.w = false;
                            if6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) if6Var.b.getLayoutParams();
                        if (df6Var.a == 3) {
                            if (ki6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = bm.M(f3);
                        if6Var.n = z2;
                        if (z2 || if6Var.r) {
                            z5 = false;
                        }
                        if6Var.setWillNotDraw(z5);
                        if6Var.b(bf6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = hh9Var.f;
                if (i13 == 0 || i13 == 3) {
                    kd9 kd9Var = (kd9) hh9Var.a;
                    kd9Var.setScaleX(1.0f);
                    kd9Var.setScaleY(1.0f);
                    kd9Var.d(i, ((dd9) ((md9) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        avb avbVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                sb3 sb3Var = (sb3) obj;
                cyb cybVar = sb3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            avbVar = new lb3(sb3Var.x3, sb3Var.getContext());
                                        } else {
                                            View n82Var = new n82(sb3Var.getContext(), (byte) 6);
                                            int i2 = gyb.X5;
                                            int i3 = sb3.y3;
                                            izb.h(i2, sb3Var.o2, n82Var);
                                            avbVar = n82Var;
                                        }
                                    } else {
                                        ?? view3 = new View(sb3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(-0.66f), 251658240);
                                        paint.setColor(gyb.v0(null, gyb.X5, false));
                                        avbVar = view3;
                                    }
                                } else {
                                    avb avbVar2 = new avb(sb3Var.getContext());
                                    izb.W(avbVar2.getTextView(), gyb.j7, cybVar);
                                    izb.h(gyb.X5, cybVar, avbVar2);
                                    avbVar = avbVar2;
                                }
                            } else {
                                View yl5Var = new yl5(sb3Var.getContext());
                                izb.h(gyb.X5, cybVar, yl5Var);
                                avbVar = yl5Var;
                            }
                        } else {
                            avbVar = new qvb(sb3Var.getContext());
                        }
                    } else {
                        Context context = sb3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        izb.X(textView, gyb.s6, null);
                        frameLayout.addView(textView, l3f.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        avbVar = frameLayout;
                    }
                } else {
                    Context context2 = sb3Var.getContext();
                    int[] iArr = vb3.s;
                    pb3 pb3Var = new pb3(this, context2, iArr.length, iArr, vb3.w);
                    sb3Var.w3 = pb3Var;
                    pb3Var.setInterceptTouch(false);
                    View view4 = sb3Var.w3;
                    view4.setTag(-33024);
                    avbVar = view4;
                }
                return new hh9(avbVar);
            case 1:
                jf6 jf6Var = (jf6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new yl5(context3);
                } else if (i == 1) {
                    view2 = new hf6(jf6Var, context3);
                } else if (i == 2) {
                    view2 = new qvb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new avb(23, null, context3, false, true);
                    }
                } else {
                    view2 = new if6(jf6Var, context3);
                }
                return new hh9(view2);
            default:
                md9 md9Var = (md9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new kd9(md9Var, md9Var.getContext());
                    } else {
                        md9Var.T = new p7a(md9Var, md9Var.getContext());
                        d83 d83Var = new d83(md9Var, md9Var.getContext());
                        md9Var.w0 = d83Var;
                        d83Var.setImageResource(2131232335);
                        md9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = md9Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            izb.s(md9Var.w0, gyb.b5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            md9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        d83 d83Var2 = md9Var.w0;
                        int M = bm.M(28.0f);
                        int i4 = gyb.c6;
                        izb.R(d83Var2, gyb.f0(M, 0, hp2.o(gyb.v0(null, i4, false), 40)), null, izb.g(i4, 40), null);
                        md9Var.w0.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
                        md9Var.w0.setContentDescription(ki6.M0(2131754879, null));
                        md9Var.T.addView(md9Var.w0, l3f.e(30, 30, 17));
                        md9Var.w0.setOnClickListener(new View.OnClickListener(this) {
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
                                        new ut8(((md9) qb3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((md9) qb3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = md9Var.T;
                    }
                } else {
                    md9Var.S = new FrameLayout(md9Var.getContext());
                    zt8 zt8Var = new zt8(0, null, md9Var.getContext());
                    md9Var.v0 = zt8Var;
                    int v0 = gyb.v0(null, gyb.z8, false);
                    int i5 = gyb.b5;
                    zt8Var.setColor(hp2.f(0.7f, v0, gyb.v0(null, i5, false)));
                    izb.s(md9Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    md9Var.v0.setScaleX(0.0f);
                    md9Var.v0.setScaleY(0.0f);
                    md9Var.v0.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                    md9Var.S.addView(md9Var.v0, l3f.e(26, 26, 17));
                    md9Var.v0.setOnClickListener(new View.OnClickListener(this) {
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
                                    new ut8(((md9) qb3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((md9) qb3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = md9Var.S;
                }
                int topOffset = ((md9Var.getLayoutParams().height - ((int) md9Var.getTopOffset())) - md9Var.getPaddingTop()) - md9Var.getPaddingBottom();
                view.setLayoutParams(new tg9(topOffset - bm.M(12.0f), topOffset));
                return new hh9(view);
        }
    }

    @Override
    public final void y(hh9 hh9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((md9) this.e).d;
                int i = hh9Var.f;
                if ((i == 0 || i == 3) && (b = hh9Var.b()) >= 0 && b < arrayList.size()) {
                    ((kd9) hh9Var.a).f(((dd9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

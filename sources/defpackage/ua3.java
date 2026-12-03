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
    public final boolean D(od9 od9Var) {
        switch (this.d) {
            case 0:
                ra3 ra3Var = (ra3) ((wa3) this.e).k3.get(od9Var.b());
                int i = ra3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && ra3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = od9Var.f;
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
                return ((nc6) obj).s.size();
            default:
                return ((q99) obj).d.size();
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
                ArrayList arrayList = ((nc6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((hc6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((h99) ((q99) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(od9 od9Var, int i) {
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
                int b2 = od9Var.b();
                View view = od9Var.a;
                ra3 ra3Var = (ra3) arrayList.get(b2);
                int i3 = od9Var.f;
                if (i3 == 0) {
                    x61 x61Var = (x61) view;
                    if (wa3Var.o3 != null) {
                        x61Var.e(wa3Var.r3, wa3Var.f3, wa3Var.p3);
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
                        boolean o = wtb.I.o();
                        p97 p97Var = new p97((byte) 1);
                        p97Var.b(i4, i5);
                        p97Var.b = o;
                        imageView.setBackground(p97Var);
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
                    ((frb) view).setText(ra3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((fj5) view).setText(ra3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((pqb) view).k(ra3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((xa3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((nc6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    hc6 hc6Var = (hc6) arrayList2.get(i);
                    int i9 = od9Var.f;
                    View view2 = od9Var.a;
                    if (i9 == 0) {
                        ((fj5) view2).setText(hc6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((lc6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        frb frbVar = (frb) view2;
                        String str2 = hc6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            frbVar.setFixedSize(12);
                        } else {
                            frbVar.setFixedSize(0);
                        }
                        frbVar.setText(str2);
                        frbVar.setContentDescription(str2);
                        frbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            pqb pqbVar = (pqb) view2;
                            if (hc6Var.f) {
                                pqbVar.l(hc6Var.c, yg7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((hc6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        mc6 mc6Var = (mc6) view2;
                        Switch r2 = mc6Var.f;
                        ImageView imageView3 = mc6Var.e;
                        un unVar = mc6Var.d;
                        ImageView imageView4 = mc6Var.a;
                        xb xbVar = mc6Var.c;
                        int i11 = hc6Var.a;
                        String str3 = hc6Var.c;
                        int i12 = hc6Var.e;
                        di2 di2Var = mc6Var.h;
                        if (i11 == 3) {
                            di2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(hc6Var.d);
                            xbVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            mc6Var.w = z3;
                            if (z3) {
                                mc6Var.c(hc6Var, false);
                                unVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                unVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            xbVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(fc6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            mc6Var.r = z4;
                        } else {
                            di2Var.setVisibility(0);
                            di2Var.a(fc6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            unVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            xbVar.setText(str3);
                            float M = ol.M(41.0f);
                            if (of6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            xbVar.setTranslationX(M * f2);
                            mc6Var.w = false;
                            mc6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mc6Var.b.getLayoutParams();
                        if (hc6Var.a == 3) {
                            if (of6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = ol.M(f3);
                        mc6Var.n = z2;
                        if (z2 || mc6Var.r) {
                            z5 = false;
                        }
                        mc6Var.setWillNotDraw(z5);
                        mc6Var.b(fc6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = od9Var.f;
                if (i13 == 0 || i13 == 3) {
                    o99 o99Var = (o99) od9Var.a;
                    o99Var.setScaleX(1.0f);
                    o99Var.setScaleY(1.0f);
                    o99Var.d(i, ((h99) ((q99) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        pqb pqbVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                wa3 wa3Var = (wa3) obj;
                rtb rtbVar = wa3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            pqbVar = new pa3(wa3Var.w3, wa3Var.getContext());
                                        } else {
                                            View h82Var = new h82(wa3Var.getContext(), (byte) 6);
                                            int i2 = wtb.d6;
                                            int i3 = wa3.x3;
                                            uub.h(i2, wa3Var.o2, h82Var);
                                            pqbVar = h82Var;
                                        }
                                    } else {
                                        ?? view3 = new View(wa3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(ol.M(1.0f), 0.0f, ol.M(-0.66f), 251658240);
                                        paint.setColor(wtb.w0(null, wtb.d6, false));
                                        pqbVar = view3;
                                    }
                                } else {
                                    pqb pqbVar2 = new pqb(wa3Var.getContext());
                                    uub.W(pqbVar2.getTextView(), wtb.p7, rtbVar);
                                    uub.h(wtb.d6, rtbVar, pqbVar2);
                                    pqbVar = pqbVar2;
                                }
                            } else {
                                View fj5Var = new fj5(wa3Var.getContext());
                                uub.h(wtb.d6, rtbVar, fj5Var);
                                pqbVar = fj5Var;
                            }
                        } else {
                            pqbVar = new frb(wa3Var.getContext());
                        }
                    } else {
                        Context context = wa3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        uub.X(textView, wtb.y6, null);
                        frameLayout.addView(textView, sye.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        pqbVar = frameLayout;
                    }
                } else {
                    Context context2 = wa3Var.getContext();
                    int[] iArr = za3.s;
                    ta3 ta3Var = new ta3(this, context2, iArr.length, iArr, za3.w);
                    wa3Var.v3 = ta3Var;
                    ta3Var.setInterceptTouch(false);
                    View view4 = wa3Var.v3;
                    view4.setTag(-33024);
                    pqbVar = view4;
                }
                return new od9(pqbVar);
            case 1:
                nc6 nc6Var = (nc6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new fj5(context3);
                } else if (i == 1) {
                    view2 = new lc6(nc6Var, context3);
                } else if (i == 2) {
                    view2 = new frb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new pqb(23, null, context3, false, true);
                    }
                } else {
                    view2 = new mc6(nc6Var, context3);
                }
                return new od9(view2);
            default:
                q99 q99Var = (q99) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new o99(q99Var, q99Var.getContext());
                    } else {
                        q99Var.T = new eu(q99Var, q99Var.getContext());
                        h73 h73Var = new h73(q99Var, q99Var.getContext());
                        q99Var.w0 = h73Var;
                        h73Var.setImageResource(2131232333);
                        q99Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = q99Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            uub.s(q99Var.w0, wtb.h5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            q99Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        h73 h73Var2 = q99Var.w0;
                        int M = ol.M(28.0f);
                        int i4 = wtb.i6;
                        uub.R(h73Var2, wtb.h0(M, 0, lo2.o(wtb.w0(null, i4, false), 40)), null, uub.g(i4, 40), null);
                        q99Var.w0.setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(2.0f));
                        q99Var.w0.setContentDescription(of6.M0(2131754879, null));
                        q99Var.T.addView(q99Var.w0, sye.e(30, 30, 17));
                        q99Var.w0.setOnClickListener(new View.OnClickListener(this) {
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
                                        new cq8(((q99) ua3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((q99) ua3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = q99Var.T;
                    }
                } else {
                    q99Var.S = new FrameLayout(q99Var.getContext());
                    hq8 hq8Var = new hq8(0, null, q99Var.getContext());
                    q99Var.v0 = hq8Var;
                    int w0 = wtb.w0(null, wtb.F8, false);
                    int i5 = wtb.h5;
                    hq8Var.setColor(lo2.f(0.7f, w0, wtb.w0(null, i5, false)));
                    uub.s(q99Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    q99Var.v0.setScaleX(0.0f);
                    q99Var.v0.setScaleY(0.0f);
                    q99Var.v0.setPadding(ol.M(1.0f), ol.M(1.0f), ol.M(1.0f), ol.M(1.0f));
                    q99Var.S.addView(q99Var.v0, sye.e(26, 26, 17));
                    q99Var.v0.setOnClickListener(new View.OnClickListener(this) {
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
                                    new cq8(((q99) ua3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((q99) ua3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = q99Var.S;
                }
                int topOffset = ((q99Var.getLayoutParams().height - ((int) q99Var.getTopOffset())) - q99Var.getPaddingTop()) - q99Var.getPaddingBottom();
                view.setLayoutParams(new ad9(topOffset - ol.M(12.0f), topOffset));
                return new od9(view);
        }
    }

    @Override
    public final void y(od9 od9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((q99) this.e).d;
                int i = od9Var.f;
                if ((i == 0 || i == 3) && (b = od9Var.b()) >= 0 && b < arrayList.size()) {
                    ((o99) od9Var.a).f(((h99) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

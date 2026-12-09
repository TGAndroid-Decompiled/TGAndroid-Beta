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
public final class eb3 extends oa {
    public final byte d;
    public final Object e;

    public eb3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        switch (this.d) {
            case 0:
                bb3 bb3Var = (bb3) ((gb3) this.e).l3.get(ig9Var.b());
                int i = bb3Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && bb3Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = ig9Var.f;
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
                return ((gb3) obj).l3.size();
            case 1:
                return ((je6) obj).s.size();
            default:
                return ((nc9) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((bb3) ((gb3) obj).l3.get(i)).a;
            case 1:
                ArrayList arrayList = ((je6) obj).s;
                if (i >= 0 && i < arrayList.size()) {
                    return ((de6) arrayList.get(i)).a;
                }
                return 2;
            default:
                return ((ec9) ((nc9) obj).d.get(i)).a;
        }
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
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
                gb3 gb3Var = (gb3) obj;
                ArrayList arrayList = gb3Var.l3;
                int b2 = ig9Var.b();
                View view = ig9Var.a;
                bb3 bb3Var = (bb3) arrayList.get(b2);
                int i3 = ig9Var.f;
                if (i3 == 0) {
                    i71 i71Var = (i71) view;
                    if (gb3Var.p3 != null) {
                        i71Var.e(gb3Var.s3, gb3Var.g3, gb3Var.q3);
                    }
                    gb3Var.g3 = false;
                    return;
                } else if (i3 == 1) {
                    ((ib3) view).a.setText(bb3Var.f);
                    return;
                } else if (i3 == 2) {
                    za3 za3Var = (za3) view;
                    int i4 = bb3Var.d;
                    int i5 = bb3Var.e;
                    int i6 = bb3Var.c;
                    CharSequence charSequence = bb3Var.f;
                    String str = bb3Var.g;
                    int i7 = i + 1;
                    if (i7 < b() && ((bb3) arrayList.get(i7)).a == i3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ImageView imageView = za3Var.a;
                    if (i6 == 0) {
                        imageView.setVisibility(8);
                    } else {
                        imageView.setVisibility(0);
                        boolean o = nwb.I.o();
                        mb7 mb7Var = new mb7((byte) 1);
                        mb7Var.b(i4, i5);
                        mb7Var.b = o;
                        imageView.setBackground(mb7Var);
                        imageView.setImageResource(i6);
                    }
                    za3Var.b.setText(charSequence);
                    za3Var.d.setText(str);
                    za3Var.e = z;
                    za3Var.setWillNotDraw(!z);
                    int i8 = bb3Var.h;
                    if (i8 >= 0) {
                        fb3[] fb3VarArr = gb3Var.p3;
                        if (i8 >= fb3VarArr.length || fb3VarArr[i8].c > 0) {
                            bool = Boolean.valueOf(gb3Var.r3[i8]);
                        }
                    }
                    ImageView imageView2 = za3Var.c;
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
                    animate.rotation(f).setDuration(360L).setInterpolator(t63.h).start();
                    return;
                } else if (i3 == 3) {
                    ((wtb) view).setText(bb3Var.f);
                    return;
                } else if (i3 == 4) {
                    ((zk5) view).setText(bb3Var.f);
                    return;
                } else if (i3 == 5) {
                    ((gtb) view).k(bb3Var.f.toString(), false);
                    return;
                } else if (i3 == 6) {
                    ((hb3) view).setTop(true);
                    return;
                } else {
                    return;
                }
            case 1:
                ArrayList arrayList2 = ((je6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    de6 de6Var = (de6) arrayList2.get(i);
                    int i9 = ig9Var.f;
                    View view2 = ig9Var.a;
                    if (i9 == 0) {
                        ((zk5) view2).setText(de6Var.c);
                        return;
                    } else if (i9 == 1) {
                        ((he6) view2).a();
                        return;
                    } else if (i9 == 2) {
                        wtb wtbVar = (wtb) view2;
                        String str2 = de6Var.c;
                        if (TextUtils.isEmpty(str2)) {
                            wtbVar.setFixedSize(12);
                        } else {
                            wtbVar.setFixedSize(0);
                        }
                        wtbVar.setText(str2);
                        wtbVar.setContentDescription(str2);
                        wtbVar.setBackground(null);
                        return;
                    } else if (i9 != 3 && i9 != 4) {
                        if (i9 == 5) {
                            gtb gtbVar = (gtb) view2;
                            if (de6Var.f) {
                                gtbVar.l(de6Var.c, xi7.e1().getBoolean("view_animations", true), false);
                                return;
                            }
                            return;
                        }
                        return;
                    } else {
                        int i10 = i + 1;
                        if (i10 < arrayList2.size() && ((de6) arrayList2.get(i10)).a != 2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ie6 ie6Var = (ie6) view2;
                        Switch r2 = ie6Var.f;
                        ImageView imageView3 = ie6Var.e;
                        io ioVar = ie6Var.d;
                        ImageView imageView4 = ie6Var.a;
                        ac acVar = ie6Var.c;
                        int i11 = de6Var.a;
                        String str3 = de6Var.c;
                        int i12 = de6Var.e;
                        mi2 mi2Var = ie6Var.h;
                        if (i11 == 3) {
                            mi2Var.setVisibility(8);
                            imageView4.setVisibility(0);
                            imageView4.setImageResource(de6Var.d);
                            acVar.setText(str3);
                            if (Integer.bitCount(i12) > 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            ie6Var.w = z3;
                            if (z3) {
                                ie6Var.c(de6Var, false);
                                ioVar.setVisibility(0);
                                imageView3.setVisibility(0);
                            } else {
                                ioVar.setVisibility(8);
                                imageView3.setVisibility(8);
                            }
                            acVar.setTranslationX(0.0f);
                            r2.setVisibility(0);
                            r2.c(be6.e(i12), false);
                            if (Integer.bitCount(i12) > 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            ie6Var.r = z4;
                        } else {
                            mi2Var.setVisibility(0);
                            mi2Var.a(be6.e(i12), false);
                            imageView4.setVisibility(8);
                            r2.setVisibility(8);
                            ioVar.setVisibility(8);
                            imageView3.setVisibility(8);
                            acVar.setText(str3);
                            float M = bm.M(41.0f);
                            if (kh6.a0) {
                                f2 = -2.2f;
                            } else {
                                f2 = 1.0f;
                            }
                            acVar.setTranslationX(M * f2);
                            ie6Var.w = false;
                            ie6Var.r = false;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ie6Var.b.getLayoutParams();
                        if (de6Var.a == 3) {
                            if (kh6.a0) {
                                i2 = 64;
                            } else {
                                i2 = 75;
                            }
                            f3 = i2 + 4;
                        } else {
                            f3 = 8.0f;
                        }
                        marginLayoutParams.rightMargin = bm.M(f3);
                        ie6Var.n = z2;
                        if (z2 || ie6Var.r) {
                            z5 = false;
                        }
                        ie6Var.setWillNotDraw(z5);
                        ie6Var.b(be6.f(), false);
                        return;
                    }
                }
                return;
            default:
                int i13 = ig9Var.f;
                if (i13 == 0 || i13 == 3) {
                    lc9 lc9Var = (lc9) ig9Var.a;
                    lc9Var.setScaleX(1.0f);
                    lc9Var.setScaleY(1.0f);
                    lc9Var.d(i, ((ec9) ((nc9) obj).d.get(i)).c);
                    return;
                }
                return;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        gtb gtbVar;
        View view;
        byte b = this.d;
        Object obj = this.e;
        View view2 = null;
        switch (b) {
            case 0:
                gb3 gb3Var = (gb3) obj;
                iwb iwbVar = gb3Var.o2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            gtbVar = new za3(gb3Var.x3, gb3Var.getContext());
                                        } else {
                                            View q82Var = new q82(gb3Var.getContext(), (byte) 6);
                                            int i2 = nwb.d6;
                                            int i3 = gb3.y3;
                                            lxb.h(i2, gb3Var.o2, q82Var);
                                            gtbVar = q82Var;
                                        }
                                    } else {
                                        ?? view3 = new View(gb3Var.getContext());
                                        view3.a = new Path();
                                        Paint paint = new Paint(1);
                                        view3.b = paint;
                                        view3.c = true;
                                        paint.setShadowLayer(bm.M(1.0f), 0.0f, bm.M(-0.66f), 251658240);
                                        paint.setColor(nwb.x0(null, nwb.d6, false));
                                        gtbVar = view3;
                                    }
                                } else {
                                    gtb gtbVar2 = new gtb(gb3Var.getContext());
                                    lxb.W(gtbVar2.getTextView(), nwb.p7, iwbVar);
                                    lxb.h(nwb.d6, iwbVar, gtbVar2);
                                    gtbVar = gtbVar2;
                                }
                            } else {
                                View zk5Var = new zk5(gb3Var.getContext());
                                lxb.h(nwb.d6, iwbVar, zk5Var);
                                gtbVar = zk5Var;
                            }
                        } else {
                            gtbVar = new wtb(gb3Var.getContext());
                        }
                    } else {
                        Context context = gb3Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        lxb.X(textView, nwb.y6, null);
                        frameLayout.addView(textView, k1f.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        gtbVar = frameLayout;
                    }
                } else {
                    Context context2 = gb3Var.getContext();
                    int[] iArr = jb3.s;
                    db3 db3Var = new db3(this, context2, iArr.length, iArr, jb3.w);
                    gb3Var.w3 = db3Var;
                    db3Var.setInterceptTouch(false);
                    View view4 = gb3Var.w3;
                    view4.setTag(-33024);
                    gtbVar = view4;
                }
                return new ig9(gtbVar);
            case 1:
                je6 je6Var = (je6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view2 = new zk5(context3);
                } else if (i == 1) {
                    view2 = new he6(je6Var, context3);
                } else if (i == 2) {
                    view2 = new wtb(context3);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view2 = new gtb(23, null, context3, false, true);
                    }
                } else {
                    view2 = new ie6(je6Var, context3);
                }
                return new ig9(view2);
            default:
                nc9 nc9Var = (nc9) obj;
                if (i != 1) {
                    if (i != 2) {
                        view = new lc9(nc9Var, nc9Var.getContext());
                    } else {
                        nc9Var.T = new pu(nc9Var, nc9Var.getContext());
                        r73 r73Var = new r73(nc9Var, nc9Var.getContext());
                        nc9Var.w0 = r73Var;
                        r73Var.setImageResource(2131232335);
                        nc9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = nc9Var.N0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            lxb.s(nc9Var.w0, nwb.h5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            nc9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        r73 r73Var2 = nc9Var.w0;
                        int M = bm.M(28.0f);
                        int i4 = nwb.i6;
                        lxb.R(r73Var2, nwb.h0(M, 0, vo2.o(nwb.x0(null, i4, false), 40)), null, lxb.g(i4, 40), null);
                        nc9Var.w0.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
                        nc9Var.w0.setContentDescription(kh6.M0(2131754879, null));
                        nc9Var.T.addView(nc9Var.w0, k1f.e(30, 30, 17));
                        nc9Var.w0.setOnClickListener(new View.OnClickListener(this) {
                            public final eb3 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view5) {
                                byte b3 = r2;
                                eb3 eb3Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view5.getLocationOnScreen(new int[2]);
                                        view5.getMeasuredWidth();
                                        view5.getMeasuredHeight();
                                        new ys8(((nc9) eb3Var.e).u0, 4, true).show();
                                        return;
                                    default:
                                        ((nc9) eb3Var.e).o();
                                        return;
                                }
                            }
                        });
                        view = nc9Var.T;
                    }
                } else {
                    nc9Var.S = new FrameLayout(nc9Var.getContext());
                    dt8 dt8Var = new dt8(0, null, nc9Var.getContext());
                    nc9Var.v0 = dt8Var;
                    int x0 = nwb.x0(null, nwb.F8, false);
                    int i5 = nwb.h5;
                    dt8Var.setColor(vo2.f(0.7f, x0, nwb.x0(null, i5, false)));
                    lxb.s(nc9Var.v0, i5, null, PorterDuff.Mode.MULTIPLY);
                    nc9Var.v0.setScaleX(0.0f);
                    nc9Var.v0.setScaleY(0.0f);
                    nc9Var.v0.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                    nc9Var.S.addView(nc9Var.v0, k1f.e(26, 26, 17));
                    nc9Var.v0.setOnClickListener(new View.OnClickListener(this) {
                        public final eb3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view5) {
                            byte b3 = r2;
                            eb3 eb3Var = this.b;
                            switch (b3) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new ys8(((nc9) eb3Var.e).u0, 4, true).show();
                                    return;
                                default:
                                    ((nc9) eb3Var.e).o();
                                    return;
                            }
                        }
                    });
                    view = nc9Var.S;
                }
                int topOffset = ((nc9Var.getLayoutParams().height - ((int) nc9Var.getTopOffset())) - nc9Var.getPaddingTop()) - nc9Var.getPaddingBottom();
                view.setLayoutParams(new uf9(topOffset - bm.M(12.0f), topOffset));
                return new ig9(view);
        }
    }

    @Override
    public final void y(ig9 ig9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((nc9) this.e).d;
                int i = ig9Var.f;
                if ((i == 0 || i == 3) && (b = ig9Var.b()) >= 0 && b < arrayList.size()) {
                    ((lc9) ig9Var.a).f(((ec9) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

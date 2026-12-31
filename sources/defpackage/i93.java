package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class i93 extends oa {
    public final byte d;
    public final Object e;

    public i93(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                f93 f93Var = (f93) ((k93) obj).n3.get(rc9Var.b());
                int i = f93Var.a;
                if (i == 5) {
                    return true;
                }
                if (i == 2 && f93Var.h != -1) {
                    return true;
                }
                return false;
            case 1:
                int i2 = rc9Var.f;
                if (i2 != 2 && i2 != 0) {
                    return true;
                }
                return false;
            case 2:
                return ((yp0) ((zp0) obj).g0.get(rc9Var.b())).b;
            case 3:
                int i3 = rc9Var.f;
                if (i3 == 1 || i3 == 2 || i3 == 4) {
                    return true;
                }
                return false;
            case 4:
                int i4 = rc9Var.f;
                if (i4 == 8 || i4 == 7) {
                    return true;
                }
                return false;
            case 5:
                int i5 = rc9Var.f;
                if (i5 == 4 || i5 == 3 || i5 == 5) {
                    return true;
                }
                return false;
            case 6:
                return false;
            case 7:
                int i6 = rc9Var.f;
                if (i6 == 1 || i6 == 2 || i6 == 4 || i6 == 6) {
                    return true;
                }
                return false;
            case 8:
                int i7 = rc9Var.f;
                if (i7 == 0 || i7 == 3) {
                    return true;
                }
                return false;
            default:
                int i8 = rc9Var.f;
                if (i8 == 1 || i8 == 2 || i8 == 4) {
                    return true;
                }
                return false;
        }
    }

    public final vb9 F() {
        return ((ph4) this.e).m1.getAdapter();
    }

    @Override
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((k93) obj).n3.size();
            case 1:
                return ((pt) obj).h.size();
            case 2:
                return ((zp0) obj).g0.size();
            case 3:
                return ((k71) obj).c.size();
            case 4:
                return ((ph4) obj).Y1.size();
            case 5:
                return ((ac6) obj).s.size();
            case 6:
                return ((c99) obj).d.size();
            case 7:
                return ((SaveToGallerySettingsActivity) obj).s.size();
            case 8:
                return ((l6f) obj).b.size() + 1;
            default:
                return ((o6f) obj).d.size();
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((f93) ((k93) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((pt) obj).h;
                if (i >= 0 && i < arrayList.size()) {
                    return ((ot) arrayList.get(i)).a;
                }
                return 0;
            case 2:
                return ((yp0) ((zp0) obj).g0.get(i)).a;
            case 3:
                return ((j71) ((k71) obj).c.get(i)).a;
            case 4:
                return ((th4) ((ph4) obj).Y1.get(i)).a;
            case 5:
                ArrayList arrayList2 = ((ac6) obj).s;
                if (i < 0 || i >= arrayList2.size()) {
                    return 2;
                }
                return ((ub6) arrayList2.get(i)).a;
            case 6:
                return ((t89) ((c99) obj).d.get(i)).a;
            case 7:
                return ((fx9) ((SaveToGallerySettingsActivity) obj).s.get(i)).a;
            case 8:
                if (i == b() - 1) {
                    return 2;
                }
                return ((g6f) ((l6f) obj).b.get(i)).a;
            default:
                return ((n6f) ((o6f) obj).d.get(i)).a;
        }
    }

    @Override
    public final void f() {
        switch (this.d) {
            case 4:
                F().f();
                return;
            case 8:
                ((l6f) this.e).c = b();
                super.f();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void g(int i) {
        switch (this.d) {
            case 4:
                F().g(i + 1);
                return;
            default:
                super.g(i);
                return;
        }
    }

    @Override
    public final void j(int i, int i2) {
        switch (this.d) {
            case 4:
                F().j(i + 1, i2);
                return;
            default:
                super.j(i, i2);
                return;
        }
    }

    @Override
    public final void m(int i, int i2) {
        switch (this.d) {
            case 4:
                F().m(i + 1, i2);
                return;
            default:
                super.m(i, i2);
                return;
        }
    }

    @Override
    public final void n(int i, int i2, Object obj) {
        switch (this.d) {
            case 4:
                F().n(i + 1, i2, obj);
                return;
            default:
                super.n(i, i2, obj);
                return;
        }
    }

    @Override
    public final void p(int i, int i2) {
        switch (this.d) {
            case 4:
                F().p(i + 1, i2);
                return;
            default:
                super.p(i, i2);
                return;
        }
    }

    @Override
    public final void q(int i, int i2) {
        switch (this.d) {
            case 4:
                F().q(i + 1, i2);
                return;
            default:
                super.q(i, i2);
                return;
        }
    }

    @Override
    public final void t(defpackage.rc9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i93.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        rre rreVar;
        View hseVar;
        c6 c6Var;
        wue wueVar;
        int i2;
        wue wueVar2;
        View view;
        View hseVar2;
        View view2;
        float f;
        TLObject O0;
        iga igaVar;
        boolean z;
        int i3;
        int i4;
        int i5;
        rre rreVar2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                wue wueVar3 = k93Var.r2;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            rreVar = new d93(k93Var.z3, k93Var.getContext());
                                        } else {
                                            View b72Var = new b72(k93Var.getContext(), (byte) 6);
                                            int i6 = ave.X5;
                                            int i7 = k93.A3;
                                            bwe.h(i6, k93Var.r2, b72Var);
                                            rreVar = b72Var;
                                        }
                                    } else {
                                        ?? view4 = new View(k93Var.getContext());
                                        view4.a = new Path();
                                        Paint paint = new Paint(1);
                                        view4.b = paint;
                                        view4.c = true;
                                        paint.setShadowLayer(pm.M(1.0f), 0.0f, pm.M(-0.66f), 251658240);
                                        paint.setColor(ave.v0(null, ave.X5, false));
                                        rreVar = view4;
                                    }
                                } else {
                                    rre rreVar3 = new rre(k93Var.getContext());
                                    bwe.W(rreVar3.getTextView(), ave.j7, wueVar3);
                                    bwe.h(ave.X5, wueVar3, rreVar3);
                                    rreVar = rreVar3;
                                }
                            } else {
                                View xi5Var = new xi5(k93Var.getContext());
                                bwe.h(ave.X5, wueVar3, xi5Var);
                                rreVar = xi5Var;
                            }
                        } else {
                            rreVar = new hse(k93Var.getContext());
                        }
                    } else {
                        Context context = k93Var.getContext();
                        ?? frameLayout = new FrameLayout(context);
                        TextView textView = new TextView(context);
                        frameLayout.a = textView;
                        textView.setGravity(17);
                        textView.setTextSize(1, 13.0f);
                        bwe.X(textView, ave.s6, null);
                        frameLayout.addView(textView, g2i.d(-1, -2.0f, 119, 24.0f, 0.0f, 24.0f, 14.0f));
                        frameLayout.setTag(-33024);
                        rreVar = frameLayout;
                    }
                } else {
                    Context context2 = k93Var.getContext();
                    int[] iArr = n93.s;
                    h93 h93Var = new h93(this, context2, iArr.length, iArr, n93.w);
                    k93Var.y3 = h93Var;
                    h93Var.setInterceptTouch(false);
                    View view5 = k93Var.y3;
                    view5.setTag(-33024);
                    rreVar = view5;
                }
                return new rc9(rreVar);
            case 1:
                pt ptVar = (pt) obj;
                if (i == 0) {
                    hseVar = new xi5(ptVar.getParentActivity());
                } else if (i == 1) {
                    hseVar = new vre(ptVar.getParentActivity());
                } else {
                    hseVar = new hse(ptVar.getParentActivity());
                }
                return new rc9(hseVar);
            case 2:
                zp0 zp0Var = (zp0) obj;
                switch (i) {
                    case 0:
                        c6Var = new o4b(zp0Var.getParentActivity(), 2);
                        break;
                    case 1:
                    case 16:
                        nl1 nl1Var = new nl1(zp0Var.getParentActivity(), null);
                        nl1Var.setPadding(nl1Var.getPaddingLeft(), pm.M(16.0f), nl1Var.getRight(), pm.M(16.0f));
                        c6Var = nl1Var;
                        break;
                    case 2:
                        c6Var = new iga(viewGroup.getContext(), 0, 0);
                        break;
                    case 3:
                        w86 w86Var = new w86(zp0Var.getParentActivity(), zp0Var, null, false, false);
                        w86Var.d.setVisibility(8);
                        w86Var.a.setGravity(17);
                        w86Var.h.setVisibility(8);
                        w86Var.w.setVisibility(8);
                        w86Var.setPadding(pm.M(11.0f), 0, pm.M(11.0f), pm.M(24.0f));
                        c6Var = w86Var;
                        break;
                    case 4:
                    default:
                        scg.a();
                        return null;
                    case 5:
                        c6Var = new e25(zp0Var.getParentActivity());
                        break;
                    case 6:
                        Context context3 = viewGroup.getContext();
                        wueVar = ((e) zp0Var).resourceProvider;
                        c6Var = new hse(20, wueVar, context3);
                        break;
                    case 7:
                        c6Var = new gm4(zp0Var.getParentActivity(), 8, (byte) 0);
                        break;
                    case 8:
                        c6 c6Var2 = new c6(zp0Var.getParentActivity(), (byte) 2);
                        TextView textView2 = new TextView(zp0Var.getParentActivity());
                        if (gd2.V(zp0Var.m0)) {
                            i2 = 2131747770;
                        } else {
                            i2 = 2131747771;
                        }
                        of4.v(14.0f, i2, 1, textView2, null);
                        bwe.X(textView2, ave.s6, null);
                        textView2.setGravity(17);
                        c6Var2.addView(textView2, g2i.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                        c6Var = c6Var2;
                        break;
                    case 9:
                        up0 up0Var = new up0(zp0Var.getParentActivity(), null, (byte) 0);
                        up0Var.a(ave.p6, ave.o6);
                        c6Var = up0Var;
                        break;
                    case 10:
                        rre rreVar4 = new rre(zp0Var.getParentActivity());
                        rreVar4.o(2131232187, rf6.a0(null, null, 2131753467, new Object[0]), false);
                        rreVar4.s = 64;
                        int i8 = ave.k6;
                        rreVar4.g(i8, i8);
                        c6Var = rreVar4;
                        break;
                    case 11:
                        c6Var = new g25(zp0Var.getParentActivity());
                        break;
                    case 12:
                        nl1 nl1Var2 = new nl1(zp0Var.getParentActivity(), null);
                        nl1Var2.setPadding(nl1Var2.getPaddingLeft(), pm.M(16.0f), nl1Var2.getRight(), pm.M(8.0f));
                        c6Var = nl1Var2;
                        break;
                    case 13:
                        Activity parentActivity = zp0Var.getParentActivity();
                        wueVar2 = ((e) zp0Var).resourceProvider;
                        ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, wueVar2);
                        zp0Var.Z = scrollSlidingTextTabStrip;
                        int i9 = ave.oi;
                        int i10 = ave.ni;
                        scrollSlidingTextTabStrip.P = i9;
                        scrollSlidingTextTabStrip.Q = i10;
                        scrollSlidingTextTabStrip.updateColors();
                        zp0Var.Z.setCompactPills(true);
                        o2a o2aVar = new o2a(this, zp0Var.getParentActivity());
                        zp0Var.Z.setDelegate(new tq9(this, (byte) 11));
                        o2aVar.addView(zp0Var.Z, g2i.c(48.0f, -2));
                        c6Var = o2aVar;
                        break;
                    case 14:
                        c6Var = zp0Var.v0(zp0Var.getParentActivity());
                        break;
                    case 15:
                        wb wbVar = new wb((byte) 2, zp0Var.getParentActivity(), this);
                        wbVar.setTag(-33024);
                        c6Var = wbVar;
                        break;
                }
                return zo6.j(c6Var, c6Var, -1, -2);
            case 3:
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                rre rreVar5 = new rre(viewGroup.getContext());
                                rreVar5.k(rf6.M0(2131747447, null), false);
                                rreVar5.g(-1, ave.j7);
                                bwe.h(ave.X5, null, rreVar5);
                                view = rreVar5;
                            }
                        } else {
                            view = new iga(viewGroup.getContext(), (dd8) null);
                        }
                    } else {
                        whf whfVar = new whf(4, 0, null, viewGroup.getContext(), false, false);
                        bwe.h(ave.X5, null, whfVar);
                        view3 = whfVar;
                    }
                    return zo6.j(view3, view3, -1, -2);
                }
                rre rreVar6 = new rre(viewGroup.getContext());
                rreVar6.o(2131232114, rf6.M0(2131747455, null), true);
                rreVar6.g(ave.p6, ave.o6);
                bwe.h(ave.X5, null, rreVar6);
                view = rreVar6;
                view3 = view;
                return zo6.j(view3, view3, -1, -2);
            case 4:
                ph4 ph4Var = (ph4) obj;
                if (i == 8) {
                    hseVar2 = new mh4(ph4Var.getContext());
                    bwe.h(ave.b5, null, hseVar2);
                } else if (i == 7) {
                    hseVar2 = new oh4(this, ph4Var.getContext(), ph4Var.a, ph4Var.S1.a);
                    bwe.h(ave.b5, null, hseVar2);
                } else if (i != 6 && i != 3) {
                    hseVar2 = new ke(ph4Var, ph4Var.getContext());
                } else {
                    hseVar2 = new hse(ph4Var.getContext());
                    bwe.h(ave.U6, null, hseVar2);
                }
                return new rc9(hseVar2);
            case 5:
                ac6 ac6Var = (ac6) obj;
                Context context4 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new xi5(context4);
                } else if (i == 1) {
                    view3 = new yb6(ac6Var, context4);
                } else if (i == 2) {
                    view3 = new hse(context4);
                } else if (i != 3 && i != 4) {
                    if (i == 5) {
                        view3 = new rre(23, null, context4, false, true);
                    }
                } else {
                    view3 = new zb6(ac6Var, context4);
                }
                return new rc9(view3);
            case 6:
                c99 c99Var = (c99) obj;
                if (i != 1) {
                    if (i != 2) {
                        view2 = new a99(c99Var, c99Var.getContext());
                    } else {
                        c99Var.W = new o2a(c99Var, c99Var.getContext());
                        q53 q53Var = new q53(c99Var, c99Var.getContext());
                        c99Var.z0 = q53Var;
                        q53Var.setImageResource(2131232340);
                        c99Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        byte b2 = c99Var.Q0;
                        if (b2 != 1 && b2 != 2 && b2 != 4) {
                            bwe.s(c99Var.z0, ave.b5, null, PorterDuff.Mode.MULTIPLY);
                        } else {
                            c99Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                        }
                        q53 q53Var2 = c99Var.z0;
                        int M = pm.M(28.0f);
                        int i11 = ave.c6;
                        bwe.R(q53Var2, ave.g0(M, 0, en2.p(ave.v0(null, i11, false), 40)), null, bwe.g(i11, 40), null);
                        c99Var.z0.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
                        c99Var.z0.setContentDescription(rf6.M0(2131754879, null));
                        c99Var.W.addView(c99Var.z0, g2i.e(30, 30, 17));
                        c99Var.z0.setOnClickListener(new View.OnClickListener(this) {
                            public final i93 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view6) {
                                byte b3 = r2;
                                i93 i93Var = this.b;
                                switch (b3) {
                                    case 0:
                                        view6.getLocationOnScreen(new int[2]);
                                        view6.getMeasuredWidth();
                                        view6.getMeasuredHeight();
                                        new gq8(((c99) i93Var.e).x0, 4, true).show();
                                        return;
                                    default:
                                        ((c99) i93Var.e).o();
                                        return;
                                }
                            }
                        });
                        view2 = c99Var.W;
                    }
                } else {
                    c99Var.V = new FrameLayout(c99Var.getContext());
                    lq8 lq8Var = new lq8(0, null, c99Var.getContext());
                    c99Var.y0 = lq8Var;
                    int v0 = ave.v0(null, ave.z8, false);
                    int i12 = ave.b5;
                    lq8Var.setColor(en2.f(0.7f, v0, ave.v0(null, i12, false)));
                    bwe.s(c99Var.y0, i12, null, PorterDuff.Mode.MULTIPLY);
                    c99Var.y0.setScaleX(0.0f);
                    c99Var.y0.setScaleY(0.0f);
                    c99Var.y0.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
                    c99Var.V.addView(c99Var.y0, g2i.e(26, 26, 17));
                    c99Var.y0.setOnClickListener(new View.OnClickListener(this) {
                        public final i93 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view6) {
                            byte b3 = r2;
                            i93 i93Var = this.b;
                            switch (b3) {
                                case 0:
                                    view6.getLocationOnScreen(new int[2]);
                                    view6.getMeasuredWidth();
                                    view6.getMeasuredHeight();
                                    new gq8(((c99) i93Var.e).x0, 4, true).show();
                                    return;
                                default:
                                    ((c99) i93Var.e).o();
                                    return;
                            }
                        }
                    });
                    view2 = c99Var.V;
                }
                int topOffset = ((c99Var.getLayoutParams().height - ((int) c99Var.getTopOffset())) - c99Var.getPaddingTop()) - c99Var.getPaddingBottom();
                view2.setLayoutParams(new dc9(topOffset - pm.M(12.0f), topOffset));
                return new rc9(view2);
            case 7:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                switch (i) {
                    case 1:
                        rre rreVar7 = new rre(viewGroup.getContext());
                        rreVar7.o(2131232114, rf6.M0(2131747455, null), true);
                        rreVar7.g(ave.p6, ave.o6);
                        bwe.h(ave.X5, null, rreVar7);
                        igaVar = rreVar7;
                        view3 = igaVar;
                        break;
                    case 2:
                        whf whfVar2 = new whf(4, 0, null, viewGroup.getContext(), false, false);
                        bwe.h(ave.X5, null, whfVar2);
                        view3 = whfVar2;
                        break;
                    case 3:
                        igaVar = new iga(viewGroup.getContext(), (dd8) null);
                        view3 = igaVar;
                        break;
                    case 4:
                        rre rreVar8 = new rre(viewGroup.getContext());
                        rreVar8.k(rf6.M0(2131747447, null), false);
                        rreVar8.g(-1, ave.j7);
                        bwe.h(ave.X5, null, rreVar8);
                        igaVar = rreVar8;
                        view3 = igaVar;
                        break;
                    case 5:
                        xi5 xi5Var2 = new xi5(viewGroup.getContext());
                        bwe.h(ave.X5, null, xi5Var2);
                        igaVar = xi5Var2;
                        view3 = igaVar;
                        break;
                    case 6:
                        vre vreVar = new vre(viewGroup.getContext());
                        bwe.h(ave.X5, null, vreVar);
                        igaVar = vreVar;
                        view3 = igaVar;
                        break;
                    case 7:
                        view3 = new hse(viewGroup.getContext());
                        break;
                    case 8:
                        LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                        linearLayout.setOrientation(1);
                        v2a v2aVar = new v2a(saveToGallerySettingsActivity.getParentActivity());
                        FrameLayout frameLayout2 = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                        gx9 gx9Var = new gx9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        gx9Var.setTextSize(pm.M(13.0f));
                        gx9Var.setText(pm.j0(524288L, true, false));
                        frameLayout2.addView(gx9Var, g2i.e(-2, -2, 83));
                        gx9 gx9Var2 = new gx9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        gx9Var2.setTextSize(pm.M(13.0f));
                        frameLayout2.addView(gx9Var2, g2i.e(-2, -2, 81));
                        gx9 gx9Var3 = new gx9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                        gx9Var3.setTextSize(pm.M(13.0f));
                        long j = 4194304000L;
                        gx9Var3.setText(pm.j0(4194304000L, true, false));
                        frameLayout2.addView(gx9Var3, g2i.e(-2, -2, 85));
                        linearLayout.addView(frameLayout2, g2i.t(-1, 20, 0, 21, 10, 21, 0));
                        linearLayout.addView(v2aVar, g2i.t(-1, 38, 0, 5, 0, 5, 4));
                        long j2 = saveToGallerySettingsActivity.j0().c;
                        if (j2 >= 0 && j2 <= 4194304000L) {
                            j = j2;
                        }
                        v2aVar.setReportChanges(true);
                        v2aVar.setDelegate(new hm2((byte) 17, this, v2aVar, gx9Var, gx9Var2, gx9Var3, false));
                        if (((float) j) > 7.340032E7f) {
                            f = c50.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                        } else {
                            f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                        }
                        v2aVar.setProgress(f);
                        v2aVar.y.n(false, v2aVar.getProgress());
                        bwe.h(ave.X5, null, linearLayout);
                        view3 = linearLayout;
                        break;
                    case 9:
                        vhf vhfVar = new vhf(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                        if (nth.D(saveToGallerySettingsActivity.b)) {
                            O0 = gg7.w1(SaveToGallerySettingsActivity.e0(saveToGallerySettingsActivity)).b2(Long.valueOf(saveToGallerySettingsActivity.b));
                        } else {
                            O0 = gg7.w1(SaveToGallerySettingsActivity.f0(saveToGallerySettingsActivity)).O0(Long.valueOf(-saveToGallerySettingsActivity.b));
                        }
                        vhfVar.a(null, O0);
                        bwe.h(ave.X5, saveToGallerySettingsActivity.getResourceProvider(), vhfVar);
                        igaVar = vhfVar;
                        view3 = igaVar;
                        break;
                    case 10:
                        igaVar = new iga(viewGroup.getContext(), (dd8) null);
                        view3 = igaVar;
                        break;
                }
                return zo6.j(view3, view3, -1, -2);
            case 8:
                l6f l6fVar = (l6f) obj;
                if (i != 0 && i != 3) {
                    if (i == 2) {
                        i91 i91Var = new i91(this, l6fVar.getParentActivity());
                        l6fVar.I0 = i91Var;
                        return new rc9(i91Var);
                    }
                    zm4 zm4Var = new zm4(viewGroup.getContext(), null);
                    zm4Var.setViewType(24);
                    zm4Var.setIsSingleCell(true);
                    zm4Var.x = true;
                    return new rc9(zm4Var);
                }
                j6f j6fVar = new j6f(l6fVar, viewGroup.getContext(), false);
                if (i == 3) {
                    i3 = ((e) l6fVar).currentAccount;
                    boolean x = iif.x(gg7.w1(i3).b2(Long.valueOf(-l6fVar.a)));
                    j6fVar.setForumIcon(xq4.d(uq4.k[0], ""));
                    if (!x) {
                        i4 = 2131753021;
                    } else {
                        i4 = 2131753023;
                    }
                    j6fVar.setTitleOverride(rf6.M0(i4, null));
                    if (!x) {
                        i5 = 2131753022;
                    } else {
                        i5 = 2131753024;
                    }
                    j6fVar.setCustomMessage(rf6.M0(i5, null));
                }
                z = ((e) l6fVar).inPreviewMode;
                j6fVar.n0 = z;
                j6fVar.setArchivedPullAnimation(l6fVar.x);
                return new rc9(j6fVar);
            default:
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                rre rreVar9 = new rre(viewGroup.getContext());
                                rreVar9.k(rf6.M0(2131747447, null), false);
                                rreVar9.g(-1, ave.j7);
                                bwe.h(ave.X5, null, rreVar9);
                                rreVar2 = rreVar9;
                            }
                            return zo6.j(view3, view3, -1, -2);
                        }
                        rreVar2 = new iga(viewGroup.getContext(), (dd8) null);
                    } else {
                        Context context5 = viewGroup.getContext();
                        ?? frameLayout3 = new FrameLayout(context5);
                        wf0 wf0Var = new wf0(context5);
                        frameLayout3.b = wf0Var;
                        frameLayout3.addView(wf0Var, g2i.d(30, 30.0f, 16, 20.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView3 = new TextView(context5);
                        frameLayout3.c = textView3;
                        of4.x(textView3, ave.A6, null, 1, 16.0f);
                        textView3.setMaxLines(1);
                        frameLayout3.addView(textView3, g2i.d(-1, -2.0f, 0, 72.0f, 8.0f, 12.0f, 0.0f));
                        TextView textView4 = new TextView(context5);
                        frameLayout3.d = textView4;
                        bwe.X(textView4, ave.s6, null);
                        textView4.setTextSize(1, 14.0f);
                        frameLayout3.addView(textView4, g2i.d(-1, -2.0f, 0, 72.0f, 32.0f, 12.0f, 0.0f));
                        bwe.h(ave.X5, null, frameLayout3);
                        rreVar2 = frameLayout3;
                    }
                } else {
                    rre rreVar10 = new rre(viewGroup.getContext());
                    rreVar10.o(2131232114, rf6.M0(2131747455, null), true);
                    rreVar10.g(ave.p6, ave.o6);
                    bwe.h(ave.X5, null, rreVar10);
                    rreVar2 = rreVar10;
                }
                view3 = rreVar2;
                return zo6.j(view3, view3, -1, -2);
        }
    }

    @Override
    public final void y(rc9 rc9Var) {
        int b;
        switch (this.d) {
            case 6:
                ArrayList arrayList = ((c99) this.e).d;
                int i = rc9Var.f;
                if ((i == 0 || i == 3) && (b = rc9Var.b()) >= 0 && b < arrayList.size()) {
                    ((a99) rc9Var.a).f(((t89) arrayList.get(b)).c, false);
                    return;
                }
                return;
            default:
                return;
        }
    }
}

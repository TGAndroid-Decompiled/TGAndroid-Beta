package defpackage;

import android.app.Activity;
import android.graphics.drawable.AnimationDrawable;
import android.os.Message;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.mediarouter.app.MediaRouteExpandCollapseButton;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class i6 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public i6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        Message message;
        int i;
        int i2;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener;
        nz6 nz6Var;
        nz6 nz6Var2;
        boolean z;
        int i3;
        nz6 nz6Var3;
        int i4 = -1;
        Message message2 = null;
        t57 t57Var = null;
        message2 = null;
        int i5 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ((i9) this.b).b();
                return;
            case 1:
                de deVar = (de) this.b;
                if (view == deVar.i && (message = deVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                deVar.z.obtainMessage(1, deVar.b).sendToTarget();
                return;
            case 2:
                n91 n91Var = (n91) this.b;
                q91 q91Var = n91Var.y;
                if (n91Var.n != null && q91Var.K) {
                    int i6 = -1;
                    int i7 = -1;
                    while (i5 < n91Var.d) {
                        o91 o91Var = (o91) n91Var.n.get(i5, null);
                        if (o91Var != null) {
                            if (i6 == -1) {
                                i6 = o91Var.h;
                            }
                            i7 = o91Var.h;
                        }
                        i5++;
                    }
                    if (i6 >= 0 && i7 >= 0) {
                        q91Var.T = i6;
                        q91Var.U = i7;
                        q91Var.K0();
                        q91Var.A0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                c41.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                return;
            case 4:
                we2 we2Var = (we2) this.b;
                wu1 wu1Var = we2Var.t1;
                s12 s12Var = new s12(wu1Var.getParentActivity(), wu1Var, false, false, false, wu1Var.getResourceProvider());
                we2Var.Q1 = s12Var;
                s12Var.Y0(rf6.M0(2131752062, null));
                s12 s12Var2 = we2Var.Q1;
                s12Var2.g3 = new tq9(we2Var, (byte) 22);
                s12Var2.X0(1, false);
                we2Var.Q1.u0();
                we2Var.Q1.s1.getClass();
                ChatAttachAlertPhotoLayout.C0();
                we2Var.Q1.show();
                we2Var.R1 = new o2a(we2Var, we2Var.getContext());
                xo xoVar = new xo(we2Var.getContext(), true, true, true);
                we2Var.S1 = xoVar;
                xoVar.setTextSize(pm.M(14.0f));
                we2Var.S1.setText(rf6.M0(2131745060, null));
                we2Var.S1.setGravity(17);
                xo xoVar2 = we2Var.S1;
                int i8 = ave.xi;
                bwe.U(xoVar2, i8, we2Var.K0);
                we2Var.R1.addView(we2Var.S1, g2i.e(-1, -2, 17));
                o2a o2aVar = we2Var.R1;
                int M = pm.M(0.0f);
                int i9 = ave.X5;
                int u0 = ave.u0(i9, we2Var.K0);
                int p = en2.p(ave.u0(i8, we2Var.K0), 76);
                bwe.R(o2aVar, ave.h0(M, M, M, M, u0, p, p), bwe.M(i9), bwe.g(i8, 76), we2Var.K0);
                we2Var.R1.setOnClickListener(new le2(we2Var, (byte) 0));
                we2Var.Q1.B2.addView(we2Var.R1, g2i.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                z24 z24Var = (z24) this.b;
                w34 w34Var = z24Var.J;
                jt2 jt2Var = new jt2(w34Var.getContext(), (wue) null);
                LinearLayout linearLayout = new LinearLayout(w34Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
                ImageView imageView = new ImageView(w34Var.getContext());
                imageView.setImageResource(2131232768);
                linearLayout.addView(imageView, g2i.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(w34Var.getContext());
                of4.v(15.0f, 2131751087, 1, textView, null);
                bwe.X(textView, ave.h5, w34Var.d2);
                int i10 = 3;
                if (rf6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(pm.o());
                linearLayout.addView(textView, g2i.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(w34Var.getContext());
                textView2.setText(pm.X2(rf6.M0(2131751086, null)));
                textView2.setTextSize(1, 15.0f);
                bwe.X(textView2, ave.d5, w34Var.d2);
                if (rf6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, g2i.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(w34Var.getContext());
                Object obj = z24Var.x;
                if (obj == null) {
                    obj = w34Var.a1;
                }
                textView3.setText(rf6.a0("EmojiSuggestionsUrl", null, 2131751085, obj));
                textView3.setTextSize(1, 15.0f);
                bwe.X(textView3, ave.e5, w34Var.d2);
                if (rf6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, g2i.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new uw1(this, zArr, jt2Var, (byte) 1));
                ((sy0) jt2Var.b).Q = linearLayout;
                jt2Var.u();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((qo4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                sg5 sg5Var = (sg5) view;
                boolean z3 = sg5Var.H;
                zw5 zw5Var = (zw5) this.b;
                if (z3) {
                    zw5Var.c2 = null;
                    zw5Var.Y1.l(sg5Var.getUid());
                    zw5Var.N1.b(sg5Var);
                    zw5Var.J0(true);
                    pm.a4(zw5Var.m1);
                    return;
                }
                sg5 sg5Var2 = zw5Var.c2;
                if (sg5Var2 != null) {
                    sg5Var2.a();
                }
                zw5Var.c2 = sg5Var;
                sg5Var.b();
                return;
            case 8:
                ArrayList arrayList = new ArrayList();
                arrayList.add(((nb) view.getParent()).getCurrentChannel());
                int i11 = z76.Q2;
                ((z76) ((xc) this.b).d).k1(arrayList);
                return;
            case 9:
                ((w86) this.b).e.callOnClick();
                return;
            case 10:
                ((az6) this.b).dismiss();
                return;
            case 11:
                dz6 dz6Var = (dz6) this.b;
                lz6 lz6Var = dz6Var.y;
                if (lz6Var.Q != null) {
                    lz6Var.L.removeMessages(2);
                }
                lz6Var.Q = dz6Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) lz6Var.R.get(dz6Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                dz6Var.u(z4);
                dz6Var.x.setProgress(i5);
                dz6Var.v.j(i5);
                lz6Var.L.sendEmptyMessageDelayed(2, 500L);
                return;
            case 12:
                ez6 ez6Var = (ez6) this.b;
                zz6 zz6Var = ez6Var.B.x.f;
                xz6 xz6Var = ez6Var.A;
                zz6Var.getClass();
                if (xz6Var != null) {
                    zz6.b();
                    t45 c = zz6.c();
                    if (c.e instanceof oz6) {
                        ej4 b = c.d.b(xz6Var);
                        if (b != null && (nz6Var = (nz6) b.b) != null && nz6Var.e) {
                            ((oz6) c.e).o(Collections.singletonList(xz6Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        ez6Var.w.setVisibility(4);
                        ez6Var.x.setVisibility(0);
                        return;
                    }
                    une.b("There is no currently selected dynamic group route.");
                    return;
                }
                scg.i("route must not be null");
                return;
            case 13:
                iz6 iz6Var = (iz6) this.b;
                boolean v = iz6Var.v(iz6Var.v);
                boolean z5 = !v;
                boolean e = iz6Var.v.e();
                jz6 jz6Var = iz6Var.I;
                if (!v) {
                    zz6 zz6Var2 = jz6Var.x.f;
                    xz6 xz6Var2 = iz6Var.v;
                    zz6Var2.getClass();
                    if (xz6Var2 != null) {
                        zz6.b();
                        t45 c2 = zz6.c();
                        if (c2.e instanceof oz6) {
                            ej4 b2 = c2.d.b(xz6Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(xz6Var2) && b2 != null && (nz6Var3 = (nz6) b2.b) != null && nz6Var3.d) {
                                ((oz6) c2.e).m(xz6Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + xz6Var2);
                            }
                        } else {
                            une.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        scg.i("route must not be null");
                        return;
                    }
                } else {
                    zz6 zz6Var3 = jz6Var.x.f;
                    xz6 xz6Var3 = iz6Var.v;
                    zz6Var3.getClass();
                    if (xz6Var3 != null) {
                        zz6.b();
                        t45 c3 = zz6.c();
                        if (c3.e instanceof oz6) {
                            ej4 b3 = c3.d.b(xz6Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(xz6Var3) && b3 != null && ((nz6Var2 = (nz6) b3.b) == null || nz6Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((oz6) c3.e).n(xz6Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + xz6Var3);
                            }
                        } else {
                            une.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        scg.i("route must not be null");
                        return;
                    }
                }
                iz6Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(jz6Var.x.r.v);
                    for (xz6 xz6Var4 : DesugarCollections.unmodifiableList(iz6Var.v.v)) {
                        if (unmodifiableList.contains(xz6Var4) != z5) {
                            dz6 dz6Var2 = (dz6) jz6Var.x.P.get(xz6Var4.c);
                            if (dz6Var2 instanceof iz6) {
                                ((iz6) dz6Var2).w(z5, true);
                            }
                        }
                    }
                }
                lz6 lz6Var2 = jz6Var.x;
                xz6 xz6Var5 = iz6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(lz6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (xz6Var5.e()) {
                    for (xz6 xz6Var6 : DesugarCollections.unmodifiableList(xz6Var5.v)) {
                        if (unmodifiableList2.contains(xz6Var6) != z5) {
                            if (!v) {
                                i3 = 1;
                            } else {
                                i3 = -1;
                            }
                            max += i3;
                        }
                    }
                } else {
                    if (!v) {
                        i4 = 1;
                    }
                    max += i4;
                }
                if (lz6Var2.m0 && DesugarCollections.unmodifiableList(lz6Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!lz6Var2.m0 || max < 2) ? false : false;
                if (z != z2) {
                    rc9 N = lz6Var2.M.N(0);
                    if (N instanceof fz6) {
                        fz6 fz6Var = (fz6) N;
                        View view2 = fz6Var.a;
                        if (z2) {
                            i5 = fz6Var.A;
                        }
                        jz6Var.D(i5, view2);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) this.b;
                AnimationDrawable animationDrawable = mediaRouteExpandCollapseButton.e;
                AnimationDrawable animationDrawable2 = mediaRouteExpandCollapseButton.d;
                boolean z6 = mediaRouteExpandCollapseButton.n;
                mediaRouteExpandCollapseButton.n = !z6;
                if (!z6) {
                    mediaRouteExpandCollapseButton.setImageDrawable(animationDrawable2);
                    animationDrawable2.start();
                    mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.h);
                } else {
                    mediaRouteExpandCollapseButton.setImageDrawable(animationDrawable);
                    animationDrawable.start();
                    mediaRouteExpandCollapseButton.setContentDescription(mediaRouteExpandCollapseButton.f);
                }
                View.OnClickListener onClickListener = mediaRouteExpandCollapseButton.r;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                    return;
                }
                return;
            case 15:
                d79 d79Var = (d79) ((jb1) this.b).n1;
                if (!d79Var.b() && d79Var.getAnimatedDrawable() != null) {
                    d79Var.getAnimatedDrawable().I(40);
                    d79Var.d();
                    return;
                }
                return;
            case 16:
                if (((oea) this.b).a.getImageReceiver().x() != null && !((oea) this.b).a.getImageReceiver().x().m0) {
                    ((oea) this.b).a.getImageReceiver().x().J(0, false, false);
                    ((oea) this.b).a.getImageReceiver().x().D(false);
                    return;
                }
                return;
            case 17:
                j4h.u((Activity) this.b, rf6.M0(2131744673, null));
                return;
            case 18:
                e4f e4fVar = ((Toolbar) this.b).i0;
                if (e4fVar != null) {
                    t57Var = e4fVar.b;
                }
                if (t57Var != null) {
                    t57Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((l6f) this.b).T0(true);
                return;
        }
    }
}

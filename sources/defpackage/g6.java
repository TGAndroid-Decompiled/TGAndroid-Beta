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
import java.util.Collections;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class g6 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public g6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        Message message;
        int i;
        int i2;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener;
        wx6 wx6Var;
        wx6 wx6Var2;
        boolean z;
        int i3;
        wx6 wx6Var3;
        int i4 = -1;
        Message message2 = null;
        h47 h47Var = null;
        message2 = null;
        int i5 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ((f9) this.b).b();
                return;
            case 1:
                td tdVar = (td) this.b;
                if (view == tdVar.i && (message = tdVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                tdVar.z.obtainMessage(1, tdVar.b).sendToTarget();
                return;
            case 2:
                j91 j91Var = (j91) this.b;
                m91 m91Var = j91Var.y;
                if (j91Var.n != null && m91Var.H) {
                    int i6 = -1;
                    int i7 = -1;
                    while (i5 < j91Var.d) {
                        k91 k91Var = (k91) j91Var.n.get(i5, null);
                        if (k91Var != null) {
                            if (i6 == -1) {
                                i6 = k91Var.h;
                            }
                            i7 = k91Var.h;
                        }
                        i5++;
                    }
                    if (i6 >= 0 && i7 >= 0) {
                        m91Var.Q = i6;
                        m91Var.R = i7;
                        m91Var.C0();
                        m91Var.t0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                v31.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                return;
            case 4:
                uf2 uf2Var = (uf2) this.b;
                zv1 zv1Var = uf2Var.u1;
                o22 o22Var = new o22(zv1Var.getParentActivity(), zv1Var, false, false, false, zv1Var.getResourceProvider());
                uf2Var.R1 = o22Var;
                o22Var.n = true;
                o22Var.w1(nd6.M0(2131752072, null));
                o22 o22Var2 = uf2Var.R1;
                o22Var2.W3 = new nf2(uf2Var);
                o22Var2.u1(1, false);
                uf2Var.R1.a1();
                uf2Var.R1.d2.getClass();
                ChatAttachAlertPhotoLayout.i0();
                uf2Var.R1.show();
                uf2Var.S1 = new su(uf2Var, uf2Var.getContext());
                jo joVar = new jo(uf2Var.getContext(), true, true, true);
                uf2Var.T1 = joVar;
                joVar.setTextSize(hm.L(14.0f));
                uf2Var.T1.setText(nd6.M0(2131745233, null));
                uf2Var.T1.setGravity(17);
                jo joVar2 = uf2Var.T1;
                int i8 = brb.Fi;
                asb.U(joVar2, i8, uf2Var.J0);
                uf2Var.S1.addView(uf2Var.T1, dve.e(-1, -2, 17));
                su suVar = uf2Var.S1;
                int L = hm.L(0.0f);
                int i9 = brb.d6;
                int v0 = brb.v0(i9, uf2Var.J0);
                int p = co2.p(brb.v0(i8, uf2Var.J0), 76);
                asb.R(suVar, brb.i0(L, L, L, L, v0, p, p), asb.M(i9), asb.g(i8, 76), uf2Var.J0);
                uf2Var.S1.setOnClickListener(new ff2(uf2Var, (byte) 0));
                uf2Var.R1.o3.addView(uf2Var.S1, dve.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                t24 t24Var = (t24) this.b;
                t34 t34Var = t24Var.G;
                jcd jcdVar = new jcd(t34Var.getContext(), (wqb) null);
                LinearLayout linearLayout = new LinearLayout(t34Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(hm.L(21.0f), 0, hm.L(21.0f), 0);
                ImageView imageView = new ImageView(t34Var.getContext());
                imageView.setImageResource(2131232753);
                linearLayout.addView(imageView, dve.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(t34Var.getContext());
                te4.u(15.0f, 2131751097, 1, textView, null);
                asb.X(textView, brb.n5, t34Var.a2);
                int i10 = 3;
                if (nd6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(hm.o());
                linearLayout.addView(textView, dve.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(t34Var.getContext());
                textView2.setText(hm.S2(nd6.M0(2131751096, null)));
                textView2.setTextSize(1, 15.0f);
                asb.X(textView2, brb.j5, t34Var.a2);
                if (nd6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, dve.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(t34Var.getContext());
                Object obj = t24Var.x;
                if (obj == null) {
                    obj = t34Var.X0;
                }
                textView3.setText(nd6.a0("EmojiSuggestionsUrl", null, 2131751095, obj));
                textView3.setTextSize(1, 15.0f);
                asb.X(textView3, brb.k5, t34Var.a2);
                if (nd6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, dve.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new q24(this, zArr, jcdVar));
                ((my0) jcdVar.b).O = linearLayout;
                jcdVar.p1();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((mn4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                te5 te5Var = (te5) view;
                boolean z3 = te5Var.E;
                gv5 gv5Var = (gv5) this.b;
                if (z3) {
                    gv5Var.d2 = null;
                    gv5Var.Z1.l(te5Var.getUid());
                    gv5Var.O1.b(te5Var);
                    gv5Var.O0(true);
                    hm.V3(gv5Var.n1);
                    return;
                }
                te5 te5Var2 = gv5Var.d2;
                if (te5Var2 != null) {
                    te5Var2.a();
                }
                gv5Var.d2 = te5Var;
                te5Var.b();
                return;
            case 8:
                ((g76) this.b).e.callOnClick();
                return;
            case 9:
                ((jx6) this.b).dismiss();
                return;
            case 10:
                mx6 mx6Var = (mx6) this.b;
                ux6 ux6Var = mx6Var.y;
                if (ux6Var.N != null) {
                    ux6Var.I.removeMessages(2);
                }
                ux6Var.N = mx6Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) ux6Var.O.get(mx6Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                mx6Var.u(z4);
                mx6Var.x.setProgress(i5);
                mx6Var.v.j(i5);
                ux6Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                nx6 nx6Var = (nx6) this.b;
                iy6 iy6Var = nx6Var.B.x.f;
                gy6 gy6Var = nx6Var.A;
                iy6Var.getClass();
                if (gy6Var != null) {
                    iy6.b();
                    t15 c = iy6.c();
                    if (c.e instanceof xx6) {
                        ci4 b = c.d.b(gy6Var);
                        if (b != null && (wx6Var = (wx6) b.b) != null && wx6Var.e) {
                            ((xx6) c.e).o(Collections.singletonList(gy6Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        nx6Var.w.setVisibility(4);
                        nx6Var.x.setVisibility(0);
                        return;
                    }
                    okb.g("There is no currently selected dynamic group route.");
                    return;
                }
                w3d.j("route must not be null");
                return;
            case 12:
                rx6 rx6Var = (rx6) this.b;
                boolean v = rx6Var.v(rx6Var.v);
                boolean z5 = !v;
                boolean e = rx6Var.v.e();
                sx6 sx6Var = rx6Var.I;
                if (!v) {
                    iy6 iy6Var2 = sx6Var.x.f;
                    gy6 gy6Var2 = rx6Var.v;
                    iy6Var2.getClass();
                    if (gy6Var2 != null) {
                        iy6.b();
                        t15 c2 = iy6.c();
                        if (c2.e instanceof xx6) {
                            ci4 b2 = c2.d.b(gy6Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(gy6Var2) && b2 != null && (wx6Var3 = (wx6) b2.b) != null && wx6Var3.d) {
                                ((xx6) c2.e).m(gy6Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + gy6Var2);
                            }
                        } else {
                            okb.g("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        w3d.j("route must not be null");
                        return;
                    }
                } else {
                    iy6 iy6Var3 = sx6Var.x.f;
                    gy6 gy6Var3 = rx6Var.v;
                    iy6Var3.getClass();
                    if (gy6Var3 != null) {
                        iy6.b();
                        t15 c3 = iy6.c();
                        if (c3.e instanceof xx6) {
                            ci4 b3 = c3.d.b(gy6Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(gy6Var3) && b3 != null && ((wx6Var2 = (wx6) b3.b) == null || wx6Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((xx6) c3.e).n(gy6Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + gy6Var3);
                            }
                        } else {
                            okb.g("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        w3d.j("route must not be null");
                        return;
                    }
                }
                rx6Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(sx6Var.x.r.v);
                    for (gy6 gy6Var4 : DesugarCollections.unmodifiableList(rx6Var.v.v)) {
                        if (unmodifiableList.contains(gy6Var4) != z5) {
                            mx6 mx6Var2 = (mx6) sx6Var.x.M.get(gy6Var4.c);
                            if (mx6Var2 instanceof rx6) {
                                ((rx6) mx6Var2).w(z5, true);
                            }
                        }
                    }
                }
                ux6 ux6Var2 = sx6Var.x;
                gy6 gy6Var5 = rx6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(ux6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (gy6Var5.e()) {
                    for (gy6 gy6Var6 : DesugarCollections.unmodifiableList(gy6Var5.v)) {
                        if (unmodifiableList2.contains(gy6Var6) != z5) {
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
                if (ux6Var2.j0 && DesugarCollections.unmodifiableList(ux6Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!ux6Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    xa9 L2 = ux6Var2.J.L(0);
                    if (L2 instanceof ox6) {
                        ox6 ox6Var = (ox6) L2;
                        View view2 = ox6Var.a;
                        if (z2) {
                            i5 = ox6Var.A;
                        }
                        sx6Var.D(i5, view2);
                        return;
                    }
                    return;
                }
                return;
            case 13:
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
            case 14:
                if (((rda) this.b).a.getImageReceiver().y() != null && !((rda) this.b).a.getImageReceiver().y().l0) {
                    ((rda) this.b).a.getImageReceiver().y().I(0, false, false);
                    ((rda) this.b).a.getImageReceiver().y().C(false);
                    return;
                }
                return;
            case 15:
                m11.u((Activity) this.b, nd6.M0(2131744880, null));
                return;
            case 16:
                f0c f0cVar = ((Toolbar) this.b).f0;
                if (f0cVar != null) {
                    h47Var = f0cVar.b;
                }
                if (h47Var != null) {
                    h47Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((u2c) this.b).L0(true);
                return;
        }
    }
}

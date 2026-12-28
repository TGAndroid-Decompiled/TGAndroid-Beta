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
        d27 d27Var;
        d27 d27Var2;
        boolean z;
        int i3;
        d27 d27Var3;
        int i4 = -1;
        Message message2 = null;
        n87 n87Var = null;
        message2 = null;
        int i5 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ((g9) this.b).b();
                return;
            case 1:
                be beVar = (be) this.b;
                if (view == beVar.i && (message = beVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                beVar.z.obtainMessage(1, beVar.b).sendToTarget();
                return;
            case 2:
                aa1 aa1Var = (aa1) this.b;
                da1 da1Var = aa1Var.y;
                if (aa1Var.n != null && da1Var.K) {
                    int i6 = -1;
                    int i7 = -1;
                    while (i5 < aa1Var.d) {
                        ba1 ba1Var = (ba1) aa1Var.n.get(i5, null);
                        if (ba1Var != null) {
                            if (i6 == -1) {
                                i6 = ba1Var.h;
                            }
                            i7 = ba1Var.h;
                        }
                        i5++;
                    }
                    if (i6 >= 0 && i7 >= 0) {
                        da1Var.T = i6;
                        da1Var.U = i7;
                        da1Var.K0();
                        da1Var.B0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                n41.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                return;
            case 4:
                hg2 hg2Var = (hg2) this.b;
                yv1 yv1Var = hg2Var.t1;
                v22 v22Var = new v22(yv1Var.getParentActivity(), yv1Var, false, false, false, yv1Var.getResourceProvider());
                hg2Var.Q1 = v22Var;
                v22Var.Y0(ki6.M0(2131752062, null));
                v22 v22Var2 = hg2Var.Q1;
                v22Var2.g3 = new i75(hg2Var, (byte) 23);
                v22Var2.X0(1, false);
                hg2Var.Q1.v0();
                hg2Var.Q1.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                hg2Var.Q1.show();
                hg2Var.R1 = new u6a(hg2Var, hg2Var.getContext());
                vo voVar = new vo(hg2Var.getContext(), true, true, true);
                hg2Var.S1 = voVar;
                voVar.setTextSize(nm.M(14.0f));
                hg2Var.S1.setText(ki6.M0(2131745093, null));
                hg2Var.S1.setGravity(17);
                vo voVar2 = hg2Var.S1;
                int i8 = aje.xi;
                cke.U(voVar2, i8, hg2Var.K0);
                hg2Var.R1.addView(hg2Var.S1, nqh.e(-1, -2, 17));
                u6a u6aVar = hg2Var.R1;
                int M = nm.M(0.0f);
                int i9 = aje.X5;
                int u0 = aje.u0(i9, hg2Var.K0);
                int p = ro2.p(aje.u0(i8, hg2Var.K0), 76);
                cke.R(u6aVar, aje.h0(M, M, M, M, u0, p, p), cke.M(i9), cke.g(i8, 76), hg2Var.K0);
                hg2Var.R1.setOnClickListener(new uf2(hg2Var, (byte) 0));
                hg2Var.Q1.B2.addView(hg2Var.R1, nqh.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                u44 u44Var = (u44) this.b;
                t54 t54Var = u44Var.J;
                i75 i75Var = new i75(t54Var.getContext(), (wie) null);
                LinearLayout linearLayout = new LinearLayout(t54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
                ImageView imageView = new ImageView(t54Var.getContext());
                imageView.setImageResource(2131232768);
                linearLayout.addView(imageView, nqh.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(t54Var.getContext());
                rh4.u(15.0f, 2131751087, 1, textView, null);
                cke.X(textView, aje.h5, t54Var.d2);
                int i10 = 3;
                if (ki6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(nm.o());
                linearLayout.addView(textView, nqh.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(t54Var.getContext());
                textView2.setText(nm.X2(ki6.M0(2131751086, null)));
                textView2.setTextSize(1, 15.0f);
                cke.X(textView2, aje.d5, t54Var.d2);
                if (ki6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, nqh.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(t54Var.getContext());
                Object obj = u44Var.x;
                if (obj == null) {
                    obj = t54Var.a1;
                }
                textView3.setText(ki6.a0("EmojiSuggestionsUrl", null, 2131751085, obj));
                textView3.setTextSize(1, 15.0f);
                cke.X(textView3, aje.e5, t54Var.d2);
                if (ki6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, nqh.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new r44(this, zArr, i75Var));
                ((dz0) i75Var.b).Q = linearLayout;
                i75Var.P();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((br4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                pj5 pj5Var = (pj5) view;
                boolean z3 = pj5Var.H;
                k06 k06Var = (k06) this.b;
                if (z3) {
                    k06Var.c2 = null;
                    k06Var.Y1.l(pj5Var.getUid());
                    k06Var.N1.b(pj5Var);
                    k06Var.J0(true);
                    nm.a4(k06Var.m1);
                    return;
                }
                pj5 pj5Var2 = k06Var.c2;
                if (pj5Var2 != null) {
                    pj5Var2.a();
                }
                k06Var.c2 = pj5Var;
                pj5Var.b();
                return;
            case 8:
                ArrayList arrayList = new ArrayList();
                arrayList.add(((lb) view.getParent()).getCurrentChannel());
                int i11 = gb6.Q2;
                ((gb6) ((vc) this.b).d).k1(arrayList);
                return;
            case 9:
                ((fc6) this.b).e.callOnClick();
                return;
            case 10:
                ((q17) this.b).dismiss();
                return;
            case 11:
                t17 t17Var = (t17) this.b;
                b27 b27Var = t17Var.y;
                if (b27Var.Q != null) {
                    b27Var.L.removeMessages(2);
                }
                b27Var.Q = t17Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) b27Var.R.get(t17Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                t17Var.u(z4);
                t17Var.x.setProgress(i5);
                t17Var.v.j(i5);
                b27Var.L.sendEmptyMessageDelayed(2, 500L);
                return;
            case 12:
                u17 u17Var = (u17) this.b;
                q27 q27Var = u17Var.B.x.f;
                o27 o27Var = u17Var.A;
                q27Var.getClass();
                if (o27Var != null) {
                    q27.b();
                    m75 c = q27.c();
                    if (c.e instanceof e27) {
                        mk4 b = c.d.b(o27Var);
                        if (b != null && (d27Var = (d27) b.a) != null && d27Var.e) {
                            ((e27) c.e).o(Collections.singletonList(o27Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        u17Var.w.setVisibility(4);
                        u17Var.x.setVisibility(0);
                        return;
                    }
                    vce.b("There is no currently selected dynamic group route.");
                    return;
                }
                i1g.h("route must not be null");
                return;
            case 13:
                y17 y17Var = (y17) this.b;
                boolean v = y17Var.v(y17Var.v);
                boolean z5 = !v;
                boolean e = y17Var.v.e();
                z17 z17Var = y17Var.I;
                if (!v) {
                    q27 q27Var2 = z17Var.x.f;
                    o27 o27Var2 = y17Var.v;
                    q27Var2.getClass();
                    if (o27Var2 != null) {
                        q27.b();
                        m75 c2 = q27.c();
                        if (c2.e instanceof e27) {
                            mk4 b2 = c2.d.b(o27Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(o27Var2) && b2 != null && (d27Var3 = (d27) b2.a) != null && d27Var3.d) {
                                ((e27) c2.e).m(o27Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + o27Var2);
                            }
                        } else {
                            vce.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        i1g.h("route must not be null");
                        return;
                    }
                } else {
                    q27 q27Var3 = z17Var.x.f;
                    o27 o27Var3 = y17Var.v;
                    q27Var3.getClass();
                    if (o27Var3 != null) {
                        q27.b();
                        m75 c3 = q27.c();
                        if (c3.e instanceof e27) {
                            mk4 b3 = c3.d.b(o27Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(o27Var3) && b3 != null && ((d27Var2 = (d27) b3.a) == null || d27Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((e27) c3.e).n(o27Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + o27Var3);
                            }
                        } else {
                            vce.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        i1g.h("route must not be null");
                        return;
                    }
                }
                y17Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(z17Var.x.r.v);
                    for (o27 o27Var4 : DesugarCollections.unmodifiableList(y17Var.v.v)) {
                        if (unmodifiableList.contains(o27Var4) != z5) {
                            t17 t17Var2 = (t17) z17Var.x.P.get(o27Var4.c);
                            if (t17Var2 instanceof y17) {
                                ((y17) t17Var2).w(z5, true);
                            }
                        }
                    }
                }
                b27 b27Var2 = z17Var.x;
                o27 o27Var5 = y17Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(b27Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (o27Var5.e()) {
                    for (o27 o27Var6 : DesugarCollections.unmodifiableList(o27Var5.v)) {
                        if (unmodifiableList2.contains(o27Var6) != z5) {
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
                if (b27Var2.m0 && DesugarCollections.unmodifiableList(b27Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!b27Var2.m0 || max < 2) ? false : false;
                if (z != z2) {
                    kg9 N = b27Var2.M.N(0);
                    if (N instanceof v17) {
                        v17 v17Var = (v17) N;
                        View view2 = v17Var.a;
                        if (z2) {
                            i5 = v17Var.A;
                        }
                        z17Var.D(i5, view2);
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
                sa9 sa9Var = ((lha) this.b).m1;
                if (!sa9Var.b() && sa9Var.getAnimatedDrawable() != null) {
                    sa9Var.getAnimatedDrawable().I(40);
                    sa9Var.d();
                    return;
                }
                return;
            case 16:
                if (((eja) this.b).a.getImageReceiver().x() != null && !((eja) this.b).a.getImageReceiver().x().m0) {
                    ((eja) this.b).a.getImageReceiver().x().J(0, false, false);
                    ((eja) this.b).a.getImageReceiver().x().D(false);
                    return;
                }
                return;
            case 17:
                e21.u((Activity) this.b, ki6.M0(2131744708, null));
                return;
            case 18:
                hse hseVar = ((Toolbar) this.b).i0;
                if (hseVar != null) {
                    n87Var = hseVar.b;
                }
                if (n87Var != null) {
                    n87Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((uue) this.b).T0(true);
                return;
        }
    }
}

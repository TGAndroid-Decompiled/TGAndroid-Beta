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
        uz6 uz6Var;
        uz6 uz6Var2;
        boolean z;
        int i3;
        uz6 uz6Var3;
        int i4 = -1;
        Message message2 = null;
        g67 g67Var = null;
        message2 = null;
        int i5 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ((f9) this.b).b();
                return;
            case 1:
                ad adVar = (ad) this.b;
                if (view == adVar.i && (message = adVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                adVar.z.obtainMessage(1, adVar.b).sendToTarget();
                return;
            case 2:
                g91 g91Var = (g91) this.b;
                j91 j91Var = g91Var.y;
                if (g91Var.n != null && j91Var.H) {
                    int i6 = -1;
                    int i7 = -1;
                    while (i5 < g91Var.d) {
                        h91 h91Var = (h91) g91Var.n.get(i5, null);
                        if (h91Var != null) {
                            if (i6 == -1) {
                                i6 = h91Var.h;
                            }
                            i7 = h91Var.h;
                        }
                        i5++;
                    }
                    if (i6 >= 0 && i7 >= 0) {
                        j91Var.Q = i6;
                        j91Var.R = i7;
                        j91Var.C0();
                        j91Var.t0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                t31.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                return;
            case 4:
                eg2 eg2Var = (eg2) this.b;
                bw1 bw1Var = eg2Var.q1;
                w22 w22Var = new w22(bw1Var.getParentActivity(), bw1Var, false, false, false, bw1Var.getResourceProvider());
                eg2Var.N1 = w22Var;
                w22Var.Y0(of6.M0(2131752096, null));
                w22 w22Var2 = eg2Var.N1;
                w22Var2.d3 = new xf2(eg2Var);
                w22Var2.X0(1, false);
                eg2Var.N1.v0();
                eg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                eg2Var.N1.show();
                eg2Var.O1 = new eu(eg2Var, eg2Var.getContext());
                un unVar = new un(eg2Var.getContext(), true, true, true);
                eg2Var.P1 = unVar;
                unVar.setTextSize(ol.M(14.0f));
                eg2Var.P1.setText(of6.M0(2131745252, null));
                eg2Var.P1.setGravity(17);
                un unVar2 = eg2Var.P1;
                int i8 = wtb.Fi;
                uub.U(unVar2, i8, eg2Var.H0);
                eg2Var.O1.addView(eg2Var.P1, sye.e(-1, -2, 17));
                eu euVar = eg2Var.O1;
                int M = ol.M(0.0f);
                int i9 = wtb.d6;
                int v0 = wtb.v0(i9, eg2Var.H0);
                int o = lo2.o(wtb.v0(i8, eg2Var.H0), 76);
                uub.R(euVar, wtb.i0(M, M, M, M, v0, o, o), uub.M(i9), uub.g(i8, 76), eg2Var.H0);
                eg2Var.O1.setOnClickListener(new pf2(eg2Var, (byte) 0));
                eg2Var.N1.y2.addView(eg2Var.O1, sye.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                r34 r34Var = (r34) this.b;
                r44 r44Var = r34Var.G;
                rfd rfdVar = new rfd(r44Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(r44Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(ol.M(21.0f), 0, ol.M(21.0f), 0);
                ImageView imageView = new ImageView(r44Var.getContext());
                imageView.setImageResource(2131232756);
                linearLayout.addView(imageView, sye.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(r44Var.getContext());
                ig4.u(15.0f, 2131751121, 1, textView, null);
                uub.X(textView, wtb.n5, r44Var.a2);
                int i10 = 3;
                if (of6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(ol.o());
                linearLayout.addView(textView, sye.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(r44Var.getContext());
                textView2.setText(ol.T2(of6.M0(2131751120, null)));
                textView2.setTextSize(1, 15.0f);
                uub.X(textView2, wtb.j5, r44Var.a2);
                if (of6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, sye.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(r44Var.getContext());
                Object obj = r34Var.x;
                if (obj == null) {
                    obj = r44Var.X0;
                }
                textView3.setText(of6.a0("EmojiSuggestionsUrl", null, 2131751119, obj));
                textView3.setTextSize(1, 15.0f);
                uub.X(textView3, wtb.k5, r44Var.a2);
                if (of6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, sye.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new o34(this, zArr, rfdVar));
                ((ky0) rfdVar.a).N = linearLayout;
                rfdVar.W0();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((bp4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                tg5 tg5Var = (tg5) view;
                boolean z3 = tg5Var.E;
                gx5 gx5Var = (gx5) this.b;
                if (z3) {
                    gx5Var.Z1 = null;
                    gx5Var.V1.l(tg5Var.getUid());
                    gx5Var.K1.b(tg5Var);
                    gx5Var.I0(true);
                    ol.W3(gx5Var.j1);
                    return;
                }
                tg5 tg5Var2 = gx5Var.Z1;
                if (tg5Var2 != null) {
                    tg5Var2.a();
                }
                gx5Var.Z1 = tg5Var;
                tg5Var.b();
                return;
            case 8:
                ((f96) this.b).e.callOnClick();
                return;
            case 9:
                ((hz6) this.b).dismiss();
                return;
            case 10:
                kz6 kz6Var = (kz6) this.b;
                sz6 sz6Var = kz6Var.y;
                if (sz6Var.N != null) {
                    sz6Var.I.removeMessages(2);
                }
                sz6Var.N = kz6Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) sz6Var.O.get(kz6Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                kz6Var.u(z4);
                kz6Var.x.setProgress(i5);
                kz6Var.v.j(i5);
                sz6Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                lz6 lz6Var = (lz6) this.b;
                h07 h07Var = lz6Var.B.x.f;
                f07 f07Var = lz6Var.A;
                h07Var.getClass();
                if (f07Var != null) {
                    h07.b();
                    j35 c = h07.c();
                    if (c.e instanceof vz6) {
                        nz3 b = c.d.b(f07Var);
                        if (b != null && (uz6Var = (uz6) b.b) != null && uz6Var.e) {
                            ((vz6) c.e).o(Collections.singletonList(f07Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        lz6Var.w.setVisibility(4);
                        lz6Var.x.setVisibility(0);
                        return;
                    }
                    jnb.g("There is no currently selected dynamic group route.");
                    return;
                }
                g7d.j("route must not be null");
                return;
            case 12:
                pz6 pz6Var = (pz6) this.b;
                boolean v = pz6Var.v(pz6Var.v);
                boolean z5 = !v;
                boolean e = pz6Var.v.e();
                qz6 qz6Var = pz6Var.I;
                if (!v) {
                    h07 h07Var2 = qz6Var.x.f;
                    f07 f07Var2 = pz6Var.v;
                    h07Var2.getClass();
                    if (f07Var2 != null) {
                        h07.b();
                        j35 c2 = h07.c();
                        if (c2.e instanceof vz6) {
                            nz3 b2 = c2.d.b(f07Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(f07Var2) && b2 != null && (uz6Var3 = (uz6) b2.b) != null && uz6Var3.d) {
                                ((vz6) c2.e).m(f07Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + f07Var2);
                            }
                        } else {
                            jnb.g("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        g7d.j("route must not be null");
                        return;
                    }
                } else {
                    h07 h07Var3 = qz6Var.x.f;
                    f07 f07Var3 = pz6Var.v;
                    h07Var3.getClass();
                    if (f07Var3 != null) {
                        h07.b();
                        j35 c3 = h07.c();
                        if (c3.e instanceof vz6) {
                            nz3 b3 = c3.d.b(f07Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(f07Var3) && b3 != null && ((uz6Var2 = (uz6) b3.b) == null || uz6Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((vz6) c3.e).n(f07Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + f07Var3);
                            }
                        } else {
                            jnb.g("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        g7d.j("route must not be null");
                        return;
                    }
                }
                pz6Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(qz6Var.x.r.v);
                    for (f07 f07Var4 : DesugarCollections.unmodifiableList(pz6Var.v.v)) {
                        if (unmodifiableList.contains(f07Var4) != z5) {
                            kz6 kz6Var2 = (kz6) qz6Var.x.M.get(f07Var4.c);
                            if (kz6Var2 instanceof pz6) {
                                ((pz6) kz6Var2).w(z5, true);
                            }
                        }
                    }
                }
                sz6 sz6Var2 = qz6Var.x;
                f07 f07Var5 = pz6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(sz6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (f07Var5.e()) {
                    for (f07 f07Var6 : DesugarCollections.unmodifiableList(f07Var5.v)) {
                        if (unmodifiableList2.contains(f07Var6) != z5) {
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
                if (sz6Var2.j0 && DesugarCollections.unmodifiableList(sz6Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!sz6Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    od9 L = sz6Var2.J.L(0);
                    if (L instanceof mz6) {
                        mz6 mz6Var = (mz6) L;
                        View view2 = mz6Var.a;
                        if (z2) {
                            i5 = mz6Var.A;
                        }
                        qz6Var.D(i5, view2);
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
                if (((kga) this.b).a.getImageReceiver().y() != null && !((kga) this.b).a.getImageReceiver().y().l0) {
                    ((kga) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((kga) this.b).a.getImageReceiver().y().D(false);
                    return;
                }
                return;
            case 15:
                k11.u((Activity) this.b, of6.M0(2131744898, null));
                return;
            case 16:
                d3c d3cVar = ((Toolbar) this.b).f0;
                if (d3cVar != null) {
                    g67Var = d3cVar.b;
                }
                if (g67Var != null) {
                    g67Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((q5c) this.b).L0(true);
                return;
        }
    }
}

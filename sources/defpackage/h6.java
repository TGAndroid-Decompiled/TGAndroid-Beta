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
public final class h6 implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public h6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        Message message;
        int i;
        int i2;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener;
        z17 z17Var;
        z17 z17Var2;
        boolean z;
        int i3;
        z17 z17Var3;
        int i4 = -1;
        Message message2 = null;
        l87 l87Var = null;
        message2 = null;
        int i5 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ((i9) this.b).b();
                return;
            case 1:
                ed edVar = (ed) this.b;
                if (view == edVar.i && (message = edVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                edVar.z.obtainMessage(1, edVar.b).sendToTarget();
                return;
            case 2:
                v91 v91Var = (v91) this.b;
                y91 y91Var = v91Var.y;
                if (v91Var.n != null && y91Var.H) {
                    int i6 = -1;
                    int i7 = -1;
                    while (i5 < v91Var.d) {
                        w91 w91Var = (w91) v91Var.n.get(i5, null);
                        if (w91Var != null) {
                            if (i6 == -1) {
                                i6 = w91Var.h;
                            }
                            i7 = w91Var.h;
                        }
                        i5++;
                    }
                    if (i6 >= 0 && i7 >= 0) {
                        y91Var.Q = i6;
                        y91Var.R = i7;
                        y91Var.D0();
                        y91Var.u0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                e41.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                return;
            case 4:
                vg2 vg2Var = (vg2) this.b;
                gw1 gw1Var = vg2Var.q1;
                b32 b32Var = new b32(gw1Var.getParentActivity(), gw1Var, false, false, false, gw1Var.getResourceProvider());
                vg2Var.N1 = b32Var;
                b32Var.Y0(fi6.M0(2131752098, null));
                b32 b32Var2 = vg2Var.N1;
                b32Var2.d3 = new og2(vg2Var);
                b32Var2.X0(1, false);
                vg2Var.N1.v0();
                vg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.E0();
                vg2Var.N1.show();
                vg2Var.O1 = new j7a(vg2Var, vg2Var.getContext());
                jo joVar = new jo(vg2Var.getContext(), true, true, true);
                vg2Var.P1 = joVar;
                joVar.setTextSize(bm.M(14.0f));
                vg2Var.P1.setText(fi6.M0(2131745171, null));
                vg2Var.P1.setGravity(17);
                jo joVar2 = vg2Var.P1;
                int i8 = vxb.xi;
                xyb.U(joVar2, i8, vg2Var.H0);
                vg2Var.O1.addView(vg2Var.P1, x2f.e(-1, -2, 17));
                j7a j7aVar = vg2Var.O1;
                int M = bm.M(0.0f);
                int i9 = vxb.X5;
                int u0 = vxb.u0(i9, vg2Var.H0);
                int o = hp2.o(vxb.u0(i8, vg2Var.H0), 76);
                xyb.R(j7aVar, vxb.g0(M, M, M, M, u0, o, o), xyb.M(i9), xyb.g(i8, 76), vg2Var.H0);
                vg2Var.O1.setOnClickListener(new gg2(vg2Var, (byte) 0));
                vg2Var.N1.y2.addView(vg2Var.O1, x2f.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                m44 m44Var = (m44) this.b;
                m54 m54Var = m44Var.G;
                rjd rjdVar = new rjd(m54Var.getContext(), (rxb) null);
                LinearLayout linearLayout = new LinearLayout(m54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                ImageView imageView = new ImageView(m54Var.getContext());
                imageView.setImageResource(2131232763);
                linearLayout.addView(imageView, x2f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(m54Var.getContext());
                go4.u(15.0f, 2131751123, 1, textView, null);
                xyb.X(textView, vxb.h5, m54Var.a2);
                int i10 = 3;
                if (fi6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(bm.o());
                linearLayout.addView(textView, x2f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(m54Var.getContext());
                textView2.setText(bm.V2(fi6.M0(2131751122, null)));
                textView2.setTextSize(1, 15.0f);
                xyb.X(textView2, vxb.d5, m54Var.a2);
                if (fi6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, x2f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(m54Var.getContext());
                Object obj = m44Var.x;
                if (obj == null) {
                    obj = m54Var.X0;
                }
                textView3.setText(fi6.a0("EmojiSuggestionsUrl", null, 2131751121, obj));
                textView3.setTextSize(1, 15.0f);
                xyb.X(textView3, vxb.e5, m54Var.a2);
                if (fi6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, x2f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new j44(this, zArr, rjdVar));
                ((vy0) rjdVar.a).N = linearLayout;
                rjdVar.O2();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((eq4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                gj5 gj5Var = (gj5) view;
                boolean z3 = gj5Var.E;
                uz5 uz5Var = (uz5) this.b;
                if (z3) {
                    uz5Var.Z1 = null;
                    uz5Var.V1.l(gj5Var.getUid());
                    uz5Var.K1.b(gj5Var);
                    uz5Var.I0(true);
                    bm.Y3(uz5Var.j1);
                    return;
                }
                gj5 gj5Var2 = uz5Var.Z1;
                if (gj5Var2 != null) {
                    gj5Var2.a();
                }
                uz5Var.Z1 = gj5Var;
                gj5Var.b();
                return;
            case 8:
                ((xb6) this.b).e.callOnClick();
                return;
            case 9:
                ((m17) this.b).dismiss();
                return;
            case 10:
                p17 p17Var = (p17) this.b;
                x17 x17Var = p17Var.y;
                if (x17Var.N != null) {
                    x17Var.I.removeMessages(2);
                }
                x17Var.N = p17Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) x17Var.O.get(p17Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                p17Var.u(z4);
                p17Var.x.setProgress(i5);
                p17Var.v.j(i5);
                x17Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                q17 q17Var = (q17) this.b;
                l27 l27Var = q17Var.B.x.f;
                j27 j27Var = q17Var.A;
                l27Var.getClass();
                if (j27Var != null) {
                    l27.b();
                    t55 c = l27.c();
                    if (c.e instanceof a27) {
                        pd3 b = c.d.b(j27Var);
                        if (b != null && (z17Var = (z17) b.b) != null && z17Var.e) {
                            ((a27) c.e).o(Collections.singletonList(j27Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        q17Var.w.setVisibility(4);
                        q17Var.x.setVisibility(0);
                        return;
                    }
                    irb.b("There is no currently selected dynamic group route.");
                    return;
                }
                oad.f("route must not be null");
                return;
            case 12:
                u17 u17Var = (u17) this.b;
                boolean v = u17Var.v(u17Var.v);
                boolean z5 = !v;
                boolean e = u17Var.v.e();
                v17 v17Var = u17Var.I;
                if (!v) {
                    l27 l27Var2 = v17Var.x.f;
                    j27 j27Var2 = u17Var.v;
                    l27Var2.getClass();
                    if (j27Var2 != null) {
                        l27.b();
                        t55 c2 = l27.c();
                        if (c2.e instanceof a27) {
                            pd3 b2 = c2.d.b(j27Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(j27Var2) && b2 != null && (z17Var3 = (z17) b2.b) != null && z17Var3.d) {
                                ((a27) c2.e).m(j27Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + j27Var2);
                            }
                        } else {
                            irb.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        oad.f("route must not be null");
                        return;
                    }
                } else {
                    l27 l27Var3 = v17Var.x.f;
                    j27 j27Var3 = u17Var.v;
                    l27Var3.getClass();
                    if (j27Var3 != null) {
                        l27.b();
                        t55 c3 = l27.c();
                        if (c3.e instanceof a27) {
                            pd3 b3 = c3.d.b(j27Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(j27Var3) && b3 != null && ((z17Var2 = (z17) b3.b) == null || z17Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((a27) c3.e).n(j27Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + j27Var3);
                            }
                        } else {
                            irb.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        oad.f("route must not be null");
                        return;
                    }
                }
                u17Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(v17Var.x.r.v);
                    for (j27 j27Var4 : DesugarCollections.unmodifiableList(u17Var.v.v)) {
                        if (unmodifiableList.contains(j27Var4) != z5) {
                            p17 p17Var2 = (p17) v17Var.x.M.get(j27Var4.c);
                            if (p17Var2 instanceof u17) {
                                ((u17) p17Var2).w(z5, true);
                            }
                        }
                    }
                }
                x17 x17Var2 = v17Var.x;
                j27 j27Var5 = u17Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(x17Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (j27Var5.e()) {
                    for (j27 j27Var6 : DesugarCollections.unmodifiableList(j27Var5.v)) {
                        if (unmodifiableList2.contains(j27Var6) != z5) {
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
                if (x17Var2.j0 && DesugarCollections.unmodifiableList(x17Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!x17Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    bh9 M2 = x17Var2.J.M(0);
                    if (M2 instanceof r17) {
                        r17 r17Var = (r17) M2;
                        View view2 = r17Var.a;
                        if (z2) {
                            i5 = r17Var.A;
                        }
                        v17Var.D(i5, view2);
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
                if (((bka) this.b).a.getImageReceiver().y() != null && !((bka) this.b).a.getImageReceiver().y().l0) {
                    ((bka) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((bka) this.b).a.getImageReceiver().y().D(false);
                    return;
                }
                return;
            case 15:
                v11.u((Activity) this.b, fi6.M0(2131744815, null));
                return;
            case 16:
                g7c g7cVar = ((Toolbar) this.b).f0;
                if (g7cVar != null) {
                    l87Var = g7cVar.b;
                }
                if (l87Var != null) {
                    l87Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((s9c) this.b).M0(true);
                return;
        }
    }
}

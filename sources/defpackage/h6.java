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
        c27 c27Var;
        c27 c27Var2;
        boolean z;
        int i3;
        c27 c27Var3;
        int i4 = -1;
        Message message2 = null;
        o87 o87Var = null;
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
                b32Var.Y0(hi6.M0(2131752098, null));
                b32 b32Var2 = vg2Var.N1;
                b32Var2.d3 = new og2(vg2Var);
                b32Var2.X0(1, false);
                vg2Var.N1.v0();
                vg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.E0();
                vg2Var.N1.show();
                vg2Var.O1 = new m7a(vg2Var, vg2Var.getContext());
                jo joVar = new jo(vg2Var.getContext(), true, true, true);
                vg2Var.P1 = joVar;
                joVar.setTextSize(bm.M(14.0f));
                vg2Var.P1.setText(hi6.M0(2131745171, null));
                vg2Var.P1.setGravity(17);
                jo joVar2 = vg2Var.P1;
                int i8 = cyb.xi;
                ezb.U(joVar2, i8, vg2Var.H0);
                vg2Var.O1.addView(vg2Var.P1, h3f.e(-1, -2, 17));
                m7a m7aVar = vg2Var.O1;
                int M = bm.M(0.0f);
                int i9 = cyb.X5;
                int u0 = cyb.u0(i9, vg2Var.H0);
                int o = hp2.o(cyb.u0(i8, vg2Var.H0), 76);
                ezb.R(m7aVar, cyb.g0(M, M, M, M, u0, o, o), ezb.M(i9), ezb.g(i8, 76), vg2Var.H0);
                vg2Var.O1.setOnClickListener(new gg2(vg2Var, (byte) 0));
                vg2Var.N1.y2.addView(vg2Var.O1, h3f.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                o44 o44Var = (o44) this.b;
                o54 o54Var = o44Var.G;
                akd akdVar = new akd(o54Var.getContext(), (yxb) null);
                LinearLayout linearLayout = new LinearLayout(o54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                ImageView imageView = new ImageView(o54Var.getContext());
                imageView.setImageResource(2131232763);
                linearLayout.addView(imageView, h3f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(o54Var.getContext());
                io4.u(15.0f, 2131751123, 1, textView, null);
                ezb.X(textView, cyb.h5, o54Var.a2);
                int i10 = 3;
                if (hi6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(bm.o());
                linearLayout.addView(textView, h3f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(o54Var.getContext());
                textView2.setText(bm.V2(hi6.M0(2131751122, null)));
                textView2.setTextSize(1, 15.0f);
                ezb.X(textView2, cyb.d5, o54Var.a2);
                if (hi6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, h3f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(o54Var.getContext());
                Object obj = o44Var.x;
                if (obj == null) {
                    obj = o54Var.X0;
                }
                textView3.setText(hi6.a0("EmojiSuggestionsUrl", null, 2131751121, obj));
                textView3.setTextSize(1, 15.0f);
                ezb.X(textView3, cyb.e5, o54Var.a2);
                if (hi6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, h3f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new l44(this, zArr, akdVar));
                ((vy0) akdVar.a).N = linearLayout;
                akdVar.O2();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((gq4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                ij5 ij5Var = (ij5) view;
                boolean z3 = ij5Var.E;
                wz5 wz5Var = (wz5) this.b;
                if (z3) {
                    wz5Var.Z1 = null;
                    wz5Var.V1.l(ij5Var.getUid());
                    wz5Var.K1.b(ij5Var);
                    wz5Var.I0(true);
                    bm.Y3(wz5Var.j1);
                    return;
                }
                ij5 ij5Var2 = wz5Var.Z1;
                if (ij5Var2 != null) {
                    ij5Var2.a();
                }
                wz5Var.Z1 = ij5Var;
                ij5Var.b();
                return;
            case 8:
                ((zb6) this.b).e.callOnClick();
                return;
            case 9:
                ((p17) this.b).dismiss();
                return;
            case 10:
                s17 s17Var = (s17) this.b;
                a27 a27Var = s17Var.y;
                if (a27Var.N != null) {
                    a27Var.I.removeMessages(2);
                }
                a27Var.N = s17Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) a27Var.O.get(s17Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                s17Var.u(z4);
                s17Var.x.setProgress(i5);
                s17Var.v.j(i5);
                a27Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                t17 t17Var = (t17) this.b;
                o27 o27Var = t17Var.B.x.f;
                m27 m27Var = t17Var.A;
                o27Var.getClass();
                if (m27Var != null) {
                    o27.b();
                    v55 c = o27.c();
                    if (c.e instanceof d27) {
                        pd3 b = c.d.b(m27Var);
                        if (b != null && (c27Var = (c27) b.b) != null && c27Var.e) {
                            ((d27) c.e).o(Collections.singletonList(m27Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        t17Var.w.setVisibility(4);
                        t17Var.x.setVisibility(0);
                        return;
                    }
                    prb.b("There is no currently selected dynamic group route.");
                    return;
                }
                xad.f("route must not be null");
                return;
            case 12:
                x17 x17Var = (x17) this.b;
                boolean v = x17Var.v(x17Var.v);
                boolean z5 = !v;
                boolean e = x17Var.v.e();
                y17 y17Var = x17Var.I;
                if (!v) {
                    o27 o27Var2 = y17Var.x.f;
                    m27 m27Var2 = x17Var.v;
                    o27Var2.getClass();
                    if (m27Var2 != null) {
                        o27.b();
                        v55 c2 = o27.c();
                        if (c2.e instanceof d27) {
                            pd3 b2 = c2.d.b(m27Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(m27Var2) && b2 != null && (c27Var3 = (c27) b2.b) != null && c27Var3.d) {
                                ((d27) c2.e).m(m27Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + m27Var2);
                            }
                        } else {
                            prb.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        xad.f("route must not be null");
                        return;
                    }
                } else {
                    o27 o27Var3 = y17Var.x.f;
                    m27 m27Var3 = x17Var.v;
                    o27Var3.getClass();
                    if (m27Var3 != null) {
                        o27.b();
                        v55 c3 = o27.c();
                        if (c3.e instanceof d27) {
                            pd3 b3 = c3.d.b(m27Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(m27Var3) && b3 != null && ((c27Var2 = (c27) b3.b) == null || c27Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((d27) c3.e).n(m27Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + m27Var3);
                            }
                        } else {
                            prb.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        xad.f("route must not be null");
                        return;
                    }
                }
                x17Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(y17Var.x.r.v);
                    for (m27 m27Var4 : DesugarCollections.unmodifiableList(x17Var.v.v)) {
                        if (unmodifiableList.contains(m27Var4) != z5) {
                            s17 s17Var2 = (s17) y17Var.x.M.get(m27Var4.c);
                            if (s17Var2 instanceof x17) {
                                ((x17) s17Var2).w(z5, true);
                            }
                        }
                    }
                }
                a27 a27Var2 = y17Var.x;
                m27 m27Var5 = x17Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(a27Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (m27Var5.e()) {
                    for (m27 m27Var6 : DesugarCollections.unmodifiableList(m27Var5.v)) {
                        if (unmodifiableList2.contains(m27Var6) != z5) {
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
                if (a27Var2.j0 && DesugarCollections.unmodifiableList(a27Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!a27Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    eh9 M2 = a27Var2.J.M(0);
                    if (M2 instanceof u17) {
                        u17 u17Var = (u17) M2;
                        View view2 = u17Var.a;
                        if (z2) {
                            i5 = u17Var.A;
                        }
                        y17Var.D(i5, view2);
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
                if (((eka) this.b).a.getImageReceiver().y() != null && !((eka) this.b).a.getImageReceiver().y().l0) {
                    ((eka) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((eka) this.b).a.getImageReceiver().y().D(false);
                    return;
                }
                return;
            case 15:
                v11.u((Activity) this.b, hi6.M0(2131744815, null));
                return;
            case 16:
                n7c n7cVar = ((Toolbar) this.b).f0;
                if (n7cVar != null) {
                    o87Var = n7cVar.b;
                }
                if (o87Var != null) {
                    o87Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((z9c) this.b).M0(true);
                return;
        }
    }
}

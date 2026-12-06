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
        m07 m07Var;
        m07 m07Var2;
        boolean z;
        int i3;
        m07 m07Var3;
        int i4 = -1;
        Message message2 = null;
        y67 y67Var = null;
        message2 = null;
        int i5 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ((h9) this.b).b();
                return;
            case 1:
                dd ddVar = (dd) this.b;
                if (view == ddVar.i && (message = ddVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                ddVar.z.obtainMessage(1, ddVar.b).sendToTarget();
                return;
            case 2:
                m91 m91Var = (m91) this.b;
                p91 p91Var = m91Var.y;
                if (m91Var.n != null && p91Var.H) {
                    int i6 = -1;
                    int i7 = -1;
                    while (i5 < m91Var.d) {
                        n91 n91Var = (n91) m91Var.n.get(i5, null);
                        if (n91Var != null) {
                            if (i6 == -1) {
                                i6 = n91Var.h;
                            }
                            i7 = n91Var.h;
                        }
                        i5++;
                    }
                    if (i6 >= 0 && i7 >= 0) {
                        p91Var.Q = i6;
                        p91Var.R = i7;
                        p91Var.C0();
                        p91Var.t0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                z31.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                return;
            case 4:
                jg2 jg2Var = (jg2) this.b;
                gw1 gw1Var = jg2Var.q1;
                b32 b32Var = new b32(gw1Var.getParentActivity(), gw1Var, false, false, false, gw1Var.getResourceProvider());
                jg2Var.N1 = b32Var;
                b32Var.Y0(fg6.M0(2131752097, null));
                b32 b32Var2 = jg2Var.N1;
                b32Var2.d3 = new cg2(jg2Var);
                b32Var2.X0(1, false);
                jg2Var.N1.v0();
                jg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                jg2Var.N1.show();
                jg2Var.O1 = new ku(jg2Var, jg2Var.getContext());
                ao aoVar = new ao(jg2Var.getContext(), true, true, true);
                jg2Var.P1 = aoVar;
                aoVar.setTextSize(ul.M(14.0f));
                jg2Var.P1.setText(fg6.M0(2131745210, null));
                jg2Var.P1.setGravity(17);
                ao aoVar2 = jg2Var.P1;
                int i8 = svb.Di;
                qwb.U(aoVar2, i8, jg2Var.H0);
                jg2Var.O1.addView(jg2Var.P1, n0f.e(-1, -2, 17));
                ku kuVar = jg2Var.O1;
                int M = ul.M(0.0f);
                int i9 = svb.d6;
                int w0 = svb.w0(i9, jg2Var.H0);
                int o = qo2.o(svb.w0(i8, jg2Var.H0), 76);
                qwb.R(kuVar, svb.i0(M, M, M, M, w0, o, o), qwb.M(i9), qwb.g(i8, 76), jg2Var.H0);
                jg2Var.O1.setOnClickListener(new uf2(jg2Var, (byte) 0));
                jg2Var.N1.y2.addView(jg2Var.O1, n0f.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                w34 w34Var = (w34) this.b;
                w44 w44Var = w34Var.G;
                in6 in6Var = new in6(w44Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(w44Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(ul.M(21.0f), 0, ul.M(21.0f), 0);
                ImageView imageView = new ImageView(w44Var.getContext());
                imageView.setImageResource(2131232760);
                linearLayout.addView(imageView, n0f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(w44Var.getContext());
                xg4.u(15.0f, 2131751122, 1, textView, null);
                qwb.X(textView, svb.n5, w44Var.a2);
                int i10 = 3;
                if (fg6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(ul.o());
                linearLayout.addView(textView, n0f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(w44Var.getContext());
                textView2.setText(ul.U2(fg6.M0(2131751121, null)));
                textView2.setTextSize(1, 15.0f);
                qwb.X(textView2, svb.j5, w44Var.a2);
                if (fg6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, n0f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(w44Var.getContext());
                Object obj = w34Var.x;
                if (obj == null) {
                    obj = w44Var.X0;
                }
                textView3.setText(fg6.a0("EmojiSuggestionsUrl", null, 2131751120, obj));
                textView3.setTextSize(1, 15.0f);
                qwb.X(textView3, svb.k5, w44Var.a2);
                if (fg6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, n0f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new t34(this, zArr, in6Var));
                ((qy0) in6Var.a).N = linearLayout;
                in6Var.P0();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((np4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                ih5 ih5Var = (ih5) view;
                boolean z3 = ih5Var.E;
                vx5 vx5Var = (vx5) this.b;
                if (z3) {
                    vx5Var.Z1 = null;
                    vx5Var.V1.l(ih5Var.getUid());
                    vx5Var.K1.b(ih5Var);
                    vx5Var.I0(true);
                    ul.X3(vx5Var.j1);
                    return;
                }
                ih5 ih5Var2 = vx5Var.Z1;
                if (ih5Var2 != null) {
                    ih5Var2.a();
                }
                vx5Var.Z1 = ih5Var;
                ih5Var.b();
                return;
            case 8:
                ((w96) this.b).e.callOnClick();
                return;
            case 9:
                ((zz6) this.b).dismiss();
                return;
            case 10:
                c07 c07Var = (c07) this.b;
                k07 k07Var = c07Var.y;
                if (k07Var.N != null) {
                    k07Var.I.removeMessages(2);
                }
                k07Var.N = c07Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) k07Var.O.get(c07Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                c07Var.u(z4);
                c07Var.x.setProgress(i5);
                c07Var.v.j(i5);
                k07Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                d07 d07Var = (d07) this.b;
                z07 z07Var = d07Var.B.x.f;
                x07 x07Var = d07Var.A;
                z07Var.getClass();
                if (x07Var != null) {
                    z07.b();
                    z35 c = z07.c();
                    if (c.e instanceof n07) {
                        ad3 b = c.d.b(x07Var);
                        if (b != null && (m07Var = (m07) b.b) != null && m07Var.e) {
                            ((n07) c.e).o(Collections.singletonList(x07Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        d07Var.w.setVisibility(4);
                        d07Var.x.setVisibility(0);
                        return;
                    }
                    fpb.c("There is no currently selected dynamic group route.");
                    return;
                }
                i8d.i("route must not be null");
                return;
            case 12:
                h07 h07Var = (h07) this.b;
                boolean v = h07Var.v(h07Var.v);
                boolean z5 = !v;
                boolean e = h07Var.v.e();
                i07 i07Var = h07Var.I;
                if (!v) {
                    z07 z07Var2 = i07Var.x.f;
                    x07 x07Var2 = h07Var.v;
                    z07Var2.getClass();
                    if (x07Var2 != null) {
                        z07.b();
                        z35 c2 = z07.c();
                        if (c2.e instanceof n07) {
                            ad3 b2 = c2.d.b(x07Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(x07Var2) && b2 != null && (m07Var3 = (m07) b2.b) != null && m07Var3.d) {
                                ((n07) c2.e).m(x07Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + x07Var2);
                            }
                        } else {
                            fpb.c("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        i8d.i("route must not be null");
                        return;
                    }
                } else {
                    z07 z07Var3 = i07Var.x.f;
                    x07 x07Var3 = h07Var.v;
                    z07Var3.getClass();
                    if (x07Var3 != null) {
                        z07.b();
                        z35 c3 = z07.c();
                        if (c3.e instanceof n07) {
                            ad3 b3 = c3.d.b(x07Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(x07Var3) && b3 != null && ((m07Var2 = (m07) b3.b) == null || m07Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((n07) c3.e).n(x07Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + x07Var3);
                            }
                        } else {
                            fpb.c("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        i8d.i("route must not be null");
                        return;
                    }
                }
                h07Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(i07Var.x.r.v);
                    for (x07 x07Var4 : DesugarCollections.unmodifiableList(h07Var.v.v)) {
                        if (unmodifiableList.contains(x07Var4) != z5) {
                            c07 c07Var2 = (c07) i07Var.x.M.get(x07Var4.c);
                            if (c07Var2 instanceof h07) {
                                ((h07) c07Var2).w(z5, true);
                            }
                        }
                    }
                }
                k07 k07Var2 = i07Var.x;
                x07 x07Var5 = h07Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(k07Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (x07Var5.e()) {
                    for (x07 x07Var6 : DesugarCollections.unmodifiableList(x07Var5.v)) {
                        if (unmodifiableList2.contains(x07Var6) != z5) {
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
                if (k07Var2.j0 && DesugarCollections.unmodifiableList(k07Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!k07Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    ef9 L = k07Var2.J.L(0);
                    if (L instanceof e07) {
                        e07 e07Var = (e07) L;
                        View view2 = e07Var.a;
                        if (z2) {
                            i5 = e07Var.A;
                        }
                        i07Var.D(i5, view2);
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
                if (((dia) this.b).a.getImageReceiver().y() != null && !((dia) this.b).a.getImageReceiver().y().l0) {
                    ((dia) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((dia) this.b).a.getImageReceiver().y().D(false);
                    return;
                }
                return;
            case 15:
                q11.u((Activity) this.b, fg6.M0(2131744854, null));
                return;
            case 16:
                z4c z4cVar = ((Toolbar) this.b).f0;
                if (z4cVar != null) {
                    y67Var = z4cVar.b;
                }
                if (y67Var != null) {
                    y67Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((l7c) this.b).L0(true);
                return;
        }
    }
}

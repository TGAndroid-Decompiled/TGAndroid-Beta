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
        g07 g07Var;
        g07 g07Var2;
        boolean z;
        int i3;
        g07 g07Var3;
        int i4 = -1;
        Message message2 = null;
        s67 s67Var = null;
        message2 = null;
        int i5 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ((g9) this.b).b();
                return;
            case 1:
                bd bdVar = (bd) this.b;
                if (view == bdVar.i && (message = bdVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                bdVar.z.obtainMessage(1, bdVar.b).sendToTarget();
                return;
            case 2:
                h91 h91Var = (h91) this.b;
                k91 k91Var = h91Var.y;
                if (h91Var.n != null && k91Var.H) {
                    int i6 = -1;
                    int i7 = -1;
                    while (i5 < h91Var.d) {
                        i91 i91Var = (i91) h91Var.n.get(i5, null);
                        if (i91Var != null) {
                            if (i6 == -1) {
                                i6 = i91Var.h;
                            }
                            i7 = i91Var.h;
                        }
                        i5++;
                    }
                    if (i6 >= 0 && i7 >= 0) {
                        k91Var.Q = i6;
                        k91Var.R = i7;
                        k91Var.C0();
                        k91Var.t0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                u31.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                return;
            case 4:
                eg2 eg2Var = (eg2) this.b;
                bw1 bw1Var = eg2Var.q1;
                w22 w22Var = new w22(bw1Var.getParentActivity(), bw1Var, false, false, false, bw1Var.getResourceProvider());
                eg2Var.N1 = w22Var;
                w22Var.Y0(ag6.M0(2131752096, null));
                w22 w22Var2 = eg2Var.N1;
                w22Var2.d3 = new xf2(eg2Var);
                w22Var2.X0(1, false);
                eg2Var.N1.v0();
                eg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                eg2Var.N1.show();
                eg2Var.O1 = new fu(eg2Var, eg2Var.getContext());
                vn vnVar = new vn(eg2Var.getContext(), true, true, true);
                eg2Var.P1 = vnVar;
                vnVar.setTextSize(pl.M(14.0f));
                eg2Var.P1.setText(ag6.M0(2131745209, null));
                eg2Var.P1.setGravity(17);
                vn vnVar2 = eg2Var.P1;
                int i8 = lvb.Fi;
                jwb.U(vnVar2, i8, eg2Var.H0);
                eg2Var.O1.addView(eg2Var.P1, j0f.e(-1, -2, 17));
                fu fuVar = eg2Var.O1;
                int M = pl.M(0.0f);
                int i9 = lvb.d6;
                int v0 = lvb.v0(i9, eg2Var.H0);
                int o = mo2.o(lvb.v0(i8, eg2Var.H0), 76);
                jwb.R(fuVar, lvb.i0(M, M, M, M, v0, o, o), jwb.M(i9), jwb.g(i8, 76), eg2Var.H0);
                eg2Var.O1.setOnClickListener(new pf2(eg2Var, (byte) 0));
                eg2Var.N1.y2.addView(eg2Var.O1, j0f.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                s34 s34Var = (s34) this.b;
                s44 s44Var = s34Var.G;
                ghd ghdVar = new ghd(s44Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(s44Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(pl.M(21.0f), 0, pl.M(21.0f), 0);
                ImageView imageView = new ImageView(s44Var.getContext());
                imageView.setImageResource(2131232760);
                linearLayout.addView(imageView, j0f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(s44Var.getContext());
                tg4.v(15.0f, 2131751121, 1, textView, null);
                jwb.X(textView, lvb.n5, s44Var.a2);
                int i10 = 3;
                if (ag6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(pl.o());
                linearLayout.addView(textView, j0f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(s44Var.getContext());
                textView2.setText(pl.U2(ag6.M0(2131751120, null)));
                textView2.setTextSize(1, 15.0f);
                jwb.X(textView2, lvb.j5, s44Var.a2);
                if (ag6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, j0f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(s44Var.getContext());
                Object obj = s34Var.x;
                if (obj == null) {
                    obj = s44Var.X0;
                }
                textView3.setText(ag6.a0("EmojiSuggestionsUrl", null, 2131751119, obj));
                textView3.setTextSize(1, 15.0f);
                jwb.X(textView3, lvb.k5, s44Var.a2);
                if (ag6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, j0f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new p34(this, zArr, ghdVar));
                ((ly0) ghdVar.a).N = linearLayout;
                ghdVar.W0();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((lp4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                ch5 ch5Var = (ch5) view;
                boolean z3 = ch5Var.E;
                qx5 qx5Var = (qx5) this.b;
                if (z3) {
                    qx5Var.Z1 = null;
                    qx5Var.V1.l(ch5Var.getUid());
                    qx5Var.K1.b(ch5Var);
                    qx5Var.I0(true);
                    pl.X3(qx5Var.j1);
                    return;
                }
                ch5 ch5Var2 = qx5Var.Z1;
                if (ch5Var2 != null) {
                    ch5Var2.a();
                }
                qx5Var.Z1 = ch5Var;
                ch5Var.b();
                return;
            case 8:
                ((r96) this.b).e.callOnClick();
                return;
            case 9:
                ((tz6) this.b).dismiss();
                return;
            case 10:
                wz6 wz6Var = (wz6) this.b;
                e07 e07Var = wz6Var.y;
                if (e07Var.N != null) {
                    e07Var.I.removeMessages(2);
                }
                e07Var.N = wz6Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) e07Var.O.get(wz6Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                wz6Var.u(z4);
                wz6Var.x.setProgress(i5);
                wz6Var.v.j(i5);
                e07Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                xz6 xz6Var = (xz6) this.b;
                t07 t07Var = xz6Var.B.x.f;
                r07 r07Var = xz6Var.A;
                t07Var.getClass();
                if (r07Var != null) {
                    t07.b();
                    t35 c = t07.c();
                    if (c.e instanceof h07) {
                        or3 b = c.d.b(r07Var);
                        if (b != null && (g07Var = (g07) b.a) != null && g07Var.e) {
                            ((h07) c.e).o(Collections.singletonList(r07Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        xz6Var.w.setVisibility(4);
                        xz6Var.x.setVisibility(0);
                        return;
                    }
                    xob.c("There is no currently selected dynamic group route.");
                    return;
                }
                b8d.i("route must not be null");
                return;
            case 12:
                b07 b07Var = (b07) this.b;
                boolean v = b07Var.v(b07Var.v);
                boolean z5 = !v;
                boolean e = b07Var.v.e();
                c07 c07Var = b07Var.I;
                if (!v) {
                    t07 t07Var2 = c07Var.x.f;
                    r07 r07Var2 = b07Var.v;
                    t07Var2.getClass();
                    if (r07Var2 != null) {
                        t07.b();
                        t35 c2 = t07.c();
                        if (c2.e instanceof h07) {
                            or3 b2 = c2.d.b(r07Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(r07Var2) && b2 != null && (g07Var3 = (g07) b2.a) != null && g07Var3.d) {
                                ((h07) c2.e).m(r07Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + r07Var2);
                            }
                        } else {
                            xob.c("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        b8d.i("route must not be null");
                        return;
                    }
                } else {
                    t07 t07Var3 = c07Var.x.f;
                    r07 r07Var3 = b07Var.v;
                    t07Var3.getClass();
                    if (r07Var3 != null) {
                        t07.b();
                        t35 c3 = t07.c();
                        if (c3.e instanceof h07) {
                            or3 b3 = c3.d.b(r07Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(r07Var3) && b3 != null && ((g07Var2 = (g07) b3.a) == null || g07Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((h07) c3.e).n(r07Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + r07Var3);
                            }
                        } else {
                            xob.c("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        b8d.i("route must not be null");
                        return;
                    }
                }
                b07Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(c07Var.x.r.v);
                    for (r07 r07Var4 : DesugarCollections.unmodifiableList(b07Var.v.v)) {
                        if (unmodifiableList.contains(r07Var4) != z5) {
                            wz6 wz6Var2 = (wz6) c07Var.x.M.get(r07Var4.c);
                            if (wz6Var2 instanceof b07) {
                                ((b07) wz6Var2).w(z5, true);
                            }
                        }
                    }
                }
                e07 e07Var2 = c07Var.x;
                r07 r07Var5 = b07Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(e07Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (r07Var5.e()) {
                    for (r07 r07Var6 : DesugarCollections.unmodifiableList(r07Var5.v)) {
                        if (unmodifiableList2.contains(r07Var6) != z5) {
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
                if (e07Var2.j0 && DesugarCollections.unmodifiableList(e07Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!e07Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    ue9 L = e07Var2.J.L(0);
                    if (L instanceof yz6) {
                        yz6 yz6Var = (yz6) L;
                        View view2 = yz6Var.a;
                        if (z2) {
                            i5 = yz6Var.A;
                        }
                        c07Var.D(i5, view2);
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
                if (((sha) this.b).a.getImageReceiver().y() != null && !((sha) this.b).a.getImageReceiver().y().l0) {
                    ((sha) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((sha) this.b).a.getImageReceiver().y().D(false);
                    return;
                }
                return;
            case 15:
                l11.u((Activity) this.b, ag6.M0(2131744853, null));
                return;
            case 16:
                s4c s4cVar = ((Toolbar) this.b).f0;
                if (s4cVar != null) {
                    s67Var = s4cVar.b;
                }
                if (s67Var != null) {
                    s67Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((f7c) this.b).L0(true);
                return;
        }
    }
}

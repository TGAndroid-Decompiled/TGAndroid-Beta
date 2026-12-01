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
        cz6 cz6Var;
        cz6 cz6Var2;
        boolean z;
        int i3;
        cz6 cz6Var3;
        int i4 = -1;
        Message message2 = null;
        o57 o57Var = null;
        message2 = null;
        int i5 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ((f9) this.b).b();
                return;
            case 1:
                sc scVar = (sc) this.b;
                if (view == scVar.i && (message = scVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                scVar.z.obtainMessage(1, scVar.b).sendToTarget();
                return;
            case 2:
                u81 u81Var = (u81) this.b;
                x81 x81Var = u81Var.y;
                if (u81Var.n != null && x81Var.H) {
                    int i6 = -1;
                    int i7 = -1;
                    while (i5 < u81Var.d) {
                        v81 v81Var = (v81) u81Var.n.get(i5, null);
                        if (v81Var != null) {
                            if (i6 == -1) {
                                i6 = v81Var.h;
                            }
                            i7 = v81Var.h;
                        }
                        i5++;
                    }
                    if (i6 >= 0 && i7 >= 0) {
                        x81Var.Q = i6;
                        x81Var.R = i7;
                        x81Var.B0();
                        x81Var.s0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                h31.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                return;
            case 4:
                rf2 rf2Var = (rf2) this.b;
                ov1 ov1Var = rf2Var.q1;
                j22 j22Var = new j22(ov1Var.getParentActivity(), ov1Var, false, false, false, ov1Var.getResourceProvider());
                rf2Var.N1 = j22Var;
                j22Var.Y0(ve6.M0(2131752096, null));
                j22 j22Var2 = rf2Var.N1;
                j22Var2.d3 = new kf2(rf2Var);
                j22Var2.X0(1, false);
                rf2Var.N1.v0();
                rf2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                rf2Var.N1.show();
                rf2Var.O1 = new rt(rf2Var, rf2Var.getContext());
                hn hnVar = new hn(rf2Var.getContext(), true, true, true);
                rf2Var.P1 = hnVar;
                hnVar.setTextSize(gl.M(14.0f));
                rf2Var.P1.setText(ve6.M0(2131745257, null));
                rf2Var.P1.setGravity(17);
                hn hnVar2 = rf2Var.P1;
                int i8 = ctb.Fi;
                aub.U(hnVar2, i8, rf2Var.H0);
                rf2Var.O1.addView(rf2Var.P1, uxe.e(-1, -2, 17));
                rt rtVar = rf2Var.O1;
                int M = gl.M(0.0f);
                int i9 = ctb.d6;
                int v0 = ctb.v0(i9, rf2Var.H0);
                int o = yn2.o(ctb.v0(i8, rf2Var.H0), 76);
                aub.R(rtVar, ctb.i0(M, M, M, M, v0, o, o), aub.M(i9), aub.g(i8, 76), rf2Var.H0);
                rf2Var.O1.setOnClickListener(new cf2(rf2Var, (byte) 0));
                rf2Var.N1.y2.addView(rf2Var.O1, uxe.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                x24 x24Var = (x24) this.b;
                x34 x34Var = x24Var.G;
                red redVar = new red(x34Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(x34Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
                ImageView imageView = new ImageView(x34Var.getContext());
                imageView.setImageResource(2131232755);
                linearLayout.addView(imageView, uxe.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(x34Var.getContext());
                of4.v(15.0f, 2131751121, 1, textView, null);
                aub.X(textView, ctb.n5, x34Var.a2);
                int i10 = 3;
                if (ve6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(gl.o());
                linearLayout.addView(textView, uxe.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(x34Var.getContext());
                textView2.setText(gl.T2(ve6.M0(2131751120, null)));
                textView2.setTextSize(1, 15.0f);
                aub.X(textView2, ctb.j5, x34Var.a2);
                if (ve6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, uxe.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(x34Var.getContext());
                Object obj = x24Var.x;
                if (obj == null) {
                    obj = x34Var.X0;
                }
                textView3.setText(ve6.a0("EmojiSuggestionsUrl", null, 2131751119, obj));
                textView3.setTextSize(1, 15.0f);
                aub.X(textView3, ctb.k5, x34Var.a2);
                if (ve6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, uxe.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new u24(this, zArr, redVar));
                ((yx0) redVar.a).N = linearLayout;
                redVar.W0();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((jo4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                ag5 ag5Var = (ag5) view;
                boolean z3 = ag5Var.E;
                nw5 nw5Var = (nw5) this.b;
                if (z3) {
                    nw5Var.Z1 = null;
                    nw5Var.V1.l(ag5Var.getUid());
                    nw5Var.K1.b(ag5Var);
                    nw5Var.I0(true);
                    gl.W3(nw5Var.j1);
                    return;
                }
                ag5 ag5Var2 = nw5Var.Z1;
                if (ag5Var2 != null) {
                    ag5Var2.a();
                }
                nw5Var.Z1 = ag5Var;
                ag5Var.b();
                return;
            case 8:
                ((m86) this.b).e.callOnClick();
                return;
            case 9:
                ((py6) this.b).dismiss();
                return;
            case 10:
                sy6 sy6Var = (sy6) this.b;
                az6 az6Var = sy6Var.y;
                if (az6Var.N != null) {
                    az6Var.I.removeMessages(2);
                }
                az6Var.N = sy6Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) az6Var.O.get(sy6Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                sy6Var.u(z4);
                sy6Var.x.setProgress(i5);
                sy6Var.v.j(i5);
                az6Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                ty6 ty6Var = (ty6) this.b;
                pz6 pz6Var = ty6Var.B.x.f;
                nz6 nz6Var = ty6Var.A;
                pz6Var.getClass();
                if (nz6Var != null) {
                    pz6.b();
                    q25 c = pz6.c();
                    if (c.e instanceof dz6) {
                        tq3 b = c.d.b(nz6Var);
                        if (b != null && (cz6Var = (cz6) b.a) != null && cz6Var.e) {
                            ((dz6) c.e).o(Collections.singletonList(nz6Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        ty6Var.w.setVisibility(4);
                        ty6Var.x.setVisibility(0);
                        return;
                    }
                    qmb.g("There is no currently selected dynamic group route.");
                    return;
                }
                s5d.j("route must not be null");
                return;
            case 12:
                xy6 xy6Var = (xy6) this.b;
                boolean v = xy6Var.v(xy6Var.v);
                boolean z5 = !v;
                boolean e = xy6Var.v.e();
                yy6 yy6Var = xy6Var.I;
                if (!v) {
                    pz6 pz6Var2 = yy6Var.x.f;
                    nz6 nz6Var2 = xy6Var.v;
                    pz6Var2.getClass();
                    if (nz6Var2 != null) {
                        pz6.b();
                        q25 c2 = pz6.c();
                        if (c2.e instanceof dz6) {
                            tq3 b2 = c2.d.b(nz6Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(nz6Var2) && b2 != null && (cz6Var3 = (cz6) b2.a) != null && cz6Var3.d) {
                                ((dz6) c2.e).m(nz6Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + nz6Var2);
                            }
                        } else {
                            qmb.g("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        s5d.j("route must not be null");
                        return;
                    }
                } else {
                    pz6 pz6Var3 = yy6Var.x.f;
                    nz6 nz6Var3 = xy6Var.v;
                    pz6Var3.getClass();
                    if (nz6Var3 != null) {
                        pz6.b();
                        q25 c3 = pz6.c();
                        if (c3.e instanceof dz6) {
                            tq3 b3 = c3.d.b(nz6Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(nz6Var3) && b3 != null && ((cz6Var2 = (cz6) b3.a) == null || cz6Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((dz6) c3.e).n(nz6Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + nz6Var3);
                            }
                        } else {
                            qmb.g("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        s5d.j("route must not be null");
                        return;
                    }
                }
                xy6Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(yy6Var.x.r.v);
                    for (nz6 nz6Var4 : DesugarCollections.unmodifiableList(xy6Var.v.v)) {
                        if (unmodifiableList.contains(nz6Var4) != z5) {
                            sy6 sy6Var2 = (sy6) yy6Var.x.M.get(nz6Var4.c);
                            if (sy6Var2 instanceof xy6) {
                                ((xy6) sy6Var2).w(z5, true);
                            }
                        }
                    }
                }
                az6 az6Var2 = yy6Var.x;
                nz6 nz6Var5 = xy6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(az6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (nz6Var5.e()) {
                    for (nz6 nz6Var6 : DesugarCollections.unmodifiableList(nz6Var5.v)) {
                        if (unmodifiableList2.contains(nz6Var6) != z5) {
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
                if (az6Var2.j0 && DesugarCollections.unmodifiableList(az6Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!az6Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    yc9 L = az6Var2.J.L(0);
                    if (L instanceof uy6) {
                        uy6 uy6Var = (uy6) L;
                        View view2 = uy6Var.a;
                        if (z2) {
                            i5 = uy6Var.A;
                        }
                        yy6Var.D(i5, view2);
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
                if (((vfa) this.b).a.getImageReceiver().y() != null && !((vfa) this.b).a.getImageReceiver().y().l0) {
                    ((vfa) this.b).a.getImageReceiver().y().I(0, false, false);
                    ((vfa) this.b).a.getImageReceiver().y().C(false);
                    return;
                }
                return;
            case 15:
                y01.u((Activity) this.b, ve6.M0(2131744904, null));
                return;
            case 16:
                j2c j2cVar = ((Toolbar) this.b).f0;
                if (j2cVar != null) {
                    o57Var = j2cVar.b;
                }
                if (o57Var != null) {
                    o57Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((w4c) this.b).K0(true);
                return;
        }
    }
}

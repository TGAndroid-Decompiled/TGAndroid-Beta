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
        f27 f27Var;
        f27 f27Var2;
        boolean z;
        int i3;
        f27 f27Var3;
        int i4 = -1;
        Message message2 = null;
        r87 r87Var = null;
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
                b32Var.Y0(ki6.M0(2131752098, null));
                b32 b32Var2 = vg2Var.N1;
                b32Var2.d3 = new og2(vg2Var);
                b32Var2.X0(1, false);
                vg2Var.N1.v0();
                vg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.E0();
                vg2Var.N1.show();
                vg2Var.O1 = new p7a(vg2Var, vg2Var.getContext());
                jo joVar = new jo(vg2Var.getContext(), true, true, true);
                vg2Var.P1 = joVar;
                joVar.setTextSize(bm.M(14.0f));
                vg2Var.P1.setText(ki6.M0(2131745171, null));
                vg2Var.P1.setGravity(17);
                jo joVar2 = vg2Var.P1;
                int i8 = gyb.xi;
                izb.U(joVar2, i8, vg2Var.H0);
                vg2Var.O1.addView(vg2Var.P1, l3f.e(-1, -2, 17));
                p7a p7aVar = vg2Var.O1;
                int M = bm.M(0.0f);
                int i9 = gyb.X5;
                int u0 = gyb.u0(i9, vg2Var.H0);
                int o = hp2.o(gyb.u0(i8, vg2Var.H0), 76);
                izb.R(p7aVar, gyb.g0(M, M, M, M, u0, o, o), izb.M(i9), izb.g(i8, 76), vg2Var.H0);
                vg2Var.O1.setOnClickListener(new gg2(vg2Var, (byte) 0));
                vg2Var.N1.y2.addView(vg2Var.O1, l3f.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                p44 p44Var = (p44) this.b;
                p54 p54Var = p44Var.G;
                ekd ekdVar = new ekd(p54Var.getContext(), (cyb) null);
                LinearLayout linearLayout = new LinearLayout(p54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                ImageView imageView = new ImageView(p54Var.getContext());
                imageView.setImageResource(2131232763);
                linearLayout.addView(imageView, l3f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(p54Var.getContext());
                jo4.u(15.0f, 2131751123, 1, textView, null);
                izb.X(textView, gyb.h5, p54Var.a2);
                int i10 = 3;
                if (ki6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(bm.o());
                linearLayout.addView(textView, l3f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(p54Var.getContext());
                textView2.setText(bm.V2(ki6.M0(2131751122, null)));
                textView2.setTextSize(1, 15.0f);
                izb.X(textView2, gyb.d5, p54Var.a2);
                if (ki6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, l3f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(p54Var.getContext());
                Object obj = p44Var.x;
                if (obj == null) {
                    obj = p54Var.X0;
                }
                textView3.setText(ki6.a0("EmojiSuggestionsUrl", null, 2131751121, obj));
                textView3.setTextSize(1, 15.0f);
                izb.X(textView3, gyb.e5, p54Var.a2);
                if (ki6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, l3f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new m44(this, zArr, ekdVar));
                ((vy0) ekdVar.a).N = linearLayout;
                ekdVar.O2();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((hq4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                lj5 lj5Var = (lj5) view;
                boolean z3 = lj5Var.E;
                zz5 zz5Var = (zz5) this.b;
                if (z3) {
                    zz5Var.Z1 = null;
                    zz5Var.V1.l(lj5Var.getUid());
                    zz5Var.K1.b(lj5Var);
                    zz5Var.I0(true);
                    bm.Y3(zz5Var.j1);
                    return;
                }
                lj5 lj5Var2 = zz5Var.Z1;
                if (lj5Var2 != null) {
                    lj5Var2.a();
                }
                zz5Var.Z1 = lj5Var;
                lj5Var.b();
                return;
            case 8:
                ((cc6) this.b).e.callOnClick();
                return;
            case 9:
                ((s17) this.b).dismiss();
                return;
            case 10:
                v17 v17Var = (v17) this.b;
                d27 d27Var = v17Var.y;
                if (d27Var.N != null) {
                    d27Var.I.removeMessages(2);
                }
                d27Var.N = v17Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) d27Var.O.get(v17Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                v17Var.u(z4);
                v17Var.x.setProgress(i5);
                v17Var.v.j(i5);
                d27Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                w17 w17Var = (w17) this.b;
                r27 r27Var = w17Var.B.x.f;
                p27 p27Var = w17Var.A;
                r27Var.getClass();
                if (p27Var != null) {
                    r27.b();
                    y55 c = r27.c();
                    if (c.e instanceof g27) {
                        pd3 b = c.d.b(p27Var);
                        if (b != null && (f27Var = (f27) b.b) != null && f27Var.e) {
                            ((g27) c.e).o(Collections.singletonList(p27Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        w17Var.w.setVisibility(4);
                        w17Var.x.setVisibility(0);
                        return;
                    }
                    vrb.b("There is no currently selected dynamic group route.");
                    return;
                }
                bbd.f("route must not be null");
                return;
            case 12:
                a27 a27Var = (a27) this.b;
                boolean v = a27Var.v(a27Var.v);
                boolean z5 = !v;
                boolean e = a27Var.v.e();
                b27 b27Var = a27Var.I;
                if (!v) {
                    r27 r27Var2 = b27Var.x.f;
                    p27 p27Var2 = a27Var.v;
                    r27Var2.getClass();
                    if (p27Var2 != null) {
                        r27.b();
                        y55 c2 = r27.c();
                        if (c2.e instanceof g27) {
                            pd3 b2 = c2.d.b(p27Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(p27Var2) && b2 != null && (f27Var3 = (f27) b2.b) != null && f27Var3.d) {
                                ((g27) c2.e).m(p27Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + p27Var2);
                            }
                        } else {
                            vrb.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        bbd.f("route must not be null");
                        return;
                    }
                } else {
                    r27 r27Var3 = b27Var.x.f;
                    p27 p27Var3 = a27Var.v;
                    r27Var3.getClass();
                    if (p27Var3 != null) {
                        r27.b();
                        y55 c3 = r27.c();
                        if (c3.e instanceof g27) {
                            pd3 b3 = c3.d.b(p27Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(p27Var3) && b3 != null && ((f27Var2 = (f27) b3.b) == null || f27Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((g27) c3.e).n(p27Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + p27Var3);
                            }
                        } else {
                            vrb.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        bbd.f("route must not be null");
                        return;
                    }
                }
                a27Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(b27Var.x.r.v);
                    for (p27 p27Var4 : DesugarCollections.unmodifiableList(a27Var.v.v)) {
                        if (unmodifiableList.contains(p27Var4) != z5) {
                            v17 v17Var2 = (v17) b27Var.x.M.get(p27Var4.c);
                            if (v17Var2 instanceof a27) {
                                ((a27) v17Var2).w(z5, true);
                            }
                        }
                    }
                }
                d27 d27Var2 = b27Var.x;
                p27 p27Var5 = a27Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(d27Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (p27Var5.e()) {
                    for (p27 p27Var6 : DesugarCollections.unmodifiableList(p27Var5.v)) {
                        if (unmodifiableList2.contains(p27Var6) != z5) {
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
                if (d27Var2.j0 && DesugarCollections.unmodifiableList(d27Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!d27Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    hh9 M2 = d27Var2.J.M(0);
                    if (M2 instanceof x17) {
                        x17 x17Var = (x17) M2;
                        View view2 = x17Var.a;
                        if (z2) {
                            i5 = x17Var.A;
                        }
                        b27Var.D(i5, view2);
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
                if (((hka) this.b).a.getImageReceiver().y() != null && !((hka) this.b).a.getImageReceiver().y().l0) {
                    ((hka) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((hka) this.b).a.getImageReceiver().y().D(false);
                    return;
                }
                return;
            case 15:
                v11.u((Activity) this.b, ki6.M0(2131744815, null));
                return;
            case 16:
                r7c r7cVar = ((Toolbar) this.b).f0;
                if (r7cVar != null) {
                    r87Var = r7cVar.b;
                }
                if (r87Var != null) {
                    r87Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((dac) this.b).M0(true);
                return;
        }
    }
}

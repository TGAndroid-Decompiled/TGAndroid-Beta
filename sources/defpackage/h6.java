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
        i37 i37Var;
        i37 i37Var2;
        boolean z;
        int i3;
        i37 i37Var3;
        int i4 = -1;
        Message message2 = null;
        t97 t97Var = null;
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
                s91 s91Var = (s91) this.b;
                v91 v91Var = s91Var.y;
                if (s91Var.n != null && v91Var.H) {
                    int i6 = -1;
                    int i7 = -1;
                    while (i5 < s91Var.d) {
                        t91 t91Var = (t91) s91Var.n.get(i5, null);
                        if (t91Var != null) {
                            if (i6 == -1) {
                                i6 = t91Var.h;
                            }
                            i7 = t91Var.h;
                        }
                        i5++;
                    }
                    if (i6 >= 0 && i7 >= 0) {
                        v91Var.Q = i6;
                        v91Var.R = i7;
                        v91Var.D0();
                        v91Var.u0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                b41.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                return;
            case 4:
                vg2 vg2Var = (vg2) this.b;
                zv1 zv1Var = vg2Var.q1;
                u22 u22Var = new u22(zv1Var.getParentActivity(), zv1Var, false, false, false, zv1Var.getResourceProvider());
                vg2Var.N1 = u22Var;
                u22Var.Y0(wi6.M0(2131752095, null));
                u22 u22Var2 = vg2Var.N1;
                u22Var2.d3 = new og2(vg2Var);
                u22Var2.X0(1, false);
                vg2Var.N1.v0();
                vg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                vg2Var.N1.show();
                vg2Var.O1 = new k9a(vg2Var, vg2Var.getContext());
                jo joVar = new jo(vg2Var.getContext(), true, true, true);
                vg2Var.P1 = joVar;
                joVar.setTextSize(bm.M(14.0f));
                vg2Var.P1.setText(wi6.M0(2131745121, null));
                vg2Var.P1.setGravity(17);
                jo joVar2 = vg2Var.P1;
                int i8 = p0c.xi;
                r1c.U(joVar2, i8, vg2Var.H0);
                vg2Var.O1.addView(vg2Var.P1, o6f.e(-1, -2, 17));
                k9a k9aVar = vg2Var.O1;
                int M = bm.M(0.0f);
                int i9 = p0c.X5;
                int u0 = p0c.u0(i9, vg2Var.H0);
                int p = fp2.p(p0c.u0(i8, vg2Var.H0), 76);
                r1c.R(k9aVar, p0c.h0(M, M, M, M, u0, p, p), r1c.M(i9), r1c.g(i8, 76), vg2Var.H0);
                vg2Var.O1.setOnClickListener(new gg2(vg2Var, (byte) 0));
                vg2Var.N1.y2.addView(vg2Var.O1, o6f.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                n44 n44Var = (n44) this.b;
                n54 n54Var = n44Var.G;
                mnd mndVar = new mnd(n54Var.getContext(), (k0c) null);
                LinearLayout linearLayout = new LinearLayout(n54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                ImageView imageView = new ImageView(n54Var.getContext());
                imageView.setImageResource(2131232767);
                linearLayout.addView(imageView, o6f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(n54Var.getContext());
                ho4.u(15.0f, 2131751120, 1, textView, null);
                r1c.X(textView, p0c.h5, n54Var.a2);
                int i10 = 3;
                if (wi6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(bm.o());
                linearLayout.addView(textView, o6f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(n54Var.getContext());
                textView2.setText(bm.W2(wi6.M0(2131751119, null)));
                textView2.setTextSize(1, 15.0f);
                r1c.X(textView2, p0c.d5, n54Var.a2);
                if (wi6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, o6f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(n54Var.getContext());
                Object obj = n44Var.x;
                if (obj == null) {
                    obj = n54Var.X0;
                }
                textView3.setText(wi6.a0("EmojiSuggestionsUrl", null, 2131751118, obj));
                textView3.setTextSize(1, 15.0f);
                r1c.X(textView3, p0c.e5, n54Var.a2);
                if (wi6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, o6f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new k44(this, zArr, mndVar));
                ((ry0) mndVar.b).N = linearLayout;
                mndVar.i1();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((gq4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                wj5 wj5Var = (wj5) view;
                boolean z3 = wj5Var.E;
                k06 k06Var = (k06) this.b;
                if (z3) {
                    k06Var.Z1 = null;
                    k06Var.V1.l(wj5Var.getUid());
                    k06Var.K1.b(wj5Var);
                    k06Var.J0(true);
                    bm.Z3(k06Var.j1);
                    return;
                }
                wj5 wj5Var2 = k06Var.Z1;
                if (wj5Var2 != null) {
                    wj5Var2.a();
                }
                k06Var.Z1 = wj5Var;
                wj5Var.b();
                return;
            case 8:
                ((oc6) this.b).e.callOnClick();
                return;
            case 9:
                ((v27) this.b).dismiss();
                return;
            case 10:
                y27 y27Var = (y27) this.b;
                g37 g37Var = y27Var.y;
                if (g37Var.N != null) {
                    g37Var.I.removeMessages(2);
                }
                g37Var.N = y27Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) g37Var.O.get(y27Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                y27Var.u(z4);
                y27Var.x.setProgress(i5);
                y27Var.v.j(i5);
                g37Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                z27 z27Var = (z27) this.b;
                u37 u37Var = z27Var.B.x.f;
                s37 s37Var = z27Var.A;
                u37Var.getClass();
                if (s37Var != null) {
                    u37.b();
                    h65 c = u37.c();
                    if (c.e instanceof j37) {
                        en4 b = c.d.b(s37Var);
                        if (b != null && (i37Var = (i37) b.b) != null && i37Var.e) {
                            ((j37) c.e).o(Collections.singletonList(s37Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        z27Var.w.setVisibility(4);
                        z27Var.x.setVisibility(0);
                        return;
                    }
                    cub.b("There is no currently selected dynamic group route.");
                    return;
                }
                hed.e("route must not be null");
                return;
            case 12:
                d37 d37Var = (d37) this.b;
                boolean v = d37Var.v(d37Var.v);
                boolean z5 = !v;
                boolean e = d37Var.v.e();
                e37 e37Var = d37Var.I;
                if (!v) {
                    u37 u37Var2 = e37Var.x.f;
                    s37 s37Var2 = d37Var.v;
                    u37Var2.getClass();
                    if (s37Var2 != null) {
                        u37.b();
                        h65 c2 = u37.c();
                        if (c2.e instanceof j37) {
                            en4 b2 = c2.d.b(s37Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(s37Var2) && b2 != null && (i37Var3 = (i37) b2.b) != null && i37Var3.d) {
                                ((j37) c2.e).m(s37Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + s37Var2);
                            }
                        } else {
                            cub.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        hed.e("route must not be null");
                        return;
                    }
                } else {
                    u37 u37Var3 = e37Var.x.f;
                    s37 s37Var3 = d37Var.v;
                    u37Var3.getClass();
                    if (s37Var3 != null) {
                        u37.b();
                        h65 c3 = u37.c();
                        if (c3.e instanceof j37) {
                            en4 b3 = c3.d.b(s37Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(s37Var3) && b3 != null && ((i37Var2 = (i37) b3.b) == null || i37Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((j37) c3.e).n(s37Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + s37Var3);
                            }
                        } else {
                            cub.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        hed.e("route must not be null");
                        return;
                    }
                }
                d37Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(e37Var.x.r.v);
                    for (s37 s37Var4 : DesugarCollections.unmodifiableList(d37Var.v.v)) {
                        if (unmodifiableList.contains(s37Var4) != z5) {
                            y27 y27Var2 = (y27) e37Var.x.M.get(s37Var4.c);
                            if (y27Var2 instanceof d37) {
                                ((d37) y27Var2).w(z5, true);
                            }
                        }
                    }
                }
                g37 g37Var2 = e37Var.x;
                s37 s37Var5 = d37Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(g37Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (s37Var5.e()) {
                    for (s37 s37Var6 : DesugarCollections.unmodifiableList(s37Var5.v)) {
                        if (unmodifiableList2.contains(s37Var6) != z5) {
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
                if (g37Var2.j0 && DesugarCollections.unmodifiableList(g37Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!g37Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    cj9 N = g37Var2.J.N(0);
                    if (N instanceof a37) {
                        a37 a37Var = (a37) N;
                        View view2 = a37Var.a;
                        if (z2) {
                            i5 = a37Var.A;
                        }
                        e37Var.D(i5, view2);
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
                if (((ema) this.b).a.getImageReceiver().x() != null && !((ema) this.b).a.getImageReceiver().x().j0) {
                    ((ema) this.b).a.getImageReceiver().x().J(0, false, false);
                    ((ema) this.b).a.getImageReceiver().x().D(false);
                    return;
                }
                return;
            case 15:
                s11.u((Activity) this.b, wi6.M0(2131744736, null));
                return;
            case 16:
                gac gacVar = ((Toolbar) this.b).f0;
                if (gacVar != null) {
                    t97Var = gacVar.b;
                }
                if (t97Var != null) {
                    t97Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((scc) this.b).M0(true);
                return;
        }
    }
}

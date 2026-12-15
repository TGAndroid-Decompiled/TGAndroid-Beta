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
        d27 d27Var;
        d27 d27Var2;
        boolean z;
        int i3;
        d27 d27Var3;
        int i4 = -1;
        Message message2 = null;
        p87 p87Var = null;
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
                b32Var.Y0(ii6.M0(2131752098, null));
                b32 b32Var2 = vg2Var.N1;
                b32Var2.d3 = new og2(vg2Var);
                b32Var2.X0(1, false);
                vg2Var.N1.v0();
                vg2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.E0();
                vg2Var.N1.show();
                vg2Var.O1 = new n7a(vg2Var, vg2Var.getContext());
                jo joVar = new jo(vg2Var.getContext(), true, true, true);
                vg2Var.P1 = joVar;
                joVar.setTextSize(bm.M(14.0f));
                vg2Var.P1.setText(ii6.M0(2131745171, null));
                vg2Var.P1.setGravity(17);
                jo joVar2 = vg2Var.P1;
                int i8 = eyb.xi;
                gzb.U(joVar2, i8, vg2Var.H0);
                vg2Var.O1.addView(vg2Var.P1, j3f.e(-1, -2, 17));
                n7a n7aVar = vg2Var.O1;
                int M = bm.M(0.0f);
                int i9 = eyb.X5;
                int u0 = eyb.u0(i9, vg2Var.H0);
                int o = hp2.o(eyb.u0(i8, vg2Var.H0), 76);
                gzb.R(n7aVar, eyb.g0(M, M, M, M, u0, o, o), gzb.M(i9), gzb.g(i8, 76), vg2Var.H0);
                vg2Var.O1.setOnClickListener(new gg2(vg2Var, (byte) 0));
                vg2Var.N1.y2.addView(vg2Var.O1, j3f.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                p44 p44Var = (p44) this.b;
                p54 p54Var = p44Var.G;
                ckd ckdVar = new ckd(p54Var.getContext(), (ayb) null);
                LinearLayout linearLayout = new LinearLayout(p54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                ImageView imageView = new ImageView(p54Var.getContext());
                imageView.setImageResource(2131232763);
                linearLayout.addView(imageView, j3f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(p54Var.getContext());
                jo4.u(15.0f, 2131751123, 1, textView, null);
                gzb.X(textView, eyb.h5, p54Var.a2);
                int i10 = 3;
                if (ii6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(bm.o());
                linearLayout.addView(textView, j3f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(p54Var.getContext());
                textView2.setText(bm.V2(ii6.M0(2131751122, null)));
                textView2.setTextSize(1, 15.0f);
                gzb.X(textView2, eyb.d5, p54Var.a2);
                if (ii6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, j3f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(p54Var.getContext());
                Object obj = p44Var.x;
                if (obj == null) {
                    obj = p54Var.X0;
                }
                textView3.setText(ii6.a0("EmojiSuggestionsUrl", null, 2131751121, obj));
                textView3.setTextSize(1, 15.0f);
                gzb.X(textView3, eyb.e5, p54Var.a2);
                if (ii6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, j3f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new m44(this, zArr, ckdVar));
                ((vy0) ckdVar.a).N = linearLayout;
                ckdVar.O2();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((hq4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                jj5 jj5Var = (jj5) view;
                boolean z3 = jj5Var.E;
                xz5 xz5Var = (xz5) this.b;
                if (z3) {
                    xz5Var.Z1 = null;
                    xz5Var.V1.l(jj5Var.getUid());
                    xz5Var.K1.b(jj5Var);
                    xz5Var.I0(true);
                    bm.Y3(xz5Var.j1);
                    return;
                }
                jj5 jj5Var2 = xz5Var.Z1;
                if (jj5Var2 != null) {
                    jj5Var2.a();
                }
                xz5Var.Z1 = jj5Var;
                jj5Var.b();
                return;
            case 8:
                ((ac6) this.b).e.callOnClick();
                return;
            case 9:
                ((q17) this.b).dismiss();
                return;
            case 10:
                t17 t17Var = (t17) this.b;
                b27 b27Var = t17Var.y;
                if (b27Var.N != null) {
                    b27Var.I.removeMessages(2);
                }
                b27Var.N = t17Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) b27Var.O.get(t17Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                t17Var.u(z4);
                t17Var.x.setProgress(i5);
                t17Var.v.j(i5);
                b27Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                u17 u17Var = (u17) this.b;
                p27 p27Var = u17Var.B.x.f;
                n27 n27Var = u17Var.A;
                p27Var.getClass();
                if (n27Var != null) {
                    p27.b();
                    w55 c = p27.c();
                    if (c.e instanceof e27) {
                        pd3 b = c.d.b(n27Var);
                        if (b != null && (d27Var = (d27) b.b) != null && d27Var.e) {
                            ((e27) c.e).o(Collections.singletonList(n27Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        u17Var.w.setVisibility(4);
                        u17Var.x.setVisibility(0);
                        return;
                    }
                    trb.b("There is no currently selected dynamic group route.");
                    return;
                }
                zad.f("route must not be null");
                return;
            case 12:
                y17 y17Var = (y17) this.b;
                boolean v = y17Var.v(y17Var.v);
                boolean z5 = !v;
                boolean e = y17Var.v.e();
                z17 z17Var = y17Var.I;
                if (!v) {
                    p27 p27Var2 = z17Var.x.f;
                    n27 n27Var2 = y17Var.v;
                    p27Var2.getClass();
                    if (n27Var2 != null) {
                        p27.b();
                        w55 c2 = p27.c();
                        if (c2.e instanceof e27) {
                            pd3 b2 = c2.d.b(n27Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(n27Var2) && b2 != null && (d27Var3 = (d27) b2.b) != null && d27Var3.d) {
                                ((e27) c2.e).m(n27Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + n27Var2);
                            }
                        } else {
                            trb.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        zad.f("route must not be null");
                        return;
                    }
                } else {
                    p27 p27Var3 = z17Var.x.f;
                    n27 n27Var3 = y17Var.v;
                    p27Var3.getClass();
                    if (n27Var3 != null) {
                        p27.b();
                        w55 c3 = p27.c();
                        if (c3.e instanceof e27) {
                            pd3 b3 = c3.d.b(n27Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(n27Var3) && b3 != null && ((d27Var2 = (d27) b3.b) == null || d27Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((e27) c3.e).n(n27Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + n27Var3);
                            }
                        } else {
                            trb.b("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        zad.f("route must not be null");
                        return;
                    }
                }
                y17Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(z17Var.x.r.v);
                    for (n27 n27Var4 : DesugarCollections.unmodifiableList(y17Var.v.v)) {
                        if (unmodifiableList.contains(n27Var4) != z5) {
                            t17 t17Var2 = (t17) z17Var.x.M.get(n27Var4.c);
                            if (t17Var2 instanceof y17) {
                                ((y17) t17Var2).w(z5, true);
                            }
                        }
                    }
                }
                b27 b27Var2 = z17Var.x;
                n27 n27Var5 = y17Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(b27Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (n27Var5.e()) {
                    for (n27 n27Var6 : DesugarCollections.unmodifiableList(n27Var5.v)) {
                        if (unmodifiableList2.contains(n27Var6) != z5) {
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
                if (b27Var2.j0 && DesugarCollections.unmodifiableList(b27Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!b27Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    fh9 M2 = b27Var2.J.M(0);
                    if (M2 instanceof v17) {
                        v17 v17Var = (v17) M2;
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
                if (((fka) this.b).a.getImageReceiver().y() != null && !((fka) this.b).a.getImageReceiver().y().l0) {
                    ((fka) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((fka) this.b).a.getImageReceiver().y().D(false);
                    return;
                }
                return;
            case 15:
                v11.u((Activity) this.b, ii6.M0(2131744815, null));
                return;
            case 16:
                p7c p7cVar = ((Toolbar) this.b).f0;
                if (p7cVar != null) {
                    p87Var = p7cVar.b;
                }
                if (p87Var != null) {
                    p87Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((bac) this.b).M0(true);
                return;
        }
    }
}

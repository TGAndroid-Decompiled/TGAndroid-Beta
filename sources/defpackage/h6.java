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
        t87 t87Var;
        t87 t87Var2;
        boolean z;
        int i3;
        t87 t87Var3;
        int i4 = -1;
        Message message2 = null;
        ff7 ff7Var = null;
        message2 = null;
        int i5 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ((i9) this.b).b();
                return;
            case 1:
                fe feVar = (fe) this.b;
                if (view == feVar.i && (message = feVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                feVar.z.obtainMessage(1, feVar.b).sendToTarget();
                return;
            case 2:
                jb1 jb1Var = (jb1) this.b;
                mb1 mb1Var = jb1Var.y;
                if (jb1Var.n != null && mb1Var.K) {
                    int i6 = -1;
                    int i7 = -1;
                    while (i5 < jb1Var.d) {
                        kb1 kb1Var = (kb1) jb1Var.n.get(i5, null);
                        if (kb1Var != null) {
                            if (i6 == -1) {
                                i6 = kb1Var.h;
                            }
                            i7 = kb1Var.h;
                        }
                        i5++;
                    }
                    if (i6 >= 0 && i7 >= 0) {
                        mb1Var.T = i6;
                        mb1Var.U = i7;
                        mb1Var.K0();
                        mb1Var.B0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                u51.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                return;
            case 4:
                aj2 aj2Var = (aj2) this.b;
                wx1 wx1Var = aj2Var.t1;
                y42 y42Var = new y42(wx1Var.getParentActivity(), wx1Var, false, false, false, wx1Var.getResourceProvider());
                aj2Var.Q1 = y42Var;
                y42Var.Y0(uo6.M0(2131752062, null));
                y42 y42Var2 = aj2Var.Q1;
                y42Var2.g3 = new si2(aj2Var);
                y42Var2.X0(1, false);
                aj2Var.Q1.v0();
                aj2Var.Q1.s1.getClass();
                ChatAttachAlertPhotoLayout.D0();
                aj2Var.Q1.show();
                aj2Var.R1 = new xfa(aj2Var, aj2Var.getContext());
                kp kpVar = new kp(aj2Var.getContext(), true, true, true);
                aj2Var.S1 = kpVar;
                kpVar.setTextSize(cn.M(14.0f));
                aj2Var.S1.setText(uo6.M0(2131745093, null));
                aj2Var.S1.setGravity(17);
                kp kpVar2 = aj2Var.S1;
                int i8 = d7c.xi;
                f8c.U(kpVar2, i8, aj2Var.K0);
                aj2Var.R1.addView(aj2Var.S1, eff.e(-1, -2, 17));
                xfa xfaVar = aj2Var.R1;
                int M = cn.M(0.0f);
                int i9 = d7c.X5;
                int u0 = d7c.u0(i9, aj2Var.K0);
                int p = mr2.p(d7c.u0(i8, aj2Var.K0), 76);
                f8c.R(xfaVar, d7c.h0(M, M, M, M, u0, p, p), f8c.M(i9), f8c.g(i8, 76), aj2Var.K0);
                aj2Var.R1.setOnClickListener(new ki2(aj2Var, (byte) 0));
                aj2Var.Q1.B2.addView(aj2Var.R1, eff.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                n84 n84Var = (n84) this.b;
                n94 n94Var = n84Var.J;
                wvd wvdVar = new wvd(n94Var.getContext(), (z6c) null);
                LinearLayout linearLayout = new LinearLayout(n94Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
                ImageView imageView = new ImageView(n94Var.getContext());
                imageView.setImageResource(2131232768);
                linearLayout.addView(imageView, eff.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(n94Var.getContext());
                pl4.u(15.0f, 2131751087, 1, textView, null);
                f8c.X(textView, d7c.h5, n94Var.d2);
                int i10 = 3;
                if (uo6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(cn.o());
                linearLayout.addView(textView, eff.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(n94Var.getContext());
                textView2.setText(cn.W2(uo6.M0(2131751086, null)));
                textView2.setTextSize(1, 15.0f);
                f8c.X(textView2, d7c.d5, n94Var.d2);
                if (uo6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, eff.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(n94Var.getContext());
                Object obj = n84Var.x;
                if (obj == null) {
                    obj = n94Var.a1;
                }
                textView3.setText(uo6.a0("EmojiSuggestionsUrl", null, 2131751085, obj));
                textView3.setTextSize(1, 15.0f);
                f8c.X(textView3, d7c.e5, n94Var.d2);
                if (uo6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, eff.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new k84(this, zArr, wvdVar));
                ((h01) wvdVar.b).Q = linearLayout;
                wvdVar.v1();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((dv4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                hp5 hp5Var = (hp5) view;
                boolean z3 = hp5Var.H;
                h66 h66Var = (h66) this.b;
                if (z3) {
                    h66Var.c2 = null;
                    h66Var.Y1.l(hp5Var.getUid());
                    h66Var.N1.b(hp5Var);
                    h66Var.J0(true);
                    cn.Z3(h66Var.m1);
                    return;
                }
                hp5 hp5Var2 = h66Var.c2;
                if (hp5Var2 != null) {
                    hp5Var2.a();
                }
                h66Var.c2 = hp5Var;
                hp5Var.b();
                return;
            case 8:
                ((ni6) this.b).e.callOnClick();
                return;
            case 9:
                ((g87) this.b).dismiss();
                return;
            case 10:
                j87 j87Var = (j87) this.b;
                r87 r87Var = j87Var.y;
                if (r87Var.Q != null) {
                    r87Var.L.removeMessages(2);
                }
                r87Var.Q = j87Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) r87Var.R.get(j87Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                j87Var.u(z4);
                j87Var.x.setProgress(i5);
                j87Var.v.j(i5);
                r87Var.L.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                k87 k87Var = (k87) this.b;
                g97 g97Var = k87Var.B.x.f;
                e97 e97Var = k87Var.A;
                g97Var.getClass();
                if (e97Var != null) {
                    g97.b();
                    sb5 c = g97.c();
                    if (c.e instanceof u87) {
                        ci3 b = c.d.b(e97Var);
                        if (b != null && (t87Var = (t87) b.a) != null && t87Var.e) {
                            ((u87) c.e).o(Collections.singletonList(e97Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        k87Var.w.setVisibility(4);
                        k87Var.x.setVisibility(0);
                        return;
                    }
                    qac.g("There is no currently selected dynamic group route.");
                    return;
                }
                pod.j("route must not be null");
                return;
            case 12:
                o87 o87Var = (o87) this.b;
                boolean v = o87Var.v(o87Var.v);
                boolean z5 = !v;
                boolean e = o87Var.v.e();
                p87 p87Var = o87Var.I;
                if (!v) {
                    g97 g97Var2 = p87Var.x.f;
                    e97 e97Var2 = o87Var.v;
                    g97Var2.getClass();
                    if (e97Var2 != null) {
                        g97.b();
                        sb5 c2 = g97.c();
                        if (c2.e instanceof u87) {
                            ci3 b2 = c2.d.b(e97Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(e97Var2) && b2 != null && (t87Var3 = (t87) b2.a) != null && t87Var3.d) {
                                ((u87) c2.e).m(e97Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + e97Var2);
                            }
                        } else {
                            qac.g("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        pod.j("route must not be null");
                        return;
                    }
                } else {
                    g97 g97Var3 = p87Var.x.f;
                    e97 e97Var3 = o87Var.v;
                    g97Var3.getClass();
                    if (e97Var3 != null) {
                        g97.b();
                        sb5 c3 = g97.c();
                        if (c3.e instanceof u87) {
                            ci3 b3 = c3.d.b(e97Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(e97Var3) && b3 != null && ((t87Var2 = (t87) b3.a) == null || t87Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((u87) c3.e).n(e97Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + e97Var3);
                            }
                        } else {
                            qac.g("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        pod.j("route must not be null");
                        return;
                    }
                }
                o87Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(p87Var.x.r.v);
                    for (e97 e97Var4 : DesugarCollections.unmodifiableList(o87Var.v.v)) {
                        if (unmodifiableList.contains(e97Var4) != z5) {
                            j87 j87Var2 = (j87) p87Var.x.P.get(e97Var4.c);
                            if (j87Var2 instanceof o87) {
                                ((o87) j87Var2).w(z5, true);
                            }
                        }
                    }
                }
                r87 r87Var2 = p87Var.x;
                e97 e97Var5 = o87Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(r87Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (e97Var5.e()) {
                    for (e97 e97Var6 : DesugarCollections.unmodifiableList(e97Var5.v)) {
                        if (unmodifiableList2.contains(e97Var6) != z5) {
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
                if (r87Var2.m0 && DesugarCollections.unmodifiableList(r87Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!r87Var2.m0 || max < 2) ? false : false;
                if (z != z2) {
                    vo9 N = r87Var2.M.N(0);
                    if (N instanceof l87) {
                        l87 l87Var = (l87) N;
                        View view2 = l87Var.a;
                        if (z2) {
                            i5 = l87Var.A;
                        }
                        p87Var.D(i5, view2);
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
                if (((vsa) this.b).a.getImageReceiver().x() != null && !((vsa) this.b).a.getImageReceiver().x().m0) {
                    ((vsa) this.b).a.getImageReceiver().x().J(0, false, false);
                    ((vsa) this.b).a.getImageReceiver().x().D(false);
                    return;
                }
                return;
            case 15:
                k31.u((Activity) this.b, uo6.M0(2131744708, null));
                return;
            case 16:
                ugc ugcVar = ((Toolbar) this.b).i0;
                if (ugcVar != null) {
                    ff7Var = ugcVar.b;
                }
                if (ff7Var != null) {
                    ff7Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((gjc) this.b).T0(true);
                return;
        }
    }
}

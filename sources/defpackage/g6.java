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
        ey6 ey6Var;
        ey6 ey6Var2;
        boolean z;
        int i3;
        ey6 ey6Var3;
        int i4 = -1;
        Message message2 = null;
        p47 p47Var = null;
        message2 = null;
        int i5 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ((f9) this.b).b();
                return;
            case 1:
                tc tcVar = (tc) this.b;
                if (view == tcVar.i && (message = tcVar.k) != null) {
                    message2 = Message.obtain(message);
                }
                if (message2 != null) {
                    message2.sendToTarget();
                }
                tcVar.z.obtainMessage(1, tcVar.b).sendToTarget();
                return;
            case 2:
                i81 i81Var = (i81) this.b;
                l81 l81Var = i81Var.y;
                if (i81Var.n != null && l81Var.H) {
                    int i6 = -1;
                    int i7 = -1;
                    while (i5 < i81Var.d) {
                        j81 j81Var = (j81) i81Var.n.get(i5, null);
                        if (j81Var != null) {
                            if (i6 == -1) {
                                i6 = j81Var.h;
                            }
                            i7 = j81Var.h;
                        }
                        i5++;
                    }
                    if (i6 >= 0 && i7 >= 0) {
                        l81Var.Q = i6;
                        l81Var.R = i7;
                        l81Var.B0();
                        l81Var.s0();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                w21.e();
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b).getSwipeBack().b(true);
                return;
            case 4:
                ye2 ye2Var = (ye2) this.b;
                cv1 cv1Var = ye2Var.u1;
                s12 s12Var = new s12(cv1Var.getParentActivity(), cv1Var, false, false, false, cv1Var.getResourceProvider());
                ye2Var.R1 = s12Var;
                s12Var.n = true;
                s12Var.w1(xd6.M0(2131752096, null));
                s12 s12Var2 = ye2Var.R1;
                s12Var2.W3 = new re2(ye2Var);
                s12Var2.u1(1, false);
                ye2Var.R1.a1();
                ye2Var.R1.d2.getClass();
                ChatAttachAlertPhotoLayout.i0();
                ye2Var.R1.show();
                ye2Var.S1 = new st(ye2Var, ye2Var.getContext());
                in inVar = new in(ye2Var.getContext(), true, true, true);
                ye2Var.T1 = inVar;
                inVar.setTextSize(hl.M(14.0f));
                ye2Var.T1.setText(xd6.M0(2131745257, null));
                ye2Var.T1.setGravity(17);
                in inVar2 = ye2Var.T1;
                int i8 = xrb.Fi;
                vsb.U(inVar2, i8, ye2Var.J0);
                ye2Var.S1.addView(ye2Var.T1, rwe.e(-1, -2, 17));
                st stVar = ye2Var.S1;
                int M = hl.M(0.0f);
                int i9 = xrb.d6;
                int v0 = xrb.v0(i9, ye2Var.J0);
                int o = fn2.o(xrb.v0(i8, ye2Var.J0), 76);
                vsb.R(stVar, xrb.i0(M, M, M, M, v0, o, o), vsb.M(i9), vsb.g(i8, 76), ye2Var.J0);
                ye2Var.S1.setOnClickListener(new je2(ye2Var, (byte) 0));
                ye2Var.R1.o3.addView(ye2Var.S1, rwe.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                a24 a24Var = (a24) this.b;
                a34 a34Var = a24Var.G;
                pdd pddVar = new pdd(a34Var.getContext(), (trb) null);
                LinearLayout linearLayout = new LinearLayout(a34Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(hl.M(21.0f), 0, hl.M(21.0f), 0);
                ImageView imageView = new ImageView(a34Var.getContext());
                imageView.setImageResource(2131232755);
                linearLayout.addView(imageView, rwe.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(a34Var.getContext());
                se4.v(15.0f, 2131751121, 1, textView, null);
                vsb.X(textView, xrb.n5, a34Var.a2);
                int i10 = 3;
                if (xd6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(hl.o());
                linearLayout.addView(textView, rwe.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(a34Var.getContext());
                textView2.setText(hl.T2(xd6.M0(2131751120, null)));
                textView2.setTextSize(1, 15.0f);
                vsb.X(textView2, xrb.j5, a34Var.a2);
                if (xd6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, rwe.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(a34Var.getContext());
                Object obj = a24Var.x;
                if (obj == null) {
                    obj = a34Var.X0;
                }
                textView3.setText(xd6.a0("EmojiSuggestionsUrl", null, 2131751119, obj));
                textView3.setTextSize(1, 15.0f);
                vsb.X(textView3, xrb.k5, a34Var.a2);
                if (xd6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, rwe.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new x14(this, zArr, pddVar));
                ((nx0) pddVar.b).O = linearLayout;
                pddVar.p1();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((ln4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                bf5 bf5Var = (bf5) view;
                boolean z3 = bf5Var.E;
                ov5 ov5Var = (ov5) this.b;
                if (z3) {
                    ov5Var.d2 = null;
                    ov5Var.Z1.l(bf5Var.getUid());
                    ov5Var.O1.b(bf5Var);
                    ov5Var.O0(true);
                    hl.W3(ov5Var.n1);
                    return;
                }
                bf5 bf5Var2 = ov5Var.d2;
                if (bf5Var2 != null) {
                    bf5Var2.a();
                }
                ov5Var.d2 = bf5Var;
                bf5Var.b();
                return;
            case 8:
                ((p76) this.b).e.callOnClick();
                return;
            case 9:
                ((rx6) this.b).dismiss();
                return;
            case 10:
                ux6 ux6Var = (ux6) this.b;
                cy6 cy6Var = ux6Var.y;
                if (cy6Var.N != null) {
                    cy6Var.I.removeMessages(2);
                }
                cy6Var.N = ux6Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) cy6Var.O.get(ux6Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                ux6Var.u(z4);
                ux6Var.x.setProgress(i5);
                ux6Var.v.j(i5);
                cy6Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                vx6 vx6Var = (vx6) this.b;
                qy6 qy6Var = vx6Var.B.x.f;
                oy6 oy6Var = vx6Var.A;
                qy6Var.getClass();
                if (oy6Var != null) {
                    qy6.b();
                    s15 c = qy6.c();
                    if (c.e instanceof fy6) {
                        zh4 b = c.d.b(oy6Var);
                        if (b != null && (ey6Var = (ey6) b.b) != null && ey6Var.e) {
                            ((fy6) c.e).o(Collections.singletonList(oy6Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        vx6Var.w.setVisibility(4);
                        vx6Var.x.setVisibility(0);
                        return;
                    }
                    llb.g("There is no currently selected dynamic group route.");
                    return;
                }
                p4d.j("route must not be null");
                return;
            case 12:
                zx6 zx6Var = (zx6) this.b;
                boolean v = zx6Var.v(zx6Var.v);
                boolean z5 = !v;
                boolean e = zx6Var.v.e();
                ay6 ay6Var = zx6Var.I;
                if (!v) {
                    qy6 qy6Var2 = ay6Var.x.f;
                    oy6 oy6Var2 = zx6Var.v;
                    qy6Var2.getClass();
                    if (oy6Var2 != null) {
                        qy6.b();
                        s15 c2 = qy6.c();
                        if (c2.e instanceof fy6) {
                            zh4 b2 = c2.d.b(oy6Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(oy6Var2) && b2 != null && (ey6Var3 = (ey6) b2.b) != null && ey6Var3.d) {
                                ((fy6) c2.e).m(oy6Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + oy6Var2);
                            }
                        } else {
                            llb.g("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        p4d.j("route must not be null");
                        return;
                    }
                } else {
                    qy6 qy6Var3 = ay6Var.x.f;
                    oy6 oy6Var3 = zx6Var.v;
                    qy6Var3.getClass();
                    if (oy6Var3 != null) {
                        qy6.b();
                        s15 c3 = qy6.c();
                        if (c3.e instanceof fy6) {
                            zh4 b3 = c3.d.b(oy6Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(oy6Var3) && b3 != null && ((ey6Var2 = (ey6) b3.b) == null || ey6Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((fy6) c3.e).n(oy6Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + oy6Var3);
                            }
                        } else {
                            llb.g("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        p4d.j("route must not be null");
                        return;
                    }
                }
                zx6Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(ay6Var.x.r.v);
                    for (oy6 oy6Var4 : DesugarCollections.unmodifiableList(zx6Var.v.v)) {
                        if (unmodifiableList.contains(oy6Var4) != z5) {
                            ux6 ux6Var2 = (ux6) ay6Var.x.M.get(oy6Var4.c);
                            if (ux6Var2 instanceof zx6) {
                                ((zx6) ux6Var2).w(z5, true);
                            }
                        }
                    }
                }
                cy6 cy6Var2 = ay6Var.x;
                oy6 oy6Var5 = zx6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(cy6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (oy6Var5.e()) {
                    for (oy6 oy6Var6 : DesugarCollections.unmodifiableList(oy6Var5.v)) {
                        if (unmodifiableList2.contains(oy6Var6) != z5) {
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
                if (cy6Var2.j0 && DesugarCollections.unmodifiableList(cy6Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!cy6Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    ub9 L = cy6Var2.J.L(0);
                    if (L instanceof wx6) {
                        wx6 wx6Var = (wx6) L;
                        View view2 = wx6Var.a;
                        if (z2) {
                            i5 = wx6Var.A;
                        }
                        ay6Var.D(i5, view2);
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
                if (((rea) this.b).a.getImageReceiver().y() != null && !((rea) this.b).a.getImageReceiver().y().l0) {
                    ((rea) this.b).a.getImageReceiver().y().I(0, false, false);
                    ((rea) this.b).a.getImageReceiver().y().C(false);
                    return;
                }
                return;
            case 15:
                n01.u((Activity) this.b, xd6.M0(2131744904, null));
                return;
            case 16:
                c1c c1cVar = ((Toolbar) this.b).f0;
                if (c1cVar != null) {
                    p47Var = c1cVar.b;
                }
                if (p47Var != null) {
                    p47Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((r3c) this.b).K0(true);
                return;
        }
    }
}

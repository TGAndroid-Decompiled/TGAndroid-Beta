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
        cx6 cx6Var;
        cx6 cx6Var2;
        boolean z;
        int i3;
        cx6 cx6Var3;
        int i4 = -1;
        Message message2 = null;
        n37 n37Var = null;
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
                        l81Var.r0();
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
                xe2 xe2Var = (xe2) this.b;
                cv1 cv1Var = xe2Var.u1;
                s12 s12Var = new s12(cv1Var.getParentActivity(), cv1Var, false, false, false, cv1Var.getResourceProvider());
                xe2Var.R1 = s12Var;
                s12Var.n = true;
                s12Var.w1(sc6.M0(2131752096, null));
                s12 s12Var2 = xe2Var.R1;
                s12Var2.W3 = new qe2(xe2Var);
                s12Var2.u1(1, false);
                xe2Var.R1.a1();
                xe2Var.R1.d2.g0();
                xe2Var.R1.show();
                xe2Var.S1 = new st(xe2Var, xe2Var.getContext());
                hn hnVar = new hn(xe2Var.getContext(), true, true, true);
                xe2Var.T1 = hnVar;
                hnVar.setTextSize(gl.M(14.0f));
                xe2Var.T1.setText(sc6.M0(2131745257, null));
                xe2Var.T1.setGravity(17);
                hn hnVar2 = xe2Var.T1;
                int i8 = pqb.Fi;
                nrb.U(hnVar2, i8, xe2Var.J0);
                xe2Var.S1.addView(xe2Var.T1, que.e(-1, -2, 17));
                st stVar = xe2Var.S1;
                int M = gl.M(0.0f);
                int i9 = pqb.d6;
                int v0 = pqb.v0(i9, xe2Var.J0);
                int o = en2.o(pqb.v0(i8, xe2Var.J0), 76);
                nrb.R(stVar, pqb.i0(M, M, M, M, v0, o, o), nrb.M(i9), nrb.g(i8, 76), xe2Var.J0);
                xe2Var.S1.setOnClickListener(new ie2(xe2Var, (byte) 0));
                xe2Var.R1.o3.addView(xe2Var.S1, que.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                x14 x14Var = (x14) this.b;
                x24 x24Var = x14Var.G;
                wbd wbdVar = new wbd(x24Var.getContext(), (kqb) null);
                LinearLayout linearLayout = new LinearLayout(x24Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
                ImageView imageView = new ImageView(x24Var.getContext());
                imageView.setImageResource(2131232755);
                linearLayout.addView(imageView, que.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(x24Var.getContext());
                me4.u(15.0f, 2131751121, 1, textView, null);
                nrb.X(textView, pqb.n5, x24Var.a2);
                int i10 = 3;
                if (sc6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(gl.o());
                linearLayout.addView(textView, que.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(x24Var.getContext());
                textView2.setText(gl.T2(sc6.M0(2131751120, null)));
                textView2.setTextSize(1, 15.0f);
                nrb.X(textView2, pqb.j5, x24Var.a2);
                if (sc6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, que.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(x24Var.getContext());
                Object obj = x14Var.x;
                if (obj == null) {
                    obj = x24Var.X0;
                }
                textView3.setText(sc6.a0("EmojiSuggestionsUrl", null, 2131751119, obj));
                textView3.setTextSize(1, 15.0f);
                nrb.X(textView3, pqb.k5, x24Var.a2);
                if (sc6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, que.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new u14(this, zArr, wbdVar));
                ((nx0) wbdVar.b).O = linearLayout;
                wbdVar.o1();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((gn4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                xd5 xd5Var = (xd5) view;
                boolean z3 = xd5Var.E;
                lu5 lu5Var = (lu5) this.b;
                if (z3) {
                    lu5Var.d2 = null;
                    lu5Var.Z1.l(xd5Var.getUid());
                    lu5Var.O1.b(xd5Var);
                    lu5Var.O0(true);
                    gl.W3(lu5Var.n1);
                    return;
                }
                xd5 xd5Var2 = lu5Var.d2;
                if (xd5Var2 != null) {
                    xd5Var2.a();
                }
                lu5Var.d2 = xd5Var;
                xd5Var.b();
                return;
            case 8:
                ((l66) this.b).e.callOnClick();
                return;
            case 9:
                ((pw6) this.b).dismiss();
                return;
            case 10:
                sw6 sw6Var = (sw6) this.b;
                ax6 ax6Var = sw6Var.y;
                if (ax6Var.N != null) {
                    ax6Var.I.removeMessages(2);
                }
                ax6Var.N = sw6Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) ax6Var.O.get(sw6Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                sw6Var.u(z4);
                sw6Var.x.setProgress(i5);
                sw6Var.v.j(i5);
                ax6Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                tw6 tw6Var = (tw6) this.b;
                px6 px6Var = tw6Var.B.x.f;
                nx6 nx6Var = tw6Var.A;
                px6Var.getClass();
                if (nx6Var != null) {
                    px6.b();
                    x05 c = px6.c();
                    if (c.e instanceof dx6) {
                        e44 b = c.d.b(nx6Var);
                        if (b != null && (cx6Var = (cx6) b.b) != null && cx6Var.e) {
                            ((dx6) c.e).o(Collections.singletonList(nx6Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        tw6Var.w.setVisibility(4);
                        tw6Var.x.setVisibility(0);
                        return;
                    }
                    wtb.i("There is no currently selected dynamic group route.");
                    return;
                }
                m6d.h("route must not be null");
                return;
            case 12:
                xw6 xw6Var = (xw6) this.b;
                boolean v = xw6Var.v(xw6Var.v);
                boolean z5 = !v;
                boolean e = xw6Var.v.e();
                yw6 yw6Var = xw6Var.I;
                if (!v) {
                    px6 px6Var2 = yw6Var.x.f;
                    nx6 nx6Var2 = xw6Var.v;
                    px6Var2.getClass();
                    if (nx6Var2 != null) {
                        px6.b();
                        x05 c2 = px6.c();
                        if (c2.e instanceof dx6) {
                            e44 b2 = c2.d.b(nx6Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(nx6Var2) && b2 != null && (cx6Var3 = (cx6) b2.b) != null && cx6Var3.d) {
                                ((dx6) c2.e).m(nx6Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + nx6Var2);
                            }
                        } else {
                            wtb.i("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        m6d.h("route must not be null");
                        return;
                    }
                } else {
                    px6 px6Var3 = yw6Var.x.f;
                    nx6 nx6Var3 = xw6Var.v;
                    px6Var3.getClass();
                    if (nx6Var3 != null) {
                        px6.b();
                        x05 c3 = px6.c();
                        if (c3.e instanceof dx6) {
                            e44 b3 = c3.d.b(nx6Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(nx6Var3) && b3 != null && ((cx6Var2 = (cx6) b3.b) == null || cx6Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((dx6) c3.e).n(nx6Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + nx6Var3);
                            }
                        } else {
                            wtb.i("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        m6d.h("route must not be null");
                        return;
                    }
                }
                xw6Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(yw6Var.x.r.v);
                    for (nx6 nx6Var4 : DesugarCollections.unmodifiableList(xw6Var.v.v)) {
                        if (unmodifiableList.contains(nx6Var4) != z5) {
                            sw6 sw6Var2 = (sw6) yw6Var.x.M.get(nx6Var4.c);
                            if (sw6Var2 instanceof xw6) {
                                ((xw6) sw6Var2).w(z5, true);
                            }
                        }
                    }
                }
                ax6 ax6Var2 = yw6Var.x;
                nx6 nx6Var5 = xw6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(ax6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (nx6Var5.e()) {
                    for (nx6 nx6Var6 : DesugarCollections.unmodifiableList(nx6Var5.v)) {
                        if (unmodifiableList2.contains(nx6Var6) != z5) {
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
                if (ax6Var2.j0 && DesugarCollections.unmodifiableList(ax6Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!ax6Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    na9 L = ax6Var2.J.L(0);
                    if (L instanceof uw6) {
                        uw6 uw6Var = (uw6) L;
                        View view2 = uw6Var.a;
                        if (z2) {
                            i5 = uw6Var.A;
                        }
                        yw6Var.D(i5, view2);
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
                if (((lda) this.b).a.getImageReceiver().y() != null && !((lda) this.b).a.getImageReceiver().y().l0) {
                    ((lda) this.b).a.getImageReceiver().y().I(0, false, false);
                    ((lda) this.b).a.getImageReceiver().y().C(false);
                    return;
                }
                return;
            case 15:
                n01.u((Activity) this.b, sc6.M0(2131744904, null));
                return;
            case 16:
                vzb vzbVar = ((Toolbar) this.b).f0;
                if (vzbVar != null) {
                    n37Var = vzbVar.b;
                }
                if (n37Var != null) {
                    n37Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((k2c) this.b).K0(true);
                return;
        }
    }
}

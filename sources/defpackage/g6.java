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
        bz6 bz6Var;
        bz6 bz6Var2;
        boolean z;
        int i3;
        bz6 bz6Var3;
        int i4 = -1;
        Message message2 = null;
        n57 n57Var = null;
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
                        x81Var.C0();
                        x81Var.t0();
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
                j22Var.Y0(ue6.M0(2131752096, null));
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
                rf2Var.P1.setText(ue6.M0(2131745255, null));
                rf2Var.P1.setGravity(17);
                hn hnVar2 = rf2Var.P1;
                int i8 = etb.Fi;
                cub.U(hnVar2, i8, rf2Var.H0);
                rf2Var.O1.addView(rf2Var.P1, vxe.e(-1, -2, 17));
                rt rtVar = rf2Var.O1;
                int M = gl.M(0.0f);
                int i9 = etb.d6;
                int v0 = etb.v0(i9, rf2Var.H0);
                int o = yn2.o(etb.v0(i8, rf2Var.H0), 76);
                cub.R(rtVar, etb.i0(M, M, M, M, v0, o, o), cub.M(i9), cub.g(i8, 76), rf2Var.H0);
                rf2Var.O1.setOnClickListener(new cf2(rf2Var, (byte) 0));
                rf2Var.N1.y2.addView(rf2Var.O1, vxe.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                w24 w24Var = (w24) this.b;
                w34 w34Var = w24Var.G;
                sed sedVar = new sed(w34Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(w34Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
                ImageView imageView = new ImageView(w34Var.getContext());
                imageView.setImageResource(2131232756);
                linearLayout.addView(imageView, vxe.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(w34Var.getContext());
                nf4.v(15.0f, 2131751121, 1, textView, null);
                cub.X(textView, etb.n5, w34Var.a2);
                int i10 = 3;
                if (ue6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(gl.o());
                linearLayout.addView(textView, vxe.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(w34Var.getContext());
                textView2.setText(gl.T2(ue6.M0(2131751120, null)));
                textView2.setTextSize(1, 15.0f);
                cub.X(textView2, etb.j5, w34Var.a2);
                if (ue6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, vxe.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(w34Var.getContext());
                Object obj = w24Var.x;
                if (obj == null) {
                    obj = w34Var.X0;
                }
                textView3.setText(ue6.a0("EmojiSuggestionsUrl", null, 2131751119, obj));
                textView3.setTextSize(1, 15.0f);
                cub.X(textView3, etb.k5, w34Var.a2);
                if (ue6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, vxe.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new t24(this, zArr, sedVar));
                ((yx0) sedVar.a).N = linearLayout;
                sedVar.W0();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((io4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                zf5 zf5Var = (zf5) view;
                boolean z3 = zf5Var.E;
                mw5 mw5Var = (mw5) this.b;
                if (z3) {
                    mw5Var.Z1 = null;
                    mw5Var.V1.l(zf5Var.getUid());
                    mw5Var.K1.b(zf5Var);
                    mw5Var.I0(true);
                    gl.W3(mw5Var.j1);
                    return;
                }
                zf5 zf5Var2 = mw5Var.Z1;
                if (zf5Var2 != null) {
                    zf5Var2.a();
                }
                mw5Var.Z1 = zf5Var;
                zf5Var.b();
                return;
            case 8:
                ((l86) this.b).e.callOnClick();
                return;
            case 9:
                ((oy6) this.b).dismiss();
                return;
            case 10:
                ry6 ry6Var = (ry6) this.b;
                zy6 zy6Var = ry6Var.y;
                if (zy6Var.N != null) {
                    zy6Var.I.removeMessages(2);
                }
                zy6Var.N = ry6Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) zy6Var.O.get(ry6Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                ry6Var.u(z4);
                ry6Var.x.setProgress(i5);
                ry6Var.v.j(i5);
                zy6Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                sy6 sy6Var = (sy6) this.b;
                oz6 oz6Var = sy6Var.B.x.f;
                mz6 mz6Var = sy6Var.A;
                oz6Var.getClass();
                if (mz6Var != null) {
                    oz6.b();
                    p25 c = oz6.c();
                    if (c.e instanceof cz6) {
                        sq3 b = c.d.b(mz6Var);
                        if (b != null && (bz6Var = (bz6) b.a) != null && bz6Var.e) {
                            ((cz6) c.e).o(Collections.singletonList(mz6Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        sy6Var.w.setVisibility(4);
                        sy6Var.x.setVisibility(0);
                        return;
                    }
                    rmb.g("There is no currently selected dynamic group route.");
                    return;
                }
                u5d.j("route must not be null");
                return;
            case 12:
                wy6 wy6Var = (wy6) this.b;
                boolean v = wy6Var.v(wy6Var.v);
                boolean z5 = !v;
                boolean e = wy6Var.v.e();
                xy6 xy6Var = wy6Var.I;
                if (!v) {
                    oz6 oz6Var2 = xy6Var.x.f;
                    mz6 mz6Var2 = wy6Var.v;
                    oz6Var2.getClass();
                    if (mz6Var2 != null) {
                        oz6.b();
                        p25 c2 = oz6.c();
                        if (c2.e instanceof cz6) {
                            sq3 b2 = c2.d.b(mz6Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(mz6Var2) && b2 != null && (bz6Var3 = (bz6) b2.a) != null && bz6Var3.d) {
                                ((cz6) c2.e).m(mz6Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + mz6Var2);
                            }
                        } else {
                            rmb.g("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        u5d.j("route must not be null");
                        return;
                    }
                } else {
                    oz6 oz6Var3 = xy6Var.x.f;
                    mz6 mz6Var3 = wy6Var.v;
                    oz6Var3.getClass();
                    if (mz6Var3 != null) {
                        oz6.b();
                        p25 c3 = oz6.c();
                        if (c3.e instanceof cz6) {
                            sq3 b3 = c3.d.b(mz6Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(mz6Var3) && b3 != null && ((bz6Var2 = (bz6) b3.a) == null || bz6Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((cz6) c3.e).n(mz6Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + mz6Var3);
                            }
                        } else {
                            rmb.g("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        u5d.j("route must not be null");
                        return;
                    }
                }
                wy6Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(xy6Var.x.r.v);
                    for (mz6 mz6Var4 : DesugarCollections.unmodifiableList(wy6Var.v.v)) {
                        if (unmodifiableList.contains(mz6Var4) != z5) {
                            ry6 ry6Var2 = (ry6) xy6Var.x.M.get(mz6Var4.c);
                            if (ry6Var2 instanceof wy6) {
                                ((wy6) ry6Var2).w(z5, true);
                            }
                        }
                    }
                }
                zy6 zy6Var2 = xy6Var.x;
                mz6 mz6Var5 = wy6Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(zy6Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (mz6Var5.e()) {
                    for (mz6 mz6Var6 : DesugarCollections.unmodifiableList(mz6Var5.v)) {
                        if (unmodifiableList2.contains(mz6Var6) != z5) {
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
                if (zy6Var2.j0 && DesugarCollections.unmodifiableList(zy6Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!zy6Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    zc9 L = zy6Var2.J.L(0);
                    if (L instanceof ty6) {
                        ty6 ty6Var = (ty6) L;
                        View view2 = ty6Var.a;
                        if (z2) {
                            i5 = ty6Var.A;
                        }
                        xy6Var.D(i5, view2);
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
                if (((wfa) this.b).a.getImageReceiver().y() != null && !((wfa) this.b).a.getImageReceiver().y().l0) {
                    ((wfa) this.b).a.getImageReceiver().y().I(0, false, false);
                    ((wfa) this.b).a.getImageReceiver().y().C(false);
                    return;
                }
                return;
            case 15:
                y01.u((Activity) this.b, ue6.M0(2131744902, null));
                return;
            case 16:
                l2c l2cVar = ((Toolbar) this.b).f0;
                if (l2cVar != null) {
                    n57Var = l2cVar.b;
                }
                if (n57Var != null) {
                    n57Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((y4c) this.b).L0(true);
                return;
        }
    }
}

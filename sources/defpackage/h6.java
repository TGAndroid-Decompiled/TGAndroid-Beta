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
        r17 r17Var;
        r17 r17Var2;
        boolean z;
        int i3;
        r17 r17Var3;
        int i4 = -1;
        Message message2 = null;
        c87 c87Var = null;
        message2 = null;
        int i5 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ((h9) this.b).b();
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
                        v91Var.C0();
                        v91Var.t0();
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
                ng2 ng2Var = (ng2) this.b;
                kw1 kw1Var = ng2Var.q1;
                f32 f32Var = new f32(kw1Var.getParentActivity(), kw1Var, false, false, false, kw1Var.getResourceProvider());
                ng2Var.N1 = f32Var;
                f32Var.Y0(kh6.M0(2131752097, null));
                f32 f32Var2 = ng2Var.N1;
                f32Var2.d3 = new gg2(ng2Var);
                f32Var2.X0(1, false);
                ng2Var.N1.v0();
                ng2Var.N1.p1.getClass();
                ChatAttachAlertPhotoLayout.x0();
                ng2Var.N1.show();
                ng2Var.O1 = new pu(ng2Var, ng2Var.getContext());
                io ioVar = new io(ng2Var.getContext(), true, true, true);
                ng2Var.P1 = ioVar;
                ioVar.setTextSize(bm.M(14.0f));
                ng2Var.P1.setText(kh6.M0(2131745201, null));
                ng2Var.P1.setGravity(17);
                io ioVar2 = ng2Var.P1;
                int i8 = nwb.Di;
                lxb.U(ioVar2, i8, ng2Var.H0);
                ng2Var.O1.addView(ng2Var.P1, k1f.e(-1, -2, 17));
                pu puVar = ng2Var.O1;
                int M = bm.M(0.0f);
                int i9 = nwb.d6;
                int w0 = nwb.w0(i9, ng2Var.H0);
                int o = vo2.o(nwb.w0(i8, ng2Var.H0), 76);
                lxb.R(puVar, nwb.i0(M, M, M, M, w0, o, o), lxb.M(i9), lxb.g(i8, 76), ng2Var.H0);
                ng2Var.O1.setOnClickListener(new yf2(ng2Var, (byte) 0));
                ng2Var.N1.y2.addView(ng2Var.O1, k1f.e(-1, -2, 80));
                return;
            case 5:
                boolean[] zArr = new boolean[1];
                a44 a44Var = (a44) this.b;
                a54 a54Var = a44Var.G;
                oo6 oo6Var = new oo6(a54Var.getContext(), null);
                LinearLayout linearLayout = new LinearLayout(a54Var.getContext());
                linearLayout.setOrientation(1);
                linearLayout.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                ImageView imageView = new ImageView(a54Var.getContext());
                imageView.setImageResource(2131232763);
                linearLayout.addView(imageView, k1f.t(-2, -2, 49, 0, 15, 0, 0));
                TextView textView = new TextView(a54Var.getContext());
                bh4.u(15.0f, 2131751122, 1, textView, null);
                lxb.X(textView, nwb.n5, a54Var.a2);
                int i10 = 3;
                if (kh6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView.setGravity(i);
                textView.setTypeface(bm.o());
                linearLayout.addView(textView, k1f.t(-2, -2, 51, 0, 24, 0, 0));
                TextView textView2 = new TextView(a54Var.getContext());
                textView2.setText(bm.V2(kh6.M0(2131751121, null)));
                textView2.setTextSize(1, 15.0f);
                lxb.X(textView2, nwb.j5, a54Var.a2);
                if (kh6.a0) {
                    i2 = 5;
                } else {
                    i2 = 3;
                }
                textView2.setGravity(i2);
                linearLayout.addView(textView2, k1f.t(-2, -2, 51, 0, 11, 0, 0));
                TextView textView3 = new TextView(a54Var.getContext());
                Object obj = a44Var.x;
                if (obj == null) {
                    obj = a54Var.X0;
                }
                textView3.setText(kh6.a0("EmojiSuggestionsUrl", null, 2131751120, obj));
                textView3.setTextSize(1, 15.0f);
                lxb.X(textView3, nwb.k5, a54Var.a2);
                if (kh6.a0) {
                    i10 = 5;
                }
                textView3.setGravity(i10);
                linearLayout.addView(textView3, k1f.t(-2, -2, 51, 0, 18, 0, 16));
                textView3.setOnClickListener(new x34(this, zArr, oo6Var));
                ((vy0) oo6Var.a).N = linearLayout;
                oo6Var.P0();
                return;
            case 6:
                if ((view.getTag() instanceof MenuItem) && (onMenuItemClickListener = ((tp4) this.b).K) != null) {
                    onMenuItemClickListener.onMenuItemClick((MenuItem) view.getTag());
                    return;
                }
                return;
            case 7:
                mi5 mi5Var = (mi5) view;
                boolean z3 = mi5Var.E;
                az5 az5Var = (az5) this.b;
                if (z3) {
                    az5Var.Z1 = null;
                    az5Var.V1.l(mi5Var.getUid());
                    az5Var.K1.b(mi5Var);
                    az5Var.I0(true);
                    bm.Y3(az5Var.j1);
                    return;
                }
                mi5 mi5Var2 = az5Var.Z1;
                if (mi5Var2 != null) {
                    mi5Var2.a();
                }
                az5Var.Z1 = mi5Var;
                mi5Var.b();
                return;
            case 8:
                ((cb6) this.b).e.callOnClick();
                return;
            case 9:
                ((e17) this.b).dismiss();
                return;
            case 10:
                h17 h17Var = (h17) this.b;
                p17 p17Var = h17Var.y;
                if (p17Var.N != null) {
                    p17Var.I.removeMessages(2);
                }
                p17Var.N = h17Var.v;
                boolean isActivated = view.isActivated();
                boolean z4 = !isActivated;
                if (isActivated) {
                    Integer num = (Integer) p17Var.O.get(h17Var.v.c);
                    if (num == null) {
                        i5 = 1;
                    } else {
                        i5 = Math.max(1, num.intValue());
                    }
                }
                h17Var.u(z4);
                h17Var.x.setProgress(i5);
                h17Var.v.j(i5);
                p17Var.I.sendEmptyMessageDelayed(2, 500L);
                return;
            case 11:
                i17 i17Var = (i17) this.b;
                d27 d27Var = i17Var.B.x.f;
                b27 b27Var = i17Var.A;
                d27Var.getClass();
                if (b27Var != null) {
                    d27.b();
                    e55 c = d27.c();
                    if (c.e instanceof s17) {
                        tm4 b = c.d.b(b27Var);
                        if (b != null && (r17Var = (r17) b.b) != null && r17Var.e) {
                            ((s17) c.e).o(Collections.singletonList(b27Var.b));
                        } else {
                            Log.w("GlobalMediaRouter", "Ignoring attempt to transfer to a non-transferable route.");
                        }
                        i17Var.w.setVisibility(4);
                        i17Var.x.setVisibility(0);
                        return;
                    }
                    bqb.d("There is no currently selected dynamic group route.");
                    return;
                }
                c9d.i("route must not be null");
                return;
            case 12:
                m17 m17Var = (m17) this.b;
                boolean v = m17Var.v(m17Var.v);
                boolean z5 = !v;
                boolean e = m17Var.v.e();
                n17 n17Var = m17Var.I;
                if (!v) {
                    d27 d27Var2 = n17Var.x.f;
                    b27 b27Var2 = m17Var.v;
                    d27Var2.getClass();
                    if (b27Var2 != null) {
                        d27.b();
                        e55 c2 = d27.c();
                        if (c2.e instanceof s17) {
                            tm4 b2 = c2.d.b(b27Var2);
                            if (!DesugarCollections.unmodifiableList(c2.d.v).contains(b27Var2) && b2 != null && (r17Var3 = (r17) b2.b) != null && r17Var3.d) {
                                ((s17) c2.e).m(b27Var2.b);
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to add a non-groupable route to dynamic group : " + b27Var2);
                            }
                        } else {
                            bqb.d("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        c9d.i("route must not be null");
                        return;
                    }
                } else {
                    d27 d27Var3 = n17Var.x.f;
                    b27 b27Var3 = m17Var.v;
                    d27Var3.getClass();
                    if (b27Var3 != null) {
                        d27.b();
                        e55 c3 = d27.c();
                        if (c3.e instanceof s17) {
                            tm4 b3 = c3.d.b(b27Var3);
                            if (DesugarCollections.unmodifiableList(c3.d.v).contains(b27Var3) && b3 != null && ((r17Var2 = (r17) b3.b) == null || r17Var2.c)) {
                                if (DesugarCollections.unmodifiableList(c3.d.v).size() <= 1) {
                                    Log.w("GlobalMediaRouter", "Ignoring attempt to remove the last member route.");
                                } else {
                                    ((s17) c3.e).n(b27Var3.b);
                                }
                            } else {
                                Log.w("GlobalMediaRouter", "Ignoring attempt to remove a non-unselectable member route : " + b27Var3);
                            }
                        } else {
                            bqb.d("There is no currently selected dynamic group route.");
                            return;
                        }
                    } else {
                        c9d.i("route must not be null");
                        return;
                    }
                }
                m17Var.w(z5, !e);
                if (e) {
                    List unmodifiableList = DesugarCollections.unmodifiableList(n17Var.x.r.v);
                    for (b27 b27Var4 : DesugarCollections.unmodifiableList(m17Var.v.v)) {
                        if (unmodifiableList.contains(b27Var4) != z5) {
                            h17 h17Var2 = (h17) n17Var.x.M.get(b27Var4.c);
                            if (h17Var2 instanceof m17) {
                                ((m17) h17Var2).w(z5, true);
                            }
                        }
                    }
                }
                p17 p17Var2 = n17Var.x;
                b27 b27Var5 = m17Var.v;
                List unmodifiableList2 = DesugarCollections.unmodifiableList(p17Var2.r.v);
                int max = Math.max(1, unmodifiableList2.size());
                if (b27Var5.e()) {
                    for (b27 b27Var6 : DesugarCollections.unmodifiableList(b27Var5.v)) {
                        if (unmodifiableList2.contains(b27Var6) != z5) {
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
                if (p17Var2.j0 && DesugarCollections.unmodifiableList(p17Var2.r.v).size() > 1) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = (!p17Var2.j0 || max < 2) ? false : false;
                if (z != z2) {
                    ig9 L = p17Var2.J.L(0);
                    if (L instanceof j17) {
                        j17 j17Var = (j17) L;
                        View view2 = j17Var.a;
                        if (z2) {
                            i5 = j17Var.A;
                        }
                        n17Var.D(i5, view2);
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
                if (((yia) this.b).a.getImageReceiver().y() != null && !((yia) this.b).a.getImageReceiver().y().l0) {
                    ((yia) this.b).a.getImageReceiver().y().J(0, false, false);
                    ((yia) this.b).a.getImageReceiver().y().D(false);
                    return;
                }
                return;
            case 15:
                v11.u((Activity) this.b, kh6.M0(2131744845, null));
                return;
            case 16:
                t5c t5cVar = ((Toolbar) this.b).f0;
                if (t5cVar != null) {
                    c87Var = t5cVar.b;
                }
                if (c87Var != null) {
                    c87Var.collapseActionView();
                    return;
                }
                return;
            default:
                ((f8c) this.b).L0(true);
                return;
        }
    }
}

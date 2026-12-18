package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class v76 extends jz0 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public t76 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public ud2 n1;
    public r76 o1;
    public TextView p1;
    public TextView q1;
    public ArrayList r1;
    public boolean s1;
    public int t1;
    public int u1;
    public TLRPC.Peer v1;
    public TLRPC.Peer w1;
    public TLRPC.InputPeer x1;
    public boolean y1;
    public boolean z1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, t76 t76Var) {
        int i2;
        q76 q76Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        if (i == 0) {
            if (!arrayList.isEmpty()) {
                e53 e53Var = new e53(eVar, arrayList, j, t76Var);
                if (eVar.getParentActivity() != null) {
                    eVar.showDialog(e53Var);
                    return;
                } else {
                    e53Var.show();
                    return;
                }
            }
            return;
        }
        ?? jz0Var = new jz0(context, false);
        jz0Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        jz0Var.r1 = arrayList2;
        jz0Var.A1 = t76Var;
        jz0Var.u1 = i;
        Drawable e = y40.e(context, 2131232759);
        jz0Var.k1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) jz0Var.r1.get(i6);
                    if (ug7.C1(peer2) == selfId) {
                        jz0Var.w1 = peer2;
                        jz0Var.v1 = peer2;
                        break;
                    }
                    i6++;
                }
            } else if (peer != null) {
                long C12 = ug7.C1(peer);
                int size2 = arrayList2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) jz0Var.r1.get(i7);
                    if (ug7.C1(peer3) == C12) {
                        jz0Var.w1 = peer3;
                        jz0Var.v1 = peer3;
                        break;
                    }
                    i7++;
                }
            } else {
                jz0Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = jz0Var.k1;
            i2 = j6c.v0(null, j6c.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = j6c.v0(null, j6c.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            jz0Var.l1 = true;
            jz0Var.m1 = v0;
            jz0Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = v0;
        }
        jz0Var.E(i2);
        if (jz0Var.u1 == 0) {
            ?? p76Var = new p76(jz0Var, context);
            p76Var.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(p76Var);
            jz0Var.Q = nestedScrollView;
            q76Var = p76Var;
        } else {
            q76 q76Var2 = new q76(jz0Var, context);
            jz0Var.b = q76Var2;
            q76Var2.setWillNotDraw(false);
            ViewGroup viewGroup = jz0Var.b;
            int i8 = jz0Var.v0;
            viewGroup.setPadding(i8, 0, i8, 0);
            q76Var = q76Var2;
        }
        TLRPC.Chat M0 = ep7.s1(jz0Var.a).M0(Long.valueOf(-j));
        r76 r76Var = new r76(jz0Var, context);
        jz0Var.o1 = r76Var;
        jz0Var.getContext();
        if (jz0Var.u1 == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        r76Var.setLayoutManager(new ug6(i3, false));
        r76Var.setAdapter(new u76(jz0Var, context));
        r76Var.setVerticalScrollBarEnabled(false);
        r76Var.setClipToPadding(false);
        r76Var.setEnabled(true);
        r76Var.setSelectorDrawableColor(0);
        m7c.l(r76Var, 21, j6c.u5, null);
        r76Var.setOnScrollListener(new s76(jz0Var));
        r76Var.setOnItemClickListener(new k0(jz0Var, M0, (byte) 14));
        if (i != 0) {
            q76Var.addView(r76Var, zdf.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            r76Var.setSelectorDrawableColor(0);
            r76Var.setPadding(cm.M(10.0f), 0, cm.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624339, 120, 120, null);
            imageView.d();
            q76Var.addView(imageView, zdf.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        jz0Var.p1 = textView;
        wz8.w(textView, 1, 20.0f);
        if (i == 2) {
            m7c.X(textView, j6c.Wg, null);
        } else {
            m7c.X(textView, j6c.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (dg2.W(M0)) {
                textView.setText(on6.M0(2131744427, null));
            } else {
                textView.setText(on6.M0(2131744424, null));
            }
            q76Var.addView(textView, zdf.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(on6.M0(2131742904, null));
            } else if (dg2.W(M0)) {
                textView.setText(on6.M0(2131742994, null));
            } else {
                textView.setText(on6.M0(2131742886, null));
            }
            q76Var.addView(textView, zdf.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(jz0Var.getContext());
        jz0Var.q1 = textView2;
        if (i == 2) {
            m7c.X(textView2, j6c.Xg, null);
        } else {
            m7c.X(textView2, j6c.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = jz0Var.r1.size();
        for (int i9 = 0; i9 < size3; i9++) {
            long C13 = ug7.C1((TLRPC.Peer) jz0Var.r1.get(i9));
            if (C13 < 0) {
                TLRPC.Chat M02 = ep7.s1(jz0Var.a).M0(Long.valueOf(-C13));
                if (!dg2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        jz0Var.q1.setMovementMethod(new yl((byte) 0));
        m7c.G(jz0Var.q1, j6c.e5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (dg2.T(M0) && !M0.megagroup) {
                sb.append(on6.M0(2131742976, null));
            } else {
                sb.append(on6.M0(2131742851, null));
            }
            if (jz0Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(on6.M0(2131742961, null));
            } else {
                jz0Var.o1.setVisibility(8);
            }
            jz0Var.q1.setText(sb);
            jz0Var.q1.setGravity(49);
            q76Var.addView(jz0Var.q1, zdf.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = jz0Var.q1;
            if (z) {
                textView3.setText(on6.M0(2131742849, null));
            } else {
                textView3.setText(on6.M0(2131742850, null));
            }
            TextView textView4 = jz0Var.q1;
            if (on6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            textView4.setGravity(i4 | 48);
            q76Var.addView(jz0Var.q1, zdf.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            r76 r76Var2 = jz0Var.o1;
            if (jz0Var.r1.size() < 5) {
                i5 = -2;
            } else {
                i5 = -1;
            }
            q76Var.addView(r76Var2, zdf.t(i5, 95, 49, 0, 6, 0, 0));
        }
        ud2 ud2Var = new ud2(jz0Var, context, false);
        jz0Var.n1 = ud2Var;
        ((View) ud2Var.d).setOnClickListener(new k36(jz0Var, t76Var, (byte) 3));
        if (jz0Var.u1 == 0) {
            q76Var.addView(ud2Var, zdf.t(-1, 50, 51, 0, 0, 0, 0));
            ud2 ud2Var2 = new ud2(jz0Var, context, true);
            if (dg2.W(M0)) {
                ud2Var2.a(on6.M0(2131742980, null), false);
            } else {
                ud2Var2.a(on6.M0(2131742859, null), false);
            }
            ((View) ud2Var2.d).setOnClickListener(new ck5(jz0Var, (byte) 16));
            q76Var.addView(ud2Var2, zdf.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            q76Var.addView(ud2Var, zdf.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        jz0Var.B0(M0, false);
        if (eVar != 0) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(jz0Var);
                return;
            }
            return;
        }
        jz0Var.show();
    }

    public static void x0(Activity activity, long j, k5 k5Var, jr7 jr7Var) {
        int i = E1;
        int i2 = k5Var.a;
        boolean z = true;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            if (B1.size() != 1) {
                z = false;
            }
            jr7Var.m(z);
            return;
        }
        ee eeVar = new ee(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = ep7.s1(i2).j1(j);
        eeVar.setOnCancelListener(new o76(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new cv0(eeVar, j, k5Var, jr7Var)), (byte) 1));
        try {
            eeVar.r(500L);
        } catch (Exception unused) {
        }
    }

    public static void y0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, t76 t76Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = k5Var.a;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() == 1 && i != 0) {
                    t76Var.a(ep7.s1(i3).j1(ug7.C1((TLRPC.Peer) B1.get(0))), false, false, false);
                    return;
                } else {
                    A0(context, j, B1, eVar, i, peer, t76Var);
                    return;
                }
            }
            ee eeVar = new ee(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = ep7.s1(i3).j1(j);
            eeVar.setOnCancelListener(new o76(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new cc5(eeVar, k5Var, t76Var, j, context, eVar, i, peer)), (byte) 0));
            try {
                eeVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public final void B0(TLRPC.Chat chat, boolean z) {
        String str;
        ud2 ud2Var = this.n1;
        if (this.u1 == 0) {
            if (dg2.W(chat)) {
                ud2Var.a(on6.a0("VoipChannelStartVoiceChat", null, 2131742973, new Object[0]), z);
                return;
            } else {
                ud2Var.a(on6.a0("VoipGroupStartVoiceChat", null, 2131742842, new Object[0]), z);
                return;
            }
        }
        long C12 = ug7.C1(this.v1);
        boolean D = gl3.D(C12);
        int i = this.a;
        if (D) {
            ud2Var.a(on6.a0("VoipGroupContinueAs", null, 2131742909, muc.k(ep7.s1(i).X1(Long.valueOf(C12)), true)), z);
            return;
        }
        TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-C12));
        if (M0 != null) {
            str = M0.title;
        } else {
            str = "";
        }
        ud2Var.a(on6.a0("VoipGroupContinueAs", null, 2131742909, str), z);
    }

    @Override
    public final void C() {
        super.C();
        TLRPC.InputPeer inputPeer = this.x1;
        if (inputPeer != null) {
            t76 t76Var = this.A1;
            boolean z = true;
            if (this.r1.size() <= 1) {
                z = false;
            }
            t76Var.a(inputPeer, z, this.y1, false);
        }
    }

    public final void C0() {
        r76 r76Var = this.o1;
        if (this.u1 != 0) {
            if (r76Var.getChildCount() <= 0) {
                int paddingTop = r76Var.getPaddingTop();
                this.t1 = paddingTop;
                r76Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = r76Var.getChildAt(0);
            lm9 lm9Var = (lm9) r76Var.J(childAt);
            int top = childAt.getTop() - cm.M(9.0f);
            if (top > 0 && lm9Var != null && lm9Var.b() == 0) {
                i = top;
            }
            if (this.t1 != i) {
                this.p1.setTranslationY(cm.M(19.0f) + top);
                this.q1.setTranslationY(cm.M(56.0f) + top);
                this.t1 = i;
                r76Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void k0() {
        Drawable drawable;
        super.k0();
        try {
            int v0 = j6c.v0(null, j6c.b5, false);
            if (this.l1 && (drawable = this.k1) != null && v0 != this.m1) {
                this.m1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}

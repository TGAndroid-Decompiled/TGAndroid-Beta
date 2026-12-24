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
import org.telegram.tlgen.TLMethod_phone_getGroupCallJoinAs;
import org.telegram.ui.ActionBar.e;
public final class d96 extends i01 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public b96 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public ve2 n1;
    public z86 o1;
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

    public static void A0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, b96 b96Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = k5Var.a;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() == 1 && i != 0) {
                    b96Var.a(pq7.v1(i3).m1(fi7.F1((TLRPC.Peer) B1.get(0))), false, false, false);
                    return;
                } else {
                    B0(context, j, B1, eVar, i, peer, b96Var);
                    return;
                }
            }
            ef efVar = new ef(3, null, context);
            TLMethod_phone_getGroupCallJoinAs tLMethod_phone_getGroupCallJoinAs = new TLMethod_phone_getGroupCallJoinAs();
            tLMethod_phone_getGroupCallJoinAs.peer = pq7.v1(i3).m1(j);
            efVar.setOnCancelListener(new w86(k5Var, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_getGroupCallJoinAs, new md5(efVar, k5Var, b96Var, j, context, eVar, i, peer)), (byte) 0));
            try {
                efVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void B0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, b96 b96Var) {
        int i2;
        y86 y86Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        if (i == 0) {
            if (!arrayList.isEmpty()) {
                h63 h63Var = new h63(eVar, arrayList, j, b96Var);
                if (eVar.getParentActivity() != null) {
                    eVar.showDialog(h63Var);
                    return;
                } else {
                    h63Var.show();
                    return;
                }
            }
            return;
        }
        ?? i01Var = new i01(context, false);
        i01Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        i01Var.r1 = arrayList2;
        i01Var.A1 = b96Var;
        i01Var.u1 = i;
        Drawable e = y50.e(context, 2131232760);
        i01Var.k1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) i01Var.r1.get(i6);
                    if (fi7.F1(peer2) == selfId) {
                        i01Var.w1 = peer2;
                        i01Var.v1 = peer2;
                        break;
                    }
                    i6++;
                }
            } else if (peer != null) {
                long F1 = fi7.F1(peer);
                int size2 = arrayList2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) i01Var.r1.get(i7);
                    if (fi7.F1(peer3) == F1) {
                        i01Var.w1 = peer3;
                        i01Var.v1 = peer3;
                        break;
                    }
                    i7++;
                }
            } else {
                i01Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = i01Var.k1;
            i2 = l8c.v0(null, l8c.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = l8c.v0(null, l8c.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            i01Var.l1 = true;
            i01Var.m1 = v0;
            i01Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = v0;
        }
        i01Var.F(i2);
        if (i01Var.u1 == 0) {
            ?? x86Var = new x86(i01Var, context);
            x86Var.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(x86Var);
            i01Var.Q = nestedScrollView;
            y86Var = x86Var;
        } else {
            y86 y86Var2 = new y86(i01Var, context);
            i01Var.b = y86Var2;
            y86Var2.setWillNotDraw(false);
            ViewGroup viewGroup = i01Var.b;
            int i8 = i01Var.v0;
            viewGroup.setPadding(i8, 0, i8, 0);
            y86Var = y86Var2;
        }
        TLRPC.Chat N0 = pq7.v1(i01Var.a).N0(Long.valueOf(-j));
        z86 z86Var = new z86(i01Var, context);
        i01Var.o1 = z86Var;
        i01Var.getContext();
        if (i01Var.u1 == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        z86Var.setLayoutManager(new di6(i3, false));
        z86Var.setAdapter(new c96(i01Var, context));
        z86Var.setVerticalScrollBarEnabled(false);
        z86Var.setClipToPadding(false);
        z86Var.setEnabled(true);
        z86Var.setSelectorDrawableColor(0);
        n9c.l(z86Var, 21, l8c.u5, null);
        z86Var.setOnScrollListener(new a96(i01Var));
        z86Var.setOnItemClickListener(new k0(i01Var, N0, (byte) 14));
        if (i != 0) {
            y86Var.addView(z86Var, mgf.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            z86Var.setSelectorDrawableColor(0);
            z86Var.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624340, 120, 120, null);
            imageView.d();
            y86Var.addView(imageView, mgf.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        i01Var.p1 = textView;
        j19.w(textView, 1, 20.0f);
        if (i == 2) {
            n9c.X(textView, l8c.Wg, null);
        } else {
            n9c.X(textView, l8c.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (hh2.W(N0)) {
                textView.setText(xo6.M0(2131744353, null));
            } else {
                textView.setText(xo6.M0(2131744350, null));
            }
            y86Var.addView(textView, mgf.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(xo6.M0(2131742828, null));
            } else if (hh2.W(N0)) {
                textView.setText(xo6.M0(2131742918, null));
            } else {
                textView.setText(xo6.M0(2131742810, null));
            }
            y86Var.addView(textView, mgf.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(i01Var.getContext());
        i01Var.q1 = textView2;
        if (i == 2) {
            n9c.X(textView2, l8c.Xg, null);
        } else {
            n9c.X(textView2, l8c.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = i01Var.r1.size();
        for (int i9 = 0; i9 < size3; i9++) {
            long F12 = fi7.F1((TLRPC.Peer) i01Var.r1.get(i9));
            if (F12 < 0) {
                TLRPC.Chat N02 = pq7.v1(i01Var.a).N0(Long.valueOf(-F12));
                if (!hh2.T(N02) || N02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        i01Var.q1.setMovementMethod(new ym((byte) 0));
        n9c.G(i01Var.q1, l8c.e5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (hh2.T(N0) && !N0.megagroup) {
                sb.append(xo6.M0(2131742900, null));
            } else {
                sb.append(xo6.M0(2131742775, null));
            }
            if (i01Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(xo6.M0(2131742885, null));
            } else {
                i01Var.o1.setVisibility(8);
            }
            i01Var.q1.setText(sb);
            i01Var.q1.setGravity(49);
            y86Var.addView(i01Var.q1, mgf.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = i01Var.q1;
            if (z) {
                textView3.setText(xo6.M0(2131742773, null));
            } else {
                textView3.setText(xo6.M0(2131742774, null));
            }
            TextView textView4 = i01Var.q1;
            if (xo6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            textView4.setGravity(i4 | 48);
            y86Var.addView(i01Var.q1, mgf.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            z86 z86Var2 = i01Var.o1;
            if (i01Var.r1.size() < 5) {
                i5 = -2;
            } else {
                i5 = -1;
            }
            y86Var.addView(z86Var2, mgf.t(i5, 95, 49, 0, 6, 0, 0));
        }
        ve2 ve2Var = new ve2(i01Var, context, false);
        i01Var.n1 = ve2Var;
        ((View) ve2Var.d).setOnClickListener(new r46(i01Var, b96Var, (byte) 3));
        if (i01Var.u1 == 0) {
            y86Var.addView(ve2Var, mgf.t(-1, 50, 51, 0, 0, 0, 0));
            ve2 ve2Var2 = new ve2(i01Var, context, true);
            if (hh2.W(N0)) {
                ve2Var2.a(xo6.M0(2131742904, null), false);
            } else {
                ve2Var2.a(xo6.M0(2131742783, null), false);
            }
            ((View) ve2Var2.d).setOnClickListener(new e95(i01Var, (byte) 17));
            y86Var.addView(ve2Var2, mgf.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            y86Var.addView(ve2Var, mgf.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        i01Var.C0(N0, false);
        if (eVar != 0) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(i01Var);
                return;
            }
            return;
        }
        i01Var.show();
    }

    public static void z0(Activity activity, long j, k5 k5Var, vs7 vs7Var) {
        int i = E1;
        int i2 = k5Var.a;
        boolean z = true;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            if (B1.size() != 1) {
                z = false;
            }
            vs7Var.p(z);
            return;
        }
        ef efVar = new ef(3, null, activity);
        TLMethod_phone_getGroupCallJoinAs tLMethod_phone_getGroupCallJoinAs = new TLMethod_phone_getGroupCallJoinAs();
        tLMethod_phone_getGroupCallJoinAs.peer = pq7.v1(i2).m1(j);
        efVar.setOnCancelListener(new w86(k5Var, ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_getGroupCallJoinAs, new bw0(efVar, j, k5Var, vs7Var)), (byte) 1));
        try {
            efVar.r(500L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void C0(TLRPC.Chat chat, boolean z) {
        String str;
        ve2 ve2Var = this.n1;
        if (this.u1 == 0) {
            if (hh2.W(chat)) {
                ve2Var.a(xo6.a0("VoipChannelStartVoiceChat", null, 2131742897, new Object[0]), z);
                return;
            } else {
                ve2Var.a(xo6.a0("VoipGroupStartVoiceChat", null, 2131742766, new Object[0]), z);
                return;
            }
        }
        long F1 = fi7.F1(this.v1);
        boolean D = km3.D(F1);
        int i = this.a;
        if (D) {
            ve2Var.a(xo6.a0("VoipGroupContinueAs", null, 2131742833, uwc.k(pq7.v1(i).a2(Long.valueOf(F1)), true)), z);
            return;
        }
        TLRPC.Chat N0 = pq7.v1(i).N0(Long.valueOf(-F1));
        if (N0 != null) {
            str = N0.title;
        } else {
            str = "";
        }
        ve2Var.a(xo6.a0("VoipGroupContinueAs", null, 2131742833, str), z);
    }

    @Override
    public final void D() {
        super.D();
        TLRPC.InputPeer inputPeer = this.x1;
        if (inputPeer != null) {
            b96 b96Var = this.A1;
            boolean z = true;
            if (this.r1.size() <= 1) {
                z = false;
            }
            b96Var.a(inputPeer, z, this.y1, false);
        }
    }

    public final void D0() {
        z86 z86Var = this.o1;
        if (this.u1 != 0) {
            if (z86Var.getChildCount() <= 0) {
                int paddingTop = z86Var.getPaddingTop();
                this.t1 = paddingTop;
                z86Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = z86Var.getChildAt(0);
            eo9 eo9Var = (eo9) z86Var.J(childAt);
            int top = childAt.getTop() - cn.M(9.0f);
            if (top > 0 && eo9Var != null && eo9Var.b() == 0) {
                i = top;
            }
            if (this.t1 != i) {
                this.p1.setTranslationY(cn.M(19.0f) + top);
                this.q1.setTranslationY(cn.M(56.0f) + top);
                this.t1 = i;
                z86Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int v0 = l8c.v0(null, l8c.b5, false);
            if (this.l1 && (drawable = this.k1) != null && v0 != this.m1) {
                this.m1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}

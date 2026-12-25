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
public final class a96 extends h01 {
    public static ArrayList B1;
    public static long C1;
    public static long D1;
    public static int E1;
    public y86 A1;
    public Drawable k1;
    public boolean l1;
    public int m1;
    public ue2 n1;
    public w86 o1;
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

    public static void A0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, y86 y86Var) {
        if (context != null) {
            int i2 = E1;
            int i3 = k5Var.a;
            if (i2 == i3 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 300000) {
                if (B1.size() == 1 && i != 0) {
                    y86Var.a(cq7.w1(i3).n1(qh7.F1((TLRPC.Peer) B1.get(0))), false, false, false);
                    return;
                } else {
                    B0(context, j, B1, eVar, i, peer, y86Var);
                    return;
                }
            }
            ef efVar = new ef(3, null, context);
            TLMethod_phone_getGroupCallJoinAs tLMethod_phone_getGroupCallJoinAs = new TLMethod_phone_getGroupCallJoinAs();
            tLMethod_phone_getGroupCallJoinAs.peer = cq7.w1(i3).n1(j);
            efVar.setOnCancelListener(new t86(k5Var, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_getGroupCallJoinAs, new jd5(efVar, k5Var, y86Var, j, context, eVar, i, peer)), (byte) 0));
            try {
                efVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void B0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, y86 y86Var) {
        int i2;
        v86 v86Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        if (i == 0) {
            if (!arrayList.isEmpty()) {
                f63 f63Var = new f63(eVar, arrayList, j, y86Var);
                if (eVar.getParentActivity() != null) {
                    eVar.showDialog(f63Var);
                    return;
                } else {
                    f63Var.show();
                    return;
                }
            }
            return;
        }
        ?? h01Var = new h01(context, false);
        h01Var.x0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        h01Var.r1 = arrayList2;
        h01Var.A1 = y86Var;
        h01Var.u1 = i;
        Drawable e = y50.e(context, 2131232760);
        h01Var.k1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) h01Var.r1.get(i6);
                    if (qh7.F1(peer2) == selfId) {
                        h01Var.w1 = peer2;
                        h01Var.v1 = peer2;
                        break;
                    }
                    i6++;
                }
            } else if (peer != null) {
                long F1 = qh7.F1(peer);
                int size2 = arrayList2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) h01Var.r1.get(i7);
                    if (qh7.F1(peer3) == F1) {
                        h01Var.w1 = peer3;
                        h01Var.v1 = peer3;
                        break;
                    }
                    i7++;
                }
            } else {
                h01Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = h01Var.k1;
            i2 = d7c.v0(null, d7c.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = d7c.v0(null, d7c.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            h01Var.l1 = true;
            h01Var.m1 = v0;
            h01Var.v1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = v0;
        }
        h01Var.F(i2);
        if (h01Var.u1 == 0) {
            ?? u86Var = new u86(h01Var, context);
            u86Var.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(u86Var);
            h01Var.Q = nestedScrollView;
            v86Var = u86Var;
        } else {
            v86 v86Var2 = new v86(h01Var, context);
            h01Var.b = v86Var2;
            v86Var2.setWillNotDraw(false);
            ViewGroup viewGroup = h01Var.b;
            int i8 = h01Var.v0;
            viewGroup.setPadding(i8, 0, i8, 0);
            v86Var = v86Var2;
        }
        TLRPC.Chat O0 = cq7.w1(h01Var.a).O0(Long.valueOf(-j));
        w86 w86Var = new w86(h01Var, context);
        h01Var.o1 = w86Var;
        h01Var.getContext();
        if (h01Var.u1 == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        w86Var.setLayoutManager(new bi6(i3, false));
        w86Var.setAdapter(new z86(h01Var, context));
        w86Var.setVerticalScrollBarEnabled(false);
        w86Var.setClipToPadding(false);
        w86Var.setEnabled(true);
        w86Var.setSelectorDrawableColor(0);
        f8c.l(w86Var, 21, d7c.u5, null);
        w86Var.setOnScrollListener(new x86(h01Var));
        w86Var.setOnItemClickListener(new k0(h01Var, O0, (byte) 14));
        if (i != 0) {
            v86Var.addView(w86Var, eff.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            w86Var.setSelectorDrawableColor(0);
            w86Var.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624340, 120, 120, null);
            imageView.d();
            v86Var.addView(imageView, eff.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        h01Var.p1 = textView;
        k09.w(textView, 1, 20.0f);
        if (i == 2) {
            f8c.X(textView, d7c.Wg, null);
        } else {
            f8c.X(textView, d7c.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (fh2.W(O0)) {
                textView.setText(uo6.M0(2131744356, null));
            } else {
                textView.setText(uo6.M0(2131744353, null));
            }
            v86Var.addView(textView, eff.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(uo6.M0(2131742831, null));
            } else if (fh2.W(O0)) {
                textView.setText(uo6.M0(2131742921, null));
            } else {
                textView.setText(uo6.M0(2131742813, null));
            }
            v86Var.addView(textView, eff.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(h01Var.getContext());
        h01Var.q1 = textView2;
        if (i == 2) {
            f8c.X(textView2, d7c.Xg, null);
        } else {
            f8c.X(textView2, d7c.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = h01Var.r1.size();
        for (int i9 = 0; i9 < size3; i9++) {
            long F12 = qh7.F1((TLRPC.Peer) h01Var.r1.get(i9));
            if (F12 < 0) {
                TLRPC.Chat O02 = cq7.w1(h01Var.a).O0(Long.valueOf(-F12));
                if (!fh2.T(O02) || O02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        h01Var.q1.setMovementMethod(new ym((byte) 0));
        f8c.G(h01Var.q1, d7c.e5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (fh2.T(O0) && !O0.megagroup) {
                sb.append(uo6.M0(2131742903, null));
            } else {
                sb.append(uo6.M0(2131742778, null));
            }
            if (h01Var.r1.size() > 1) {
                sb.append("\n\n");
                sb.append(uo6.M0(2131742888, null));
            } else {
                h01Var.o1.setVisibility(8);
            }
            h01Var.q1.setText(sb);
            h01Var.q1.setGravity(49);
            v86Var.addView(h01Var.q1, eff.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = h01Var.q1;
            if (z) {
                textView3.setText(uo6.M0(2131742776, null));
            } else {
                textView3.setText(uo6.M0(2131742777, null));
            }
            TextView textView4 = h01Var.q1;
            if (uo6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            textView4.setGravity(i4 | 48);
            v86Var.addView(h01Var.q1, eff.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            w86 w86Var2 = h01Var.o1;
            if (h01Var.r1.size() < 5) {
                i5 = -2;
            } else {
                i5 = -1;
            }
            v86Var.addView(w86Var2, eff.t(i5, 95, 49, 0, 6, 0, 0));
        }
        ue2 ue2Var = new ue2(h01Var, context, false);
        h01Var.n1 = ue2Var;
        ((View) ue2Var.d).setOnClickListener(new o46(h01Var, y86Var, (byte) 3));
        if (h01Var.u1 == 0) {
            v86Var.addView(ue2Var, eff.t(-1, 50, 51, 0, 0, 0, 0));
            ue2 ue2Var2 = new ue2(h01Var, context, true);
            if (fh2.W(O0)) {
                ue2Var2.a(uo6.M0(2131742907, null), false);
            } else {
                ue2Var2.a(uo6.M0(2131742786, null), false);
            }
            ((View) ue2Var2.d).setOnClickListener(new w75(h01Var, (byte) 18));
            v86Var.addView(ue2Var2, eff.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            v86Var.addView(ue2Var, eff.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        h01Var.C0(O0, false);
        if (eVar != 0) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(h01Var);
                return;
            }
            return;
        }
        h01Var.show();
    }

    public static void z0(Activity activity, long j, k5 k5Var, hs7 hs7Var) {
        int i = E1;
        int i2 = k5Var.a;
        boolean z = true;
        if (i == i2 && D1 == j && B1 != null && SystemClock.elapsedRealtime() - C1 < 240000) {
            if (B1.size() != 1) {
                z = false;
            }
            hs7Var.p(z);
            return;
        }
        ef efVar = new ef(3, null, activity);
        TLMethod_phone_getGroupCallJoinAs tLMethod_phone_getGroupCallJoinAs = new TLMethod_phone_getGroupCallJoinAs();
        tLMethod_phone_getGroupCallJoinAs.peer = cq7.w1(i2).n1(j);
        efVar.setOnCancelListener(new t86(k5Var, ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_getGroupCallJoinAs, new aw0(efVar, j, k5Var, hs7Var)), (byte) 1));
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
        ue2 ue2Var = this.n1;
        if (this.u1 == 0) {
            if (fh2.W(chat)) {
                ue2Var.a(uo6.a0("VoipChannelStartVoiceChat", null, 2131742900, new Object[0]), z);
                return;
            } else {
                ue2Var.a(uo6.a0("VoipGroupStartVoiceChat", null, 2131742769, new Object[0]), z);
                return;
            }
        }
        long F1 = qh7.F1(this.v1);
        boolean D = im3.D(F1);
        int i = this.a;
        if (D) {
            ue2Var.a(uo6.a0("VoipGroupContinueAs", null, 2131742836, lvc.k(cq7.w1(i).b2(Long.valueOf(F1)), true)), z);
            return;
        }
        TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-F1));
        if (O0 != null) {
            str = O0.title;
        } else {
            str = "";
        }
        ue2Var.a(uo6.a0("VoipGroupContinueAs", null, 2131742836, str), z);
    }

    @Override
    public final void D() {
        super.D();
        TLRPC.InputPeer inputPeer = this.x1;
        if (inputPeer != null) {
            y86 y86Var = this.A1;
            boolean z = true;
            if (this.r1.size() <= 1) {
                z = false;
            }
            y86Var.a(inputPeer, z, this.y1, false);
        }
    }

    public final void D0() {
        w86 w86Var = this.o1;
        if (this.u1 != 0) {
            if (w86Var.getChildCount() <= 0) {
                int paddingTop = w86Var.getPaddingTop();
                this.t1 = paddingTop;
                w86Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = w86Var.getChildAt(0);
            en9 en9Var = (en9) w86Var.J(childAt);
            int top = childAt.getTop() - cn.M(9.0f);
            if (top > 0 && en9Var != null && en9Var.b() == 0) {
                i = top;
            }
            if (this.t1 != i) {
                this.p1.setTranslationY(cn.M(19.0f) + top);
                this.q1.setTranslationY(cn.M(56.0f) + top);
                this.t1 = i;
                w86Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int v0 = d7c.v0(null, d7c.b5, false);
            if (this.l1 && (drawable = this.k1) != null && v0 != this.m1) {
                this.m1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}

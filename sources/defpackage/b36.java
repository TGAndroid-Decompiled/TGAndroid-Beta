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
public final class b36 extends ry0 {
    public static long A1;
    public static int B1;
    public static ArrayList y1;
    public static long z1;
    public Drawable h1;
    public boolean i1;
    public int j1;
    public qc2 k1;
    public x26 l1;
    public TextView m1;
    public TextView n1;
    public ArrayList o1;
    public boolean p1;
    public int q1;
    public int r1;
    public TLRPC.Peer s1;
    public TLRPC.Peer t1;
    public TLRPC.InputPeer u1;
    public boolean v1;
    public boolean w1;
    public z26 x1;

    public static void A0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, z26 z26Var) {
        if (context != null) {
            int i2 = B1;
            int i3 = k5Var.a;
            if (i2 == i3 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 300000) {
                if (y1.size() == 1 && i != 0) {
                    z26Var.a(pk7.u1(i3).l1(fc7.F1((TLRPC.Peer) y1.get(0))), false, false, false);
                    return;
                } else {
                    B0(context, j, y1, eVar, i, peer, z26Var);
                    return;
                }
            }
            de deVar = new de(3, null, context);
            TLMethod_phone_getGroupCallJoinAs tLMethod_phone_getGroupCallJoinAs = new TLMethod_phone_getGroupCallJoinAs();
            tLMethod_phone_getGroupCallJoinAs.peer = pk7.u1(i3).l1(j);
            deVar.setOnCancelListener(new u26(k5Var, ConnectionsManager.getInstance(i3).sendRequest(tLMethod_phone_getGroupCallJoinAs, new x75(deVar, k5Var, z26Var, j, context, eVar, i, peer)), (byte) 0));
            try {
                deVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    public static void B0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, z26 z26Var) {
        int i2;
        w26 w26Var;
        int i3;
        boolean z;
        int i4;
        int i5;
        if (i == 0) {
            if (!arrayList.isEmpty()) {
                w33 w33Var = new w33(eVar, arrayList, j, z26Var);
                if (eVar.getParentActivity() != null) {
                    eVar.showDialog(w33Var);
                    return;
                } else {
                    w33Var.show();
                    return;
                }
            }
            return;
        }
        ?? ry0Var = new ry0(context, false);
        ry0Var.u0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ry0Var.o1 = arrayList2;
        ry0Var.x1 = z26Var;
        ry0Var.r1 = i;
        Drawable e = o40.e(context, 2131232759);
        ry0Var.h1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) ry0Var.o1.get(i6);
                    if (fc7.F1(peer2) == selfId) {
                        ry0Var.t1 = peer2;
                        ry0Var.s1 = peer2;
                        break;
                    }
                    i6++;
                }
            } else if (peer != null) {
                long F1 = fc7.F1(peer);
                int size2 = arrayList2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) ry0Var.o1.get(i7);
                    if (fc7.F1(peer3) == F1) {
                        ry0Var.t1 = peer3;
                        ry0Var.s1 = peer3;
                        break;
                    }
                    i7++;
                }
            } else {
                ry0Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = ry0Var.h1;
            i2 = p0c.v0(null, p0c.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = p0c.v0(null, p0c.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            ry0Var.i1 = true;
            ry0Var.j1 = v0;
            ry0Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = v0;
        }
        ry0Var.G(i2);
        if (ry0Var.r1 == 0) {
            ?? v26Var = new v26(ry0Var, context);
            v26Var.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(v26Var);
            ry0Var.N = nestedScrollView;
            w26Var = v26Var;
        } else {
            w26 w26Var2 = new w26(ry0Var, context);
            ry0Var.b = w26Var2;
            w26Var2.setWillNotDraw(false);
            ViewGroup viewGroup = ry0Var.b;
            int i8 = ry0Var.s0;
            viewGroup.setPadding(i8, 0, i8, 0);
            w26Var = w26Var2;
        }
        TLRPC.Chat M0 = pk7.u1(ry0Var.a).M0(Long.valueOf(-j));
        x26 x26Var = new x26(ry0Var, context);
        ry0Var.l1 = x26Var;
        ry0Var.getContext();
        if (ry0Var.r1 == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        x26Var.setLayoutManager(new cc6(i3, false));
        x26Var.setAdapter(new a36(ry0Var, context));
        x26Var.setVerticalScrollBarEnabled(false);
        x26Var.setClipToPadding(false);
        x26Var.setEnabled(true);
        x26Var.setSelectorDrawableColor(0);
        r1c.l(x26Var, 21, p0c.u5, null);
        x26Var.setOnScrollListener(new y26(ry0Var));
        x26Var.setOnItemClickListener(new l0(ry0Var, M0, (byte) 14));
        if (i != 0) {
            w26Var.addView(x26Var, n6f.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            x26Var.setSelectorDrawableColor(0);
            x26Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624327, 120, 120, null);
            imageView.d();
            w26Var.addView(imageView, n6f.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        ry0Var.m1 = textView;
        vu8.w(textView, 1, 20.0f);
        if (i == 2) {
            r1c.X(textView, p0c.Wg, null);
        } else {
            r1c.X(textView, p0c.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (bf2.W(M0)) {
                textView.setText(wi6.M0(2131744384, null));
            } else {
                textView.setText(wi6.M0(2131744381, null));
            }
            w26Var.addView(textView, n6f.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(wi6.M0(2131742859, null));
            } else if (bf2.W(M0)) {
                textView.setText(wi6.M0(2131742949, null));
            } else {
                textView.setText(wi6.M0(2131742841, null));
            }
            w26Var.addView(textView, n6f.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(ry0Var.getContext());
        ry0Var.n1 = textView2;
        if (i == 2) {
            r1c.X(textView2, p0c.Xg, null);
        } else {
            r1c.X(textView2, p0c.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = ry0Var.o1.size();
        for (int i9 = 0; i9 < size3; i9++) {
            long F12 = fc7.F1((TLRPC.Peer) ry0Var.o1.get(i9));
            if (F12 < 0) {
                TLRPC.Chat M02 = pk7.u1(ry0Var.a).M0(Long.valueOf(-F12));
                if (!bf2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        ry0Var.n1.setMovementMethod(new xl((byte) 0));
        r1c.G(ry0Var.n1, p0c.e5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (bf2.T(M0) && !M0.megagroup) {
                sb.append(wi6.M0(2131742931, null));
            } else {
                sb.append(wi6.M0(2131742806, null));
            }
            if (ry0Var.o1.size() > 1) {
                sb.append("\n\n");
                sb.append(wi6.M0(2131742916, null));
            } else {
                ry0Var.l1.setVisibility(8);
            }
            ry0Var.n1.setText(sb);
            ry0Var.n1.setGravity(49);
            w26Var.addView(ry0Var.n1, n6f.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = ry0Var.n1;
            if (z) {
                textView3.setText(wi6.M0(2131742804, null));
            } else {
                textView3.setText(wi6.M0(2131742805, null));
            }
            TextView textView4 = ry0Var.n1;
            if (wi6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            textView4.setGravity(i4 | 48);
            w26Var.addView(ry0Var.n1, n6f.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            x26 x26Var2 = ry0Var.l1;
            if (ry0Var.o1.size() < 5) {
                i5 = -2;
            } else {
                i5 = -1;
            }
            w26Var.addView(x26Var2, n6f.t(i5, 95, 49, 0, 6, 0, 0));
        }
        qc2 qc2Var = new qc2(ry0Var, context, false);
        ry0Var.k1 = qc2Var;
        ((View) qc2Var.d).setOnClickListener(new sy5(ry0Var, z26Var, (byte) 3));
        if (ry0Var.r1 == 0) {
            w26Var.addView(qc2Var, n6f.t(-1, 50, 51, 0, 0, 0, 0));
            qc2 qc2Var2 = new qc2(ry0Var, context, true);
            if (bf2.W(M0)) {
                qc2Var2.a(wi6.M0(2131742935, null), false);
            } else {
                qc2Var2.a(wi6.M0(2131742814, null), false);
            }
            ((View) qc2Var2.d).setOnClickListener(new uf5(ry0Var, (byte) 16));
            w26Var.addView(qc2Var2, n6f.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            w26Var.addView(qc2Var, n6f.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        ry0Var.C0(M0, false);
        if (eVar != 0) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(ry0Var);
                return;
            }
            return;
        }
        ry0Var.show();
    }

    public static void z0(Activity activity, long j, k5 k5Var, vm7 vm7Var) {
        int i = B1;
        int i2 = k5Var.a;
        boolean z = true;
        if (i == i2 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 240000) {
            if (y1.size() != 1) {
                z = false;
            }
            vm7Var.p(z);
            return;
        }
        de deVar = new de(3, null, activity);
        TLMethod_phone_getGroupCallJoinAs tLMethod_phone_getGroupCallJoinAs = new TLMethod_phone_getGroupCallJoinAs();
        tLMethod_phone_getGroupCallJoinAs.peer = pk7.u1(i2).l1(j);
        deVar.setOnCancelListener(new u26(k5Var, ConnectionsManager.getInstance(i2).sendRequest(tLMethod_phone_getGroupCallJoinAs, new ku0(deVar, j, k5Var, vm7Var)), (byte) 1));
        try {
            deVar.r(500L);
        } catch (Exception unused) {
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void C0(TLRPC.Chat chat, boolean z) {
        String str;
        qc2 qc2Var = this.k1;
        if (this.r1 == 0) {
            if (bf2.W(chat)) {
                qc2Var.a(wi6.a0("VoipChannelStartVoiceChat", null, 2131742928, new Object[0]), z);
                return;
            } else {
                qc2Var.a(wi6.a0("VoipGroupStartVoiceChat", null, 2131742797, new Object[0]), z);
                return;
            }
        }
        long F1 = fc7.F1(this.s1);
        boolean D = qi3.D(F1);
        int i = this.a;
        if (D) {
            qc2Var.a(wi6.a0("VoipGroupContinueAs", null, 2131742864, moc.k(pk7.u1(i).Z1(Long.valueOf(F1)), true)), z);
            return;
        }
        TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-F1));
        if (M0 != null) {
            str = M0.title;
        } else {
            str = "";
        }
        qc2Var.a(wi6.a0("VoipGroupContinueAs", null, 2131742864, str), z);
    }

    public final void D0() {
        x26 x26Var = this.l1;
        if (this.r1 != 0) {
            if (x26Var.getChildCount() <= 0) {
                int paddingTop = x26Var.getPaddingTop();
                this.q1 = paddingTop;
                x26Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = x26Var.getChildAt(0);
            lh9 lh9Var = (lh9) x26Var.J(childAt);
            int top = childAt.getTop() - bm.M(9.0f);
            if (top > 0 && lh9Var != null && lh9Var.b() == 0) {
                i = top;
            }
            if (this.q1 != i) {
                this.m1.setTranslationY(bm.M(19.0f) + top);
                this.n1.setTranslationY(bm.M(56.0f) + top);
                this.q1 = i;
                x26Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.u1;
        if (inputPeer != null) {
            z26 z26Var = this.x1;
            boolean z = true;
            if (this.o1.size() <= 1) {
                z = false;
            }
            z26Var.a(inputPeer, z, this.v1, false);
        }
    }

    @Override
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int v0 = p0c.v0(null, p0c.b5, false);
            if (this.i1 && (drawable = this.h1) != null && v0 != this.j1) {
                this.j1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}

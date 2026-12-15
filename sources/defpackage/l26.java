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
public final class l26 extends vy0 {
    public static long A1;
    public static int B1;
    public static ArrayList y1;
    public static long z1;
    public Drawable h1;
    public boolean i1;
    public int j1;
    public rc2 k1;
    public h26 l1;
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
    public j26 x1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, j26 j26Var) {
        int i2;
        g26 g26Var;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            a43 a43Var = new a43(eVar, arrayList, j, j26Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(a43Var);
                return;
            } else {
                a43Var.show();
                return;
            }
        }
        ?? vy0Var = new vy0(context, false);
        vy0Var.u0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        vy0Var.o1 = arrayList2;
        vy0Var.x1 = j26Var;
        vy0Var.r1 = i;
        Drawable e = o40.e(context, 2131232755);
        vy0Var.h1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) vy0Var.o1.get(i3);
                    if (xa7.C1(peer2) == selfId) {
                        vy0Var.t1 = peer2;
                        vy0Var.s1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long C1 = xa7.C1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) vy0Var.o1.get(i4);
                    if (xa7.C1(peer3) == C1) {
                        vy0Var.t1 = peer3;
                        vy0Var.s1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                vy0Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = vy0Var.h1;
            i2 = vxb.v0(null, vxb.Og, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int v0 = vxb.v0(null, vxb.b5, false);
            e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            vy0Var.i1 = true;
            vy0Var.j1 = v0;
            vy0Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = v0;
        }
        vy0Var.H(i2);
        if (vy0Var.r1 == 0) {
            ?? f26Var = new f26(vy0Var, context);
            f26Var.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(f26Var);
            vy0Var.N = nestedScrollView;
            g26Var = f26Var;
        } else {
            g26 g26Var2 = new g26(vy0Var, context);
            vy0Var.b = g26Var2;
            g26Var2.setWillNotDraw(false);
            ViewGroup viewGroup = vy0Var.b;
            int i5 = vy0Var.s0;
            viewGroup.setPadding(i5, 0, i5, 0);
            g26Var = g26Var2;
        }
        TLRPC.Chat M0 = ij7.s1(vy0Var.a).M0(Long.valueOf(-j));
        h26 h26Var = new h26(vy0Var, context);
        vy0Var.l1 = h26Var;
        vy0Var.getContext();
        h26Var.setLayoutManager(new lb6(vy0Var.r1 == 0 ? 0 : 1, false));
        h26Var.setAdapter(new k26(vy0Var, context));
        h26Var.setVerticalScrollBarEnabled(false);
        h26Var.setClipToPadding(false);
        h26Var.setEnabled(true);
        h26Var.setSelectorDrawableColor(0);
        xyb.l(h26Var, 21, vxb.u5, null);
        h26Var.setOnScrollListener(new i26(vy0Var));
        h26Var.setOnItemClickListener(new l0(vy0Var, M0, (byte) 14));
        if (i != 0) {
            g26Var.addView(h26Var, x2f.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            h26Var.setSelectorDrawableColor(0);
            h26Var.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624326, 120, 120, null);
            imageView.d();
            g26Var.addView(imageView, x2f.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        vy0Var.m1 = textView;
        zs8.w(textView, 1, 20.0f);
        if (i == 2) {
            xyb.X(textView, vxb.Wg, null);
        } else {
            xyb.X(textView, vxb.d5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (bf2.W(M0)) {
                textView.setText(fi6.M0(2131744463, null));
            } else {
                textView.setText(fi6.M0(2131744460, null));
            }
            g26Var.addView(textView, x2f.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(fi6.M0(2131742940, null));
            } else if (bf2.W(M0)) {
                textView.setText(fi6.M0(2131743030, null));
            } else {
                textView.setText(fi6.M0(2131742922, null));
            }
            g26Var.addView(textView, x2f.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(vy0Var.getContext());
        vy0Var.n1 = textView2;
        if (i == 2) {
            xyb.X(textView2, vxb.Xg, null);
        } else {
            xyb.X(textView2, vxb.l5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = vy0Var.o1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long C12 = xa7.C1((TLRPC.Peer) vy0Var.o1.get(i6));
            if (C12 < 0) {
                TLRPC.Chat M02 = ij7.s1(vy0Var.a).M0(Long.valueOf(-C12));
                if (!bf2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        vy0Var.n1.setMovementMethod(new xl((byte) 0));
        xyb.G(vy0Var.n1, vxb.e5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (bf2.T(M0) && !M0.megagroup) {
                sb.append(fi6.M0(2131743012, null));
            } else {
                sb.append(fi6.M0(2131742887, null));
            }
            if (vy0Var.o1.size() > 1) {
                sb.append("\n\n");
                sb.append(fi6.M0(2131742997, null));
            } else {
                vy0Var.l1.setVisibility(8);
            }
            vy0Var.n1.setText(sb);
            vy0Var.n1.setGravity(49);
            g26Var.addView(vy0Var.n1, x2f.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = vy0Var.n1;
            if (z) {
                textView3.setText(fi6.M0(2131742885, null));
            } else {
                textView3.setText(fi6.M0(2131742886, null));
            }
            vy0Var.n1.setGravity((fi6.a0 ? 5 : 3) | 48);
            g26Var.addView(vy0Var.n1, x2f.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            g26Var.addView(vy0Var.l1, x2f.t(vy0Var.o1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        rc2 rc2Var = new rc2(vy0Var, context, false);
        vy0Var.k1 = rc2Var;
        ((View) rc2Var.d).setOnClickListener(new cy5(vy0Var, j26Var, (byte) 3));
        if (vy0Var.r1 == 0) {
            g26Var.addView(rc2Var, x2f.t(-1, 50, 51, 0, 0, 0, 0));
            rc2 rc2Var2 = new rc2(vy0Var, context, true);
            if (bf2.W(M0)) {
                rc2Var2.a(fi6.M0(2131743016, null), false);
            } else {
                rc2Var2.a(fi6.M0(2131742895, null), false);
            }
            ((View) rc2Var2.d).setOnClickListener(new og5(vy0Var, (byte) 15));
            g26Var.addView(rc2Var2, x2f.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            g26Var.addView(rc2Var, x2f.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        vy0Var.B0(M0, false);
        if (eVar != 0) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(vy0Var);
                return;
            }
            return;
        }
        vy0Var.show();
    }

    public static void y0(Activity activity, long j, k5 k5Var, nl7 nl7Var) {
        int i = B1;
        int i2 = k5Var.a;
        boolean z = true;
        if (i == i2 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 240000) {
            if (y1.size() != 1) {
                z = false;
            }
            nl7Var.n(z);
            return;
        }
        de deVar = new de(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = ij7.s1(i2).j1(j);
        deVar.setOnCancelListener(new e26(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new ou0(deVar, j, k5Var, nl7Var)), (byte) 1));
        try {
            deVar.r(500L);
        } catch (Exception unused) {
        }
    }

    public static void z0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, j26 j26Var) {
        if (context != null) {
            int i2 = B1;
            int i3 = k5Var.a;
            if (i2 == i3 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 300000) {
                if (y1.size() == 1 && i != 0) {
                    j26Var.a(ij7.s1(i3).j1(xa7.C1((TLRPC.Peer) y1.get(0))), false, false, false);
                    return;
                } else {
                    A0(context, j, y1, eVar, i, peer, j26Var);
                    return;
                }
            }
            de deVar = new de(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = ij7.s1(i3).j1(j);
            deVar.setOnCancelListener(new e26(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new j75(deVar, k5Var, j26Var, j, context, eVar, i, peer)), (byte) 0));
            try {
                deVar.r(500L);
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void B0(TLRPC.Chat chat, boolean z) {
        String str;
        rc2 rc2Var = this.k1;
        if (this.r1 == 0) {
            if (bf2.W(chat)) {
                rc2Var.a(fi6.a0("VoipChannelStartVoiceChat", null, 2131743009, new Object[0]), z);
                return;
            } else {
                rc2Var.a(fi6.a0("VoipGroupStartVoiceChat", null, 2131742878, new Object[0]), z);
                return;
            }
        }
        long C1 = xa7.C1(this.s1);
        boolean D = ri3.D(C1);
        int i = this.a;
        if (D) {
            rc2Var.a(fi6.a0("VoipGroupContinueAs", null, 2131742945, klc.k(ij7.s1(i).X1(Long.valueOf(C1)), true)), z);
            return;
        }
        TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-C1));
        if (M0 != null) {
            str = M0.title;
        } else {
            str = "";
        }
        rc2Var.a(fi6.a0("VoipGroupContinueAs", null, 2131742945, str), z);
    }

    public final void C0() {
        h26 h26Var = this.l1;
        if (this.r1 != 0) {
            if (h26Var.getChildCount() <= 0) {
                int paddingTop = h26Var.getPaddingTop();
                this.q1 = paddingTop;
                h26Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = h26Var.getChildAt(0);
            kf9 kf9Var = (kf9) h26Var.I(childAt);
            int top = childAt.getTop() - bm.M(9.0f);
            if (top > 0 && kf9Var != null && kf9Var.b() == 0) {
                i = top;
            }
            if (this.q1 != i) {
                this.m1.setTranslationY(bm.M(19.0f) + top);
                this.n1.setTranslationY(bm.M(56.0f) + top);
                this.q1 = i;
                h26Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.u1;
        if (inputPeer != null) {
            j26 j26Var = this.x1;
            boolean z = true;
            if (this.o1.size() <= 1) {
                z = false;
            }
            j26Var.a(inputPeer, z, this.v1, false);
        }
    }

    @Override
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int v0 = vxb.v0(null, vxb.b5, false);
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

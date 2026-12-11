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
public final class p16 extends vy0 {
    public static long A1;
    public static int B1;
    public static ArrayList y1;
    public static long z1;
    public Drawable h1;
    public boolean i1;
    public int j1;
    public mc2 k1;
    public l16 l1;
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
    public n16 x1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, n16 n16Var) {
        int i2;
        k16 k16Var;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            n33 n33Var = new n33(eVar, arrayList, j, n16Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(n33Var);
                return;
            } else {
                n33Var.show();
                return;
            }
        }
        ?? vy0Var = new vy0(context, false);
        vy0Var.u0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        vy0Var.o1 = arrayList2;
        vy0Var.x1 = n16Var;
        vy0Var.r1 = i;
        Drawable e = j10.e(context, 2131232755);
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
                    if (ca7.C1(peer2) == selfId) {
                        vy0Var.t1 = peer2;
                        vy0Var.s1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long C1 = ca7.C1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) vy0Var.o1.get(i4);
                    if (ca7.C1(peer3) == C1) {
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
            i2 = jwb.x0(null, jwb.Ug, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int x0 = jwb.x0(null, jwb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
            vy0Var.i1 = true;
            vy0Var.j1 = x0;
            vy0Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = x0;
        }
        vy0Var.G(i2);
        if (vy0Var.r1 == 0) {
            ?? j16Var = new j16(vy0Var, context);
            j16Var.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(j16Var);
            vy0Var.N = nestedScrollView;
            k16Var = j16Var;
        } else {
            k16 k16Var2 = new k16(vy0Var, context);
            vy0Var.b = k16Var2;
            k16Var2.setWillNotDraw(false);
            ViewGroup viewGroup = vy0Var.b;
            int i5 = vy0Var.s0;
            viewGroup.setPadding(i5, 0, i5, 0);
            k16Var = k16Var2;
        }
        TLRPC.Chat M0 = li7.s1(vy0Var.a).M0(Long.valueOf(-j));
        l16 l16Var = new l16(vy0Var, context);
        vy0Var.l1 = l16Var;
        vy0Var.getContext();
        l16Var.setLayoutManager(new pa6(vy0Var.r1 == 0 ? 0 : 1, false));
        l16Var.setAdapter(new o16(vy0Var, context));
        l16Var.setVerticalScrollBarEnabled(false);
        l16Var.setClipToPadding(false);
        l16Var.setEnabled(true);
        l16Var.setSelectorDrawableColor(0);
        hxb.l(l16Var, 21, jwb.A5, null);
        l16Var.setOnScrollListener(new m16(vy0Var));
        l16Var.setOnItemClickListener(new l0(vy0Var, M0, (byte) 14));
        if (i != 0) {
            k16Var.addView(l16Var, b1f.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            l16Var.setSelectorDrawableColor(0);
            l16Var.setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624326, 120, 120, null);
            imageView.d();
            k16Var.addView(imageView, b1f.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        vy0Var.m1 = textView;
        zr8.v(textView, 1, 20.0f);
        if (i == 2) {
            hxb.X(textView, jwb.ch, null);
        } else {
            hxb.X(textView, jwb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (ve2.W(M0)) {
                textView.setText(jh6.M0(2131744479, null));
            } else {
                textView.setText(jh6.M0(2131744476, null));
            }
            k16Var.addView(textView, b1f.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(jh6.M0(2131742957, null));
            } else if (ve2.W(M0)) {
                textView.setText(jh6.M0(2131743047, null));
            } else {
                textView.setText(jh6.M0(2131742939, null));
            }
            k16Var.addView(textView, b1f.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(vy0Var.getContext());
        vy0Var.n1 = textView2;
        if (i == 2) {
            hxb.X(textView2, jwb.dh, null);
        } else {
            hxb.X(textView2, jwb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = vy0Var.o1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long C12 = ca7.C1((TLRPC.Peer) vy0Var.o1.get(i6));
            if (C12 < 0) {
                TLRPC.Chat M02 = li7.s1(vy0Var.a).M0(Long.valueOf(-C12));
                if (!ve2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        vy0Var.n1.setMovementMethod(new wl((byte) 0));
        hxb.G(vy0Var.n1, jwb.k5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (ve2.T(M0) && !M0.megagroup) {
                sb.append(jh6.M0(2131743029, null));
            } else {
                sb.append(jh6.M0(2131742904, null));
            }
            if (vy0Var.o1.size() > 1) {
                sb.append("\n\n");
                sb.append(jh6.M0(2131743014, null));
            } else {
                vy0Var.l1.setVisibility(8);
            }
            vy0Var.n1.setText(sb);
            vy0Var.n1.setGravity(49);
            k16Var.addView(vy0Var.n1, b1f.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = vy0Var.n1;
            if (z) {
                textView3.setText(jh6.M0(2131742902, null));
            } else {
                textView3.setText(jh6.M0(2131742903, null));
            }
            vy0Var.n1.setGravity((jh6.a0 ? 5 : 3) | 48);
            k16Var.addView(vy0Var.n1, b1f.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            k16Var.addView(vy0Var.l1, b1f.t(vy0Var.o1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        mc2 mc2Var = new mc2(vy0Var, context, false);
        vy0Var.k1 = mc2Var;
        ((View) mc2Var.d).setOnClickListener(new gx5(vy0Var, n16Var, (byte) 3));
        if (vy0Var.r1 == 0) {
            k16Var.addView(mc2Var, b1f.t(-1, 50, 51, 0, 0, 0, 0));
            mc2 mc2Var2 = new mc2(vy0Var, context, true);
            if (ve2.W(M0)) {
                mc2Var2.a(jh6.M0(2131743033, null), false);
            } else {
                mc2Var2.a(jh6.M0(2131742912, null), false);
            }
            ((View) mc2Var2.d).setOnClickListener(new tf5(vy0Var, (byte) 15));
            k16Var.addView(mc2Var2, b1f.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            k16Var.addView(mc2Var, b1f.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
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

    public static void y0(Activity activity, long j, k5 k5Var, qk7 qk7Var) {
        int i = B1;
        int i2 = k5Var.a;
        boolean z = true;
        if (i == i2 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 240000) {
            if (y1.size() != 1) {
                z = false;
            }
            qk7Var.f(z);
            return;
        }
        ce ceVar = new ce(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = li7.s1(i2).j1(j);
        ceVar.setOnCancelListener(new i16(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new ou0(ceVar, j, k5Var, qk7Var)), (byte) 1));
        try {
            ceVar.r(500L);
        } catch (Exception unused) {
        }
    }

    public static void z0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, n16 n16Var) {
        if (context != null) {
            int i2 = B1;
            int i3 = k5Var.a;
            if (i2 == i3 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 300000) {
                if (y1.size() == 1 && i != 0) {
                    n16Var.a(li7.s1(i3).j1(ca7.C1((TLRPC.Peer) y1.get(0))), false, false, false);
                    return;
                } else {
                    A0(context, j, y1, eVar, i, peer, n16Var);
                    return;
                }
            }
            ce ceVar = new ce(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = li7.s1(i3).j1(j);
            ceVar.setOnCancelListener(new i16(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new t65(ceVar, k5Var, n16Var, j, context, eVar, i, peer)), (byte) 0));
            try {
                ceVar.r(500L);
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
        mc2 mc2Var = this.k1;
        if (this.r1 == 0) {
            if (ve2.W(chat)) {
                mc2Var.a(jh6.a0("VoipChannelStartVoiceChat", null, 2131743026, new Object[0]), z);
                return;
            } else {
                mc2Var.a(jh6.a0("VoipGroupStartVoiceChat", null, 2131742895, new Object[0]), z);
                return;
            }
        }
        long C1 = ca7.C1(this.s1);
        boolean D = fi3.D(C1);
        int i = this.a;
        if (D) {
            mc2Var.a(jh6.a0("VoipGroupContinueAs", null, 2131742962, rjc.k(li7.s1(i).X1(Long.valueOf(C1)), true)), z);
            return;
        }
        TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-C1));
        if (M0 != null) {
            str = M0.title;
        } else {
            str = "";
        }
        mc2Var.a(jh6.a0("VoipGroupContinueAs", null, 2131742962, str), z);
    }

    public final void C0() {
        l16 l16Var = this.l1;
        if (this.r1 != 0) {
            if (l16Var.getChildCount() <= 0) {
                int paddingTop = l16Var.getPaddingTop();
                this.q1 = paddingTop;
                l16Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = l16Var.getChildAt(0);
            ie9 ie9Var = (ie9) l16Var.H(childAt);
            int top = childAt.getTop() - am.M(9.0f);
            if (top > 0 && ie9Var != null && ie9Var.b() == 0) {
                i = top;
            }
            if (this.q1 != i) {
                this.m1.setTranslationY(am.M(19.0f) + top);
                this.n1.setTranslationY(am.M(56.0f) + top);
                this.q1 = i;
                l16Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.u1;
        if (inputPeer != null) {
            n16 n16Var = this.x1;
            boolean z = true;
            if (this.o1.size() <= 1) {
                z = false;
            }
            n16Var.a(inputPeer, z, this.v1, false);
        }
    }

    @Override
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int x0 = jwb.x0(null, jwb.h5, false);
            if (this.i1 && (drawable = this.h1) != null && x0 != this.j1) {
                this.j1 = x0;
                drawable.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}

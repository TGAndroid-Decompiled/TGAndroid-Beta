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
public final class i06 extends ly0 {
    public static long A1;
    public static int B1;
    public static ArrayList y1;
    public static long z1;
    public Drawable h1;
    public boolean i1;
    public int j1;
    public ec2 k1;
    public e06 l1;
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
    public g06 x1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, g06 g06Var) {
        int i2;
        d06 d06Var;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            e33 e33Var = new e33(eVar, arrayList, j, g06Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(e33Var);
                return;
            } else {
                e33Var.show();
                return;
            }
        }
        ?? ly0Var = new ly0(context, false);
        ly0Var.u0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ly0Var.o1 = arrayList2;
        ly0Var.x1 = g06Var;
        ly0Var.r1 = i;
        Drawable e = a10.e(context, 2131232752);
        ly0Var.h1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) ly0Var.o1.get(i3);
                    if (e97.C1(peer2) == selfId) {
                        ly0Var.t1 = peer2;
                        ly0Var.s1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long C1 = e97.C1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) ly0Var.o1.get(i4);
                    if (e97.C1(peer3) == C1) {
                        ly0Var.t1 = peer3;
                        ly0Var.s1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                ly0Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = ly0Var.h1;
            i2 = lvb.w0(null, lvb.Wg, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int w0 = lvb.w0(null, lvb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            ly0Var.i1 = true;
            ly0Var.j1 = w0;
            ly0Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = w0;
        }
        ly0Var.G(i2);
        if (ly0Var.r1 == 0) {
            ?? c06Var = new c06(ly0Var, context);
            c06Var.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(c06Var);
            ly0Var.N = nestedScrollView;
            d06Var = c06Var;
        } else {
            d06 d06Var2 = new d06(ly0Var, context);
            ly0Var.b = d06Var2;
            d06Var2.setWillNotDraw(false);
            ViewGroup viewGroup = ly0Var.b;
            int i5 = ly0Var.s0;
            viewGroup.setPadding(i5, 0, i5, 0);
            d06Var = d06Var2;
        }
        TLRPC.Chat M0 = kh7.s1(ly0Var.a).M0(Long.valueOf(-j));
        e06 e06Var = new e06(ly0Var, context);
        ly0Var.l1 = e06Var;
        ly0Var.getContext();
        e06Var.setLayoutManager(new g96(ly0Var.r1 == 0 ? 0 : 1, false));
        e06Var.setAdapter(new h06(ly0Var, context));
        e06Var.setVerticalScrollBarEnabled(false);
        e06Var.setClipToPadding(false);
        e06Var.setEnabled(true);
        e06Var.setSelectorDrawableColor(0);
        jwb.l(e06Var, 21, lvb.A5, null);
        e06Var.setOnScrollListener(new f06(ly0Var));
        e06Var.setOnItemClickListener(new l0(ly0Var, M0, (byte) 14));
        if (i != 0) {
            d06Var.addView(e06Var, j0f.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            e06Var.setSelectorDrawableColor(0);
            e06Var.setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624325, 120, 120, null);
            imageView.d();
            d06Var.addView(imageView, j0f.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        ly0Var.m1 = textView;
        xq8.v(textView, 1, 20.0f);
        if (i == 2) {
            jwb.X(textView, lvb.eh, null);
        } else {
            jwb.X(textView, lvb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (ne2.W(M0)) {
                textView.setText(ag6.M0(2131744501, null));
            } else {
                textView.setText(ag6.M0(2131744498, null));
            }
            d06Var.addView(textView, j0f.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(ag6.M0(2131742979, null));
            } else if (ne2.W(M0)) {
                textView.setText(ag6.M0(2131743069, null));
            } else {
                textView.setText(ag6.M0(2131742961, null));
            }
            d06Var.addView(textView, j0f.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(ly0Var.getContext());
        ly0Var.n1 = textView2;
        if (i == 2) {
            jwb.X(textView2, lvb.fh, null);
        } else {
            jwb.X(textView2, lvb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = ly0Var.o1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long C12 = e97.C1((TLRPC.Peer) ly0Var.o1.get(i6));
            if (C12 < 0) {
                TLRPC.Chat M02 = kh7.s1(ly0Var.a).M0(Long.valueOf(-C12));
                if (!ne2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        ly0Var.n1.setMovementMethod(new ll((byte) 0));
        jwb.G(ly0Var.n1, lvb.k5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (ne2.T(M0) && !M0.megagroup) {
                sb.append(ag6.M0(2131743051, null));
            } else {
                sb.append(ag6.M0(2131742926, null));
            }
            if (ly0Var.o1.size() > 1) {
                sb.append("\n\n");
                sb.append(ag6.M0(2131743036, null));
            } else {
                ly0Var.l1.setVisibility(8);
            }
            ly0Var.n1.setText(sb);
            ly0Var.n1.setGravity(49);
            d06Var.addView(ly0Var.n1, j0f.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = ly0Var.n1;
            if (z) {
                textView3.setText(ag6.M0(2131742924, null));
            } else {
                textView3.setText(ag6.M0(2131742925, null));
            }
            ly0Var.n1.setGravity((ag6.a0 ? 5 : 3) | 48);
            d06Var.addView(ly0Var.n1, j0f.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            d06Var.addView(ly0Var.l1, j0f.t(ly0Var.o1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        ec2 ec2Var = new ec2(ly0Var, context, false);
        ly0Var.k1 = ec2Var;
        ((View) ec2Var.d).setOnClickListener(new cy5(ly0Var, g06Var, (byte) 1));
        if (ly0Var.r1 == 0) {
            d06Var.addView(ec2Var, j0f.t(-1, 50, 51, 0, 0, 0, 0));
            ec2 ec2Var2 = new ec2(ly0Var, context, true);
            if (ne2.W(M0)) {
                ec2Var2.a(ag6.M0(2131743055, null), false);
            } else {
                ec2Var2.a(ag6.M0(2131742934, null), false);
            }
            ((View) ec2Var2.d).setOnClickListener(new ve5(ly0Var, (byte) 12));
            d06Var.addView(ec2Var2, j0f.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            d06Var.addView(ec2Var, j0f.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        ly0Var.B0(M0, false);
        if (eVar != 0) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(ly0Var);
                return;
            }
            return;
        }
        ly0Var.show();
    }

    public static void y0(Activity activity, long j, k5 k5Var, rj7 rj7Var) {
        int i = B1;
        int i2 = k5Var.a;
        boolean z = true;
        if (i == i2 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 240000) {
            if (y1.size() != 1) {
                z = false;
            }
            rj7Var.g(z);
            return;
        }
        qd qdVar = new qd(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = kh7.s1(i2).j1(j);
        qdVar.setOnCancelListener(new b06(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new eu0(qdVar, j, k5Var, rj7Var)), (byte) 1));
        try {
            qdVar.q(500L);
        } catch (Exception unused) {
        }
    }

    public static void z0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, g06 g06Var) {
        if (context != null) {
            int i2 = B1;
            int i3 = k5Var.a;
            if (i2 == i3 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 300000) {
                if (y1.size() == 1 && i != 0) {
                    g06Var.a(kh7.s1(i3).j1(e97.C1((TLRPC.Peer) y1.get(0))), false, false, false);
                    return;
                } else {
                    A0(context, j, y1, eVar, i, peer, g06Var);
                    return;
                }
            }
            qd qdVar = new qd(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = kh7.s1(i3).j1(j);
            qdVar.setOnCancelListener(new b06(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new j55(qdVar, k5Var, g06Var, j, context, eVar, i, peer)), (byte) 0));
            try {
                qdVar.q(500L);
            } catch (Exception unused) {
            }
        }
    }

    public final void B0(TLRPC.Chat chat, boolean z) {
        String str;
        ec2 ec2Var = this.k1;
        if (this.r1 == 0) {
            if (ne2.W(chat)) {
                ec2Var.a(ag6.a0("VoipChannelStartVoiceChat", null, 2131743048, new Object[0]), z);
                return;
            } else {
                ec2Var.a(ag6.a0("VoipGroupStartVoiceChat", null, 2131742917, new Object[0]), z);
                return;
            }
        }
        long C1 = e97.C1(this.s1);
        boolean D = uh3.D(C1);
        int i = this.a;
        if (D) {
            ec2Var.a(ag6.a0("VoipGroupContinueAs", null, 2131742984, bjc.k(kh7.s1(i).X1(Long.valueOf(C1)), true)), z);
            return;
        }
        TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-C1));
        if (M0 != null) {
            str = M0.title;
        } else {
            str = "";
        }
        ec2Var.a(ag6.a0("VoipGroupContinueAs", null, 2131742984, str), z);
    }

    public final void C0() {
        e06 e06Var = this.l1;
        if (this.r1 != 0) {
            if (e06Var.getChildCount() <= 0) {
                int paddingTop = e06Var.getPaddingTop();
                this.q1 = paddingTop;
                e06Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = e06Var.getChildAt(0);
            dd9 dd9Var = (dd9) e06Var.H(childAt);
            int top = childAt.getTop() - pl.M(9.0f);
            if (top > 0 && dd9Var != null && dd9Var.b() == 0) {
                i = top;
            }
            if (this.q1 != i) {
                this.m1.setTranslationY(pl.M(19.0f) + top);
                this.n1.setTranslationY(pl.M(56.0f) + top);
                this.q1 = i;
                e06Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.u1;
        if (inputPeer != null) {
            g06 g06Var = this.x1;
            boolean z = true;
            if (this.o1.size() <= 1) {
                z = false;
            }
            g06Var.a(inputPeer, z, this.v1, false);
        }
    }

    @Override
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int w0 = lvb.w0(null, lvb.h5, false);
            if (this.i1 && (drawable = this.h1) != null && w0 != this.j1) {
                this.j1 = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}

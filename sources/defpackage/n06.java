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
public final class n06 extends qy0 {
    public static long A1;
    public static int B1;
    public static ArrayList y1;
    public static long z1;
    public Drawable h1;
    public boolean i1;
    public int j1;
    public jc2 k1;
    public j06 l1;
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
    public l06 x1;

    public static void A0(Context context, long j, ArrayList arrayList, e eVar, int i, TLRPC.Peer peer, l06 l06Var) {
        int i2;
        i06 i06Var;
        boolean z;
        if (i == 0) {
            if (arrayList.isEmpty()) {
                return;
            }
            j33 j33Var = new j33(eVar, arrayList, j, l06Var);
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(j33Var);
                return;
            } else {
                j33Var.show();
                return;
            }
        }
        ?? qy0Var = new qy0(context, false);
        qy0Var.u0 = false;
        ArrayList arrayList2 = new ArrayList(arrayList);
        qy0Var.o1 = arrayList2;
        qy0Var.x1 = l06Var;
        qy0Var.r1 = i;
        Drawable e = f10.e(context, 2131232752);
        qy0Var.h1 = e;
        if (i == 2) {
            if (VoIPService.getSharedInstance() != null) {
                long selfId = VoIPService.getSharedInstance().getSelfId();
                int size = arrayList2.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        break;
                    }
                    TLRPC.Peer peer2 = (TLRPC.Peer) qy0Var.o1.get(i3);
                    if (k97.C1(peer2) == selfId) {
                        qy0Var.t1 = peer2;
                        qy0Var.s1 = peer2;
                        break;
                    }
                    i3++;
                }
            } else if (peer != null) {
                long C1 = k97.C1(peer);
                int size2 = arrayList2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    TLRPC.Peer peer3 = (TLRPC.Peer) qy0Var.o1.get(i4);
                    if (k97.C1(peer3) == C1) {
                        qy0Var.t1 = peer3;
                        qy0Var.s1 = peer3;
                        break;
                    }
                    i4++;
                }
            } else {
                qy0Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            }
            Drawable drawable = qy0Var.h1;
            i2 = svb.x0(null, svb.Ug, false);
            drawable.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        } else {
            int x0 = svb.x0(null, svb.h5, false);
            e.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
            qy0Var.i1 = true;
            qy0Var.j1 = x0;
            qy0Var.s1 = (TLRPC.Peer) arrayList2.get(0);
            i2 = x0;
        }
        qy0Var.G(i2);
        if (qy0Var.r1 == 0) {
            ?? h06Var = new h06(qy0Var, context);
            h06Var.setOrientation(1);
            ?? nestedScrollView = new NestedScrollView(context);
            nestedScrollView.addView(h06Var);
            qy0Var.N = nestedScrollView;
            i06Var = h06Var;
        } else {
            i06 i06Var2 = new i06(qy0Var, context);
            qy0Var.b = i06Var2;
            i06Var2.setWillNotDraw(false);
            ViewGroup viewGroup = qy0Var.b;
            int i5 = qy0Var.s0;
            viewGroup.setPadding(i5, 0, i5, 0);
            i06Var = i06Var2;
        }
        TLRPC.Chat M0 = qh7.s1(qy0Var.a).M0(Long.valueOf(-j));
        j06 j06Var = new j06(qy0Var, context);
        qy0Var.l1 = j06Var;
        qy0Var.getContext();
        j06Var.setLayoutManager(new l96(qy0Var.r1 == 0 ? 0 : 1, false));
        j06Var.setAdapter(new m06(qy0Var, context));
        j06Var.setVerticalScrollBarEnabled(false);
        j06Var.setClipToPadding(false);
        j06Var.setEnabled(true);
        j06Var.setSelectorDrawableColor(0);
        qwb.l(j06Var, 21, svb.A5, null);
        j06Var.setOnScrollListener(new k06(qy0Var));
        j06Var.setOnItemClickListener(new l0(qy0Var, M0, (byte) 14));
        if (i != 0) {
            i06Var.addView(j06Var, n0f.d(-1, -1.0f, 51, 0.0f, 100.0f, 0.0f, 80.0f));
        } else {
            j06Var.setSelectorDrawableColor(0);
            j06Var.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
            ?? imageView = new ImageView(context);
            imageView.setAutoRepeat(true);
            imageView.f(2131624326, 120, 120, null);
            imageView.d();
            i06Var.addView(imageView, n0f.t(160, 160, 49, 17, 8, 17, 0));
        }
        TextView textView = new TextView(context);
        qy0Var.m1 = textView;
        er8.v(textView, 1, 20.0f);
        if (i == 2) {
            qwb.X(textView, svb.ch, null);
        } else {
            qwb.X(textView, svb.j5, null);
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (i == 0) {
            if (se2.W(M0)) {
                textView.setText(fg6.M0(2131744502, null));
            } else {
                textView.setText(fg6.M0(2131744499, null));
            }
            i06Var.addView(textView, n0f.t(-2, -2, 49, 23, 16, 23, 0));
        } else {
            if (i == 2) {
                textView.setText(fg6.M0(2131742980, null));
            } else if (se2.W(M0)) {
                textView.setText(fg6.M0(2131743070, null));
            } else {
                textView.setText(fg6.M0(2131742962, null));
            }
            i06Var.addView(textView, n0f.d(-2, -2.0f, 51, 23.0f, 8.0f, 23.0f, 0.0f));
        }
        TextView textView2 = new TextView(qy0Var.getContext());
        qy0Var.n1 = textView2;
        if (i == 2) {
            qwb.X(textView2, svb.dh, null);
        } else {
            qwb.X(textView2, svb.r5, null);
        }
        textView2.setTextSize(1, 14.0f);
        int size3 = qy0Var.o1.size();
        for (int i6 = 0; i6 < size3; i6++) {
            long C12 = k97.C1((TLRPC.Peer) qy0Var.o1.get(i6));
            if (C12 < 0) {
                TLRPC.Chat M02 = qh7.s1(qy0Var.a).M0(Long.valueOf(-C12));
                if (!se2.T(M02) || M02.megagroup) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        qy0Var.n1.setMovementMethod(new ql((byte) 0));
        qwb.G(qy0Var.n1, svb.k5, null);
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            if (se2.T(M0) && !M0.megagroup) {
                sb.append(fg6.M0(2131743052, null));
            } else {
                sb.append(fg6.M0(2131742927, null));
            }
            if (qy0Var.o1.size() > 1) {
                sb.append("\n\n");
                sb.append(fg6.M0(2131743037, null));
            } else {
                qy0Var.l1.setVisibility(8);
            }
            qy0Var.n1.setText(sb);
            qy0Var.n1.setGravity(49);
            i06Var.addView(qy0Var.n1, n0f.t(-2, -2, 49, 23, 0, 23, 5));
        } else {
            TextView textView3 = qy0Var.n1;
            if (z) {
                textView3.setText(fg6.M0(2131742925, null));
            } else {
                textView3.setText(fg6.M0(2131742926, null));
            }
            qy0Var.n1.setGravity((fg6.a0 ? 5 : 3) | 48);
            i06Var.addView(qy0Var.n1, n0f.d(-2, -2.0f, 51, 23.0f, 0.0f, 23.0f, 5.0f));
        }
        if (i == 0) {
            i06Var.addView(qy0Var.l1, n0f.t(qy0Var.o1.size() < 5 ? -2 : -1, 95, 49, 0, 6, 0, 0));
        }
        jc2 jc2Var = new jc2(qy0Var, context, false);
        qy0Var.k1 = jc2Var;
        ((View) jc2Var.d).setOnClickListener(new hy5(qy0Var, l06Var, (byte) 1));
        if (qy0Var.r1 == 0) {
            i06Var.addView(jc2Var, n0f.t(-1, 50, 51, 0, 0, 0, 0));
            jc2 jc2Var2 = new jc2(qy0Var, context, true);
            if (se2.W(M0)) {
                jc2Var2.a(fg6.M0(2131743056, null), false);
            } else {
                jc2Var2.a(fg6.M0(2131742935, null), false);
            }
            ((View) jc2Var2.d).setOnClickListener(new bf5(qy0Var, (byte) 12));
            i06Var.addView(jc2Var2, n0f.t(-1, 50, 51, 0, 0, 0, 0));
        } else {
            i06Var.addView(jc2Var, n0f.d(-1, 50.0f, 83, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        qy0Var.B0(M0, false);
        if (eVar != 0) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(qy0Var);
                return;
            }
            return;
        }
        qy0Var.show();
    }

    public static void y0(Activity activity, long j, k5 k5Var, xj7 xj7Var) {
        int i = B1;
        int i2 = k5Var.a;
        boolean z = true;
        if (i == i2 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 240000) {
            if (y1.size() != 1) {
                z = false;
            }
            xj7Var.i(z);
            return;
        }
        wd wdVar = new wd(3, null, activity);
        TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
        getgroupcalljoinas.peer = qh7.s1(i2).j1(j);
        wdVar.setOnCancelListener(new g06(k5Var, ConnectionsManager.getInstance(i2).sendRequest(getgroupcalljoinas, new ju0(wdVar, j, k5Var, xj7Var)), (byte) 1));
        try {
            wdVar.t(500L);
        } catch (Exception unused) {
        }
    }

    public static void z0(Context context, long j, k5 k5Var, e eVar, int i, TLRPC.Peer peer, l06 l06Var) {
        if (context != null) {
            int i2 = B1;
            int i3 = k5Var.a;
            if (i2 == i3 && A1 == j && y1 != null && SystemClock.elapsedRealtime() - z1 < 300000) {
                if (y1.size() == 1 && i != 0) {
                    l06Var.a(qh7.s1(i3).j1(k97.C1((TLRPC.Peer) y1.get(0))), false, false, false);
                    return;
                } else {
                    A0(context, j, y1, eVar, i, peer, l06Var);
                    return;
                }
            }
            wd wdVar = new wd(3, null, context);
            TL_phone.getGroupCallJoinAs getgroupcalljoinas = new TL_phone.getGroupCallJoinAs();
            getgroupcalljoinas.peer = qh7.s1(i3).j1(j);
            wdVar.setOnCancelListener(new g06(k5Var, ConnectionsManager.getInstance(i3).sendRequest(getgroupcalljoinas, new p55(wdVar, k5Var, l06Var, j, context, eVar, i, peer)), (byte) 0));
            try {
                wdVar.t(500L);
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
        jc2 jc2Var = this.k1;
        if (this.r1 == 0) {
            if (se2.W(chat)) {
                jc2Var.a(fg6.a0("VoipChannelStartVoiceChat", null, 2131743049, new Object[0]), z);
                return;
            } else {
                jc2Var.a(fg6.a0("VoipGroupStartVoiceChat", null, 2131742918, new Object[0]), z);
                return;
            }
        }
        long C1 = k97.C1(this.s1);
        boolean D = ai3.D(C1);
        int i = this.a;
        if (D) {
            jc2Var.a(fg6.a0("VoipGroupContinueAs", null, 2131742985, ijc.k(qh7.s1(i).X1(Long.valueOf(C1)), true)), z);
            return;
        }
        TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-C1));
        if (M0 != null) {
            str = M0.title;
        } else {
            str = "";
        }
        jc2Var.a(fg6.a0("VoipGroupContinueAs", null, 2131742985, str), z);
    }

    public final void C0() {
        j06 j06Var = this.l1;
        if (this.r1 != 0) {
            if (j06Var.getChildCount() <= 0) {
                int paddingTop = j06Var.getPaddingTop();
                this.q1 = paddingTop;
                j06Var.setTopGlowOffset(paddingTop);
                this.b.invalidate();
                return;
            }
            int i = 0;
            View childAt = j06Var.getChildAt(0);
            md9 md9Var = (md9) j06Var.H(childAt);
            int top = childAt.getTop() - ul.M(9.0f);
            if (top > 0 && md9Var != null && md9Var.b() == 0) {
                i = top;
            }
            if (this.q1 != i) {
                this.m1.setTranslationY(ul.M(19.0f) + top);
                this.n1.setTranslationY(ul.M(56.0f) + top);
                this.q1 = i;
                j06Var.setTopGlowOffset(i);
                this.b.invalidate();
            }
        }
    }

    @Override
    public final void E() {
        super.E();
        TLRPC.InputPeer inputPeer = this.u1;
        if (inputPeer != null) {
            l06 l06Var = this.x1;
            boolean z = true;
            if (this.o1.size() <= 1) {
                z = false;
            }
            l06Var.a(inputPeer, z, this.v1, false);
        }
    }

    @Override
    public final void l0() {
        Drawable drawable;
        super.l0();
        try {
            int x0 = svb.x0(null, svb.h5, false);
            if (this.i1 && (drawable = this.h1) != null && x0 != this.j1) {
                this.j1 = x0;
                drawable.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}

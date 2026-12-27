package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class hw4 extends e11 {
    public static final int z2 = 0;
    public String R1;
    public int S1;
    public TL_chatlists.chatlist_ChatlistInvite T1;
    public vic U1;
    public final boolean V1;
    public String W1;
    public ArrayList X1;
    public boolean Y1;
    public CharSequence Z1;
    public ArrayList a2;
    public ArrayList b2;
    public ArrayList c2;
    public ArrayList d2;
    public FrameLayout e2;
    public dw4 f2;
    public View g2;
    public gw4 h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public int o2;
    public int p2;
    public int q2;
    public int r2;
    public ew4 s2;
    public int t2;
    public boolean u2;
    public qhe v2;
    public int w2;
    public long x2;
    public long y2;

    public hw4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        qp7 qp7Var;
        TLRPC.Chat O0;
        this.S1 = -1;
        this.W1 = "";
        this.X1 = new ArrayList();
        this.Z1 = "";
        this.b2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.c2 = arrayList2;
        this.t2 = -1;
        this.w2 = -5;
        this.S1 = i;
        this.V1 = true;
        this.a2 = new ArrayList();
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        ArrayList arrayList3 = eVar.getMessagesController().L0;
        if (arrayList3 != null) {
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                if (((qp7) arrayList3.get(i2)).a == i) {
                    qp7Var = (qp7) arrayList3.get(i2);
                    break;
                }
            }
        }
        qp7Var = null;
        if (qp7Var != null) {
            this.W1 = qp7Var.b;
            this.X1 = qp7Var.c;
            this.Y1 = qp7Var.n;
            for (int i3 = 0; i3 < this.c2.size(); i3++) {
                TLRPC.Peer C1 = eVar.getMessagesController().C1(((Long) this.c2.get(i3)).longValue());
                if ((C1 instanceof TLRPC.TL_peerChat) || (C1 instanceof TLRPC.TL_peerChannel)) {
                    this.a2.add(C1);
                }
            }
            for (int i4 = 0; i4 < qp7Var.h.size(); i4++) {
                Long l = (Long) qp7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.c2.contains(l)) {
                    TLRPC.Peer C12 = eVar.getMessagesController().C1(longValue);
                    if (((C12 instanceof TLRPC.TL_peerChat) || (C12 instanceof TLRPC.TL_peerChannel)) && ((O0 = eVar.getMessagesController().O0(Long.valueOf(-longValue))) == null || !yg2.r0(O0))) {
                        this.a2.add(C12);
                    }
                }
            }
        }
        W0();
    }

    public static void X0(e eVar, int i, qhe qheVar) {
        qp7 qp7Var;
        ArrayList arrayList = eVar.getMessagesController().L0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((qp7) arrayList.get(i2)).a == i) {
                    qp7Var = (qp7) arrayList.get(i2);
                    break;
                }
            }
        }
        qp7Var = null;
        ps7 ps7Var = new ps7(i, eVar, qheVar, (byte) 28);
        if (qp7Var != null && qp7Var.e()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
            String M0 = qo6.M0(2131750713, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131750711, null);
            alertDialog$Builder.g(qo6.M0(2131752532, null), new s92(qheVar, (byte) 1));
            alertDialog$Builder.j(qo6.M0(2131751521, null), new ux3(ps7Var, (byte) 26));
            eVar.showDialog(dfVar);
            TextView textView = (TextView) dfVar.d(-1);
            if (textView != null) {
                qsd.X(textView, ord.k7, null);
                return;
            }
            return;
        }
        ps7Var.run();
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        return new aw4(this);
    }

    @Override
    public final CharSequence F0() {
        if (this.V1) {
            return qo6.M0(2131750551, null);
        }
        if (this.T1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return qo6.M0(2131750554, null);
        }
        ArrayList arrayList = this.a2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return qo6.M0(2131750553, null);
        }
        return qo6.M0(2131750552, null);
    }

    @Override
    public final void L0(b6b b6bVar) {
        float f;
        oo9 oo9Var = this.m1;
        oo9Var.setOverScrollMode(2);
        int M = an.M(6.0f);
        int M2 = an.M(6.0f);
        if (this.f2 != null) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        oo9Var.setPadding(M, 0, M2, an.M(f));
        oo9Var.setOnItemClickListener(new uo4(this, (byte) 3));
    }

    public final void U0(boolean z) {
        String str;
        String G = qo6.G(this.c2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (z && this.s2 != null) {
            str = ", " + ((Object) this.s2.b.getText());
        } else {
            str = "";
        }
        an.k2(G.concat(str));
    }

    public final void V0(ew4 ew4Var, boolean z) {
        int i;
        ArrayList arrayList = this.a2;
        ArrayList arrayList2 = this.c2;
        arrayList2.clear();
        arrayList2.addAll(this.b2);
        int i2 = 0;
        if (!z) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                long n = dm3.n((TLRPC.Peer) arrayList.get(i3));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        Y0(true);
        if (z) {
            i = 2131745226;
        } else {
            i = 2131751380;
        }
        ew4Var.a(qo6.M0(i, null), new pn7(this, ew4Var, z, (byte) 21));
        U0(true);
        while (true) {
            oo9 oo9Var = this.m1;
            if (i2 < oo9Var.getChildCount()) {
                View childAt = oo9Var.getChildAt(i2);
                if (childAt instanceof dp5) {
                    Object tag = childAt.getTag();
                    if (tag instanceof Long) {
                        ((dp5) childAt).c(arrayList2.contains((Long) tag), true);
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void W0() {
        boolean z;
        long j;
        boolean r0;
        ArrayList arrayList = this.d2;
        this.Z1 = an.L2(this.W1, "✱", "*");
        ArrayList arrayList2 = this.a2;
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.Peer peer = (TLRPC.Peer) arrayList2.get(i);
                if (peer != null) {
                    if (peer instanceof TLRPC.TL_peerUser) {
                        j = peer.user_id;
                        z = false;
                    } else {
                        boolean z3 = peer instanceof TLRPC.TL_peerChat;
                        e eVar = this.q1;
                        if (z3) {
                            j = -peer.chat_id;
                            r0 = yg2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = yg2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
                        } else {
                            z = false;
                            j = 0;
                        }
                        z = !r0;
                    }
                    if (j != 0 && !this.V1) {
                        if (z) {
                            this.b2.add(Long.valueOf(j));
                        }
                        this.c2.add(Long.valueOf(j));
                    }
                }
            }
        }
        this.i2 = 1;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int i2 = this.i2;
            int i3 = i2 + 1;
            this.j2 = i2;
            int i4 = i2 + 2;
            this.i2 = i4;
            this.k2 = i3;
            this.l2 = i4;
            int size = arrayList2.size() + i4;
            this.i2 = size;
            this.m2 = size;
        } else {
            this.j2 = -1;
            this.k2 = -1;
            this.l2 = -1;
            this.m2 = -1;
        }
        int i5 = this.i2;
        this.i2 = i5 + 1;
        this.n2 = i5;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i6 = this.i2;
            int i7 = i6 + 1;
            this.i2 = i7;
            this.o2 = i6;
            this.p2 = i7;
            int size2 = arrayList.size() + i7;
            this.q2 = size2;
            this.i2 = size2 + 1;
            this.r2 = size2;
        } else {
            this.o2 = -1;
            this.p2 = -1;
            this.q2 = -1;
            this.r2 = -1;
        }
        Context context = getContext();
        ?? frameLayout = new FrameLayout(context);
        d93 d93Var = d93.h;
        frameLayout.e = new go(350L, d93Var);
        float f = 0.0f;
        frameLayout.n = 0.0f;
        frameLayout.w = 1.0f;
        frameLayout.H = 1.0f;
        frameLayout.I = true;
        frameLayout.M = ord.I.o();
        View view = new View(context);
        frameLayout.f = view;
        int i8 = ord.xi;
        view.setBackground(grd.d(0, grd.b(ord.v0(null, i8, false)), 8.0f));
        frameLayout.addView(view, tzg.c(-1.0f, -1));
        ShapeDrawable Z = ord.Z(an.M(8.0f), ord.v0(null, i8, false));
        frameLayout.h = Z;
        frameLayout.setBackground(Z);
        Paint paint = new Paint(1);
        frameLayout.a = paint;
        int i9 = ord.Bi;
        paint.setColor(ord.v0(null, i9, false));
        hp hpVar = new hp(true, true, false);
        frameLayout.b = hpVar;
        hpVar.n(0.3f, 250L, d93Var);
        hpVar.setCallback(frameLayout);
        hpVar.w(an.M(14.0f));
        hpVar.x(an.o());
        hpVar.u(ord.v0(null, i9, false));
        hpVar.t("", true, true);
        hpVar.b = 1;
        hp hpVar2 = new hp(false, false, true);
        frameLayout.c = hpVar2;
        hpVar2.n(0.3f, 250L, d93Var);
        hpVar2.setCallback(frameLayout);
        hpVar2.w(an.M(12.0f));
        hpVar2.x(an.o());
        hpVar2.u(ord.v0(null, i8, false));
        hpVar2.t("", true, true);
        hpVar2.b = 1;
        frameLayout.setWillNotDraw(false);
        this.f2 = frameLayout;
        frameLayout.setOnClickListener(new pk3(this, (byte) 21));
        this.b.addView(this.f2, tzg.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.g2 = view2;
        qsd.h(ord.U6, null, view2);
        this.b.addView(this.g2, tzg.d(-1, 1.0f / an.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        int M = an.M(6.0f);
        int M2 = an.M(6.0f);
        if (this.f2 != null) {
            f = 68.0f;
        }
        this.m1.setPadding(M, 0, M2, an.M(f));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.e2 = frameLayout2;
        this.b.addView(frameLayout2, tzg.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        E(ord.v0(null, ord.b5, false));
        Y0(false);
        this.n1.setTitle(F0());
    }

    public final void Y0(boolean z) {
        String M0;
        float f;
        int i;
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.T1;
        ArrayList arrayList = this.c2;
        int size = arrayList.size();
        dw4 dw4Var = this.f2;
        if (dw4Var != null) {
            if (this.V1) {
                if (size > 0) {
                    i = 2131750587;
                } else {
                    i = 2131750588;
                }
                dw4Var.b(qo6.M0(i, null), z);
            } else {
                ArrayList arrayList2 = this.a2;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    int i2 = 0;
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.f2.b(qo6.V(null, null, 2131750593, vh7.O5(p24.m(this.W1, this.f2.b.a.getFontMetricsInt(), false, null, 0), this.X1, this.f2.b.a.getFontMetricsInt(), false)), z);
                        dw4 dw4Var2 = this.f2;
                        if (this.Y1) {
                            i2 = 26;
                        }
                        dw4Var2.b.p = i2;
                    } else {
                        dw4 dw4Var3 = this.f2;
                        if (size > 0) {
                            M0 = qo6.G(size, "FolderLinkButtonJoinPlural", new Object[0]);
                        } else {
                            M0 = qo6.M0(2131750589, null);
                        }
                        dw4Var3.b(M0, z);
                    }
                } else {
                    this.f2.b(qo6.M0(2131747396, null), z);
                }
            }
            dw4 dw4Var4 = this.f2;
            hp hpVar = dw4Var4.c;
            if (z) {
                hpVar.a();
                int i3 = dw4Var4.y;
                if (size != i3 && size > 0 && i3 > 0) {
                    ValueAnimator valueAnimator = dw4Var4.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        dw4Var4.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dw4Var4.x = ofFloat;
                    ofFloat.addUpdateListener(new bw4(dw4Var4, (byte) 1));
                    dw4Var4.x.addListener(new jo4(dw4Var4, (byte) 1));
                    w50.p(2.0f, dw4Var4.x);
                    dw4Var4.x.setDuration(200L);
                    dw4Var4.x.start();
                }
            }
            dw4Var4.y = size;
            if (size != 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            dw4Var4.d = f;
            hpVar.t(String.valueOf(size), z, true);
            dw4Var4.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.f2.setEnabled(!arrayList.isEmpty());
            }
        }
        gw4 gw4Var = this.h2;
        if (gw4Var != null) {
            gw4Var.a();
        }
    }

    public final void Z0() {
        int i;
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.a2;
        ew4 ew4Var = this.s2;
        if (ew4Var == null) {
            return;
        }
        boolean z = false;
        if (this.V1) {
            ew4Var.b(qo6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            ew4Var.b(qo6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 != null && arrayList2.size() - arrayList.size() > 1) {
            if (this.c2.size() >= arrayList2.size() - arrayList.size()) {
                z = true;
            }
            ew4 ew4Var2 = this.s2;
            if (z) {
                i = 2131751380;
            } else {
                i = 2131745226;
            }
            ew4Var2.a(qo6.M0(i, null), new lfe((byte) 20, this, z));
            return;
        }
        this.s2.a("", null);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        if (this.t2 >= 0) {
            this.q1.getConnectionsManager().cancelRequest(this.t2, true);
        }
        qhe qheVar = this.v2;
        if (qheVar != null) {
            qheVar.a(Boolean.valueOf(this.u2));
            this.v2 = null;
        }
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            int v0 = ord.v0(null, ord.b5, false);
            if (this.I0 != v0) {
                E(v0);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}

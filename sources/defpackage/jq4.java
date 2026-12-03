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
public final class jq4 extends mz0 {
    public static final int w2 = 0;
    public String O1;
    public int P1;
    public TL_chatlists.chatlist_ChatlistInvite Q1;
    public TL_chatlists.TL_chatlists_chatlistUpdates R1;
    public final boolean S1;
    public String T1;
    public ArrayList U1;
    public boolean V1;
    public CharSequence W1;
    public ArrayList X1;
    public ArrayList Y1;
    public ArrayList Z1;
    public ArrayList a2;
    public FrameLayout b2;
    public fq4 c2;
    public View d2;
    public iq4 e2;
    public int f2;
    public int g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public int o2;
    public gq4 p2;
    public int q2;
    public boolean r2;
    public qic s2;
    public int t2;
    public long u2;
    public long v2;

    public jq4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        gg7 gg7Var;
        TLRPC.Chat M0;
        this.P1 = -1;
        this.T1 = "";
        this.U1 = new ArrayList();
        this.W1 = "";
        this.Y1 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.Z1 = arrayList2;
        this.q2 = -1;
        this.t2 = -5;
        this.P1 = i;
        this.S1 = true;
        this.X1 = new ArrayList();
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        ArrayList arrayList3 = eVar.getMessagesController().I0;
        if (arrayList3 != null) {
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                if (((gg7) arrayList3.get(i2)).a == i) {
                    gg7Var = (gg7) arrayList3.get(i2);
                    break;
                }
            }
        }
        gg7Var = null;
        if (gg7Var != null) {
            this.T1 = gg7Var.b;
            this.U1 = gg7Var.c;
            this.V1 = gg7Var.n;
            for (int i3 = 0; i3 < this.Z1.size(); i3++) {
                TLRPC.Peer y1 = eVar.getMessagesController().y1(((Long) this.Z1.get(i3)).longValue());
                if ((y1 instanceof TLRPC.TL_peerChat) || (y1 instanceof TLRPC.TL_peerChannel)) {
                    this.X1.add(y1);
                }
            }
            for (int i4 = 0; i4 < gg7Var.h.size(); i4++) {
                Long l = (Long) gg7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.Z1.contains(l)) {
                    TLRPC.Peer y12 = eVar.getMessagesController().y1(longValue);
                    if (((y12 instanceof TLRPC.TL_peerChat) || (y12 instanceof TLRPC.TL_peerChannel)) && ((M0 = eVar.getMessagesController().M0(Long.valueOf(-longValue))) == null || !oe2.r0(M0))) {
                        this.X1.add(y12);
                    }
                }
            }
        }
        V0();
    }

    public static void W0(e eVar, int i, qic qicVar) {
        gg7 gg7Var;
        ArrayList arrayList = eVar.getMessagesController().I0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((gg7) arrayList.get(i2)).a == i) {
                    gg7Var = (gg7) arrayList.get(i2);
                    break;
                }
            }
        }
        gg7Var = null;
        fj7 fj7Var = new fj7(i, eVar, qicVar, (byte) 27);
        if (gg7Var != null && gg7Var.e()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
            String M0 = qf6.M0(2131750747, null);
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = qf6.M0(2131750745, null);
            alertDialog$Builder.g(qf6.M0(2131752562, null), new u72(qicVar, (byte) 1));
            alertDialog$Builder.j(qf6.M0(2131751555, null), new jw3(fj7Var, (byte) 23));
            eVar.showDialog(qdVar);
            TextView textView = (TextView) qdVar.c(-1);
            if (textView != null) {
                uub.X(textView, wtb.q7, null);
                return;
            }
            return;
        }
        fj7Var.run();
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        return new cq4(this);
    }

    @Override
    public final CharSequence E0() {
        if (this.S1) {
            return qf6.M0(2131750585, null);
        }
        if (this.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return qf6.M0(2131750588, null);
        }
        ArrayList arrayList = this.X1;
        if (arrayList != null && !arrayList.isEmpty()) {
            return qf6.M0(2131750587, null);
        }
        return qf6.M0(2131750586, null);
    }

    @Override
    public final void K0(psa psaVar) {
        float f;
        mc9 mc9Var = this.j1;
        mc9Var.setOverScrollMode(2);
        int M = pl.M(6.0f);
        int M2 = pl.M(6.0f);
        if (this.c2 != null) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        mc9Var.setPadding(M, 0, M2, pl.M(f));
        mc9Var.setOnItemClickListener(new vj4(this, (byte) 2));
    }

    public final void T0(boolean z) {
        String str;
        String G = qf6.G(this.Z1.size(), "FilterInviteHeaderChats", new Object[0]);
        if (z && this.p2 != null) {
            str = ", " + ((Object) this.p2.b.getText());
        } else {
            str = "";
        }
        pl.i2(G.concat(str));
    }

    public final void U0(gq4 gq4Var, boolean z) {
        int i;
        ArrayList arrayList = this.X1;
        ArrayList arrayList2 = this.Z1;
        arrayList2.clear();
        arrayList2.addAll(this.Y1);
        int i2 = 0;
        if (!z) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                long n = vh3.n((TLRPC.Peer) arrayList.get(i3));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        X0(true);
        if (z) {
            i = 2131745383;
        } else {
            i = 2131751414;
        }
        gq4Var.a(qf6.M0(i, null), new ie7(this, gq4Var, z, (byte) 20));
        T0(true);
        while (true) {
            mc9 mc9Var = this.j1;
            if (i2 < mc9Var.getChildCount()) {
                View childAt = mc9Var.getChildAt(i2);
                if (childAt instanceof wg5) {
                    Object tag = childAt.getTag();
                    if (tag instanceof Long) {
                        ((wg5) childAt).c(arrayList2.contains((Long) tag), true);
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void V0() {
        boolean z;
        long j;
        boolean r0;
        ArrayList arrayList = this.a2;
        this.W1 = pl.I2(this.T1, "✱", "*");
        ArrayList arrayList2 = this.X1;
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.Peer peer = (TLRPC.Peer) arrayList2.get(i);
                if (peer != null) {
                    if (peer instanceof TLRPC.TL_peerUser) {
                        j = peer.user_id;
                        z = false;
                    } else {
                        boolean z2 = peer instanceof TLRPC.TL_peerChat;
                        e eVar = this.n1;
                        if (z2) {
                            j = -peer.chat_id;
                            r0 = oe2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = oe2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else {
                            z = false;
                            j = 0;
                        }
                        z = !r0;
                    }
                    if (j != 0 && !this.S1) {
                        if (z) {
                            this.Y1.add(Long.valueOf(j));
                        }
                        this.Z1.add(Long.valueOf(j));
                    }
                }
            }
        }
        this.f2 = 1;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int i2 = this.f2;
            int i3 = i2 + 1;
            this.g2 = i2;
            int i4 = i2 + 2;
            this.f2 = i4;
            this.h2 = i3;
            this.i2 = i4;
            int size = arrayList2.size() + i4;
            this.f2 = size;
            this.j2 = size;
        } else {
            this.g2 = -1;
            this.h2 = -1;
            this.i2 = -1;
            this.j2 = -1;
        }
        int i5 = this.f2;
        this.f2 = i5 + 1;
        this.k2 = i5;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i6 = this.f2;
            int i7 = i6 + 1;
            this.f2 = i7;
            this.l2 = i6;
            this.m2 = i7;
            int size2 = arrayList.size() + i7;
            this.n2 = size2;
            this.f2 = size2 + 1;
            this.o2 = size2;
        } else {
            this.l2 = -1;
            this.m2 = -1;
            this.n2 = -1;
            this.o2 = -1;
        }
        Context context = getContext();
        ?? frameLayout = new FrameLayout(context);
        k63 k63Var = k63.h;
        frameLayout.e = new um(350L, k63Var);
        float f = 0.0f;
        frameLayout.n = 0.0f;
        frameLayout.w = 1.0f;
        frameLayout.E = 1.0f;
        frameLayout.F = true;
        frameLayout.J = wtb.I.o();
        View view = new View(context);
        frameLayout.f = view;
        int i8 = wtb.Fi;
        view.setBackground(otb.d(0, otb.b(wtb.w0(null, i8, false)), 8.0f));
        frameLayout.addView(view, sye.c(-1.0f, -1));
        ShapeDrawable b0 = wtb.b0(pl.M(8.0f), wtb.w0(null, i8, false));
        frameLayout.h = b0;
        frameLayout.setBackground(b0);
        Paint paint = new Paint(1);
        frameLayout.a = paint;
        int i9 = wtb.Ji;
        paint.setColor(wtb.w0(null, i9, false));
        un unVar = new un(true, true, false);
        frameLayout.b = unVar;
        unVar.n(0.3f, 250L, k63Var);
        unVar.setCallback(frameLayout);
        unVar.w(pl.M(14.0f));
        unVar.x(pl.o());
        unVar.u(wtb.w0(null, i9, false));
        unVar.t("", true, true);
        unVar.b = 1;
        un unVar2 = new un(false, false, true);
        frameLayout.c = unVar2;
        unVar2.n(0.3f, 250L, k63Var);
        unVar2.setCallback(frameLayout);
        unVar2.w(pl.M(12.0f));
        unVar2.x(pl.o());
        unVar2.u(wtb.w0(null, i8, false));
        unVar2.t("", true, true);
        unVar2.b = 1;
        frameLayout.setWillNotDraw(false);
        this.c2 = frameLayout;
        frameLayout.setOnClickListener(new lj3(this, (byte) 19));
        this.b.addView(this.c2, sye.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.d2 = view2;
        uub.h(wtb.a7, null, view2);
        this.b.addView(this.d2, sye.d(-1, 1.0f / pl.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        int M = pl.M(6.0f);
        int M2 = pl.M(6.0f);
        if (this.c2 != null) {
            f = 68.0f;
        }
        this.j1.setPadding(M, 0, M2, pl.M(f));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.b2 = frameLayout2;
        this.b.addView(frameLayout2, sye.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        H(wtb.w0(null, wtb.h5, false));
        X0(false);
        this.k1.setTitle(E0());
    }

    public final void X0(boolean z) {
        String M0;
        float f;
        int i;
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.Q1;
        ArrayList arrayList = this.Z1;
        int size = arrayList.size();
        fq4 fq4Var = this.c2;
        if (fq4Var != null) {
            if (this.S1) {
                if (size > 0) {
                    i = 2131750621;
                } else {
                    i = 2131750622;
                }
                fq4Var.b(qf6.M0(i, null), z);
            } else {
                ArrayList arrayList2 = this.X1;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    int i2 = 0;
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.c2.b(qf6.V(null, null, 2131750627, u87.C5(tx3.m(this.T1, this.c2.b.a.getFontMetricsInt(), false, null, 0), this.U1, this.c2.b.a.getFontMetricsInt(), false)), z);
                        fq4 fq4Var2 = this.c2;
                        if (this.V1) {
                            i2 = 26;
                        }
                        fq4Var2.b.p = i2;
                    } else {
                        fq4 fq4Var3 = this.c2;
                        if (size > 0) {
                            M0 = qf6.G(size, "FolderLinkButtonJoinPlural", new Object[0]);
                        } else {
                            M0 = qf6.M0(2131750623, null);
                        }
                        fq4Var3.b(M0, z);
                    }
                } else {
                    this.c2.b(qf6.M0(2131747545, null), z);
                }
            }
            fq4 fq4Var4 = this.c2;
            un unVar = fq4Var4.c;
            if (z) {
                unVar.a();
                int i3 = fq4Var4.y;
                if (size != i3 && size > 0 && i3 > 0) {
                    ValueAnimator valueAnimator = fq4Var4.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        fq4Var4.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    fq4Var4.x = ofFloat;
                    ofFloat.addUpdateListener(new dq4(fq4Var4, (byte) 1));
                    fq4Var4.x.addListener(new fi2(fq4Var4, (byte) 24));
                    a10.o(2.0f, fq4Var4.x);
                    fq4Var4.x.setDuration(200L);
                    fq4Var4.x.start();
                }
            }
            fq4Var4.y = size;
            if (size != 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            fq4Var4.d = f;
            unVar.t(String.valueOf(size), z, true);
            fq4Var4.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.c2.setEnabled(!arrayList.isEmpty());
            }
        }
        iq4 iq4Var = this.e2;
        if (iq4Var != null) {
            iq4Var.a();
        }
    }

    public final void Y0() {
        int i;
        ArrayList arrayList = this.Y1;
        ArrayList arrayList2 = this.X1;
        gq4 gq4Var = this.p2;
        if (gq4Var == null) {
            return;
        }
        boolean z = false;
        if (this.S1) {
            gq4Var.b(qf6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            gq4Var.b(qf6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 != null && arrayList2.size() - arrayList.size() > 1) {
            if (this.Z1.size() >= arrayList2.size() - arrayList.size()) {
                z = true;
            }
            gq4 gq4Var2 = this.p2;
            if (z) {
                i = 2131751414;
            } else {
                i = 2131745383;
            }
            gq4Var2.a(qf6.M0(i, null), new xgc((byte) 20, this, z));
            return;
        }
        this.p2.a("", null);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        if (this.q2 >= 0) {
            this.n1.getConnectionsManager().cancelRequest(this.q2, true);
        }
        qic qicVar = this.s2;
        if (qicVar != null) {
            qicVar.a(Boolean.valueOf(this.r2));
            this.s2 = null;
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int w0 = wtb.w0(null, wtb.h5, false);
            if (this.F0 != w0) {
                H(w0);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}

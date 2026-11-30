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
public final class so4 extends oy0 {
    public static final int A2 = 0;
    public String S1;
    public int T1;
    public TL_chatlists.chatlist_ChatlistInvite U1;
    public TL_chatlists.TL_chatlists_chatlistUpdates V1;
    public final boolean W1;
    public String X1;
    public ArrayList Y1;
    public boolean Z1;
    public CharSequence a2;
    public ArrayList b2;
    public ArrayList c2;
    public ArrayList d2;
    public ArrayList e2;
    public FrameLayout f2;
    public oo4 g2;
    public View h2;
    public ro4 i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public int o2;
    public int p2;
    public int q2;
    public int r2;
    public int s2;
    public po4 t2;
    public int u2;
    public boolean v2;
    public ngc w2;
    public int x2;
    public long y2;
    public long z2;

    public so4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        ke7 ke7Var;
        TLRPC.Chat M0;
        this.T1 = -1;
        this.X1 = "";
        this.Y1 = new ArrayList();
        this.a2 = "";
        this.c2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.d2 = arrayList2;
        this.u2 = -1;
        this.x2 = -5;
        this.T1 = i;
        this.W1 = true;
        this.b2 = new ArrayList();
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        ArrayList arrayList3 = eVar.getMessagesController().G0;
        if (arrayList3 != null) {
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                if (((ke7) arrayList3.get(i2)).a == i) {
                    ke7Var = (ke7) arrayList3.get(i2);
                    break;
                }
            }
        }
        ke7Var = null;
        if (ke7Var != null) {
            this.X1 = ke7Var.b;
            this.Y1 = ke7Var.c;
            this.Z1 = ke7Var.n;
            for (int i3 = 0; i3 < this.d2.size(); i3++) {
                TLRPC.Peer y1 = eVar.getMessagesController().y1(((Long) this.d2.get(i3)).longValue());
                if ((y1 instanceof TLRPC.TL_peerChat) || (y1 instanceof TLRPC.TL_peerChannel)) {
                    this.b2.add(y1);
                }
            }
            for (int i4 = 0; i4 < ke7Var.h.size(); i4++) {
                Long l = (Long) ke7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.d2.contains(l)) {
                    TLRPC.Peer y12 = eVar.getMessagesController().y1(longValue);
                    if (((y12 instanceof TLRPC.TL_peerChat) || (y12 instanceof TLRPC.TL_peerChannel)) && ((M0 = eVar.getMessagesController().M0(Long.valueOf(-longValue))) == null || !gd2.r0(M0))) {
                        this.b2.add(y12);
                    }
                }
            }
        }
        b1();
    }

    public static void c1(e eVar, int i, ngc ngcVar) {
        ke7 ke7Var;
        ArrayList arrayList = eVar.getMessagesController().G0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((ke7) arrayList.get(i2)).a == i) {
                    ke7Var = (ke7) arrayList.get(i2);
                    break;
                }
            }
        }
        ke7Var = null;
        lh7 lh7Var = new lh7(i, eVar, ngcVar, (byte) 27);
        if (ke7Var != null && ke7Var.e()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
            String M0 = xd6.M0(2131750747, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131750745, null);
            alertDialog$Builder.g(xd6.M0(2131752562, null), new m62(ngcVar, (byte) 1));
            alertDialog$Builder.j(xd6.M0(2131751555, null), new yu3(lh7Var, (byte) 22));
            eVar.showDialog(idVar);
            TextView textView = (TextView) idVar.c(-1);
            if (textView != null) {
                vsb.X(textView, xrb.q7, null);
                return;
            }
            return;
        }
        lh7Var.run();
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        return new lo4(this);
    }

    @Override
    public final CharSequence K0() {
        if (this.W1) {
            return xd6.M0(2131750585, null);
        }
        if (this.U1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return xd6.M0(2131750588, null);
        }
        ArrayList arrayList = this.b2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return xd6.M0(2131750587, null);
        }
        return xd6.M0(2131750586, null);
    }

    @Override
    public final void Q0(rqa rqaVar) {
        float f;
        ra9 ra9Var = this.n1;
        ra9Var.setOverScrollMode(2);
        int M = hl.M(6.0f);
        int M2 = hl.M(6.0f);
        if (this.g2 != null) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        ra9Var.setPadding(M, 0, M2, hl.M(f));
        ra9Var.setOnItemClickListener(new di4(this, (byte) 2));
    }

    public final void Z0(boolean z) {
        String str;
        String G = xd6.G(this.d2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (z && this.t2 != null) {
            str = ", " + ((Object) this.t2.b.getText());
        } else {
            str = "";
        }
        hl.h2(G.concat(str));
    }

    public final void a1(po4 po4Var, boolean z) {
        int i;
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.d2;
        arrayList2.clear();
        arrayList2.addAll(this.c2);
        int i2 = 0;
        if (!z) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                long n = ig3.n((TLRPC.Peer) arrayList.get(i3));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        d1(true);
        if (z) {
            i = 2131745390;
        } else {
            i = 2131751414;
        }
        po4Var.a(xd6.M0(i, null), new jc7(this, po4Var, z, (byte) 20));
        Z0(true);
        while (true) {
            ra9 ra9Var = this.n1;
            if (i2 < ra9Var.getChildCount()) {
                View childAt = ra9Var.getChildAt(i2);
                if (childAt instanceof df5) {
                    Object tag = childAt.getTag();
                    if (tag instanceof Long) {
                        ((df5) childAt).c(arrayList2.contains((Long) tag), true);
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void b1() {
        boolean z;
        long j;
        boolean r0;
        ArrayList arrayList = this.e2;
        this.a2 = hl.H2(this.X1, "✱", "*");
        ArrayList arrayList2 = this.b2;
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.Peer peer = (TLRPC.Peer) arrayList2.get(i);
                if (peer != null) {
                    if (peer instanceof TLRPC.TL_peerUser) {
                        j = peer.user_id;
                        z = false;
                    } else {
                        boolean z2 = peer instanceof TLRPC.TL_peerChat;
                        e eVar = this.r1;
                        if (z2) {
                            j = -peer.chat_id;
                            r0 = gd2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = gd2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else {
                            z = false;
                            j = 0;
                        }
                        z = !r0;
                    }
                    if (j != 0 && !this.W1) {
                        if (z) {
                            this.c2.add(Long.valueOf(j));
                        }
                        this.d2.add(Long.valueOf(j));
                    }
                }
            }
        }
        this.j2 = 1;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int i2 = this.j2;
            int i3 = i2 + 1;
            this.k2 = i2;
            int i4 = i2 + 2;
            this.j2 = i4;
            this.l2 = i3;
            this.m2 = i4;
            int size = arrayList2.size() + i4;
            this.j2 = size;
            this.n2 = size;
        } else {
            this.k2 = -1;
            this.l2 = -1;
            this.m2 = -1;
            this.n2 = -1;
        }
        int i5 = this.j2;
        this.j2 = i5 + 1;
        this.o2 = i5;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i6 = this.j2;
            int i7 = i6 + 1;
            this.j2 = i7;
            this.p2 = i6;
            this.q2 = i7;
            int size2 = arrayList.size() + i7;
            this.r2 = size2;
            this.j2 = size2 + 1;
            this.s2 = size2;
        } else {
            this.p2 = -1;
            this.q2 = -1;
            this.r2 = -1;
            this.s2 = -1;
        }
        Context context = getContext();
        ?? frameLayout = new FrameLayout(context);
        v43 v43Var = v43.h;
        frameLayout.e = new mm(350L, v43Var);
        float f = 0.0f;
        frameLayout.n = 0.0f;
        frameLayout.w = 1.0f;
        frameLayout.E = 1.0f;
        frameLayout.F = true;
        frameLayout.J = xrb.I.o();
        View view = new View(context);
        frameLayout.f = view;
        int i8 = xrb.Fi;
        view.setBackground(prb.d(0, prb.b(xrb.w0(null, i8, false)), 8.0f));
        frameLayout.addView(view, rwe.c(-1.0f, -1));
        ShapeDrawable b0 = xrb.b0(hl.M(8.0f), xrb.w0(null, i8, false));
        frameLayout.h = b0;
        frameLayout.setBackground(b0);
        Paint paint = new Paint(1);
        frameLayout.a = paint;
        int i9 = xrb.Ji;
        paint.setColor(xrb.w0(null, i9, false));
        hn hnVar = new hn(true, true, false);
        frameLayout.b = hnVar;
        hnVar.n(0.3f, 250L, v43Var);
        hnVar.setCallback(frameLayout);
        hnVar.w(hl.M(14.0f));
        hnVar.x(hl.o());
        hnVar.u(xrb.w0(null, i9, false));
        hnVar.t("", true, true);
        hnVar.b = 1;
        hn hnVar2 = new hn(false, false, true);
        frameLayout.c = hnVar2;
        hnVar2.n(0.3f, 250L, v43Var);
        hnVar2.setCallback(frameLayout);
        hnVar2.w(hl.M(12.0f));
        hnVar2.x(hl.o());
        hnVar2.u(xrb.w0(null, i8, false));
        hnVar2.t("", true, true);
        hnVar2.b = 1;
        frameLayout.setWillNotDraw(false);
        this.g2 = frameLayout;
        frameLayout.setOnClickListener(new yh3(this, (byte) 19));
        this.b.addView(this.g2, rwe.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.h2 = view2;
        vsb.h(xrb.a7, null, view2);
        this.b.addView(this.h2, rwe.d(-1, 1.0f / hl.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        int M = hl.M(6.0f);
        int M2 = hl.M(6.0f);
        if (this.g2 != null) {
            f = 68.0f;
        }
        this.n1.setPadding(M, 0, M2, hl.M(f));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.f2 = frameLayout2;
        this.b.addView(frameLayout2, rwe.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        K(xrb.w0(null, xrb.h5, false));
        d1(false);
        this.o1.setTitle(K0());
    }

    public final void d1(boolean z) {
        String M0;
        float f;
        int i;
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.U1;
        ArrayList arrayList = this.d2;
        int size = arrayList.size();
        oo4 oo4Var = this.g2;
        if (oo4Var != null) {
            if (this.W1) {
                if (size > 0) {
                    i = 2131750621;
                } else {
                    i = 2131750622;
                }
                oo4Var.b(xd6.M0(i, null), z);
            } else {
                ArrayList arrayList2 = this.b2;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    int i2 = 0;
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.g2.b(xd6.V(null, null, 2131750627, a77.A5(bw3.m(this.X1, this.g2.b.a.getFontMetricsInt(), false, null, 0), this.Y1, this.g2.b.a.getFontMetricsInt(), false)), z);
                        oo4 oo4Var2 = this.g2;
                        if (this.Z1) {
                            i2 = 26;
                        }
                        oo4Var2.b.p = i2;
                    } else {
                        oo4 oo4Var3 = this.g2;
                        if (size > 0) {
                            M0 = xd6.G(size, "FolderLinkButtonJoinPlural", new Object[0]);
                        } else {
                            M0 = xd6.M0(2131750623, null);
                        }
                        oo4Var3.b(M0, z);
                    }
                } else {
                    this.g2.b(xd6.M0(2131747550, null), z);
                }
            }
            oo4 oo4Var4 = this.g2;
            hn hnVar = oo4Var4.c;
            if (z) {
                hnVar.a();
                int i3 = oo4Var4.y;
                if (size != i3 && size > 0 && i3 > 0) {
                    ValueAnimator valueAnimator = oo4Var4.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        oo4Var4.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    oo4Var4.x = ofFloat;
                    ofFloat.addUpdateListener(new mo4(oo4Var4, (byte) 1));
                    oo4Var4.x.addListener(new mn2(oo4Var4, (byte) 22));
                    b00.o(2.0f, oo4Var4.x);
                    oo4Var4.x.setDuration(200L);
                    oo4Var4.x.start();
                }
            }
            oo4Var4.y = size;
            if (size != 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            oo4Var4.d = f;
            hnVar.t(String.valueOf(size), z, true);
            oo4Var4.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.g2.setEnabled(!arrayList.isEmpty());
            }
        }
        ro4 ro4Var = this.i2;
        if (ro4Var != null) {
            ro4Var.a();
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        if (this.u2 >= 0) {
            this.r1.getConnectionsManager().cancelRequest(this.u2, true);
        }
        ngc ngcVar = this.w2;
        if (ngcVar != null) {
            ngcVar.a(Boolean.valueOf(this.v2));
            this.w2 = null;
        }
    }

    public final void e1() {
        int i;
        ArrayList arrayList = this.c2;
        ArrayList arrayList2 = this.b2;
        po4 po4Var = this.t2;
        if (po4Var == null) {
            return;
        }
        boolean z = false;
        if (this.W1) {
            po4Var.b(xd6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            po4Var.b(xd6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 != null && arrayList2.size() - arrayList.size() > 1) {
            if (this.d2.size() >= arrayList2.size() - arrayList.size()) {
                z = true;
            }
            po4 po4Var2 = this.t2;
            if (z) {
                i = 2131751414;
            } else {
                i = 2131745390;
            }
            po4Var2.a(xd6.M0(i, null), new vec((byte) 20, this, z));
            return;
        }
        this.t2.a("", null);
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            int w0 = xrb.w0(null, xrb.h5, false);
            if (this.H0 != w0) {
                K(w0);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}

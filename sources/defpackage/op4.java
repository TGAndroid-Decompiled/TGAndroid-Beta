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
public final class op4 extends zy0 {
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
    public kp4 c2;
    public View d2;
    public np4 e2;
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
    public lp4 p2;
    public int q2;
    public boolean r2;
    public vhc s2;
    public int t2;
    public long u2;
    public long v2;

    public op4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        lf7 lf7Var;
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
        ArrayList arrayList3 = eVar.getMessagesController().G0;
        if (arrayList3 != null) {
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                if (((lf7) arrayList3.get(i2)).a == i) {
                    lf7Var = (lf7) arrayList3.get(i2);
                    break;
                }
            }
        }
        lf7Var = null;
        if (lf7Var != null) {
            this.T1 = lf7Var.b;
            this.U1 = lf7Var.c;
            this.V1 = lf7Var.n;
            for (int i3 = 0; i3 < this.Z1.size(); i3++) {
                TLRPC.Peer y1 = eVar.getMessagesController().y1(((Long) this.Z1.get(i3)).longValue());
                if ((y1 instanceof TLRPC.TL_peerChat) || (y1 instanceof TLRPC.TL_peerChannel)) {
                    this.X1.add(y1);
                }
            }
            for (int i4 = 0; i4 < lf7Var.h.size(); i4++) {
                Long l = (Long) lf7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.Z1.contains(l)) {
                    TLRPC.Peer y12 = eVar.getMessagesController().y1(longValue);
                    if (((y12 instanceof TLRPC.TL_peerChat) || (y12 instanceof TLRPC.TL_peerChannel)) && ((M0 = eVar.getMessagesController().M0(Long.valueOf(-longValue))) == null || !ae2.r0(M0))) {
                        this.X1.add(y12);
                    }
                }
            }
        }
        V0();
    }

    public static void W0(e eVar, int i, vhc vhcVar) {
        lf7 lf7Var;
        ArrayList arrayList = eVar.getMessagesController().G0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((lf7) arrayList.get(i2)).a == i) {
                    lf7Var = (lf7) arrayList.get(i2);
                    break;
                }
            }
        }
        lf7Var = null;
        li7 li7Var = new li7(i, eVar, vhcVar, (byte) 27);
        if (lf7Var != null && lf7Var.e()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
            String M0 = ue6.M0(2131750747, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131750745, null);
            alertDialog$Builder.g(ue6.M0(2131752562, null), new g72(vhcVar, (byte) 1));
            alertDialog$Builder.j(ue6.M0(2131751555, null), new ov3(li7Var, (byte) 23));
            eVar.showDialog(hdVar);
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.q7, null);
                return;
            }
            return;
        }
        li7Var.run();
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        return new hp4(this);
    }

    @Override
    public final CharSequence E0() {
        if (this.S1) {
            return ue6.M0(2131750585, null);
        }
        if (this.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return ue6.M0(2131750588, null);
        }
        ArrayList arrayList = this.X1;
        if (arrayList != null && !arrayList.isEmpty()) {
            return ue6.M0(2131750587, null);
        }
        return ue6.M0(2131750586, null);
    }

    @Override
    public final void K0(wra wraVar) {
        float f;
        ub9 ub9Var = this.j1;
        ub9Var.setOverScrollMode(2);
        int M = gl.M(6.0f);
        int M2 = gl.M(6.0f);
        if (this.c2 != null) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        ub9Var.setPadding(M, 0, M2, gl.M(f));
        ub9Var.setOnItemClickListener(new aj4(this, (byte) 2));
    }

    public final void T0(boolean z) {
        String str;
        String G = ue6.G(this.Z1.size(), "FilterInviteHeaderChats", new Object[0]);
        if (z && this.p2 != null) {
            str = ", " + ((Object) this.p2.b.getText());
        } else {
            str = "";
        }
        gl.h2(G.concat(str));
    }

    public final void U0(lp4 lp4Var, boolean z) {
        int i;
        ArrayList arrayList = this.X1;
        ArrayList arrayList2 = this.Z1;
        arrayList2.clear();
        arrayList2.addAll(this.Y1);
        int i2 = 0;
        if (!z) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                long n = bh3.n((TLRPC.Peer) arrayList.get(i3));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        X0(true);
        if (z) {
            i = 2131745388;
        } else {
            i = 2131751414;
        }
        lp4Var.a(ue6.M0(i, null), new kd7(this, lp4Var, z, (byte) 20));
        T0(true);
        while (true) {
            ub9 ub9Var = this.j1;
            if (i2 < ub9Var.getChildCount()) {
                View childAt = ub9Var.getChildAt(i2);
                if (childAt instanceof ag5) {
                    Object tag = childAt.getTag();
                    if (tag instanceof Long) {
                        ((ag5) childAt).c(arrayList2.contains((Long) tag), true);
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
        this.W1 = gl.H2(this.T1, "✱", "*");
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
                            r0 = ae2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = ae2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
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
        q53 q53Var = q53.h;
        frameLayout.e = new lm(350L, q53Var);
        float f = 0.0f;
        frameLayout.n = 0.0f;
        frameLayout.w = 1.0f;
        frameLayout.E = 1.0f;
        frameLayout.F = true;
        frameLayout.J = etb.I.o();
        View view = new View(context);
        frameLayout.f = view;
        int i8 = etb.Fi;
        view.setBackground(wsb.d(0, wsb.b(etb.w0(null, i8, false)), 8.0f));
        frameLayout.addView(view, vxe.c(-1.0f, -1));
        ShapeDrawable b0 = etb.b0(gl.M(8.0f), etb.w0(null, i8, false));
        frameLayout.h = b0;
        frameLayout.setBackground(b0);
        Paint paint = new Paint(1);
        frameLayout.a = paint;
        int i9 = etb.Ji;
        paint.setColor(etb.w0(null, i9, false));
        gn gnVar = new gn(true, true, false);
        frameLayout.b = gnVar;
        gnVar.n(0.3f, 250L, q53Var);
        gnVar.setCallback(frameLayout);
        gnVar.w(gl.M(14.0f));
        gnVar.x(gl.o());
        gnVar.u(etb.w0(null, i9, false));
        gnVar.t("", true, true);
        gnVar.b = 1;
        gn gnVar2 = new gn(false, false, true);
        frameLayout.c = gnVar2;
        gnVar2.n(0.3f, 250L, q53Var);
        gnVar2.setCallback(frameLayout);
        gnVar2.w(gl.M(12.0f));
        gnVar2.x(gl.o());
        gnVar2.u(etb.w0(null, i8, false));
        gnVar2.t("", true, true);
        gnVar2.b = 1;
        frameLayout.setWillNotDraw(false);
        this.c2 = frameLayout;
        frameLayout.setOnClickListener(new ri3(this, (byte) 19));
        this.b.addView(this.c2, vxe.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.d2 = view2;
        cub.h(etb.a7, null, view2);
        this.b.addView(this.d2, vxe.d(-1, 1.0f / gl.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        int M = gl.M(6.0f);
        int M2 = gl.M(6.0f);
        if (this.c2 != null) {
            f = 68.0f;
        }
        this.j1.setPadding(M, 0, M2, gl.M(f));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.b2 = frameLayout2;
        this.b.addView(frameLayout2, vxe.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        H(etb.w0(null, etb.h5, false));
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
        kp4 kp4Var = this.c2;
        if (kp4Var != null) {
            if (this.S1) {
                if (size > 0) {
                    i = 2131750621;
                } else {
                    i = 2131750622;
                }
                kp4Var.b(ue6.M0(i, null), z);
            } else {
                ArrayList arrayList2 = this.X1;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    int i2 = 0;
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.c2.b(ue6.V(null, null, 2131750627, z77.A5(yw3.m(this.T1, this.c2.b.a.getFontMetricsInt(), false, null, 0), this.U1, this.c2.b.a.getFontMetricsInt(), false)), z);
                        kp4 kp4Var2 = this.c2;
                        if (this.V1) {
                            i2 = 26;
                        }
                        kp4Var2.b.p = i2;
                    } else {
                        kp4 kp4Var3 = this.c2;
                        if (size > 0) {
                            M0 = ue6.G(size, "FolderLinkButtonJoinPlural", new Object[0]);
                        } else {
                            M0 = ue6.M0(2131750623, null);
                        }
                        kp4Var3.b(M0, z);
                    }
                } else {
                    this.c2.b(ue6.M0(2131747548, null), z);
                }
            }
            kp4 kp4Var4 = this.c2;
            gn gnVar = kp4Var4.c;
            if (z) {
                gnVar.a();
                int i3 = kp4Var4.y;
                if (size != i3 && size > 0 && i3 > 0) {
                    ValueAnimator valueAnimator = kp4Var4.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        kp4Var4.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    kp4Var4.x = ofFloat;
                    ofFloat.addUpdateListener(new ip4(kp4Var4, (byte) 1));
                    kp4Var4.x.addListener(new rh2(kp4Var4, (byte) 24));
                    m00.o(2.0f, kp4Var4.x);
                    kp4Var4.x.setDuration(200L);
                    kp4Var4.x.start();
                }
            }
            kp4Var4.y = size;
            if (size != 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            kp4Var4.d = f;
            gnVar.t(String.valueOf(size), z, true);
            kp4Var4.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.c2.setEnabled(!arrayList.isEmpty());
            }
        }
        np4 np4Var = this.e2;
        if (np4Var != null) {
            np4Var.a();
        }
    }

    public final void Y0() {
        int i;
        ArrayList arrayList = this.Y1;
        ArrayList arrayList2 = this.X1;
        lp4 lp4Var = this.p2;
        if (lp4Var == null) {
            return;
        }
        boolean z = false;
        if (this.S1) {
            lp4Var.b(ue6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            lp4Var.b(ue6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 != null && arrayList2.size() - arrayList.size() > 1) {
            if (this.Z1.size() >= arrayList2.size() - arrayList.size()) {
                z = true;
            }
            lp4 lp4Var2 = this.p2;
            if (z) {
                i = 2131751414;
            } else {
                i = 2131745388;
            }
            lp4Var2.a(ue6.M0(i, null), new cgc((byte) 20, this, z));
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
        vhc vhcVar = this.s2;
        if (vhcVar != null) {
            vhcVar.a(Boolean.valueOf(this.r2));
            this.s2 = null;
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int w0 = etb.w0(null, etb.h5, false);
            if (this.F0 != w0) {
                H(w0);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}

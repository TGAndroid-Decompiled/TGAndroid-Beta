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
public final class lw4 extends j11 {
    public static final int z2 = 0;
    public String R1;
    public int S1;
    public TL_chatlists.chatlist_ChatlistInvite T1;
    public TL_chatlists.TL_chatlists_chatlistUpdates U1;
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
    public hw4 f2;
    public View g2;
    public kw4 h2;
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
    public iw4 s2;
    public int t2;
    public boolean u2;
    public cxc v2;
    public int w2;
    public long x2;
    public long y2;

    public lw4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        ip7 ip7Var;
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
                if (((ip7) arrayList3.get(i2)).a == i) {
                    ip7Var = (ip7) arrayList3.get(i2);
                    break;
                }
            }
        }
        ip7Var = null;
        if (ip7Var != null) {
            this.W1 = ip7Var.b;
            this.X1 = ip7Var.c;
            this.Y1 = ip7Var.n;
            for (int i3 = 0; i3 < this.c2.size(); i3++) {
                TLRPC.Peer C1 = eVar.getMessagesController().C1(((Long) this.c2.get(i3)).longValue());
                if ((C1 instanceof TLRPC.TL_peerChat) || (C1 instanceof TLRPC.TL_peerChannel)) {
                    this.a2.add(C1);
                }
            }
            for (int i4 = 0; i4 < ip7Var.h.size(); i4++) {
                Long l = (Long) ip7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.c2.contains(l)) {
                    TLRPC.Peer C12 = eVar.getMessagesController().C1(longValue);
                    if (((C12 instanceof TLRPC.TL_peerChat) || (C12 instanceof TLRPC.TL_peerChannel)) && ((O0 = eVar.getMessagesController().O0(Long.valueOf(-longValue))) == null || !fh2.r0(O0))) {
                        this.a2.add(C12);
                    }
                }
            }
        }
        W0();
    }

    public static void X0(e eVar, int i, cxc cxcVar) {
        ip7 ip7Var;
        ArrayList arrayList = eVar.getMessagesController().L0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((ip7) arrayList.get(i2)).a == i) {
                    ip7Var = (ip7) arrayList.get(i2);
                    break;
                }
            }
        }
        ip7Var = null;
        gs7 gs7Var = new gs7(i, eVar, cxcVar, (byte) 28);
        if (ip7Var != null && ip7Var.e()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
            String M0 = uo6.M0(2131750713, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = uo6.M0(2131750711, null);
            alertDialog$Builder.g(uo6.M0(2131752532, null), new x92(cxcVar, (byte) 1));
            alertDialog$Builder.j(uo6.M0(2131751521, null), new yx3(gs7Var, (byte) 26));
            eVar.showDialog(efVar);
            TextView textView = (TextView) efVar.d(-1);
            if (textView != null) {
                f8c.X(textView, d7c.k7, null);
                return;
            }
            return;
        }
        gs7Var.run();
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        return new ew4(this);
    }

    @Override
    public final CharSequence F0() {
        if (this.V1) {
            return uo6.M0(2131750551, null);
        }
        if (this.T1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return uo6.M0(2131750554, null);
        }
        ArrayList arrayList = this.a2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return uo6.M0(2131750553, null);
        }
        return uo6.M0(2131750552, null);
    }

    @Override
    public final void L0(j5b j5bVar) {
        float f;
        un9 un9Var = this.m1;
        un9Var.setOverScrollMode(2);
        int M = cn.M(6.0f);
        int M2 = cn.M(6.0f);
        if (this.f2 != null) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        un9Var.setPadding(M, 0, M2, cn.M(f));
        un9Var.setOnItemClickListener(new cp4(this, (byte) 3));
    }

    public final void U0(boolean z) {
        String str;
        String G = uo6.G(this.c2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (z && this.s2 != null) {
            str = ", " + ((Object) this.s2.b.getText());
        } else {
            str = "";
        }
        cn.k2(G.concat(str));
    }

    public final void V0(iw4 iw4Var, boolean z) {
        int i;
        ArrayList arrayList = this.a2;
        ArrayList arrayList2 = this.c2;
        arrayList2.clear();
        arrayList2.addAll(this.b2);
        int i2 = 0;
        if (!z) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                long n = im3.n((TLRPC.Peer) arrayList.get(i3));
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
        iw4Var.a(uo6.M0(i, null), new jn7(this, iw4Var, z, (byte) 21));
        U0(true);
        while (true) {
            un9 un9Var = this.m1;
            if (i2 < un9Var.getChildCount()) {
                View childAt = un9Var.getChildAt(i2);
                if (childAt instanceof ip5) {
                    Object tag = childAt.getTag();
                    if (tag instanceof Long) {
                        ((ip5) childAt).c(arrayList2.contains((Long) tag), true);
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
        this.Z1 = cn.K2(this.W1, "✱", "*");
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
                            r0 = fh2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = fh2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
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
        k93 k93Var = k93.h;
        frameLayout.e = new io(350L, k93Var);
        float f = 0.0f;
        frameLayout.n = 0.0f;
        frameLayout.w = 1.0f;
        frameLayout.H = 1.0f;
        frameLayout.I = true;
        frameLayout.M = d7c.I.o();
        View view = new View(context);
        frameLayout.f = view;
        int i8 = d7c.xi;
        view.setBackground(v6c.d(0, v6c.b(d7c.v0(null, i8, false)), 8.0f));
        frameLayout.addView(view, eff.c(-1.0f, -1));
        ShapeDrawable Z = d7c.Z(cn.M(8.0f), d7c.v0(null, i8, false));
        frameLayout.h = Z;
        frameLayout.setBackground(Z);
        Paint paint = new Paint(1);
        frameLayout.a = paint;
        int i9 = d7c.Bi;
        paint.setColor(d7c.v0(null, i9, false));
        jp jpVar = new jp(true, true, false);
        frameLayout.b = jpVar;
        jpVar.n(0.3f, 250L, k93Var);
        jpVar.setCallback(frameLayout);
        jpVar.w(cn.M(14.0f));
        jpVar.x(cn.o());
        jpVar.u(d7c.v0(null, i9, false));
        jpVar.t("", true, true);
        jpVar.b = 1;
        jp jpVar2 = new jp(false, false, true);
        frameLayout.c = jpVar2;
        jpVar2.n(0.3f, 250L, k93Var);
        jpVar2.setCallback(frameLayout);
        jpVar2.w(cn.M(12.0f));
        jpVar2.x(cn.o());
        jpVar2.u(d7c.v0(null, i8, false));
        jpVar2.t("", true, true);
        jpVar2.b = 1;
        frameLayout.setWillNotDraw(false);
        this.f2 = frameLayout;
        frameLayout.setOnClickListener(new vk3(this, (byte) 21));
        this.b.addView(this.f2, eff.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.g2 = view2;
        f8c.h(d7c.U6, null, view2);
        this.b.addView(this.g2, eff.d(-1, 1.0f / cn.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        int M = cn.M(6.0f);
        int M2 = cn.M(6.0f);
        if (this.f2 != null) {
            f = 68.0f;
        }
        this.m1.setPadding(M, 0, M2, cn.M(f));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.e2 = frameLayout2;
        this.b.addView(frameLayout2, eff.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        F(d7c.v0(null, d7c.b5, false));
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
        hw4 hw4Var = this.f2;
        if (hw4Var != null) {
            if (this.V1) {
                if (size > 0) {
                    i = 2131750587;
                } else {
                    i = 2131750588;
                }
                hw4Var.b(uo6.M0(i, null), z);
            } else {
                ArrayList arrayList2 = this.a2;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    int i2 = 0;
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.f2.b(uo6.V(null, null, 2131750593, qh7.O5(s24.m(this.W1, this.f2.b.a.getFontMetricsInt(), false, null, 0), this.X1, this.f2.b.a.getFontMetricsInt(), false)), z);
                        hw4 hw4Var2 = this.f2;
                        if (this.Y1) {
                            i2 = 26;
                        }
                        hw4Var2.b.p = i2;
                    } else {
                        hw4 hw4Var3 = this.f2;
                        if (size > 0) {
                            M0 = uo6.G(size, "FolderLinkButtonJoinPlural", new Object[0]);
                        } else {
                            M0 = uo6.M0(2131750589, null);
                        }
                        hw4Var3.b(M0, z);
                    }
                } else {
                    this.f2.b(uo6.M0(2131747396, null), z);
                }
            }
            hw4 hw4Var4 = this.f2;
            jp jpVar = hw4Var4.c;
            if (z) {
                jpVar.a();
                int i3 = hw4Var4.y;
                if (size != i3 && size > 0 && i3 > 0) {
                    ValueAnimator valueAnimator = hw4Var4.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        hw4Var4.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    hw4Var4.x = ofFloat;
                    ofFloat.addUpdateListener(new fw4(hw4Var4, (byte) 1));
                    hw4Var4.x.addListener(new qo4(hw4Var4, (byte) 1));
                    y50.p(2.0f, hw4Var4.x);
                    hw4Var4.x.setDuration(200L);
                    hw4Var4.x.start();
                }
            }
            hw4Var4.y = size;
            if (size != 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            hw4Var4.d = f;
            jpVar.t(String.valueOf(size), z, true);
            hw4Var4.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.f2.setEnabled(!arrayList.isEmpty());
            }
        }
        kw4 kw4Var = this.h2;
        if (kw4Var != null) {
            kw4Var.a();
        }
    }

    public final void Z0() {
        int i;
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.a2;
        iw4 iw4Var = this.s2;
        if (iw4Var == null) {
            return;
        }
        boolean z = false;
        if (this.V1) {
            iw4Var.b(uo6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            iw4Var.b(uo6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 != null && arrayList2.size() - arrayList.size() > 1) {
            if (this.c2.size() >= arrayList2.size() - arrayList.size()) {
                z = true;
            }
            iw4 iw4Var2 = this.s2;
            if (z) {
                i = 2131751380;
            } else {
                i = 2131745226;
            }
            iw4Var2.a(uo6.M0(i, null), new xuc((byte) 20, this, z));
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
        cxc cxcVar = this.v2;
        if (cxcVar != null) {
            cxcVar.a(Boolean.valueOf(this.u2));
            this.v2 = null;
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int v0 = d7c.v0(null, d7c.b5, false);
            if (this.I0 != v0) {
                F(v0);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}

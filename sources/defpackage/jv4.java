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
public final class jv4 extends k01 {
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
    public fv4 f2;
    public View g2;
    public iv4 h2;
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
    public gv4 s2;
    public int t2;
    public boolean u2;
    public yvc v2;
    public int w2;
    public long x2;
    public long y2;

    public jv4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        ko7 ko7Var;
        TLRPC.Chat M0;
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
                if (((ko7) arrayList3.get(i2)).a == i) {
                    ko7Var = (ko7) arrayList3.get(i2);
                    break;
                }
            }
        }
        ko7Var = null;
        if (ko7Var != null) {
            this.W1 = ko7Var.b;
            this.X1 = ko7Var.c;
            this.Y1 = ko7Var.n;
            for (int i3 = 0; i3 < this.c2.size(); i3++) {
                TLRPC.Peer y1 = eVar.getMessagesController().y1(((Long) this.c2.get(i3)).longValue());
                if ((y1 instanceof TLRPC.TL_peerChat) || (y1 instanceof TLRPC.TL_peerChannel)) {
                    this.a2.add(y1);
                }
            }
            for (int i4 = 0; i4 < ko7Var.h.size(); i4++) {
                Long l = (Long) ko7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.c2.contains(l)) {
                    TLRPC.Peer y12 = eVar.getMessagesController().y1(longValue);
                    if (((y12 instanceof TLRPC.TL_peerChat) || (y12 instanceof TLRPC.TL_peerChannel)) && ((M0 = eVar.getMessagesController().M0(Long.valueOf(-longValue))) == null || !dg2.r0(M0))) {
                        this.a2.add(y12);
                    }
                }
            }
        }
        V0();
    }

    public static void W0(e eVar, int i, yvc yvcVar) {
        ko7 ko7Var;
        ArrayList arrayList = eVar.getMessagesController().L0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((ko7) arrayList.get(i2)).a == i) {
                    ko7Var = (ko7) arrayList.get(i2);
                    break;
                }
            }
        }
        ko7Var = null;
        ir7 ir7Var = new ir7(i, eVar, yvcVar, (byte) 27);
        if (ko7Var != null && ko7Var.e()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
            String M0 = on6.M0(2131750749, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131750747, null);
            alertDialog$Builder.g(on6.M0(2131752564, null), new c92(yvcVar, (byte) 1));
            alertDialog$Builder.j(on6.M0(2131751557, null), new b04(ir7Var, (byte) 23));
            eVar.showDialog(eeVar);
            TextView textView = (TextView) eeVar.d(-1);
            if (textView != null) {
                m7c.X(textView, j6c.k7, null);
                return;
            }
            return;
        }
        ir7Var.run();
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        return new cv4(this);
    }

    @Override
    public final CharSequence E0() {
        if (this.V1) {
            return on6.M0(2131750587, null);
        }
        if (this.T1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            return on6.M0(2131750590, null);
        }
        ArrayList arrayList = this.a2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return on6.M0(2131750589, null);
        }
        return on6.M0(2131750588, null);
    }

    @Override
    public final void K0(l4b l4bVar) {
        float f;
        bn9 bn9Var = this.m1;
        bn9Var.setOverScrollMode(2);
        int M = cm.M(6.0f);
        int M2 = cm.M(6.0f);
        if (this.f2 != null) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        bn9Var.setPadding(M, 0, M2, cm.M(f));
        bn9Var.setOnItemClickListener(new qo4(this, (byte) 2));
    }

    public final void T0(boolean z) {
        String str;
        String G = on6.G(this.c2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (z && this.s2 != null) {
            str = ", " + ((Object) this.s2.b.getText());
        } else {
            str = "";
        }
        cm.j2(G.concat(str));
    }

    public final void U0(gv4 gv4Var, boolean z) {
        int i;
        ArrayList arrayList = this.a2;
        ArrayList arrayList2 = this.c2;
        arrayList2.clear();
        arrayList2.addAll(this.b2);
        int i2 = 0;
        if (!z) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                long n = gl3.n((TLRPC.Peer) arrayList.get(i3));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        X0(true);
        if (z) {
            i = 2131745268;
        } else {
            i = 2131751416;
        }
        gv4Var.a(on6.M0(i, null), new hm7(this, gv4Var, z, (byte) 21));
        T0(true);
        while (true) {
            bn9 bn9Var = this.m1;
            if (i2 < bn9Var.getChildCount()) {
                View childAt = bn9Var.getChildAt(i2);
                if (childAt instanceof fo5) {
                    Object tag = childAt.getTag();
                    if (tag instanceof Long) {
                        ((fo5) childAt).c(arrayList2.contains((Long) tag), true);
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
        ArrayList arrayList = this.d2;
        this.Z1 = cm.J2(this.W1, "✱", "*");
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
                            r0 = dg2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
                        } else if (peer instanceof TLRPC.TL_peerChannel) {
                            j = -peer.channel_id;
                            r0 = dg2.r0(eVar.getMessagesController().M0(Long.valueOf(-j)));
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
        i83 i83Var = i83.h;
        frameLayout.e = new hn(350L, i83Var);
        float f = 0.0f;
        frameLayout.n = 0.0f;
        frameLayout.w = 1.0f;
        frameLayout.H = 1.0f;
        frameLayout.I = true;
        frameLayout.M = j6c.I.o();
        View view = new View(context);
        frameLayout.f = view;
        int i8 = j6c.xi;
        view.setBackground(b6c.d(0, b6c.b(j6c.v0(null, i8, false)), 8.0f));
        frameLayout.addView(view, zdf.c(-1.0f, -1));
        ShapeDrawable Y = j6c.Y(cm.M(8.0f), j6c.v0(null, i8, false));
        frameLayout.h = Y;
        frameLayout.setBackground(Y);
        Paint paint = new Paint(1);
        frameLayout.a = paint;
        int i9 = j6c.Bi;
        paint.setColor(j6c.v0(null, i9, false));
        jo joVar = new jo(true, true, false);
        frameLayout.b = joVar;
        joVar.n(0.3f, 250L, i83Var);
        joVar.setCallback(frameLayout);
        joVar.w(cm.M(14.0f));
        joVar.x(cm.o());
        joVar.u(j6c.v0(null, i9, false));
        joVar.t("", true, true);
        joVar.b = 1;
        jo joVar2 = new jo(false, false, true);
        frameLayout.c = joVar2;
        joVar2.n(0.3f, 250L, i83Var);
        joVar2.setCallback(frameLayout);
        joVar2.w(cm.M(12.0f));
        joVar2.x(cm.o());
        joVar2.u(j6c.v0(null, i8, false));
        joVar2.t("", true, true);
        joVar2.b = 1;
        frameLayout.setWillNotDraw(false);
        this.f2 = frameLayout;
        frameLayout.setOnClickListener(new kk3(this, (byte) 20));
        this.b.addView(this.f2, zdf.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.g2 = view2;
        m7c.h(j6c.U6, null, view2);
        this.b.addView(this.g2, zdf.d(-1, 1.0f / cm.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        int M = cm.M(6.0f);
        int M2 = cm.M(6.0f);
        if (this.f2 != null) {
            f = 68.0f;
        }
        this.m1.setPadding(M, 0, M2, cm.M(f));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.e2 = frameLayout2;
        this.b.addView(frameLayout2, zdf.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        E(j6c.v0(null, j6c.b5, false));
        X0(false);
        this.n1.setTitle(E0());
    }

    public final void X0(boolean z) {
        String M0;
        float f;
        int i;
        TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = this.T1;
        ArrayList arrayList = this.c2;
        int size = arrayList.size();
        fv4 fv4Var = this.f2;
        if (fv4Var != null) {
            if (this.V1) {
                if (size > 0) {
                    i = 2131750623;
                } else {
                    i = 2131750624;
                }
                fv4Var.b(on6.M0(i, null), z);
            } else {
                ArrayList arrayList2 = this.a2;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    int i2 = 0;
                    if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        this.f2.b(on6.V(null, null, 2131750629, ug7.H5(m14.m(this.W1, this.f2.b.a.getFontMetricsInt(), false, null, 0), this.X1, this.f2.b.a.getFontMetricsInt(), false)), z);
                        fv4 fv4Var2 = this.f2;
                        if (this.Y1) {
                            i2 = 26;
                        }
                        fv4Var2.b.p = i2;
                    } else {
                        fv4 fv4Var3 = this.f2;
                        if (size > 0) {
                            M0 = on6.G(size, "FolderLinkButtonJoinPlural", new Object[0]);
                        } else {
                            M0 = on6.M0(2131750625, null);
                        }
                        fv4Var3.b(M0, z);
                    }
                } else {
                    this.f2.b(on6.M0(2131747437, null), z);
                }
            }
            fv4 fv4Var4 = this.f2;
            jo joVar = fv4Var4.c;
            if (z) {
                joVar.a();
                int i3 = fv4Var4.y;
                if (size != i3 && size > 0 && i3 > 0) {
                    ValueAnimator valueAnimator = fv4Var4.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        fv4Var4.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    fv4Var4.x = ofFloat;
                    ofFloat.addUpdateListener(new dv4(fv4Var4, (byte) 1));
                    fv4Var4.x.addListener(new bk2(fv4Var4, (byte) 29));
                    y40.p(2.0f, fv4Var4.x);
                    fv4Var4.x.setDuration(200L);
                    fv4Var4.x.start();
                }
            }
            fv4Var4.y = size;
            if (size != 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            fv4Var4.d = f;
            joVar.t(String.valueOf(size), z, true);
            fv4Var4.invalidate();
            if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                this.f2.setEnabled(!arrayList.isEmpty());
            }
        }
        iv4 iv4Var = this.h2;
        if (iv4Var != null) {
            iv4Var.a();
        }
    }

    public final void Y0() {
        int i;
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.a2;
        gv4 gv4Var = this.s2;
        if (gv4Var == null) {
            return;
        }
        boolean z = false;
        if (this.V1) {
            gv4Var.b(on6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            gv4Var.b(on6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 != null && arrayList2.size() - arrayList.size() > 1) {
            if (this.c2.size() >= arrayList2.size() - arrayList.size()) {
                z = true;
            }
            gv4 gv4Var2 = this.s2;
            if (z) {
                i = 2131751416;
            } else {
                i = 2131745268;
            }
            gv4Var2.a(on6.M0(i, null), new ytc((byte) 20, this, z));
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
        yvc yvcVar = this.v2;
        if (yvcVar != null) {
            yvcVar.a(Boolean.valueOf(this.u2));
            this.v2 = null;
        }
    }

    @Override
    public final void k0() {
        super.k0();
        try {
            int v0 = j6c.v0(null, j6c.b5, false);
            if (this.I0 != v0) {
                E(v0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}

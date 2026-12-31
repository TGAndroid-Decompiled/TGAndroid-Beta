package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public class da7 extends e implements ss7 {
    public boolean H;
    public boolean I;
    public boolean J;
    public String K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final eu V;
    public d79 W;
    public LinearLayout X;
    public int Y;
    public boolean Z;
    public lqb a;
    public ImageReceiver a0;
    public final long b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public st d;
    public final js6 d0;
    public j44 e;
    public FrameLayout e0;
    public rb9 f;
    public fr1 f0;
    public gh0 g0;
    public l86 h;
    public final boolean h0;
    public r4b i0;
    public final z77 n;
    public g4b r;
    public g4b s;
    public final wr w;
    public qy x;
    public final ArrayList y;

    public da7(z77 z77Var) {
        super(null);
        long j;
        this.w = new wr(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new eu(0);
        this.d0 = new js6(this, (byte) 4);
        this.n = z77Var;
        if (z77Var.k.fwd_from == null) {
            j = z77Var.y0();
            this.b = j;
            this.c = z77Var.j1();
        } else {
            j = -z77Var.d1();
            this.b = j;
            this.c = z77Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().P0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.ak));
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da7.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            if (this.a == null && lqbVar.id == this.b) {
                r0();
                this.a = lqbVar;
                p0();
                o0();
                s0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        kpa kpaVar;
        ArrayList arrayList = new ArrayList();
        q20 q20Var = new q20(this, (byte) 11);
        fr1 fr1Var = this.f0;
        View view = null;
        if (fr1Var != null) {
            kpaVar = fr1Var.getTitleTextView();
        } else {
            kpaVar = null;
        }
        arrayList.add(new dwe(kpaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.xj));
        fr1 fr1Var2 = this.f0;
        if (fr1Var2 != null) {
            view = fr1Var2.getSubtitleTextView();
        }
        arrayList.add(new dwe(ave.yj, view));
        arrayList.add(new dwe(this.f, 0, new Class[]{nn6.class}, new String[]{"statusColor"}, (Drawable[]) null, q20Var, ave.s6));
        arrayList.add(new dwe(this.f, 0, new Class[]{nn6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, q20Var, ave.h6));
        arrayList.add(new dwe(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A8));
        arrayList.add(new dwe(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.y8));
        arrayList.add(new dwe(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.z8));
        t4b.u0(this.r, arrayList, q20Var);
        t4b.u0(this.s, arrayList, q20Var);
        return arrayList;
    }

    @Override
    public boolean isLightStatusBar() {
        if (en2.h(ave.u0(ave.X5, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0() {
        View subtitleTextView;
        rb9 rb9Var;
        rb9 rb9Var2;
        rb9 rb9Var3;
        rb9 rb9Var4;
        rb9 rb9Var5 = this.f;
        if (rb9Var5 != null) {
            int childCount = rb9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                rb9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                q0(rb9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = rb9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                rb9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                q0(rb9Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = rb9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                rb9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                q0(rb9Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = rb9Var3.getAttachedScrapChildCount();
            while (true) {
                rb9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                q0(rb9Var4.R(i));
                i++;
            }
            rb9Var4.getRecycledViewPool().a();
        }
        gh0 gh0Var = this.g0;
        if (gh0Var != null) {
            gh0Var.b = true;
        }
        fr1 fr1Var = this.f0;
        if (fr1Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = fr1Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof kpa) {
            ((kpa) subtitleTextView).setLinkTextColor(ave.u0(ave.yj, getResourceProvider()));
        }
    }

    public final boolean k0(z77 z77Var) {
        if (z77Var.K4() && (z77Var.l instanceof g0d)) {
            os2.v(null, 2131744020, j41.b0(this), 2131624247, 36);
            return true;
        }
        return false;
    }

    public final void l0(jxb jxbVar, TLObject tLObject) {
        boolean z;
        if (jxbVar == null) {
            usd usdVar = (usd) tLObject;
            this.K = usdVar.next_offset;
            int i = usdVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = usdVar.forwards.size();
            }
            if (this.K == null) {
                z = true;
            } else {
                z = false;
            }
            this.Z = z;
            getMessagesController().h4(usdVar.chats, false);
            getMessagesController().o4(usdVar.users, false);
            ArrayList<mqc> arrayList = usdVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                mqc mqcVar = arrayList.get(i2);
                i2++;
                mqc mqcVar2 = mqcVar;
                boolean z2 = mqcVar2 instanceof oqc;
                ArrayList arrayList2 = this.y;
                if (z2) {
                    oqc oqcVar = (oqc) mqcVar2;
                    oqcVar.story.dialogId = nth.n(oqcVar.peer);
                    e0d e0dVar = oqcVar.story;
                    e0dVar.messageId = e0dVar.id;
                    z77 z77Var = new z77(this.currentAccount, e0dVar);
                    z77Var.s0(false);
                    arrayList2.add(z77Var);
                } else if (mqcVar2 instanceof nqc) {
                    arrayList2.add(new z77(this.currentAccount, ((nqc) mqcVar2).message, false, true));
                }
            }
            j44 j44Var = this.e;
            if (j44Var != null) {
                j44Var.c();
            }
        }
        this.J = true;
        this.I = false;
        t0();
    }

    public final void m0(jxb jxbVar, TLObject tLObject) {
        boolean z;
        if (jxbVar == null) {
            usd usdVar = (usd) tLObject;
            this.K = usdVar.next_offset;
            int i = usdVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = usdVar.forwards.size();
            }
            if (this.K == null) {
                z = true;
            } else {
                z = false;
            }
            this.Z = z;
            getMessagesController().h4(usdVar.chats, false);
            getMessagesController().o4(usdVar.users, false);
            ArrayList<mqc> arrayList = usdVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                mqc mqcVar = arrayList.get(i2);
                i2++;
                mqc mqcVar2 = mqcVar;
                boolean z2 = mqcVar2 instanceof oqc;
                ArrayList arrayList2 = this.y;
                if (z2) {
                    oqc oqcVar = (oqc) mqcVar2;
                    oqcVar.story.dialogId = nth.n(oqcVar.peer);
                    e0d e0dVar = oqcVar.story;
                    e0dVar.messageId = e0dVar.id;
                    z77 z77Var = new z77(this.currentAccount, e0dVar);
                    z77Var.s0(false);
                    arrayList2.add(z77Var);
                } else if (mqcVar2 instanceof nqc) {
                    arrayList2.add(new z77(this.currentAccount, ((nqc) mqcVar2).message, false, true));
                }
            }
            j44 j44Var = this.e;
            if (j44Var != null) {
                j44Var.c();
            }
        }
        this.J = true;
        this.I = false;
        t0();
    }

    public final void n0(jxb jxbVar, TLObject tLObject) {
        gzc gzcVar;
        gzc gzcVar2;
        this.H = true;
        if (jxbVar != null) {
            t0();
            return;
        }
        if (tLObject instanceof vsd) {
            vsd vsdVar = (vsd) tLObject;
            gzcVar = vsdVar.views_graph;
            gzcVar2 = vsdVar.reactions_by_emotion_graph;
        } else {
            ssd ssdVar = (ssd) tLObject;
            gzcVar = ssdVar.views_graph;
            gzcVar2 = ssdVar.reactions_by_emotion_graph;
        }
        this.r = t4b.n0(gzcVar, rf6.M0(2131742939, null), 1, false);
        this.s = t4b.n0(gzcVar2, rf6.M0(2131745916, null), 2, false);
        g4b g4bVar = this.r;
        if (g4bVar != null && g4bVar.d.a.length <= 5) {
            this.H = false;
            ?? tLMethod = new TLMethod();
            g4b g4bVar2 = this.r;
            tLMethod.token = g4bVar2.g;
            long[] jArr = g4bVar2.d.a;
            tLMethod.x = jArr[jArr.length - 1];
            tLMethod.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ub5(this, this.r.g + "_" + tLMethod.x, tLMethod, (byte) 17), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        t0();
    }

    public final void o0() {
        if (this.I) {
            return;
        }
        this.I = true;
        st stVar = this.d;
        if (stVar != null) {
            stVar.f();
        }
        z77 z77Var = this.n;
        String str = "";
        if (z77Var.K4()) {
            ?? tLMethod = new TLMethod();
            tLMethod.limit = 100;
            tLMethod.id = z77Var.l.id;
            tLMethod.peer = getMessagesController().n1(-this.b);
            String str2 = this.K;
            if (str2 != null) {
                str = str2;
            }
            tLMethod.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new z97(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.limit = 100;
        jfc jfcVar = z77Var.k.fwd_from;
        if (jfcVar != null) {
            tLMethod2.msg_id = jfcVar.saved_from_msg_id;
            tLMethod2.channel = getMessagesController().j1(-z77Var.d1());
        } else {
            tLMethod2.msg_id = z77Var.j1();
            tLMethod2.channel = getMessagesController().j1(-z77.E0(z77Var.k));
        }
        String str3 = this.K;
        if (str3 != null) {
            str = str3;
        }
        tLMethod2.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod2, new z97(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            p0();
            o0();
        } else {
            gg7.w1(this.currentAccount).h3(this.classGuid, this.b, true);
        }
        ws7.f(this.currentAccount).b(this, ws7.V);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        pm.a3(getParentActivity(), this.classGuid);
        st stVar = this.d;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            fr1 fr1Var = this.f0;
            if (fr1Var != null) {
                fr1Var.i(ave.u0(ave.xj, getResourceProvider()), ave.u0(ave.yj, getResourceProvider()));
            }
            j0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0() {
        TLMethod<?> tLMethod;
        z77 z77Var = this.n;
        if (z77Var.K4()) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.id = z77Var.l.id;
            tLMethod2.peer = getMessagesController().n1(-this.b);
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            jfc jfcVar = z77Var.k.fwd_from;
            if (jfcVar != null) {
                tLMethod3.msg_id = jfcVar.saved_from_msg_id;
                tLMethod3.channel = getMessagesController().j1(-z77Var.d1());
                tLMethod = tLMethod3;
            } else {
                tLMethod3.msg_id = z77Var.j1();
                tLMethod3.channel = getMessagesController().j1(-z77.E0(z77Var.k));
                tLMethod = tLMethod3;
            }
        }
        getConnectionsManager().sendRequest(tLMethod, new z97(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void q0(View view) {
        if (view instanceof nn6) {
            nn6 nn6Var = (nn6) view;
            int u0 = ave.u0(ave.s6, getResourceProvider());
            int u02 = ave.u0(ave.h6, getResourceProvider());
            nn6Var.S = true;
            nn6Var.L = u0;
            nn6Var.M = u02;
            nn6Var.d(0);
        } else if (view instanceof f4b) {
            ((f4b) view).d();
            bwe.h(ave.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof iga;
            if (z && (view.getBackground() instanceof in2) && (((in2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((in2) view.getBackground()).a).setColor(ave.u0(ave.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                in2 in2Var = new in2(new ColorDrawable(ave.u0(ave.U6, getResourceProvider())), ave.Y0(a.b, 2131231238, ave.V6), 0, 0);
                in2Var.x = true;
                view.setBackground(in2Var);
            } else if (view instanceof nl1) {
                ((nl1) view).a();
            } else if (view instanceof ca7) {
                int i = ca7.d;
                ((ca7) view).a();
                bwe.h(ave.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof b44) {
            bwe.h(ave.X5, getResourceProvider(), view);
        }
    }

    public final void r0() {
        z77 z77Var = this.n;
        boolean K4 = z77Var.K4();
        fr1 fr1Var = this.f0;
        if (K4) {
            fr1Var.setTitle(rf6.M0(2131743872, null));
            fr1 fr1Var2 = this.f0;
            if (fr1Var2.getSubtitleTextView() != null) {
                fr1Var2.getSubtitleTextView().setVisibility(8);
            }
            fr1 fr1Var3 = this.f0;
            fr1Var3.b = true;
            fr1Var3.setStoriesForceState(1);
            ArrayList arrayList = z77Var.p0;
            if (arrayList != null) {
                this.f0.getAvatarImageView().j(tq5.f(le4.y(arrayList, pm.b1(false), false, null, false), z77Var.n0), "50_50", tq5.f(le4.y(z77Var.p0, 50, false, null, false), z77Var.n0), "b1", 0, this.n);
                this.f0.setClipChildren(false);
                this.f0.getAvatarImageView().setScaleX(0.96f);
                this.f0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        fr1Var.setTitle(rf6.M0(2131746628, null));
        iqb O0 = getMessagesController().O0(Long.valueOf(this.b));
        if (O0 != null && !this.c0) {
            this.f0.setChatAvatar(O0);
        }
    }

    public final void s0() {
        lqb lqbVar;
        if (this.h0 && (lqbVar = this.a) != null && lqbVar.can_view_stats) {
            t6 y = this.actionBar.y();
            ArrayList arrayList = y.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            y.removeAllViews();
            y.a(0, 2131231253).e(1, 2131232393, rf6.M0(2131742968, null));
        }
    }

    public final void t0() {
        eu euVar = this.V;
        euVar.clear();
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.S = -1;
        this.R = -1;
        this.U = 0;
        if (this.J && this.H) {
            pm.r(this.d0);
            if (this.e0.getVisibility() == 8) {
                this.X.animate().alpha(0.0f).setListener(new qg4(this, (byte) 29));
                this.e0.setVisibility(0);
                this.e0.setAlpha(0.0f);
                this.e0.animate().alpha(1.0f).start();
            }
            int i = this.U;
            this.S = i;
            this.R = i + 1;
            this.U = i + 3;
            euVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.U;
                this.P = i2;
                this.U = i2 + 2;
                euVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.U;
                this.Q = i3;
                this.U = i3 + 2;
                euVar.add(Integer.valueOf(i3 + 1));
            }
            ArrayList arrayList = this.y;
            if (!arrayList.isEmpty()) {
                int i4 = this.U;
                int i5 = i4 + 1;
                this.U = i5;
                this.L = i4;
                this.M = i5;
                int size = arrayList.size() + i5;
                this.N = size;
                this.T = size;
                this.U = size + 2;
                euVar.add(Integer.valueOf(size + 1));
                if (!this.Z) {
                    int i6 = this.U;
                    this.U = i6 + 1;
                    this.O = i6;
                }
            }
        }
        st stVar = this.d;
        if (stVar != null) {
            stVar.f();
        }
    }

    public da7(long j, z77 z77Var, boolean z) {
        super(null);
        this.w = new wr(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new eu(0);
        this.d0 = new js6(this, (byte) 4);
        this.n = z77Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().P0(j);
        this.h0 = z;
    }
}

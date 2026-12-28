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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public class dd7 extends e implements uv7 {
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
    public final du V;
    public sa9 W;
    public LinearLayout X;
    public int Y;
    public boolean Z;
    public vub a;
    public ImageReceiver a0;
    public final long b;
    public boolean b0;
    public final int c;
    public boolean c0;
    public bd7 d;
    public final bv6 d0;
    public g64 e;
    public FrameLayout e0;
    public kf9 f;
    public xr1 f0;
    public mh0 g0;
    public tb6 h;
    public final boolean h0;
    public x9b i0;
    public final xa7 n;
    public m9b r;
    public m9b s;
    public final ur w;
    public uy x;
    public final ArrayList y;

    public dd7(xa7 xa7Var) {
        super(null);
        long j;
        this.w = new ur(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new du(0);
        this.d0 = new bv6(this, (byte) 4);
        this.n = xa7Var;
        if (xa7Var.k.fwd_from == null) {
            j = xa7Var.y0();
            this.b = j;
            this.c = xa7Var.j1();
        } else {
            j = -xa7Var.d1();
            this.b = j;
            this.c = xa7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().P0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.ak));
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd7.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            if (this.a == null && vubVar.id == this.b) {
                s0();
                this.a = vubVar;
                q0();
                p0();
                t0();
            }
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        hua huaVar;
        ArrayList arrayList = new ArrayList();
        v20 v20Var = new v20(this, (byte) 11);
        xr1 xr1Var = this.f0;
        View view = null;
        if (xr1Var != null) {
            huaVar = xr1Var.getTitleTextView();
        } else {
            huaVar = null;
        }
        arrayList.add(new eke(huaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.xj));
        xr1 xr1Var2 = this.f0;
        if (xr1Var2 != null) {
            view = xr1Var2.getSubtitleTextView();
        }
        arrayList.add(new eke(aje.yj, view));
        arrayList.add(new eke(this.f, 0, new Class[]{kq6.class}, new String[]{"statusColor"}, (Drawable[]) null, v20Var, aje.s6));
        arrayList.add(new eke(this.f, 0, new Class[]{kq6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, v20Var, aje.h6));
        arrayList.add(new eke(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A8));
        arrayList.add(new eke(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.y8));
        arrayList.add(new eke(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.z8));
        z9b.v0(this.r, arrayList, v20Var);
        z9b.v0(this.s, arrayList, v20Var);
        return arrayList;
    }

    @Override
    public boolean isLightStatusBar() {
        if (ro2.h(aje.u0(aje.X5, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void k0() {
        View subtitleTextView;
        kf9 kf9Var;
        kf9 kf9Var2;
        kf9 kf9Var3;
        kf9 kf9Var4;
        kf9 kf9Var5 = this.f;
        if (kf9Var5 != null) {
            int childCount = kf9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                kf9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                r0(kf9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = kf9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                kf9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                r0(kf9Var2.Z(i3));
                i3++;
            }
            int cachedChildCount = kf9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                kf9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                r0(kf9Var3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = kf9Var3.getAttachedScrapChildCount();
            while (true) {
                kf9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                r0(kf9Var4.R(i));
                i++;
            }
            kf9Var4.getRecycledViewPool().a();
        }
        mh0 mh0Var = this.g0;
        if (mh0Var != null) {
            mh0Var.b = true;
        }
        xr1 xr1Var = this.f0;
        if (xr1Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = xr1Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof hua) {
            ((hua) subtitleTextView).setLinkTextColor(aje.u0(aje.yj, getResourceProvider()));
        }
    }

    public final boolean l0(xa7 xa7Var) {
        if (xa7Var.J4() && (xa7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            du2.v(null, 2131744056, u41.b0(this), 2131624247, 36);
            return true;
        }
        return false;
    }

    public final void m0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        if (tL_error == null) {
            hhd hhdVar = (hhd) tLObject;
            this.K = hhdVar.next_offset;
            int i = hhdVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = hhdVar.forwards.size();
            }
            if (this.K == null) {
                z = true;
            } else {
                z = false;
            }
            this.Z = z;
            getMessagesController().j4(hhdVar.chats, false);
            getMessagesController().q4(hhdVar.users, false);
            ArrayList<ykc> arrayList = hhdVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                ykc ykcVar = arrayList.get(i2);
                i2++;
                ykc ykcVar2 = ykcVar;
                boolean z2 = ykcVar2 instanceof alc;
                ArrayList arrayList2 = this.y;
                if (z2) {
                    alc alcVar = (alc) ykcVar2;
                    alcVar.story.dialogId = fj3.n(alcVar.peer);
                    TL_stories.StoryItem storyItem = alcVar.story;
                    storyItem.messageId = storyItem.id;
                    xa7 xa7Var = new xa7(this.currentAccount, storyItem);
                    xa7Var.s0(false);
                    arrayList2.add(xa7Var);
                } else if (ykcVar2 instanceof zkc) {
                    arrayList2.add(new xa7(this.currentAccount, ((zkc) ykcVar2).message, false, true));
                }
            }
            g64 g64Var = this.e;
            if (g64Var != null) {
                g64Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final void n0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        if (tL_error == null) {
            hhd hhdVar = (hhd) tLObject;
            this.K = hhdVar.next_offset;
            int i = hhdVar.count;
            if (i != 0) {
                this.Y = i;
            } else if (this.Y == 0) {
                this.Y = hhdVar.forwards.size();
            }
            if (this.K == null) {
                z = true;
            } else {
                z = false;
            }
            this.Z = z;
            getMessagesController().j4(hhdVar.chats, false);
            getMessagesController().q4(hhdVar.users, false);
            ArrayList<ykc> arrayList = hhdVar.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                ykc ykcVar = arrayList.get(i2);
                i2++;
                ykc ykcVar2 = ykcVar;
                boolean z2 = ykcVar2 instanceof alc;
                ArrayList arrayList2 = this.y;
                if (z2) {
                    alc alcVar = (alc) ykcVar2;
                    alcVar.story.dialogId = fj3.n(alcVar.peer);
                    TL_stories.StoryItem storyItem = alcVar.story;
                    storyItem.messageId = storyItem.id;
                    xa7 xa7Var = new xa7(this.currentAccount, storyItem);
                    xa7Var.s0(false);
                    arrayList2.add(xa7Var);
                } else if (ykcVar2 instanceof zkc) {
                    arrayList2.add(new xa7(this.currentAccount, ((zkc) ykcVar2).message, false, true));
                }
            }
            g64 g64Var = this.e;
            if (g64Var != null) {
                g64Var.c();
            }
        }
        this.J = true;
        this.I = false;
        u0();
    }

    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        grc grcVar;
        grc grcVar2;
        this.H = true;
        if (tL_error != null) {
            u0();
            return;
        }
        if (tLObject instanceof ihd) {
            ihd ihdVar = (ihd) tLObject;
            grcVar = ihdVar.views_graph;
            grcVar2 = ihdVar.reactions_by_emotion_graph;
        } else {
            fhd fhdVar = (fhd) tLObject;
            grcVar = fhdVar.views_graph;
            grcVar2 = fhdVar.reactions_by_emotion_graph;
        }
        this.r = z9b.o0(grcVar, ki6.M0(2131742976, null), 1, false);
        this.s = z9b.o0(grcVar2, ki6.M0(2131745949, null), 2, false);
        m9b m9bVar = this.r;
        if (m9bVar != null && m9bVar.d.a.length <= 5) {
            this.H = false;
            ?? tLMethod = new TLMethod();
            m9b m9bVar2 = this.r;
            tLMethod.token = m9bVar2.g;
            long[] jArr = m9bVar2.d.a;
            tLMethod.x = jArr[jArr.length - 1];
            tLMethod.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new me5(this, this.r.g + "_" + tLMethod.x, tLMethod, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        u0();
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            q0();
            p0();
        } else {
            gj7.w1(this.currentAccount).j3(this.classGuid, this.b, true);
        }
        yv7.f(this.currentAccount).b(this, yv7.V);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        bd7 bd7Var = this.d;
        if (bd7Var != null) {
            bd7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            xr1 xr1Var = this.f0;
            if (xr1Var != null) {
                xr1Var.i(aje.u0(aje.xj, getResourceProvider()), aje.u0(aje.yj, getResourceProvider()));
            }
            k0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void p0() {
        if (this.I) {
            return;
        }
        this.I = true;
        bd7 bd7Var = this.d;
        if (bd7Var != null) {
            bd7Var.f();
        }
        xa7 xa7Var = this.n;
        String str = "";
        if (xa7Var.J4()) {
            ?? tLMethod = new TLMethod();
            tLMethod.limit = 100;
            tLMethod.id = xa7Var.l.id;
            tLMethod.peer = getMessagesController().n1(-this.b);
            String str2 = this.K;
            if (str2 != null) {
                str = str2;
            }
            tLMethod.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new yc7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        ?? tLMethod2 = new TLMethod();
        tLMethod2.limit = 100;
        hfc hfcVar = xa7Var.k.fwd_from;
        if (hfcVar != null) {
            tLMethod2.msg_id = hfcVar.saved_from_msg_id;
            tLMethod2.channel = getMessagesController().j1(-xa7Var.d1());
        } else {
            tLMethod2.msg_id = xa7Var.j1();
            tLMethod2.channel = getMessagesController().j1(-xa7.E0(xa7Var.k));
        }
        String str3 = this.K;
        if (str3 != null) {
            str = str3;
        }
        tLMethod2.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod2, new yc7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void q0() {
        TLMethod<?> tLMethod;
        xa7 xa7Var = this.n;
        if (xa7Var.J4()) {
            ?? tLMethod2 = new TLMethod();
            tLMethod2.id = xa7Var.l.id;
            tLMethod2.peer = getMessagesController().n1(-this.b);
            tLMethod = tLMethod2;
        } else {
            ?? tLMethod3 = new TLMethod();
            hfc hfcVar = xa7Var.k.fwd_from;
            if (hfcVar != null) {
                tLMethod3.msg_id = hfcVar.saved_from_msg_id;
                tLMethod3.channel = getMessagesController().j1(-xa7Var.d1());
                tLMethod = tLMethod3;
            } else {
                tLMethod3.msg_id = xa7Var.j1();
                tLMethod3.channel = getMessagesController().j1(-xa7.E0(xa7Var.k));
                tLMethod = tLMethod3;
            }
        }
        getConnectionsManager().sendRequest(tLMethod, new yc7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    public final void r0(View view) {
        if (view instanceof kq6) {
            kq6 kq6Var = (kq6) view;
            int u0 = aje.u0(aje.s6, getResourceProvider());
            int u02 = aje.u0(aje.h6, getResourceProvider());
            kq6Var.S = true;
            kq6Var.L = u0;
            kq6Var.M = u02;
            kq6Var.d(0);
        } else if (view instanceof k9b) {
            ((k9b) view).d();
            cke.h(aje.X5, getResourceProvider(), view);
        } else {
            boolean z = view instanceof yka;
            if (z && (view.getBackground() instanceof vo2) && (((vo2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((vo2) view.getBackground()).a).setColor(aje.u0(aje.U6, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                vo2 vo2Var = new vo2(new ColorDrawable(aje.u0(aje.U6, getResourceProvider())), aje.Y0(a.b, 2131231238, aje.V6), 0, 0);
                vo2Var.x = true;
                view.setBackground(vo2Var);
            } else if (view instanceof fm1) {
                ((fm1) view).a();
            } else if (view instanceof cd7) {
                int i = cd7.d;
                ((cd7) view).a();
                cke.h(aje.X5, getResourceProvider(), view);
            }
        }
        if (view instanceof y54) {
            cke.h(aje.X5, getResourceProvider(), view);
        }
    }

    public final void s0() {
        xa7 xa7Var = this.n;
        boolean J4 = xa7Var.J4();
        xr1 xr1Var = this.f0;
        if (J4) {
            xr1Var.setTitle(ki6.M0(2131743908, null));
            xr1 xr1Var2 = this.f0;
            if (xr1Var2.getSubtitleTextView() != null) {
                xr1Var2.getSubtitleTextView().setVisibility(8);
            }
            xr1 xr1Var3 = this.f0;
            xr1Var3.b = true;
            xr1Var3.setStoriesForceState(1);
            ArrayList arrayList = xa7Var.p0;
            if (arrayList != null) {
                this.f0.getAvatarImageView().i(yt5.f(og4.y(arrayList, nm.b1(false), false, null, false), xa7Var.n0), "50_50", yt5.f(og4.y(xa7Var.p0, 50, false, null, false), xa7Var.n0), "b1", 0, this.n);
                this.f0.setClipChildren(false);
                this.f0.getAvatarImageView().setScaleX(0.96f);
                this.f0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        xr1Var.setTitle(ki6.M0(2131746661, null));
        tub O0 = getMessagesController().O0(Long.valueOf(this.b));
        if (O0 != null && !this.c0) {
            this.f0.setChatAvatar(O0);
        }
    }

    public final void t0() {
        vub vubVar;
        if (this.h0 && (vubVar = this.a) != null && vubVar.can_view_stats) {
            r6 y = this.actionBar.y();
            ArrayList arrayList = y.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            y.removeAllViews();
            y.a(0, 2131231253).e(1, 2131232393, ki6.M0(2131743005, null));
        }
    }

    public final void u0() {
        du duVar = this.V;
        duVar.clear();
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
            nm.r(this.d0);
            if (this.e0.getVisibility() == 8) {
                this.X.animate().alpha(0.0f).setListener(new ti4(this, (byte) 29));
                this.e0.setVisibility(0);
                this.e0.setAlpha(0.0f);
                this.e0.animate().alpha(1.0f).start();
            }
            int i = this.U;
            this.S = i;
            this.R = i + 1;
            this.U = i + 3;
            duVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.U;
                this.P = i2;
                this.U = i2 + 2;
                duVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.U;
                this.Q = i3;
                this.U = i3 + 2;
                duVar.add(Integer.valueOf(i3 + 1));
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
                duVar.add(Integer.valueOf(size + 1));
                if (!this.Z) {
                    int i6 = this.U;
                    this.U = i6 + 1;
                    this.O = i6;
                }
            }
        }
        bd7 bd7Var = this.d;
        if (bd7Var != null) {
            bd7Var.f();
        }
    }

    public dd7(long j, xa7 xa7Var, boolean z) {
        super(null);
        this.w = new ur(15);
        this.y = new ArrayList();
        this.K = null;
        this.V = new du(0);
        this.d0 = new bv6(this, (byte) 4);
        this.n = xa7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().P0(j);
        this.h0 = z;
    }
}

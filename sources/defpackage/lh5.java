package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lh5 extends e implements ut7 {
    public kh5 a;
    public ce9 b;
    public j54 c;
    public long d;
    public boolean e;
    public TLRPC.TL_chatInviteExported f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;

    public final void Z(boolean z) {
        this.e = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.d);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_exportChatInvite, new w91((byte) 5, this, z)), this.classGuid);
        kh5 kh5Var = this.a;
        if (kh5Var != null) {
            kh5Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(fg6.M0(2131748896, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new jp2(this, (byte) 25));
        this.a = new kh5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j54 j54Var = new j54(context, null);
        this.c = j54Var;
        j54Var.b();
        ce9 ce9Var = new ce9(context, null);
        this.b = ce9Var;
        ce9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new l96(1, false));
        this.b.setEmptyView(this.c);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.b, n0f.e(-1, -1, 51));
        frameLayout.addView(this.c, n0f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new hk4(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        long j = this.d;
        if (i == yt7.V) {
            int intValue = ((Integer) objArr[1]).intValue();
            if (((TLRPC.ChatFull) objArr[0]).id == j && intValue == this.classGuid) {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) getMessagesController().r.f(j);
                this.f = tL_chatInviteExported;
                if (tL_chatInviteExported == null) {
                    Z(false);
                    return;
                }
                this.e = false;
                kh5 kh5Var = this.a;
                if (kh5Var != null) {
                    kh5Var.f();
                }
            }
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new swb(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        yt7.f(this.currentAccount).b(this, yt7.V);
        getMessagesController().e3(this.classGuid, this.d, true);
        this.e = true;
        this.h = true;
        this.n = 2;
        this.r = 3;
        this.s = 4;
        this.x = 6;
        this.w = 5;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yt7.f(this.currentAccount).n(this, yt7.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        kh5 kh5Var = this.a;
        if (kh5Var != null) {
            kh5Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            j54 j54Var = this.c;
            if (j54Var != null) {
                j54Var.setProgressBarColor(svb.x0(null, svb.h6, false));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

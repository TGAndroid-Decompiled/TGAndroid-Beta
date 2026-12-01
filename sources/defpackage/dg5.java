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
public final class dg5 extends e implements jr7 {
    public cg5 a;
    public tb9 b;
    public k44 c;
    public long d;
    public boolean e;
    public TLRPC.TL_chatInviteExported f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;

    public final void Y(boolean z) {
        this.e = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.d);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_exportChatInvite, new e91((byte) 5, this, z)), this.classGuid);
        cg5 cg5Var = this.a;
        if (cg5Var != null) {
            cg5Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.d7));
        hashSet.add(Integer.valueOf(ctb.i6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ve6.M0(2131748895, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 25));
        this.a = new cg5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        k44 k44Var = new k44(context, null);
        this.c = k44Var;
        k44Var.b();
        tb9 tb9Var = new tb9(context, null);
        this.b = tb9Var;
        tb9Var.x1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new b86(1, false));
        this.b.setEmptyView(this.c);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.b, uxe.e(-1, -1, 51));
        frameLayout.addView(this.c, uxe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new bj4(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        long j = this.d;
        if (i == nr7.T) {
            int intValue = ((Integer) objArr[1]).intValue();
            if (((TLRPC.ChatFull) objArr[0]).id == j && intValue == this.classGuid) {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) getMessagesController().r.f(j);
                this.f = tL_chatInviteExported;
                if (tL_chatInviteExported == null) {
                    Y(false);
                    return;
                }
                this.e = false;
                cg5 cg5Var = this.a;
                if (cg5Var != null) {
                    cg5Var.f();
                }
            }
        }
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        nr7.f(this.currentAccount).b(this, nr7.T);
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
        nr7.f(this.currentAccount).n(this, nr7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        cg5 cg5Var = this.a;
        if (cg5Var != null) {
            cg5Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            k44 k44Var = this.c;
            if (k44Var != null) {
                k44Var.setProgressBarColor(ctb.w0(null, ctb.h6, false));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

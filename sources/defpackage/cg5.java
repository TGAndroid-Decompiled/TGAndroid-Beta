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
public final class cg5 extends e implements gr7 {
    public bg5 a;
    public qb9 b;
    public j44 c;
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
        bg5 bg5Var = this.a;
        if (bg5Var != null) {
            bg5Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.B6));
        hashSet.add(Integer.valueOf(zsb.b7));
        hashSet.add(Integer.valueOf(zsb.d7));
        hashSet.add(Integer.valueOf(zsb.i6));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.v8));
        hashSet.add(Integer.valueOf(zsb.s8));
        hashSet.add(Integer.valueOf(zsb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131748895, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 25));
        this.a = new bg5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.c = j44Var;
        j44Var.b();
        qb9 qb9Var = new qb9(context, null);
        this.b = qb9Var;
        qb9Var.x1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new a86(1, false));
        this.b.setEmptyView(this.c);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.b, rxe.e(-1, -1, 51));
        frameLayout.addView(this.c, rxe.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new aj4(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        long j = this.d;
        if (i == kr7.T) {
            int intValue = ((Integer) objArr[1]).intValue();
            if (((TLRPC.ChatFull) objArr[0]).id == j && intValue == this.classGuid) {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) getMessagesController().r.f(j);
                this.f = tL_chatInviteExported;
                if (tL_chatInviteExported == null) {
                    Y(false);
                    return;
                }
                this.e = false;
                bg5 bg5Var = this.a;
                if (bg5Var != null) {
                    bg5Var.f();
                }
            }
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ztb(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        kr7.f(this.currentAccount).b(this, kr7.T);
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
        kr7.f(this.currentAccount).n(this, kr7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        bg5 bg5Var = this.a;
        if (bg5Var != null) {
            bg5Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            j44 j44Var = this.c;
            if (j44Var != null) {
                j44Var.setProgressBarColor(zsb.w0(null, zsb.h6, false));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

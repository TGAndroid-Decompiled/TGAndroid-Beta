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
public final class oj5 extends e implements qv7 {
    public nj5 a;
    public gg9 b;
    public c64 c;
    public long d;
    public boolean e;
    public TLRPC.TL_chatInviteExported f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;

    public final void a0(boolean z) {
        this.e = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.d);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_exportChatInvite, new fa1((byte) 5, this, z)), this.classGuid);
        nj5 nj5Var = this.a;
        if (nj5Var != null) {
            nj5Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.c6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ki6.M0(2131748870, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 26));
        this.a = new nj5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        c64 c64Var = new c64(context, null);
        this.c = c64Var;
        c64Var.b();
        gg9 gg9Var = new gg9(context, null);
        this.b = gg9Var;
        gg9Var.y1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new qb6(1, false));
        this.b.setEmptyView(this.c);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.b, l3f.e(-1, -1, 51));
        frameLayout.addView(this.c, l3f.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new al4(this, (byte) 4));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        long j = this.d;
        if (i == uv7.V) {
            int intValue = ((Integer) objArr[1]).intValue();
            if (((TLRPC.ChatFull) objArr[0]).id == j && intValue == this.classGuid) {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) getMessagesController().r.f(j);
                this.f = tL_chatInviteExported;
                if (tL_chatInviteExported == null) {
                    a0(false);
                    return;
                }
                this.e = false;
                nj5 nj5Var = this.a;
                if (nj5Var != null) {
                    nj5Var.f();
                }
            }
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.b6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        uv7.f(this.currentAccount).b(this, uv7.V);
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
        uv7.f(this.currentAccount).n(this, uv7.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        nj5 nj5Var = this.a;
        if (nj5Var != null) {
            nj5Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            c64 c64Var = this.c;
            if (c64Var != null) {
                c64Var.setProgressBarColor(gyb.v0(null, gyb.b6, false));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class ct extends e implements kp7 {
    public u99 a;
    public bt b;
    public boolean c;
    public TLRPC.GlobalPrivacySettings d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public ct() {
        super(null);
        this.c = false;
        this.e = -3;
        this.f = new ArrayList();
        this.h = new ArrayList();
    }

    public final void Z(boolean z) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.h;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new at(0, 0, nd6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new at(1, 1, nd6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new at(2, 2, nd6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().U0().size() > 1) {
            arrayList2.add(new at(0, 3, nd6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new at(1, 4, nd6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new at(2, 5, nd6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new at(0, 6, nd6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new at(1, 7, nd6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new at(2, 8, nd6.N0("ArchiveAndMuteInfo")));
        bt btVar = this.b;
        if (btVar == null) {
            return;
        }
        if (z) {
            btVar.E(arrayList, arrayList2);
        } else {
            btVar.f();
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131754104, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u99 u99Var = new u99(context, null);
        this.a = u99Var;
        u99Var.t1();
        this.a.setLayoutManager(new zs((byte) 0, 1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        u99 u99Var2 = this.a;
        bt btVar = new bt(this);
        this.b = btVar;
        u99Var2.setAdapter(btVar);
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.a.setItemAnimator(hd3Var);
        frameLayout.addView(this.a, dve.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 4));
        getContactsController().B();
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
        this.d = globalPrivacySettings;
        if (globalPrivacySettings == null) {
            this.d = new TLRPC.TL_globalPrivacySettings();
        }
        Z(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.k0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
            this.d = globalPrivacySettings;
            if (globalPrivacySettings == null) {
                this.d = new TLRPC.TL_globalPrivacySettings();
            }
            if (this.a != null) {
                for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                    View childAt = this.a.getChildAt(i3);
                    this.a.getClass();
                    int S = RecyclerView.S(childAt);
                    if (S >= 0) {
                        ArrayList arrayList = this.h;
                        if (S < arrayList.size()) {
                            byte b = ((at) arrayList.get(S)).d;
                            if (b == 1) {
                                ((xnb) childAt).setChecked(this.d.keep_archived_unmuted);
                            } else if (b == 4) {
                                ((xnb) childAt).setChecked(this.d.keep_archived_folders);
                            } else if (b == 7) {
                                ((xnb) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                            }
                        }
                    }
                }
            }
            this.c = false;
        } else if (i == op7.N2) {
            Z(true);
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, op7.k0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.k0);
        super.onFragmentDestroy();
        if (this.c) {
            TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
            setglobalprivacysettings.settings = this.d;
            getConnectionsManager().sendRequest(setglobalprivacysettings, new dg2((byte) 0));
            this.c = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

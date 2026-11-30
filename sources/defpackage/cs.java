package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class cs extends e implements ap7 {
    public l99 a;
    public bs b;
    public boolean c;
    public TLRPC.GlobalPrivacySettings d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public cs() {
        super(null);
        this.c = false;
        this.e = -3;
        this.f = new ArrayList();
        this.h = new ArrayList();
    }

    public final void X(boolean z) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.h;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new as(0, 0, sc6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new as(1, 1, sc6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new as(2, 2, sc6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().T0().size() > 1) {
            arrayList2.add(new as(0, 3, sc6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new as(1, 4, sc6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new as(2, 5, sc6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new as(0, 6, sc6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new as(1, 7, sc6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new as(2, 8, sc6.N0("ArchiveAndMuteInfo")));
        bs bsVar = this.b;
        if (bsVar == null) {
            return;
        }
        if (z) {
            bsVar.E(arrayList, arrayList2);
        } else {
            bsVar.f();
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(sc6.M0(2131754128, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.a = l99Var;
        l99Var.u1();
        this.a.setLayoutManager(new zr((byte) 0, 1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        l99 l99Var2 = this.a;
        bs bsVar = new bs(this);
        this.b = bsVar;
        l99Var2.setAdapter(bsVar);
        ic3 ic3Var = new ic3();
        ic3Var.n(350L);
        ic3Var.o(t43.h);
        ic3Var.C = false;
        ic3Var.m = false;
        this.a.setItemAnimator(ic3Var);
        frameLayout.addView(this.a, que.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 3));
        getContactsController().B();
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
        this.d = globalPrivacySettings;
        if (globalPrivacySettings == null) {
            this.d = new TLRPC.TL_globalPrivacySettings();
        }
        X(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.k0) {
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
                            byte b = ((as) arrayList.get(S)).d;
                            if (b == 1) {
                                ((lnb) childAt).setChecked(this.d.keep_archived_unmuted);
                            } else if (b == 4) {
                                ((lnb) childAt).setChecked(this.d.keep_archived_folders);
                            } else if (b == 7) {
                                ((lnb) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                            }
                        }
                    }
                }
            }
            this.c = false;
        } else if (i == ep7.O2) {
            X(true);
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ep7.k0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.k0);
        super.onFragmentDestroy();
        if (this.c) {
            TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
            setglobalprivacysettings.settings = this.d;
            getConnectionsManager().sendRequest(setglobalprivacysettings, new gf2((byte) 0));
            this.c = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

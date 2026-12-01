package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class bs extends e implements kr7 {
    public ub9 a;
    public as b;
    public boolean c;
    public TLRPC.GlobalPrivacySettings d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public bs() {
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
        arrayList2.add(new zr(0, 0, ue6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new zr(1, 1, ue6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new zr(2, 2, ue6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().T0().size() > 1) {
            arrayList2.add(new zr(0, 3, ue6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new zr(1, 4, ue6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new zr(2, 5, ue6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new zr(0, 6, ue6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new zr(1, 7, ue6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new zr(2, 8, ue6.N0("ArchiveAndMuteInfo")));
        as asVar = this.b;
        if (asVar == null) {
            return;
        }
        if (z) {
            asVar.E(arrayList, arrayList2);
        } else {
            asVar.f();
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ue6.M0(2131754128, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ub9 ub9Var = new ub9(context, null);
        this.a = ub9Var;
        ub9Var.x1();
        this.a.setLayoutManager(new yr((byte) 0, 1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        ub9 ub9Var2 = this.a;
        as asVar = new as(this);
        this.b = asVar;
        ub9Var2.setAdapter(asVar);
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.a.setItemAnimator(fd3Var);
        frameLayout.addView(this.a, vxe.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 3));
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
        if (i == or7.k0) {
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
                            byte b = ((zr) arrayList.get(S)).d;
                            if (b == 1) {
                                ((bqb) childAt).setChecked(this.d.keep_archived_unmuted);
                            } else if (b == 4) {
                                ((bqb) childAt).setChecked(this.d.keep_archived_folders);
                            } else if (b == 7) {
                                ((bqb) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                            }
                        }
                    }
                }
            }
            this.c = false;
        } else if (i == or7.N2) {
            Z(true);
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, or7.k0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, or7.k0);
        super.onFragmentDestroy();
        if (this.c) {
            TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
            setglobalprivacysettings.settings = this.d;
            getConnectionsManager().sendRequest(setglobalprivacysettings, new ag2((byte) 0));
            this.c = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

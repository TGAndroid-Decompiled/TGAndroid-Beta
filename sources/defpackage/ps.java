package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class ps extends e implements nt7 {
    public td9 a;
    public os b;
    public boolean c;
    public TLRPC.GlobalPrivacySettings d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public ps() {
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
        arrayList2.add(new ns(0, 0, ag6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new ns(1, 1, ag6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new ns(2, 2, ag6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().T0().size() > 1) {
            arrayList2.add(new ns(0, 3, ag6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new ns(1, 4, ag6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new ns(2, 5, ag6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new ns(0, 6, ag6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new ns(1, 7, ag6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new ns(2, 8, ag6.N0("ArchiveAndMuteInfo")));
        os osVar = this.b;
        if (osVar == null) {
            return;
        }
        if (z) {
            osVar.E(arrayList, arrayList2);
        } else {
            osVar.f();
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ag6.M0(2131754128, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        td9 td9Var = new td9(context, null);
        this.a = td9Var;
        td9Var.x1();
        this.a.setLayoutManager(new ms((byte) 0, 1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        td9 td9Var2 = this.a;
        os osVar = new os(this);
        this.b = osVar;
        td9Var2.setAdapter(osVar);
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.a.setItemAnimator(yd3Var);
        frameLayout.addView(this.a, j0f.c(-1.0f, -1));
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
        if (i == rt7.m0) {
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
                            byte b = ((ns) arrayList.get(S)).d;
                            if (b == 1) {
                                ((hsb) childAt).setChecked(this.d.keep_archived_unmuted);
                            } else if (b == 4) {
                                ((hsb) childAt).setChecked(this.d.keep_archived_folders);
                            } else if (b == 7) {
                                ((hsb) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                            }
                        }
                    }
                }
            }
            this.c = false;
        } else if (i == rt7.P2) {
            Z(true);
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rt7.m0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rt7.m0);
        super.onFragmentDestroy();
        if (this.c) {
            TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
            setglobalprivacysettings.settings = this.d;
            getConnectionsManager().sendRequest(setglobalprivacysettings, new ng2((byte) 0));
            this.c = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

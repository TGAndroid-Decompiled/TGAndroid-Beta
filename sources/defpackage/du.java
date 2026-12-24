package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.ui.ActionBar.e;
public final class du extends e implements f38 {
    public uo9 a;
    public cu b;
    public boolean c;
    public TLRPC.GlobalPrivacySettings d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public du() {
        super(null);
        this.c = false;
        this.e = -3;
        this.f = new ArrayList();
        this.h = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131754096, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        uo9 uo9Var = new uo9(context, null);
        this.a = uo9Var;
        uo9Var.z1();
        this.a.setLayoutManager(new au((byte) 0, 1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        uo9 uo9Var2 = this.a;
        cu cuVar = new cu(this);
        this.b = cuVar;
        uo9Var2.setAdapter(cuVar);
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.a.setItemAnimator(th3Var);
        frameLayout.addView(this.a, mgf.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 4));
        getContactsController().B();
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
        this.d = globalPrivacySettings;
        if (globalPrivacySettings == null) {
            this.d = new TLRPC.TL_globalPrivacySettings();
        }
        g0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.m0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
            this.d = globalPrivacySettings;
            if (globalPrivacySettings == null) {
                this.d = new TLRPC.TL_globalPrivacySettings();
            }
            if (this.a != null) {
                for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                    View childAt = this.a.getChildAt(i3);
                    this.a.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= 0) {
                        ArrayList arrayList = this.h;
                        if (U < arrayList.size()) {
                            byte b = ((bu) arrayList.get(U)).d;
                            if (b == 1) {
                                ((g5c) childAt).setChecked(this.d.keep_archived_unmuted);
                            } else if (b == 4) {
                                ((g5c) childAt).setChecked(this.d.keep_archived_folders);
                            } else if (b == 7) {
                                ((g5c) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                            }
                        }
                    }
                }
            }
            this.c = false;
        } else if (i == j38.P2) {
            g0(true);
        }
    }

    public final void g0(boolean z) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.h;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new bu(0, 0, xo6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new bu(1, 1, xo6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new bu(2, 2, xo6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().U0().size() > 1) {
            arrayList2.add(new bu(0, 3, xo6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new bu(1, 4, xo6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new bu(2, 5, xo6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new bu(0, 6, xo6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new bu(1, 7, xo6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new bu(2, 8, xo6.N0("ArchiveAndMuteInfo")));
        cu cuVar = this.b;
        if (cuVar == null) {
            return;
        }
        if (z) {
            cuVar.E(arrayList, arrayList2);
        } else {
            cuVar.f();
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.m0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.m0);
        super.onFragmentDestroy();
        if (this.c) {
            TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings = new TLMethod_account_setGlobalPrivacySettings();
            tLMethod_account_setGlobalPrivacySettings.settings = this.d;
            getConnectionsManager().sendRequest(tLMethod_account_setGlobalPrivacySettings, new lj2((byte) 0));
            this.c = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

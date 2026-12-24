package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_setGlobalPrivacySettings;
import org.telegram.ui.ActionBar.e;
public final class bt extends e implements tw7 {
    public bi9 a;
    public at b;
    public boolean c;
    public TLRPC.GlobalPrivacySettings d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public bt() {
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
        arrayList2.add(new zs(0, 0, wi6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new zs(1, 1, wi6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new zs(2, 2, wi6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().T0().size() > 1) {
            arrayList2.add(new zs(0, 3, wi6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new zs(1, 4, wi6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new zs(2, 5, wi6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new zs(0, 6, wi6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new zs(1, 7, wi6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new zs(2, 8, wi6.N0("ArchiveAndMuteInfo")));
        at atVar = this.b;
        if (atVar == null) {
            return;
        }
        if (z) {
            atVar.E(arrayList, arrayList2);
        } else {
            atVar.f();
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(wi6.M0(2131754128, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.a = bi9Var;
        bi9Var.z1();
        this.a.setLayoutManager(new ys((byte) 0, 1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        bi9 bi9Var2 = this.a;
        at atVar = new at(this);
        this.b = atVar;
        bi9Var2.setAdapter(atVar);
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.a.setItemAnimator(qe3Var);
        frameLayout.addView(this.a, n6f.c(-1.0f, -1));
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
        if (i == xw7.m0) {
            TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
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
                            byte b = ((zs) arrayList.get(U)).d;
                            if (b == 1) {
                                ((kxb) childAt).setChecked(this.d.keep_archived_unmuted);
                            } else if (b == 4) {
                                ((kxb) childAt).setChecked(this.d.keep_archived_folders);
                            } else if (b == 7) {
                                ((kxb) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                            }
                        }
                    }
                }
            }
            this.c = false;
        } else if (i == xw7.P2) {
            Z(true);
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.m0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, xw7.m0);
        super.onFragmentDestroy();
        if (this.c) {
            TLMethod_account_setGlobalPrivacySettings tLMethod_account_setGlobalPrivacySettings = new TLMethod_account_setGlobalPrivacySettings();
            tLMethod_account_setGlobalPrivacySettings.settings = this.d;
            getConnectionsManager().sendRequest(tLMethod_account_setGlobalPrivacySettings, new eh2((byte) 0));
            this.c = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

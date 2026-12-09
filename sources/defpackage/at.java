package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class at extends e implements zu7 {
    public hf9 a;
    public zs b;
    public boolean c;
    public TLRPC.GlobalPrivacySettings d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public at() {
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
        arrayList2.add(new ys(0, 0, kh6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new ys(1, 1, kh6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new ys(2, 2, kh6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().T0().size() > 1) {
            arrayList2.add(new ys(0, 3, kh6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new ys(1, 4, kh6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new ys(2, 5, kh6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new ys(0, 6, kh6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new ys(1, 7, kh6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new ys(2, 8, kh6.N0("ArchiveAndMuteInfo")));
        zs zsVar = this.b;
        if (zsVar == null) {
            return;
        }
        if (z) {
            zsVar.E(arrayList, arrayList2);
        } else {
            zsVar.f();
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(kh6.M0(2131754128, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hf9 hf9Var = new hf9(context, null);
        this.a = hf9Var;
        hf9Var.y1();
        this.a.setLayoutManager(new xs((byte) 0, 1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        hf9 hf9Var2 = this.a;
        zs zsVar = new zs(this);
        this.b = zsVar;
        hf9Var2.setAdapter(zsVar);
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.a.setItemAnimator(je3Var);
        frameLayout.addView(this.a, k1f.c(-1.0f, -1));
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
        if (i == dv7.m0) {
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
                            byte b = ((ys) arrayList.get(S)).d;
                            if (b == 1) {
                                ((ktb) childAt).setChecked(this.d.keep_archived_unmuted);
                            } else if (b == 4) {
                                ((ktb) childAt).setChecked(this.d.keep_archived_folders);
                            } else if (b == 7) {
                                ((ktb) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                            }
                        }
                    }
                }
            }
            this.c = false;
        } else if (i == dv7.P2) {
            Z(true);
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, dv7.m0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.m0);
        super.onFragmentDestroy();
        if (this.c) {
            TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
            setglobalprivacysettings.settings = this.d;
            getConnectionsManager().sendRequest(setglobalprivacysettings, new wg2((byte) 0));
            this.c = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

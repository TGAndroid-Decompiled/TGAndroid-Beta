package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class bu extends e implements a38 {
    public oo9 a;
    public au b;
    public boolean c;
    public TLRPC.GlobalPrivacySettings d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public bu() {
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
        this.simpleActionBar.setTitle(qo6.M0(2131754096, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.a = oo9Var;
        oo9Var.z1();
        this.a.setLayoutManager(new yt((byte) 0, 1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        oo9 oo9Var2 = this.a;
        au auVar = new au(this);
        this.b = auVar;
        oo9Var2.setAdapter(auVar);
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.a.setItemAnimator(lh3Var);
        frameLayout.addView(this.a, tzg.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 4));
        getContactsController().B();
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
        this.d = globalPrivacySettings;
        if (globalPrivacySettings == null) {
            this.d = new TLRPC.TL_globalPrivacySettings();
        }
        h0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.m0) {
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
                            byte b = ((zt) arrayList.get(U)).d;
                            if (b == 1) {
                                ((lod) childAt).setChecked(this.d.keep_archived_unmuted);
                            } else if (b == 4) {
                                ((lod) childAt).setChecked(this.d.keep_archived_folders);
                            } else if (b == 7) {
                                ((lod) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                            }
                        }
                    }
                }
            }
            this.c = false;
        } else if (i == e38.P2) {
            h0(true);
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.h;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new zt(0, 0, qo6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new zt(1, 1, qo6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new zt(2, 2, qo6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().V0().size() > 1) {
            arrayList2.add(new zt(0, 3, qo6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new zt(1, 4, qo6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new zt(2, 5, qo6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new zt(0, 6, qo6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new zt(1, 7, qo6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new zt(2, 8, qo6.N0("ArchiveAndMuteInfo")));
        au auVar = this.b;
        if (auVar == null) {
            return;
        }
        if (z) {
            auVar.E(arrayList, arrayList2);
        } else {
            auVar.f();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.m0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.m0);
        super.onFragmentDestroy();
        if (this.c) {
            ?? tLMethod = new TLMethod();
            tLMethod.settings = this.d;
            getConnectionsManager().sendRequest(tLMethod, new cj2((byte) 0));
            this.c = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

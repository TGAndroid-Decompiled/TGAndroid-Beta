package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class pt extends e implements ss7 {
    public rb9 a;
    public i93 b;
    public boolean c;
    public qyb d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public pt() {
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
        this.simpleActionBar.setTitle(rf6.M0(2131754096, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.a = rb9Var;
        rb9Var.z1();
        this.a.setLayoutManager(new nt((byte) 0, 1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        rb9 rb9Var2 = this.a;
        i93 i93Var = new i93(this, (byte) 1);
        this.b = i93Var;
        rb9Var2.setAdapter(i93Var);
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.a.setItemAnimator(ad3Var);
        frameLayout.addView(this.a, g2i.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 4));
        getContactsController().B();
        qyb qybVar = getContactsController().b0;
        this.d = qybVar;
        if (qybVar == null) {
            this.d = new TLObject();
        }
        e0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.m0) {
            qyb qybVar = getContactsController().b0;
            this.d = qybVar;
            if (qybVar == null) {
                this.d = new TLObject();
            }
            if (this.a != null) {
                for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                    View childAt = this.a.getChildAt(i3);
                    this.a.getClass();
                    int U = RecyclerView.U(childAt);
                    if (U >= 0) {
                        ArrayList arrayList = this.h;
                        if (U < arrayList.size()) {
                            byte b = ((ot) arrayList.get(U)).d;
                            if (b == 1) {
                                ((vre) childAt).setChecked(this.d.keep_archived_unmuted);
                            } else if (b == 4) {
                                ((vre) childAt).setChecked(this.d.keep_archived_folders);
                            } else if (b == 7) {
                                ((vre) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                            }
                        }
                    }
                }
            }
            this.c = false;
        } else if (i == ws7.P2) {
            e0(true);
        }
    }

    public final void e0(boolean z) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.h;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new ot(0, 0, rf6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new ot(1, 1, rf6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new ot(2, 2, rf6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().V0().size() > 1) {
            arrayList2.add(new ot(0, 3, rf6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new ot(1, 4, rf6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new ot(2, 5, rf6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new ot(0, 6, rf6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new ot(1, 7, rf6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new ot(2, 8, rf6.N0("ArchiveAndMuteInfo")));
        i93 i93Var = this.b;
        if (i93Var == null) {
            return;
        }
        if (z) {
            i93Var.E(arrayList, arrayList2);
        } else {
            i93Var.f();
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.m0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.m0);
        super.onFragmentDestroy();
        if (this.c) {
            ?? tLMethod = new TLMethod();
            tLMethod.settings = this.d;
            getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
            this.c = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

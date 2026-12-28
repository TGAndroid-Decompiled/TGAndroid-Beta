package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class nt extends e implements uv7 {
    public kf9 a;
    public va3 b;
    public boolean c;
    public x0c d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public nt() {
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
        this.simpleActionBar.setTitle(ki6.M0(2131754096, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.a = kf9Var;
        kf9Var.z1();
        this.a.setLayoutManager(new lt((byte) 0, 1, false));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        kf9 kf9Var2 = this.a;
        va3 va3Var = new va3(this, (byte) 1);
        this.b = va3Var;
        kf9Var2.setAdapter(va3Var);
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.a.setItemAnimator(qe3Var);
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 4));
        getContactsController().B();
        x0c x0cVar = getContactsController().b0;
        this.d = x0cVar;
        if (x0cVar == null) {
            this.d = new TLObject();
        }
        h0(false);
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.m0) {
            x0c x0cVar = getContactsController().b0;
            this.d = x0cVar;
            if (x0cVar == null) {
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
                            byte b = ((mt) arrayList.get(U)).d;
                            if (b == 1) {
                                ((xfe) childAt).setChecked(this.d.keep_archived_unmuted);
                            } else if (b == 4) {
                                ((xfe) childAt).setChecked(this.d.keep_archived_folders);
                            } else if (b == 7) {
                                ((xfe) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                            }
                        }
                    }
                }
            }
            this.c = false;
        } else if (i == yv7.P2) {
            h0(true);
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.h;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new mt(0, 0, ki6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new mt(1, 1, ki6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new mt(2, 2, ki6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().V0().size() > 1) {
            arrayList2.add(new mt(0, 3, ki6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new mt(1, 4, ki6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new mt(2, 5, ki6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new mt(0, 6, ki6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new mt(1, 7, ki6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new mt(2, 8, ki6.N0("ArchiveAndMuteInfo")));
        va3 va3Var = this.b;
        if (va3Var == null) {
            return;
        }
        if (z) {
            va3Var.E(arrayList, arrayList2);
        } else {
            va3Var.f();
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.m0);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.m0);
        super.onFragmentDestroy();
        if (this.c) {
            ?? tLMethod = new TLMethod();
            tLMethod.settings = this.d;
            getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
            this.c = false;
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

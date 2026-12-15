package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gt extends e implements ov7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public final byte I;
    public boolean J;
    public final uo6 a;
    public ft b;
    public c64 c;
    public ob6 d;
    public eg9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public ch2 w;
    public int x;
    public int y;

    public gt(int i) {
        super(null);
        this.a = new uo6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.I = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.xi));
        hashSet.add(Integer.valueOf(eyb.Bi));
        hashSet.add(Integer.valueOf(eyb.Ai));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.c6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
        hashSet.add(Integer.valueOf(eyb.X5));
    }

    public final void c0() {
        long j;
        boolean z;
        if (!this.J && !this.r) {
            this.J = true;
            c64 c64Var = this.c;
            if (c64Var != null && !this.n) {
                c64Var.b();
            }
            ft ftVar = this.b;
            if (ftVar != null) {
                ftVar.f();
            }
            TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                j = 0;
            } else {
                j = ((TLRPC.StickerSetCovered) o40.h(1, arrayList)).set.id;
            }
            tL_messages_getArchivedStickers.offset_id = j;
            tL_messages_getArchivedStickers.limit = 15;
            boolean z2 = false;
            byte b = this.I;
            if (b == 1) {
                z = true;
            } else {
                z = false;
            }
            tL_messages_getArchivedStickers.masks = z;
            if (b == 5) {
                z2 = true;
            }
            tL_messages_getArchivedStickers.emojis = z2;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getArchivedStickers, new tf(this, (byte) 1)), this.classGuid);
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        cva cvaVar = this.simpleActionBar;
        byte b = this.I;
        if (b == 0) {
            cvaVar.setTitle(ii6.M0(2131754113, null));
        } else if (b == 5) {
            cvaVar.setTitle(ii6.M0(2131754119, null));
        } else {
            cvaVar.setTitle(ii6.M0(2131754118, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 2));
        this.b = new ft(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        c64 c64Var = new c64(context, null);
        this.c = c64Var;
        if (b == 0) {
            c64Var.setText(ii6.M0(2131754110, null));
        } else {
            c64Var.setText(ii6.M0(2131754115, null));
        }
        boolean z = this.J;
        c64 c64Var2 = this.c;
        if (z) {
            c64Var2.b();
        } else {
            c64Var2.c();
        }
        eg9 eg9Var = new eg9(context, null);
        this.e = eg9Var;
        eg9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        eg9 eg9Var2 = this.e;
        ob6 ob6Var = new ob6(1, false);
        this.d = ob6Var;
        eg9Var2.setLayoutManager(ob6Var);
        this.e.y1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, j3f.c(-1.0f, -1));
        frameLayout.addView(this.c, j3f.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new u(this, (byte) 4));
        this.e.setOnScrollListener(new y(this, (byte) 2));
        return this.fragmentView;
    }

    public final void d0(TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers) {
        boolean z;
        if (!this.s) {
            ArrayList<TLRPC.StickerSetCovered> arrayList = tL_messages_archivedStickers.sets;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                TLRPC.StickerSetCovered stickerSetCovered = arrayList.get(i2);
                i2++;
                TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                Long valueOf = Long.valueOf(stickerSetCovered2.set.id);
                HashSet hashSet = this.f;
                if (!hashSet.contains(valueOf)) {
                    hashSet.add(Long.valueOf(stickerSetCovered2.set.id));
                    this.h.add(stickerSetCovered2);
                    i++;
                }
            }
            if (i <= 0) {
                z = true;
            } else {
                z = false;
            }
            this.r = z;
            this.J = false;
            this.n = true;
            c64 c64Var = this.c;
            if (c64Var != null) {
                c64Var.c();
            }
            e0();
            ft ftVar = this.b;
            if (ftVar != null) {
                ftVar.f();
                return;
            }
            return;
        }
        this.w = new ch2(this, tL_messages_archivedStickers, (byte) 25);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        eg9 eg9Var;
        dt dtVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i == sv7.a1) {
            ArrayList arrayList2 = new ArrayList((List) objArr[0]);
            int size = arrayList2.size() - 1;
            while (true) {
                arrayList = this.h;
                if (size < 0) {
                    break;
                }
                int size2 = arrayList.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        break;
                    } else if (((TLRPC.StickerSetCovered) arrayList.get(i3)).set.id == ((TLRPC.StickerSetCovered) arrayList2.get(size)).set.id) {
                        arrayList2.remove(size);
                        break;
                    } else {
                        i3++;
                    }
                }
                size--;
            }
            if (!arrayList2.isEmpty()) {
                arrayList.addAll(0, arrayList2);
                e0();
                ft ftVar = this.b;
                if (ftVar != null) {
                    ftVar.p(this.y, arrayList2.size());
                }
            }
        } else if (i == sv7.z0 && (eg9Var = this.e) != null) {
            int childCount = eg9Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof dt) && (stickersSet = (dtVar = (dt) childAt).getStickersSet()) != null) {
                    boolean D0 = qy6.d0(this.currentAccount).D0(stickersSet.set.id, true);
                    if (D0) {
                        this.a.l(stickersSet.set.id);
                        a59 a59Var = dtVar.f;
                        if (a59Var != null) {
                            a59Var.a(false, true);
                        }
                    }
                    dtVar.a(D0, true, false);
                }
            }
        }
    }

    public final void e0() {
        int i;
        this.H = 0;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            byte b = this.I;
            if (b != 0 && b != 5) {
                i = -1;
            } else {
                i = this.H;
                this.H = i + 1;
            }
            this.x = i;
            int i2 = this.H;
            this.y = i2;
            this.E = arrayList.size() + i2;
            int size = arrayList.size() + this.H;
            this.H = size;
            if (!this.r) {
                this.H = size + 1;
                this.F = size;
                this.G = -1;
                return;
            }
            this.H = size + 1;
            this.G = size;
            this.F = -1;
            return;
        }
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.G = -1;
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.W6));
        c64 c64Var = this.c;
        int i = eyb.b6;
        arrayList.add(new izb(c64Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.e, 0, new Class[]{nh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.e, 196608, new Class[]{dt.class}, new String[]{"addButton"}, (Drawable[]) null, (hzb) null, eyb.zi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        c0();
        e0();
        sv7.f(this.currentAccount).b(this, sv7.a1);
        sv7.f(this.currentAccount).b(this, sv7.z0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        sv7.f(this.currentAccount).n(this, sv7.a1);
        sv7.f(this.currentAccount).n(this, sv7.z0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ft ftVar = this.b;
        if (ftVar != null) {
            ftVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            c64 c64Var = this.c;
            if (c64Var != null) {
                c64Var.setProgressBarColor(eyb.v0(null, eyb.b6, false));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        ch2 ch2Var = this.w;
        if (ch2Var != null) {
            ch2Var.run();
            this.w = null;
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        this.s = true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

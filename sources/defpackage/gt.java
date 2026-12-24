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
import org.telegram.tlgen.TLMethod_messages_getArchivedStickers;
import org.telegram.ui.ActionBar.e;
public final class gt extends e implements tw7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public final byte I;
    public boolean J;
    public final kp6 a;
    public ft b;
    public a64 c;
    public cc6 d;
    public bi9 e;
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
        this.a = new kp6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.I = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.xi));
        hashSet.add(Integer.valueOf(p0c.Bi));
        hashSet.add(Integer.valueOf(p0c.Ai));
        hashSet.add(Integer.valueOf(p0c.v6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.X6));
        hashSet.add(Integer.valueOf(p0c.c6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    public final void b0() {
        long j;
        boolean z;
        if (!this.J && !this.r) {
            this.J = true;
            a64 a64Var = this.c;
            if (a64Var != null && !this.n) {
                a64Var.b();
            }
            ft ftVar = this.b;
            if (ftVar != null) {
                ftVar.f();
            }
            TLMethod_messages_getArchivedStickers tLMethod_messages_getArchivedStickers = new TLMethod_messages_getArchivedStickers();
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                j = 0;
            } else {
                j = ((TLRPC.StickerSetCovered) o40.h(1, arrayList)).set.id;
            }
            tLMethod_messages_getArchivedStickers.offset_id = j;
            tLMethod_messages_getArchivedStickers.limit = 15;
            boolean z2 = false;
            byte b = this.I;
            if (b == 1) {
                z = true;
            } else {
                z = false;
            }
            tLMethod_messages_getArchivedStickers.masks = z;
            if (b == 5) {
                z2 = true;
            }
            tLMethod_messages_getArchivedStickers.emojis = z2;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getArchivedStickers, new tf(this, (byte) 1)), this.classGuid);
        }
    }

    public final void c0(TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers) {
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
            a64 a64Var = this.c;
            if (a64Var != null) {
                a64Var.c();
            }
            d0();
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
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        dxa dxaVar = this.simpleActionBar;
        byte b = this.I;
        if (b == 0) {
            dxaVar.setTitle(wi6.M0(2131754113, null));
        } else if (b == 5) {
            dxaVar.setTitle(wi6.M0(2131754119, null));
        } else {
            dxaVar.setTitle(wi6.M0(2131754118, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 2));
        this.b = new ft(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a64 a64Var = new a64(context, null);
        this.c = a64Var;
        if (b == 0) {
            a64Var.setText(wi6.M0(2131754110, null));
        } else {
            a64Var.setText(wi6.M0(2131754115, null));
        }
        boolean z = this.J;
        a64 a64Var2 = this.c;
        if (z) {
            a64Var2.b();
        } else {
            a64Var2.c();
        }
        bi9 bi9Var = new bi9(context, null);
        this.e = bi9Var;
        bi9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        bi9 bi9Var2 = this.e;
        cc6 cc6Var = new cc6(1, false);
        this.d = cc6Var;
        bi9Var2.setLayoutManager(cc6Var);
        this.e.z1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, n6f.c(-1.0f, -1));
        frameLayout.addView(this.c, n6f.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new u(this, (byte) 4));
        this.e.setOnScrollListener(new y(this, (byte) 2));
        return this.fragmentView;
    }

    public final void d0() {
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
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bi9 bi9Var;
        dt dtVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i == xw7.a1) {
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
                d0();
                ft ftVar = this.b;
                if (ftVar != null) {
                    ftVar.p(this.y, arrayList2.size());
                }
            }
        } else if (i == xw7.z0 && (bi9Var = this.e) != null) {
            int childCount = bi9Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof dt) && (stickersSet = (dtVar = (dt) childAt).getStickersSet()) != null) {
                    boolean E0 = uz6.e0(this.currentAccount).E0(stickersSet.set.id, true);
                    if (E0) {
                        this.a.l(stickersSet.set.id);
                        w69 w69Var = dtVar.f;
                        if (w69Var != null) {
                            w69Var.a(false, true);
                        }
                    }
                    dtVar.a(E0, true, false);
                }
            }
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        a64 a64Var = this.c;
        int i = p0c.b6;
        arrayList.add(new t1c(a64Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.e, 0, new Class[]{bi6.class}, new String[]{"progressBar"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.e, 196608, new Class[]{dt.class}, new String[]{"addButton"}, (Drawable[]) null, (s1c) null, p0c.zi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        b0();
        d0();
        xw7.f(this.currentAccount).b(this, xw7.a1);
        xw7.f(this.currentAccount).b(this, xw7.z0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, xw7.a1);
        xw7.f(this.currentAccount).n(this, xw7.z0);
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
            a64 a64Var = this.c;
            if (a64Var != null) {
                a64Var.setProgressBarColor(p0c.v0(null, p0c.b6, false));
            }
        } catch (Exception e) {
            zf4.g(e, true);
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

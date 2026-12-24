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
public final class iu extends e implements f38 {
    public int H;
    public int I;
    public int J;
    public int K;
    public final byte L;
    public boolean M;
    public final mv6 a;
    public hu b;
    public ca4 c;
    public di6 d;
    public uo9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public jj2 w;
    public int x;
    public int y;

    public iu(int i) {
        super(null);
        this.a = new mv6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.L = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.xi));
        hashSet.add(Integer.valueOf(l8c.Bi));
        hashSet.add(Integer.valueOf(l8c.Ai));
        hashSet.add(Integer.valueOf(l8c.v6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.c6));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.m8));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        v4b v4bVar = this.simpleActionBar;
        byte b = this.L;
        if (b == 0) {
            v4bVar.setTitle(xo6.M0(2131754081, null));
        } else if (b == 5) {
            v4bVar.setTitle(xo6.M0(2131754087, null));
        } else {
            v4bVar.setTitle(xo6.M0(2131754086, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 2));
        this.b = new hu(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ca4 ca4Var = new ca4(context, null);
        this.c = ca4Var;
        if (b == 0) {
            ca4Var.setText(xo6.M0(2131754078, null));
        } else {
            ca4Var.setText(xo6.M0(2131754083, null));
        }
        boolean z = this.M;
        ca4 ca4Var2 = this.c;
        if (z) {
            ca4Var2.b();
        } else {
            ca4Var2.c();
        }
        uo9 uo9Var = new uo9(context, null);
        this.e = uo9Var;
        uo9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        uo9 uo9Var2 = this.e;
        di6 di6Var = new di6(1, false);
        this.d = di6Var;
        uo9Var2.setLayoutManager(di6Var);
        this.e.z1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, mgf.c(-1.0f, -1));
        frameLayout.addView(this.c, mgf.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new t(this, (byte) 5));
        this.e.setOnScrollListener(new x(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uo9 uo9Var;
        fu fuVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i == j38.a1) {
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
                k0();
                hu huVar = this.b;
                if (huVar != null) {
                    huVar.p(this.y, arrayList2.size());
                }
            }
        } else if (i == j38.z0 && (uo9Var = this.e) != null) {
            int childCount = uo9Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof fu) && (stickersSet = (fuVar = (fu) childAt).getStickersSet()) != null) {
                    boolean E0 = x57.e0(this.currentAccount).E0(stickersSet.set.id, true);
                    if (E0) {
                        this.a.l(stickersSet.set.id);
                        md9 md9Var = fuVar.f;
                        if (md9Var != null) {
                            md9Var.a(false, true);
                        }
                    }
                    fuVar.a(E0, true, false);
                }
            }
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
        ca4 ca4Var = this.c;
        int i = l8c.b6;
        arrayList.add(new p9c(ca4Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.e, 0, new Class[]{co6.class}, new String[]{"progressBar"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.e, 196608, new Class[]{fu.class}, new String[]{"addButton"}, (Drawable[]) null, (o9c) null, l8c.zi));
        return arrayList;
    }

    public final void i0() {
        long j;
        boolean z;
        if (!this.M && !this.r) {
            this.M = true;
            ca4 ca4Var = this.c;
            if (ca4Var != null && !this.n) {
                ca4Var.b();
            }
            hu huVar = this.b;
            if (huVar != null) {
                huVar.f();
            }
            TLMethod_messages_getArchivedStickers tLMethod_messages_getArchivedStickers = new TLMethod_messages_getArchivedStickers();
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                j = 0;
            } else {
                j = ((TLRPC.StickerSetCovered) y50.g(1, arrayList)).set.id;
            }
            tLMethod_messages_getArchivedStickers.offset_id = j;
            tLMethod_messages_getArchivedStickers.limit = 15;
            boolean z2 = false;
            byte b = this.L;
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
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod_messages_getArchivedStickers, new ug(this, (byte) 1)), this.classGuid);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers) {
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
            this.M = false;
            this.n = true;
            ca4 ca4Var = this.c;
            if (ca4Var != null) {
                ca4Var.c();
            }
            k0();
            hu huVar = this.b;
            if (huVar != null) {
                huVar.f();
                return;
            }
            return;
        }
        this.w = new jj2(this, tL_messages_archivedStickers, (byte) 26);
    }

    public final void k0() {
        int i;
        this.K = 0;
        ArrayList arrayList = this.h;
        if (!arrayList.isEmpty()) {
            byte b = this.L;
            if (b != 0 && b != 5) {
                i = -1;
            } else {
                i = this.K;
                this.K = i + 1;
            }
            this.x = i;
            int i2 = this.K;
            this.y = i2;
            this.H = arrayList.size() + i2;
            int size = arrayList.size() + this.K;
            this.K = size;
            if (!this.r) {
                this.K = size + 1;
                this.I = size;
                this.J = -1;
                return;
            }
            this.K = size + 1;
            this.J = size;
            this.I = -1;
            return;
        }
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.J = -1;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        i0();
        k0();
        j38.f(this.currentAccount).b(this, j38.a1);
        j38.f(this.currentAccount).b(this, j38.z0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        j38.f(this.currentAccount).n(this, j38.a1);
        j38.f(this.currentAccount).n(this, j38.z0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        hu huVar = this.b;
        if (huVar != null) {
            huVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            ca4 ca4Var = this.c;
            if (ca4Var != null) {
                ca4Var.setProgressBarColor(l8c.v0(null, l8c.b6, false));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        jj2 jj2Var = this.w;
        if (jj2Var != null) {
            jj2Var.run();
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

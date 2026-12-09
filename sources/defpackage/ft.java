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
public final class ft extends e implements zu7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public final byte I;
    public boolean J;
    public final wn6 a;
    public et b;
    public n54 c;
    public ra6 d;
    public hf9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public ug2 w;
    public int x;
    public int y;

    public ft(int i) {
        super(null);
        this.a = new wn6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.I = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.Di));
        hashSet.add(Integer.valueOf(nwb.Hi));
        hashSet.add(Integer.valueOf(nwb.Gi));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    public final void b0() {
        long j;
        boolean z;
        if (!this.J && !this.r) {
            this.J = true;
            n54 n54Var = this.c;
            if (n54Var != null && !this.n) {
                n54Var.b();
            }
            et etVar = this.b;
            if (etVar != null) {
                etVar.f();
            }
            TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                j = 0;
            } else {
                j = ((TLRPC.StickerSetCovered) k10.g(1, arrayList)).set.id;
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
            n54 n54Var = this.c;
            if (n54Var != null) {
                n54Var.c();
            }
            d0();
            et etVar = this.b;
            if (etVar != null) {
                etVar.f();
                return;
            }
            return;
        }
        this.w = new ug2(this, tL_messages_archivedStickers, (byte) 25);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        xta xtaVar = this.simpleActionBar;
        byte b = this.I;
        if (b == 0) {
            xtaVar.setTitle(kh6.M0(2131754113, null));
        } else if (b == 5) {
            xtaVar.setTitle(kh6.M0(2131754119, null));
        } else {
            xtaVar.setTitle(kh6.M0(2131754118, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 2));
        this.b = new et(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        n54 n54Var = new n54(context, null);
        this.c = n54Var;
        if (b == 0) {
            n54Var.setText(kh6.M0(2131754110, null));
        } else {
            n54Var.setText(kh6.M0(2131754115, null));
        }
        boolean z = this.J;
        n54 n54Var2 = this.c;
        if (z) {
            n54Var2.b();
        } else {
            n54Var2.c();
        }
        hf9 hf9Var = new hf9(context, null);
        this.e = hf9Var;
        hf9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        hf9 hf9Var2 = this.e;
        ra6 ra6Var = new ra6(1, false);
        this.d = ra6Var;
        hf9Var2.setLayoutManager(ra6Var);
        this.e.y1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, k1f.c(-1.0f, -1));
        frameLayout.addView(this.c, k1f.c(-1.0f, -1));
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
        hf9 hf9Var;
        ct ctVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i == dv7.a1) {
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
                et etVar = this.b;
                if (etVar != null) {
                    etVar.p(this.y, arrayList2.size());
                }
            }
        } else if (i == dv7.z0 && (hf9Var = this.e) != null) {
            int childCount = hf9Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof ct) && (stickersSet = (ctVar = (ct) childAt).getStickersSet()) != null) {
                    boolean D0 = dy6.d0(this.currentAccount).D0(stickersSet.set.id, true);
                    if (D0) {
                        this.a.l(stickersSet.set.id);
                        f49 f49Var = ctVar.f;
                        if (f49Var != null) {
                            f49Var.a(false, true);
                        }
                    }
                    ctVar.a(D0, true, false);
                }
            }
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        n54 n54Var = this.c;
        int i = nwb.h6;
        arrayList.add(new nxb(n54Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.e, 0, new Class[]{pg6.class}, new String[]{"progressBar"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.e, 196608, new Class[]{ct.class}, new String[]{"addButton"}, (Drawable[]) null, (mxb) null, nwb.Fi));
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
        dv7.f(this.currentAccount).b(this, dv7.a1);
        dv7.f(this.currentAccount).b(this, dv7.z0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, dv7.a1);
        dv7.f(this.currentAccount).n(this, dv7.z0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        et etVar = this.b;
        if (etVar != null) {
            etVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            n54 n54Var = this.c;
            if (n54Var != null) {
                n54Var.setProgressBarColor(nwb.x0(null, nwb.h6, false));
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        ug2 ug2Var = this.w;
        if (ug2Var != null) {
            ug2Var.run();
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

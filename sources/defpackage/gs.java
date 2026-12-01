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
public final class gs extends e implements kr7 {
    public int E;
    public int F;
    public int G;
    public int H;
    public final byte I;
    public boolean J;
    public final fl6 a;
    public fs b;
    public j44 c;
    public a86 d;
    public ub9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public yf2 w;
    public int x;
    public int y;

    public gs(int i) {
        super(null);
        this.a = new fl6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.I = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.Fi));
        hashSet.add(Integer.valueOf(etb.Ji));
        hashSet.add(Integer.valueOf(etb.Ii));
        hashSet.add(Integer.valueOf(etb.B6));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.d7));
        hashSet.add(Integer.valueOf(etb.i6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    public final void b0() {
        long j;
        boolean z;
        if (!this.J && !this.r) {
            this.J = true;
            j44 j44Var = this.c;
            if (j44Var != null && !this.n) {
                j44Var.b();
            }
            fs fsVar = this.b;
            if (fsVar != null) {
                fsVar.f();
            }
            TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                j = 0;
            } else {
                j = ((TLRPC.StickerSetCovered) m00.g(1, arrayList)).set.id;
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
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getArchivedStickers, new xe(this, (byte) 1)), this.classGuid);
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
            j44 j44Var = this.c;
            if (j44Var != null) {
                j44Var.c();
            }
            d0();
            fs fsVar = this.b;
            if (fsVar != null) {
                fsVar.f();
                return;
            }
            return;
        }
        this.w = new yf2(this, tL_messages_archivedStickers, (byte) 24);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        lqa lqaVar = this.simpleActionBar;
        byte b = this.I;
        if (b == 0) {
            lqaVar.setTitle(ue6.M0(2131754113, null));
        } else if (b == 5) {
            lqaVar.setTitle(ue6.M0(2131754119, null));
        } else {
            lqaVar.setTitle(ue6.M0(2131754118, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 2));
        this.b = new fs(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.c = j44Var;
        if (b == 0) {
            j44Var.setText(ue6.M0(2131754110, null));
        } else {
            j44Var.setText(ue6.M0(2131754115, null));
        }
        boolean z = this.J;
        j44 j44Var2 = this.c;
        if (z) {
            j44Var2.b();
        } else {
            j44Var2.c();
        }
        ub9 ub9Var = new ub9(context, null);
        this.e = ub9Var;
        ub9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        ub9 ub9Var2 = this.e;
        a86 a86Var = new a86(1, false);
        this.d = a86Var;
        ub9Var2.setLayoutManager(a86Var);
        this.e.x1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, vxe.c(-1.0f, -1));
        frameLayout.addView(this.c, vxe.c(-1.0f, -1));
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
        ub9 ub9Var;
        ds dsVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i == or7.Y0) {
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
                fs fsVar = this.b;
                if (fsVar != null) {
                    fsVar.p(this.y, arrayList2.size());
                }
            }
        } else if (i == or7.x0 && (ub9Var = this.e) != null) {
            int childCount = ub9Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof ds) && (stickersSet = (dsVar = (ds) childAt).getStickersSet()) != null) {
                    boolean D0 = nv6.d0(this.currentAccount).D0(stickersSet.set.id, true);
                    if (D0) {
                        this.a.l(stickersSet.set.id);
                        n09 n09Var = dsVar.f;
                        if (n09Var != null) {
                            n09Var.a(false, true);
                        }
                    }
                    dsVar.a(D0, true, false);
                }
            }
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
        j44 j44Var = this.c;
        int i = etb.h6;
        arrayList.add(new eub(j44Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.e, 0, new Class[]{zd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.e, 196608, new Class[]{ds.class}, new String[]{"addButton"}, (Drawable[]) null, (dub) null, etb.Hi));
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
        or7.f(this.currentAccount).b(this, or7.Y0);
        or7.f(this.currentAccount).b(this, or7.x0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        or7.f(this.currentAccount).n(this, or7.Y0);
        or7.f(this.currentAccount).n(this, or7.x0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        fs fsVar = this.b;
        if (fsVar != null) {
            fsVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            j44 j44Var = this.c;
            if (j44Var != null) {
                j44Var.setProgressBarColor(etb.w0(null, etb.h6, false));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        yf2 yf2Var = this.w;
        if (yf2Var != null) {
            yf2Var.run();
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

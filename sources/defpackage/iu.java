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
public final class iu extends e implements r28 {
    public int H;
    public int I;
    public int J;
    public int K;
    public final byte L;
    public boolean M;
    public final jv6 a;
    public hu b;
    public aa4 c;
    public bi6 d;
    public un9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public hj2 w;
    public int x;
    public int y;

    public iu(int i) {
        super(null);
        this.a = new jv6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.L = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.xi));
        hashSet.add(Integer.valueOf(d7c.Bi));
        hashSet.add(Integer.valueOf(d7c.Ai));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.X6));
        hashSet.add(Integer.valueOf(d7c.c6));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        v3b v3bVar = this.simpleActionBar;
        byte b = this.L;
        if (b == 0) {
            v3bVar.setTitle(uo6.M0(2131754081, null));
        } else if (b == 5) {
            v3bVar.setTitle(uo6.M0(2131754087, null));
        } else {
            v3bVar.setTitle(uo6.M0(2131754086, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 2));
        this.b = new hu(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        aa4 aa4Var = new aa4(context, null);
        this.c = aa4Var;
        if (b == 0) {
            aa4Var.setText(uo6.M0(2131754078, null));
        } else {
            aa4Var.setText(uo6.M0(2131754083, null));
        }
        boolean z = this.M;
        aa4 aa4Var2 = this.c;
        if (z) {
            aa4Var2.b();
        } else {
            aa4Var2.c();
        }
        un9 un9Var = new un9(context, null);
        this.e = un9Var;
        un9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        un9 un9Var2 = this.e;
        bi6 bi6Var = new bi6(1, false);
        this.d = bi6Var;
        un9Var2.setLayoutManager(bi6Var);
        this.e.z1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, eff.c(-1.0f, -1));
        frameLayout.addView(this.c, eff.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new t(this, (byte) 5));
        this.e.setOnScrollListener(new x(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        un9 un9Var;
        fu fuVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i == v28.a1) {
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
        } else if (i == v28.z0 && (un9Var = this.e) != null) {
            int childCount = un9Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof fu) && (stickersSet = (fuVar = (fu) childAt).getStickersSet()) != null) {
                    boolean E0 = i57.e0(this.currentAccount).E0(stickersSet.set.id, true);
                    if (E0) {
                        this.a.l(stickersSet.set.id);
                        mc9 mc9Var = fuVar.f;
                        if (mc9Var != null) {
                            mc9Var.a(false, true);
                        }
                    }
                    fuVar.a(E0, true, false);
                }
            }
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        aa4 aa4Var = this.c;
        int i = d7c.b6;
        arrayList.add(new h8c(aa4Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.e, 0, new Class[]{zn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.e, 196608, new Class[]{fu.class}, new String[]{"addButton"}, (Drawable[]) null, (g8c) null, d7c.zi));
        return arrayList;
    }

    public final void i0() {
        long j;
        boolean z;
        if (!this.M && !this.r) {
            this.M = true;
            aa4 aa4Var = this.c;
            if (aa4Var != null && !this.n) {
                aa4Var.b();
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
            aa4 aa4Var = this.c;
            if (aa4Var != null) {
                aa4Var.c();
            }
            k0();
            hu huVar = this.b;
            if (huVar != null) {
                huVar.f();
                return;
            }
            return;
        }
        this.w = new hj2(this, tL_messages_archivedStickers, (byte) 26);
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
        v28.f(this.currentAccount).b(this, v28.a1);
        v28.f(this.currentAccount).b(this, v28.z0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v28.f(this.currentAccount).n(this, v28.a1);
        v28.f(this.currentAccount).n(this, v28.z0);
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
            aa4 aa4Var = this.c;
            if (aa4Var != null) {
                aa4Var.setProgressBarColor(d7c.v0(null, d7c.b6, false));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        hj2 hj2Var = this.w;
        if (hj2Var != null) {
            hj2Var.run();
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

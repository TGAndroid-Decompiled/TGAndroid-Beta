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
public final class ht extends e implements r18 {
    public int H;
    public int I;
    public int J;
    public int K;
    public final byte L;
    public boolean M;
    public final cu6 a;
    public gt b;
    public v84 c;
    public ug6 d;
    public bn9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public fi2 w;
    public int x;
    public int y;

    public ht(int i) {
        super(null);
        this.a = new cu6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.L = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.xi));
        hashSet.add(Integer.valueOf(j6c.Bi));
        hashSet.add(Integer.valueOf(j6c.Ai));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        z2b z2bVar = this.simpleActionBar;
        byte b = this.L;
        if (b == 0) {
            z2bVar.setTitle(on6.M0(2131754113, null));
        } else if (b == 5) {
            z2bVar.setTitle(on6.M0(2131754119, null));
        } else {
            z2bVar.setTitle(on6.M0(2131754118, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 2));
        this.b = new gt(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        v84 v84Var = new v84(context, null);
        this.c = v84Var;
        if (b == 0) {
            v84Var.setText(on6.M0(2131754110, null));
        } else {
            v84Var.setText(on6.M0(2131754115, null));
        }
        boolean z = this.M;
        v84 v84Var2 = this.c;
        if (z) {
            v84Var2.b();
        } else {
            v84Var2.c();
        }
        bn9 bn9Var = new bn9(context, null);
        this.e = bn9Var;
        bn9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        bn9 bn9Var2 = this.e;
        ug6 ug6Var = new ug6(1, false);
        this.d = ug6Var;
        bn9Var2.setLayoutManager(ug6Var);
        this.e.y1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, zdf.c(-1.0f, -1));
        frameLayout.addView(this.c, zdf.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new t(this, (byte) 4));
        this.e.setOnScrollListener(new x(this, (byte) 2));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bn9 bn9Var;
        et etVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i == v18.a1) {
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
                gt gtVar = this.b;
                if (gtVar != null) {
                    gtVar.p(this.y, arrayList2.size());
                }
            }
        } else if (i == v18.z0 && (bn9Var = this.e) != null) {
            int childCount = bn9Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof et) && (stickersSet = (etVar = (et) childAt).getStickersSet()) != null) {
                    boolean D0 = l47.d0(this.currentAccount).D0(stickersSet.set.id, true);
                    if (D0) {
                        this.a.l(stickersSet.set.id);
                        ub9 ub9Var = etVar.f;
                        if (ub9Var != null) {
                            ub9Var.a(false, true);
                        }
                    }
                    etVar.a(D0, true, false);
                }
            }
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        v84 v84Var = this.c;
        int i = j6c.b6;
        arrayList.add(new o7c(v84Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.e, 0, new Class[]{tm6.class}, new String[]{"progressBar"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.e, 196608, new Class[]{et.class}, new String[]{"addButton"}, (Drawable[]) null, (n7c) null, j6c.zi));
        return arrayList;
    }

    public final void i0() {
        long j;
        boolean z;
        if (!this.M && !this.r) {
            this.M = true;
            v84 v84Var = this.c;
            if (v84Var != null && !this.n) {
                v84Var.b();
            }
            gt gtVar = this.b;
            if (gtVar != null) {
                gtVar.f();
            }
            TLRPC.TL_messages_getArchivedStickers tL_messages_getArchivedStickers = new TLRPC.TL_messages_getArchivedStickers();
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                j = 0;
            } else {
                j = ((TLRPC.StickerSetCovered) y40.g(1, arrayList)).set.id;
            }
            tL_messages_getArchivedStickers.offset_id = j;
            tL_messages_getArchivedStickers.limit = 15;
            boolean z2 = false;
            byte b = this.L;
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
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_getArchivedStickers, new uf(this, (byte) 1)), this.classGuid);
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
            v84 v84Var = this.c;
            if (v84Var != null) {
                v84Var.c();
            }
            k0();
            gt gtVar = this.b;
            if (gtVar != null) {
                gtVar.f();
                return;
            }
            return;
        }
        this.w = new fi2(this, tL_messages_archivedStickers, (byte) 25);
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
        v18.f(this.currentAccount).b(this, v18.a1);
        v18.f(this.currentAccount).b(this, v18.z0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        v18.f(this.currentAccount).n(this, v18.a1);
        v18.f(this.currentAccount).n(this, v18.z0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        gt gtVar = this.b;
        if (gtVar != null) {
            gtVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            v84 v84Var = this.c;
            if (v84Var != null) {
                v84Var.setProgressBarColor(j6c.v0(null, j6c.b6, false));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        fi2 fi2Var = this.w;
        if (fi2Var != null) {
            fi2Var.run();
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

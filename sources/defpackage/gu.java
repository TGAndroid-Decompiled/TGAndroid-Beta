package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gu extends e implements a38 {
    public int H;
    public int I;
    public int J;
    public int K;
    public final byte L;
    public boolean M;
    public final fv6 a;
    public fu b;
    public w94 c;
    public xh6 d;
    public oo9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public aj2 w;
    public int x;
    public int y;

    public gu(int i) {
        super(null);
        this.a = new fv6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.L = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.xi));
        hashSet.add(Integer.valueOf(ord.Bi));
        hashSet.add(Integer.valueOf(ord.Ai));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        n4b n4bVar = this.simpleActionBar;
        byte b = this.L;
        if (b == 0) {
            n4bVar.setTitle(qo6.M0(2131754081, null));
        } else if (b == 5) {
            n4bVar.setTitle(qo6.M0(2131754087, null));
        } else {
            n4bVar.setTitle(qo6.M0(2131754086, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 2));
        this.b = new fu(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        w94 w94Var = new w94(context, null);
        this.c = w94Var;
        if (b == 0) {
            w94Var.setText(qo6.M0(2131754078, null));
        } else {
            w94Var.setText(qo6.M0(2131754083, null));
        }
        boolean z = this.M;
        w94 w94Var2 = this.c;
        if (z) {
            w94Var2.b();
        } else {
            w94Var2.c();
        }
        oo9 oo9Var = new oo9(context, null);
        this.e = oo9Var;
        oo9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        oo9 oo9Var2 = this.e;
        xh6 xh6Var = new xh6(1, false);
        this.d = xh6Var;
        oo9Var2.setLayoutManager(xh6Var);
        this.e.z1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, tzg.c(-1.0f, -1));
        frameLayout.addView(this.c, tzg.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new t(this, (byte) 5));
        this.e.setOnScrollListener(new x(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oo9 oo9Var;
        du duVar;
        TLRPC.StickerSetCovered stickersSet;
        ArrayList arrayList;
        if (i == e38.a1) {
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
                l0();
                fu fuVar = this.b;
                if (fuVar != null) {
                    fuVar.p(this.y, arrayList2.size());
                }
            }
        } else if (i == e38.z0 && (oo9Var = this.e) != null) {
            int childCount = oo9Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof du) && (stickersSet = (duVar = (du) childAt).getStickersSet()) != null) {
                    boolean E0 = q57.e0(this.currentAccount).E0(stickersSet.set.id, true);
                    if (E0) {
                        this.a.l(stickersSet.set.id);
                        id9 id9Var = duVar.f;
                        if (id9Var != null) {
                            id9Var.a(false, true);
                        }
                    }
                    duVar.a(E0, true, false);
                }
            }
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        w94 w94Var = this.c;
        int i = ord.b6;
        arrayList.add(new ssd(w94Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.e, 0, new Class[]{vn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.e, 196608, new Class[]{du.class}, new String[]{"addButton"}, (Drawable[]) null, (rsd) null, ord.zi));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        long j;
        boolean z;
        if (!this.M && !this.r) {
            this.M = true;
            w94 w94Var = this.c;
            if (w94Var != null && !this.n) {
                w94Var.b();
            }
            fu fuVar = this.b;
            if (fuVar != null) {
                fuVar.f();
            }
            ?? tLMethod = new TLMethod();
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                j = 0;
            } else {
                j = ((TLRPC.StickerSetCovered) w50.g(1, arrayList)).set.id;
            }
            tLMethod.offset_id = j;
            tLMethod.limit = 15;
            boolean z2 = false;
            byte b = this.L;
            if (b == 1) {
                z = true;
            } else {
                z = false;
            }
            tLMethod.masks = z;
            if (b == 5) {
                z2 = true;
            }
            tLMethod.emojis = z2;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new sg(this, (byte) 1)), this.classGuid);
        }
    }

    public final void k0(vkc vkcVar) {
        boolean z;
        if (!this.s) {
            ArrayList<TLRPC.StickerSetCovered> arrayList = vkcVar.sets;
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
            w94 w94Var = this.c;
            if (w94Var != null) {
                w94Var.c();
            }
            l0();
            fu fuVar = this.b;
            if (fuVar != null) {
                fuVar.f();
                return;
            }
            return;
        }
        this.w = new aj2(this, vkcVar, (byte) 26);
    }

    public final void l0() {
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
        j0();
        l0();
        e38.f(this.currentAccount).b(this, e38.a1);
        e38.f(this.currentAccount).b(this, e38.z0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.a1);
        e38.f(this.currentAccount).n(this, e38.z0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        fu fuVar = this.b;
        if (fuVar != null) {
            fuVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            w94 w94Var = this.c;
            if (w94Var != null) {
                w94Var.setProgressBarColor(ord.v0(null, ord.b6, false));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        aj2 aj2Var = this.w;
        if (aj2Var != null) {
            aj2Var.run();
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

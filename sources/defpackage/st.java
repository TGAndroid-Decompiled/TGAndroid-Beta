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
import org.telegram.ui.ActionBar.e;
public final class st extends e implements uv7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public final byte L;
    public boolean M;
    public final xo6 a;
    public rt b;
    public g64 c;
    public tb6 d;
    public kf9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public og2 w;
    public int x;
    public int y;

    public st(int i) {
        super(null);
        this.a = new xo6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.L = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.xi));
        hashSet.add(Integer.valueOf(aje.Bi));
        hashSet.add(Integer.valueOf(aje.Ai));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.c6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        mta mtaVar = this.simpleActionBar;
        byte b = this.L;
        if (b == 0) {
            mtaVar.setTitle(ki6.M0(2131754081, null));
        } else if (b == 5) {
            mtaVar.setTitle(ki6.M0(2131754087, null));
        } else {
            mtaVar.setTitle(ki6.M0(2131754086, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 2));
        this.b = new rt(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g64 g64Var = new g64(context, null);
        this.c = g64Var;
        if (b == 0) {
            g64Var.setText(ki6.M0(2131754078, null));
        } else {
            g64Var.setText(ki6.M0(2131754083, null));
        }
        boolean z = this.M;
        g64 g64Var2 = this.c;
        if (z) {
            g64Var2.b();
        } else {
            g64Var2.c();
        }
        kf9 kf9Var = new kf9(context, null);
        this.e = kf9Var;
        kf9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        kf9 kf9Var2 = this.e;
        tb6 tb6Var = new tb6(1, false);
        this.d = tb6Var;
        kf9Var2.setLayoutManager(tb6Var);
        this.e.z1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, nqh.c(-1.0f, -1));
        frameLayout.addView(this.c, nqh.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new t(this, (byte) 5));
        this.e.setOnScrollListener(new x(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kf9 kf9Var;
        pt ptVar;
        rrc stickersSet;
        ArrayList arrayList;
        if (i == yv7.a1) {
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
                    } else if (((rrc) arrayList.get(i3)).set.id == ((rrc) arrayList2.get(size)).set.id) {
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
                rt rtVar = this.b;
                if (rtVar != null) {
                    rtVar.p(this.y, arrayList2.size());
                }
            }
        } else if (i == yv7.z0 && (kf9Var = this.e) != null) {
            int childCount = kf9Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof pt) && (stickersSet = (ptVar = (pt) childAt).getStickersSet()) != null) {
                    boolean E0 = sy6.e0(this.currentAccount).E0(stickersSet.set.id, true);
                    if (E0) {
                        this.a.l(stickersSet.set.id);
                        l49 l49Var = ptVar.f;
                        if (l49Var != null) {
                            l49Var.a(false, true);
                        }
                    }
                    ptVar.a(E0, true, false);
                }
            }
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        g64 g64Var = this.c;
        int i = aje.b6;
        arrayList.add(new eke(g64Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.e, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.e, 196608, new Class[]{pt.class}, new String[]{"addButton"}, (Drawable[]) null, (dke) null, aje.zi));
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
            g64 g64Var = this.c;
            if (g64Var != null && !this.n) {
                g64Var.b();
            }
            rt rtVar = this.b;
            if (rtVar != null) {
                rtVar.f();
            }
            ?? tLMethod = new TLMethod();
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                j = 0;
            } else {
                j = ((rrc) h50.g(1, arrayList)).set.id;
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
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new fg(this, (byte) 1)), this.classGuid);
        }
    }

    public final void k0(bad badVar) {
        boolean z;
        if (!this.s) {
            ArrayList<rrc> arrayList = badVar.sets;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                rrc rrcVar = arrayList.get(i2);
                i2++;
                rrc rrcVar2 = rrcVar;
                Long valueOf = Long.valueOf(rrcVar2.set.id);
                HashSet hashSet = this.f;
                if (!hashSet.contains(valueOf)) {
                    hashSet.add(Long.valueOf(rrcVar2.set.id));
                    this.h.add(rrcVar2);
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
            g64 g64Var = this.c;
            if (g64Var != null) {
                g64Var.c();
            }
            l0();
            rt rtVar = this.b;
            if (rtVar != null) {
                rtVar.f();
                return;
            }
            return;
        }
        this.w = new og2(this, badVar, (byte) 26);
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
        yv7.f(this.currentAccount).b(this, yv7.a1);
        yv7.f(this.currentAccount).b(this, yv7.z0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.a1);
        yv7.f(this.currentAccount).n(this, yv7.z0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        rt rtVar = this.b;
        if (rtVar != null) {
            rtVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            g64 g64Var = this.c;
            if (g64Var != null) {
                g64Var.setProgressBarColor(aje.v0(null, aje.b6, false));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        og2 og2Var = this.w;
        if (og2Var != null) {
            og2Var.run();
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

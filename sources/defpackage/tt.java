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
public final class tt extends e implements ss7 {
    public int H;
    public int I;
    public int J;
    public int K;
    public final byte L;
    public boolean M;
    public final bm6 a;
    public st b;
    public j44 c;
    public l86 d;
    public rb9 e;
    public final HashSet f;
    public final ArrayList h;
    public boolean n;
    public boolean r;
    public boolean s;
    public cf2 w;
    public int x;
    public int y;

    public tt(int i) {
        super(null);
        this.a = new bm6();
        this.f = new HashSet();
        this.h = new ArrayList();
        this.L = i;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.xi));
        hashSet.add(Integer.valueOf(ave.Bi));
        hashSet.add(Integer.valueOf(ave.Ai));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        poa poaVar = this.simpleActionBar;
        byte b = this.L;
        if (b == 0) {
            poaVar.setTitle(rf6.M0(2131754081, null));
        } else if (b == 5) {
            poaVar.setTitle(rf6.M0(2131754087, null));
        } else {
            poaVar.setTitle(rf6.M0(2131754086, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 2));
        this.b = new st((byte) 0, context, this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        j44 j44Var = new j44(context, null);
        this.c = j44Var;
        if (b == 0) {
            j44Var.setText(rf6.M0(2131754078, null));
        } else {
            j44Var.setText(rf6.M0(2131754083, null));
        }
        boolean z = this.M;
        j44 j44Var2 = this.c;
        if (z) {
            j44Var2.b();
        } else {
            j44Var2.c();
        }
        rb9 rb9Var = new rb9(context, null);
        this.e = rb9Var;
        rb9Var.setFocusable(true);
        this.e.setEmptyView(this.c);
        rb9 rb9Var2 = this.e;
        l86 l86Var = new l86(1, false);
        this.d = l86Var;
        rb9Var2.setLayoutManager(l86Var);
        this.e.z1();
        this.e.setSectionsDrawBackground(true);
        frameLayout.addView(this.e, g2i.c(-1.0f, -1));
        frameLayout.addView(this.c, g2i.c(-1.0f, -1));
        this.e.setAdapter(this.b);
        this.e.setOnItemClickListener(new t(this, (byte) 5));
        this.e.setOnScrollListener(new x(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rb9 rb9Var;
        rt rtVar;
        szc stickersSet;
        ArrayList arrayList;
        if (i == ws7.a1) {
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
                    } else if (((szc) arrayList.get(i3)).set.id == ((szc) arrayList2.get(size)).set.id) {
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
                st stVar = this.b;
                if (stVar != null) {
                    stVar.p(this.y, arrayList2.size());
                }
            }
        } else if (i == ws7.z0 && (rb9Var = this.e) != null) {
            int childCount = rb9Var.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof rt) && (stickersSet = (rtVar = (rt) childAt).getStickersSet()) != null) {
                    boolean E0 = cw6.e0(this.currentAccount).E0(stickersSet.set.id, true);
                    if (E0) {
                        this.a.l(stickersSet.set.id);
                        w09 w09Var = rtVar.f;
                        if (w09Var != null) {
                            w09Var.a(false, true);
                        }
                    }
                    rtVar.a(E0, true, false);
                }
            }
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.e;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.c, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        j44 j44Var = this.c;
        int i = ave.b6;
        arrayList.add(new dwe(j44Var, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.e, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.e, 196608, new Class[]{rt.class}, new String[]{"addButton"}, (Drawable[]) null, (cwe) null, ave.zi));
        return arrayList;
    }

    public final void i0() {
        long j;
        boolean z;
        if (!this.M && !this.r) {
            this.M = true;
            j44 j44Var = this.c;
            if (j44Var != null && !this.n) {
                j44Var.b();
            }
            st stVar = this.b;
            if (stVar != null) {
                stVar.f();
            }
            ?? tLMethod = new TLMethod();
            ArrayList arrayList = this.h;
            if (arrayList.isEmpty()) {
                j = 0;
            } else {
                j = ((szc) c50.g(1, arrayList)).set.id;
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
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new hg(this, (byte) 1)), this.classGuid);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(bld bldVar) {
        boolean z;
        if (!this.s) {
            ArrayList<szc> arrayList = bldVar.sets;
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                szc szcVar = arrayList.get(i2);
                i2++;
                szc szcVar2 = szcVar;
                Long valueOf = Long.valueOf(szcVar2.set.id);
                HashSet hashSet = this.f;
                if (!hashSet.contains(valueOf)) {
                    hashSet.add(Long.valueOf(szcVar2.set.id));
                    this.h.add(szcVar2);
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
            j44 j44Var = this.c;
            if (j44Var != null) {
                j44Var.c();
            }
            k0();
            st stVar = this.b;
            if (stVar != null) {
                stVar.f();
                return;
            }
            return;
        }
        this.w = new cf2(this, bldVar, (byte) 26);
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
        ws7.f(this.currentAccount).b(this, ws7.a1);
        ws7.f(this.currentAccount).b(this, ws7.z0);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ws7.f(this.currentAccount).n(this, ws7.a1);
        ws7.f(this.currentAccount).n(this, ws7.z0);
    }

    @Override
    public final void onResume() {
        super.onResume();
        st stVar = this.b;
        if (stVar != null) {
            stVar.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            j44 j44Var = this.c;
            if (j44Var != null) {
                j44Var.setProgressBarColor(ave.v0(null, ave.b6, false));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.s = false;
        cf2 cf2Var = this.w;
        if (cf2Var != null) {
            cf2Var.run();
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

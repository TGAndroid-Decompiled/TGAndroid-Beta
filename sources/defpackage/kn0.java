package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class kn0 extends lmc {
    public gb f;
    public final xt h;
    public final ut n;
    public kxa r;
    public kxa s;
    public String w;
    public final gb e = new gb(null, this.currentAccount, new vz(this, (byte) 16));
    public final HashSet x = new HashSet();
    public final HashSet y = new HashSet();

    public kn0(xt xtVar, ut utVar) {
        this.h = xtVar;
        this.n = utVar;
    }

    public static boolean k0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !nu9.t(" ", lowerCase2, lowerCase) && !nu9.t(".", lowerCase2, lowerCase)) {
            String M3 = bm.M3(lowerCase);
            String M32 = bm.M3(lowerCase2);
            if (!M3.startsWith(M32) && !M3.contains(" ".concat(M32)) && !M3.contains(".".concat(M32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        CharSequence charSequence;
        TLRPC.WebPage webPage;
        String str;
        String str2;
        TLRPC.MessageMedia messageMedia;
        HashSet hashSet = this.y;
        hashSet.clear();
        boolean isEmpty = TextUtils.isEmpty(this.w);
        gb gbVar = this.e;
        if (isEmpty) {
            ArrayList arrayList2 = gbVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                fc7 fc7Var = (fc7) obj;
                String a = ib.a(fc7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = eb.b;
                    ykc M = ykc.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = fc7Var;
                    M.N(i0(fc7Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!gbVar.f) {
                arrayList.add(ykc.q(arrayList.size(), 32));
                arrayList.add(ykc.q(arrayList.size(), 32));
                arrayList.add(ykc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = gbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                fc7 fc7Var2 = (fc7) obj2;
                String a2 = ib.a(fc7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String L0 = bm.L0(a2, true);
                    icd b = eb4.c().b(L0);
                    TLRPC.Message message = fc7Var2.k;
                    if (message != null && (messageMedia = message.media) != null) {
                        webPage = messageMedia.webpage;
                    } else {
                        webPage = null;
                    }
                    if (webPage != null && !TextUtils.isEmpty(webPage.site_name)) {
                        str = webPage.site_name;
                    } else if (b != null && !TextUtils.isEmpty(b.d)) {
                        str = b.d;
                    } else {
                        str = null;
                    }
                    if (webPage != null && !TextUtils.isEmpty(webPage.title)) {
                        str2 = webPage.title;
                    } else {
                        str2 = null;
                    }
                    if (k0(L0, this.w) || k0(str, this.w) || k0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = eb.b;
                        ykc M2 = ykc.M(eb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = fc7Var2;
                        M2.n = str3;
                        M2.N(i0(fc7Var2));
                        arrayList.add(M2);
                    }
                }
            }
            ArrayList arrayList4 = this.f.a;
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                fc7 fc7Var3 = (fc7) obj3;
                String a3 = ib.a(fc7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = eb.b;
                    ykc M3 = ykc.M(eb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = fc7Var3;
                    M3.n = str4;
                    M3.N(i0(fc7Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(ykc.q(arrayList.size(), 32));
                arrayList.add(ykc.q(arrayList.size(), 32));
                arrayList.add(ykc.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(ykc.E(charSequence));
        }
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        if (ykcVar.J(eb.class)) {
            if (this.simpleActionBar.L()) {
                g0(ykcVar, view);
                return;
            }
            finishFragment();
            this.n.a(ib.a((fc7) ykcVar.I));
        }
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        if (ykcVar.J(eb.class)) {
            g0(ykcVar, view);
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        r1c.h(p0c.U6, getResourceProvider(), createView);
        this.a.z1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 8));
        jxa A = this.simpleActionBar.A();
        this.s = A.b(2131296500, 2131232238, null, null, bm.M(54.0f), wi6.M0(2131754873, null));
        A.c(2131296496, 2131232122, bm.M(54.0f), wi6.M0(2131751554, null));
        jxa D = this.simpleActionBar.D();
        getResourceProvider();
        kxa a = D.a(0, 2131232516);
        a.N();
        a.E0 = new jn0(this);
        this.r = a;
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        this.r.setContentDescription(wi6.M0(2131745426, null));
        this.a.l(new y(this, (byte) 6));
        teb tebVar = new teb(context, null, 1, null);
        tebVar.d.setText(wi6.M0(2131742293, null));
        tebVar.e.setVisibility(8);
        tebVar.e(false, false);
        tebVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(tebVar, n6f.c(-1.0f, -1));
        this.a.setEmptyView(tebVar);
        return this.fragmentView;
    }

    public final void f0() {
        this.simpleActionBar.K();
        this.x.clear();
        bm.e0(this.a, new hn0((byte) 0));
    }

    public final void g0(ykc ykcVar, View view) {
        fb fbVar = (fb) view;
        fc7 fc7Var = (fc7) ykcVar.I;
        boolean i0 = i0(fc7Var);
        HashSet hashSet = this.x;
        boolean z = false;
        if (i0) {
            if (fc7Var != null) {
                hashSet.remove(Integer.valueOf(fc7Var.i1()));
            }
            fbVar.setChecked(false);
        } else {
            if (fc7Var != null) {
                hashSet.add(Integer.valueOf(fc7Var.i1()));
            }
            fbVar.setChecked(true);
        }
        this.simpleActionBar.X(hashSet.size(), this.simpleActionBar.L());
        boolean isEmpty = hashSet.isEmpty();
        dxa dxaVar = this.simpleActionBar;
        if (isEmpty) {
            dxaVar.K();
        } else {
            dxaVar.e0();
        }
        kxa kxaVar = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        bm.T3(kxaVar, z, true);
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = znc.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        xt xtVar = this.h;
        if (xtVar != null) {
            xtVar.run();
        }
        bm.h3(new in0(e, intValue, (byte) 0), 80L);
    }

    public final boolean i0(fc7 fc7Var) {
        if (fc7Var != null) {
            if (this.x.contains(Integer.valueOf(fc7Var.i1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(HashSet hashSet) {
        pk7.u1(this.currentAccount).X(new ArrayList(hashSet), null, null, znc.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        gb gbVar = this.f;
        if (gbVar != null) {
            gbVar.b(new ArrayList(hashSet));
        }
        this.x.clear();
        this.simpleActionBar.K();
        this.a.g3.O(true);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar != null && dxaVar.L()) {
            if (z) {
                f0();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        this.e.a();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.e.c();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

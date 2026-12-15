package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class mn0 extends tjc {
    public gb f;
    public final xt h;
    public final ut n;
    public iva r;
    public iva s;
    public String w;
    public final gb e = new gb(null, this.currentAccount, new uz(this, (byte) 16));
    public final HashSet x = new HashSet();
    public final HashSet y = new HashSet();

    public mn0(xt xtVar, ut utVar) {
        this.h = xtVar;
        this.n = utVar;
    }

    public static boolean l0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !ps9.s(" ", lowerCase2, lowerCase) && !ps9.s(".", lowerCase2, lowerCase)) {
            String L3 = bm.L3(lowerCase);
            String L32 = bm.L3(lowerCase2);
            if (!L3.startsWith(L32) && !L3.contains(" ".concat(L32)) && !L3.contains(".".concat(L32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void a0(ArrayList arrayList, rjc rjcVar) {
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
                ab7 ab7Var = (ab7) obj;
                String a = ib.a(ab7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = eb.b;
                    gic M = gic.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = ab7Var;
                    M.N(j0(ab7Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!gbVar.f) {
                arrayList.add(gic.q(arrayList.size(), 32));
                arrayList.add(gic.q(arrayList.size(), 32));
                arrayList.add(gic.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = gbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                ab7 ab7Var2 = (ab7) obj2;
                String a2 = ib.a(ab7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = bm.K0(a2, true);
                    z8d b = gb4.c().b(K0);
                    TLRPC.Message message = ab7Var2.k;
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
                    if (l0(K0, this.w) || l0(str, this.w) || l0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = eb.b;
                        gic M2 = gic.M(eb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = ab7Var2;
                        M2.n = str3;
                        M2.N(j0(ab7Var2));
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
                ab7 ab7Var3 = (ab7) obj3;
                String a3 = ib.a(ab7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = eb.b;
                    gic M3 = gic.M(eb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = ab7Var3;
                    M3.n = str4;
                    M3.N(j0(ab7Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(gic.q(arrayList.size(), 32));
                arrayList.add(gic.q(arrayList.size(), 32));
                arrayList.add(gic.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(gic.E(charSequence));
        }
    }

    @Override
    public final CharSequence b0() {
        return hi6.M0(2131742396, null);
    }

    @Override
    public final void c0(gic gicVar, View view) {
        if (gicVar.J(eb.class)) {
            if (this.simpleActionBar.M()) {
                h0(gicVar, view);
                return;
            }
            finishFragment();
            this.n.a(ib.a((ab7) gicVar.I));
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        ezb.h(cyb.U6, getResourceProvider(), createView);
        this.a.y1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 8));
        hva A = this.simpleActionBar.A();
        this.s = A.b(2131296500, 2131232234, null, null, bm.M(54.0f), hi6.M0(2131754873, null));
        A.c(2131296496, 2131232118, bm.M(54.0f), hi6.M0(2131751557, null));
        hva D = this.simpleActionBar.D();
        getResourceProvider();
        iva a = D.a(0, 2131232512);
        a.N();
        a.E0 = new ln0(this);
        this.r = a;
        a.setSearchFieldHint(hi6.M0(2131745476, null));
        this.r.setContentDescription(hi6.M0(2131745476, null));
        this.a.k(new y(this, (byte) 6));
        wcb wcbVar = new wcb(context, null, 1, null);
        wcbVar.d.setText(hi6.M0(2131742376, null));
        wcbVar.e.setVisibility(8);
        wcbVar.e(false, false);
        wcbVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(wcbVar, h3f.c(-1.0f, -1));
        this.a.setEmptyView(wcbVar);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(gic gicVar, View view) {
        if (gicVar.J(eb.class)) {
            h0(gicVar, view);
            return true;
        }
        return false;
    }

    public final void g0() {
        this.simpleActionBar.L();
        this.x.clear();
        bm.e0(this.a, new jn0((byte) 0));
    }

    @Override
    public final dg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(gic gicVar, View view) {
        fb fbVar = (fb) view;
        ab7 ab7Var = (ab7) gicVar.I;
        boolean j0 = j0(ab7Var);
        HashSet hashSet = this.x;
        boolean z = false;
        if (j0) {
            if (ab7Var != null) {
                hashSet.remove(Integer.valueOf(ab7Var.f1()));
            }
            fbVar.setChecked(false);
        } else {
            if (ab7Var != null) {
                hashSet.add(Integer.valueOf(ab7Var.f1()));
            }
            fbVar.setChecked(true);
        }
        this.simpleActionBar.Y(hashSet.size(), this.simpleActionBar.M());
        boolean isEmpty = hashSet.isEmpty();
        bva bvaVar = this.simpleActionBar;
        if (isEmpty) {
            bvaVar.L();
        } else {
            bvaVar.f0();
        }
        iva ivaVar = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        bm.S3(ivaVar, z, true);
    }

    public final void i0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = dlc.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        xt xtVar = this.h;
        if (xtVar != null) {
            xtVar.run();
        }
        bm.g3(new kn0(e, intValue, (byte) 0), 80L);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(ab7 ab7Var) {
        if (ab7Var != null) {
            if (this.x.contains(Integer.valueOf(ab7Var.f1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void k0(HashSet hashSet) {
        lj7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, dlc.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        gb gbVar = this.f;
        if (gbVar != null) {
            gbVar.b(new ArrayList(hashSet));
        }
        this.x.clear();
        this.simpleActionBar.L();
        this.a.h3.O(true);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        bva bvaVar = this.simpleActionBar;
        if (bvaVar != null && bvaVar.M()) {
            if (z) {
                g0();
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

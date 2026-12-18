package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class do0 extends msc {
    public gb f;
    public final zt h;
    public final wt n;
    public g3b r;
    public g3b s;
    public String w;
    public final gb e = new gb(null, this.currentAccount, new a00(this, (byte) 15));
    public final HashSet x = new HashSet();
    public final HashSet y = new HashSet();

    public do0(zt ztVar, wt wtVar) {
        this.h = ztVar;
        this.n = wtVar;
    }

    public static boolean r0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !le9.t(" ", lowerCase2, lowerCase) && !le9.t(".", lowerCase2, lowerCase)) {
            String L3 = cm.L3(lowerCase);
            String L32 = cm.L3(lowerCase2);
            if (!L3.startsWith(L32) && !L3.contains(" ".concat(L32)) && !L3.contains(".".concat(L32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        m7c.h(j6c.U6, getResourceProvider(), createView);
        this.a.y1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 8));
        f3b z = this.simpleActionBar.z();
        this.s = z.b(2131296500, 2131232238, null, null, cm.M(54.0f), on6.M0(2131754873, null));
        z.c(2131296496, 2131232122, cm.M(54.0f), on6.M0(2131751557, null));
        f3b C = this.simpleActionBar.C();
        getResourceProvider();
        g3b a = C.a(0, 2131232516);
        a.N();
        a.H0 = new co0(this);
        this.r = a;
        a.setSearchFieldHint(on6.M0(2131745440, null));
        this.r.setContentDescription(on6.M0(2131745440, null));
        this.a.l(new x(this, (byte) 6));
        rkb rkbVar = new rkb(context, null, 1, null);
        rkbVar.d.setText(on6.M0(2131742338, null));
        rkbVar.e.setVisibility(8);
        rkbVar.e(false, false);
        rkbVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(rkbVar, zdf.c(-1.0f, -1));
        this.a.setEmptyView(rkbVar);
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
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
                ug7 ug7Var = (ug7) obj;
                String a = ib.a(ug7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = eb.b;
                    zqc M = zqc.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = ug7Var;
                    M.N(p0(ug7Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!gbVar.f) {
                arrayList.add(zqc.q(arrayList.size(), 32));
                arrayList.add(zqc.q(arrayList.size(), 32));
                arrayList.add(zqc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = gbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                ug7 ug7Var2 = (ug7) obj2;
                String a2 = ib.a(ug7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = cm.K0(a2, true);
                    kjd b = ue4.c().b(K0);
                    TLRPC.Message message = ug7Var2.k;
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
                    if (r0(K0, this.w) || r0(str, this.w) || r0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = eb.b;
                        zqc M2 = zqc.M(eb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = ug7Var2;
                        M2.n = str3;
                        M2.N(p0(ug7Var2));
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
                ug7 ug7Var3 = (ug7) obj3;
                String a3 = ib.a(ug7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = eb.b;
                    zqc M3 = zqc.M(eb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = ug7Var3;
                    M3.n = str4;
                    M3.N(p0(ug7Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(zqc.q(arrayList.size(), 32));
                arrayList.add(zqc.q(arrayList.size(), 32));
                arrayList.add(zqc.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(zqc.E(charSequence));
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131742358, null);
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
        if (zqcVar.J(eb.class)) {
            if (this.simpleActionBar.K()) {
                n0(zqcVar, view);
                return;
            }
            finishFragment();
            this.n.a(ib.a((ug7) zqcVar.I));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        if (zqcVar.J(eb.class)) {
            n0(zqcVar, view);
            return true;
        }
        return false;
    }

    public final void m0() {
        this.simpleActionBar.J();
        this.x.clear();
        cm.e0(this.a, new ao0((byte) 0));
    }

    public final void n0(zqc zqcVar, View view) {
        fb fbVar = (fb) view;
        ug7 ug7Var = (ug7) zqcVar.I;
        boolean p0 = p0(ug7Var);
        HashSet hashSet = this.x;
        boolean z = false;
        if (p0) {
            if (ug7Var != null) {
                hashSet.remove(Integer.valueOf(ug7Var.f1()));
            }
            fbVar.setChecked(false);
        } else {
            if (ug7Var != null) {
                hashSet.add(Integer.valueOf(ug7Var.f1()));
            }
            fbVar.setChecked(true);
        }
        this.simpleActionBar.X(hashSet.size(), this.simpleActionBar.K());
        boolean isEmpty = hashSet.isEmpty();
        z2b z2bVar = this.simpleActionBar;
        if (isEmpty) {
            z2bVar.J();
        } else {
            z2bVar.e0();
        }
        g3b g3bVar = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        cm.S3(g3bVar, z, true);
    }

    public final void o0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = ztc.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        zt ztVar = this.h;
        if (ztVar != null) {
            ztVar.run();
        }
        cm.g3(new bo0(e, intValue, (byte) 0), 80L);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null && z2bVar.K()) {
            if (z) {
                m0();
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

    public final boolean p0(ug7 ug7Var) {
        if (ug7Var != null) {
            if (this.x.contains(Integer.valueOf(ug7Var.f1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q0(HashSet hashSet) {
        ep7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, ztc.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        gb gbVar = this.f;
        if (gbVar != null) {
            gbVar.b(new ArrayList(hashSet));
        }
        this.x.clear();
        this.simpleActionBar.J();
        this.a.k3.O(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

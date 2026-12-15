package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class mn0 extends mjc {
    public gb f;
    public final xt h;
    public final ut n;
    public fva r;
    public fva s;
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
        if (!lowerCase.startsWith(lowerCase2) && !ms9.s(" ", lowerCase2, lowerCase) && !ms9.s(".", lowerCase2, lowerCase)) {
            String L3 = bm.L3(lowerCase);
            String L32 = bm.L3(lowerCase2);
            if (!L3.startsWith(L32) && !L3.contains(" ".concat(L32)) && !L3.contains(".".concat(L32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void a0(ArrayList arrayList, kjc kjcVar) {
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
                xa7 xa7Var = (xa7) obj;
                String a = ib.a(xa7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = eb.b;
                    zhc M = zhc.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = xa7Var;
                    M.N(j0(xa7Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!gbVar.f) {
                arrayList.add(zhc.q(arrayList.size(), 32));
                arrayList.add(zhc.q(arrayList.size(), 32));
                arrayList.add(zhc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = gbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                xa7 xa7Var2 = (xa7) obj2;
                String a2 = ib.a(xa7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = bm.K0(a2, true);
                    q8d b = eb4.c().b(K0);
                    TLRPC.Message message = xa7Var2.k;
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
                        zhc M2 = zhc.M(eb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = xa7Var2;
                        M2.n = str3;
                        M2.N(j0(xa7Var2));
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
                xa7 xa7Var3 = (xa7) obj3;
                String a3 = ib.a(xa7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = eb.b;
                    zhc M3 = zhc.M(eb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = xa7Var3;
                    M3.n = str4;
                    M3.N(j0(xa7Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(zhc.q(arrayList.size(), 32));
                arrayList.add(zhc.q(arrayList.size(), 32));
                arrayList.add(zhc.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(zhc.E(charSequence));
        }
    }

    @Override
    public final CharSequence b0() {
        return fi6.M0(2131742396, null);
    }

    @Override
    public final void c0(zhc zhcVar, View view) {
        if (zhcVar.J(eb.class)) {
            if (this.simpleActionBar.M()) {
                h0(zhcVar, view);
                return;
            }
            finishFragment();
            this.n.a(ib.a((xa7) zhcVar.I));
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        xyb.h(vxb.U6, getResourceProvider(), createView);
        this.a.y1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 8));
        eva A = this.simpleActionBar.A();
        this.s = A.b(2131296500, 2131232234, null, null, bm.M(54.0f), fi6.M0(2131754873, null));
        A.c(2131296496, 2131232118, bm.M(54.0f), fi6.M0(2131751557, null));
        eva D = this.simpleActionBar.D();
        getResourceProvider();
        fva a = D.a(0, 2131232512);
        a.N();
        a.E0 = new ln0(this);
        this.r = a;
        a.setSearchFieldHint(fi6.M0(2131745476, null));
        this.r.setContentDescription(fi6.M0(2131745476, null));
        this.a.k(new y(this, (byte) 6));
        tcb tcbVar = new tcb(context, null, 1, null);
        tcbVar.d.setText(fi6.M0(2131742376, null));
        tcbVar.e.setVisibility(8);
        tcbVar.e(false, false);
        tcbVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(tcbVar, x2f.c(-1.0f, -1));
        this.a.setEmptyView(tcbVar);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(zhc zhcVar, View view) {
        if (zhcVar.J(eb.class)) {
            h0(zhcVar, view);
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
    public final ag9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(zhc zhcVar, View view) {
        fb fbVar = (fb) view;
        xa7 xa7Var = (xa7) zhcVar.I;
        boolean j0 = j0(xa7Var);
        HashSet hashSet = this.x;
        boolean z = false;
        if (j0) {
            if (xa7Var != null) {
                hashSet.remove(Integer.valueOf(xa7Var.f1()));
            }
            fbVar.setChecked(false);
        } else {
            if (xa7Var != null) {
                hashSet.add(Integer.valueOf(xa7Var.f1()));
            }
            fbVar.setChecked(true);
        }
        this.simpleActionBar.Y(hashSet.size(), this.simpleActionBar.M());
        boolean isEmpty = hashSet.isEmpty();
        yua yuaVar = this.simpleActionBar;
        if (isEmpty) {
            yuaVar.L();
        } else {
            yuaVar.f0();
        }
        fva fvaVar = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        bm.S3(fvaVar, z, true);
    }

    public final void i0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = wkc.h(this.currentAccount).e();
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

    public final boolean j0(xa7 xa7Var) {
        if (xa7Var != null) {
            if (this.x.contains(Integer.valueOf(xa7Var.f1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void k0(HashSet hashSet) {
        ij7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, wkc.h(this.currentAccount).e(), 0, true, 0);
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
        yua yuaVar = this.simpleActionBar;
        if (yuaVar != null && yuaVar.M()) {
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

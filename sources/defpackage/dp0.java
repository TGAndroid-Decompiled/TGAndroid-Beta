package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class dp0 extends uuc {
    public gb f;
    public final zu h;
    public final wu n;
    public c5b r;
    public c5b s;
    public String w;
    public final gb e = new gb(null, this.currentAccount, new h00(this, (byte) 17));
    public final HashSet x = new HashSet();
    public final HashSet y = new HashSet();

    public dp0(zu zuVar, wu wuVar) {
        this.h = zuVar;
        this.n = wuVar;
    }

    public static boolean r0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !dg9.t(" ", lowerCase2, lowerCase) && !dg9.t(".", lowerCase2, lowerCase)) {
            String M3 = cn.M3(lowerCase);
            String M32 = cn.M3(lowerCase2);
            if (!M3.startsWith(M32) && !M3.contains(" ".concat(M32)) && !M3.contains(".".concat(M32))) {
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
        n9c.h(l8c.U6, getResourceProvider(), createView);
        this.a.z1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 8));
        b5b B = this.simpleActionBar.B();
        this.s = B.b(2131296500, 2131232239, null, null, cn.M(54.0f), xo6.M0(2131754873, null));
        B.c(2131296496, 2131232123, cn.M(54.0f), xo6.M0(2131751521, null));
        b5b E = this.simpleActionBar.E();
        getResourceProvider();
        c5b a = E.a(0, 2131232517);
        a.N();
        a.H0 = new cp0(this);
        this.r = a;
        a.setSearchFieldHint(xo6.M0(2131745395, null));
        this.r.setContentDescription(xo6.M0(2131745395, null));
        this.a.l(new x(this, (byte) 7));
        omb ombVar = new omb(context, null, 1, null);
        ombVar.d.setText(xo6.M0(2131742262, null));
        ombVar.e.setVisibility(8);
        ombVar.e(false, false);
        ombVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(ombVar, mgf.c(-1.0f, -1));
        this.a.setEmptyView(ombVar);
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, suc sucVar) {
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
                fi7 fi7Var = (fi7) obj;
                String a = ib.a(fi7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = eb.b;
                    htc M = htc.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = fi7Var;
                    M.N(p0(fi7Var));
                    arrayList.add(M);
                }
            }
            charSequence = null;
            if (!gbVar.f) {
                arrayList.add(htc.q(arrayList.size(), 32));
                arrayList.add(htc.q(arrayList.size(), 32));
                arrayList.add(htc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = gbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                fi7 fi7Var2 = (fi7) obj2;
                String a2 = ib.a(fi7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String L0 = cn.L0(a2, true);
                    zld b = yf4.c().b(L0);
                    TLRPC.Message message = fi7Var2.k;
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
                    if (r0(L0, this.w) || r0(str, this.w) || r0(str2, this.w)) {
                        String str3 = this.w;
                        int i4 = eb.b;
                        htc M2 = htc.M(eb.class);
                        M2.A = 3;
                        M2.r = false;
                        M2.I = fi7Var2;
                        M2.n = str3;
                        M2.N(p0(fi7Var2));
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
                fi7 fi7Var3 = (fi7) obj3;
                String a3 = ib.a(fi7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = eb.b;
                    htc M3 = htc.M(eb.class);
                    M3.A = 3;
                    M3.r = false;
                    M3.I = fi7Var3;
                    M3.n = str4;
                    M3.N(p0(fi7Var3));
                    arrayList.add(M3);
                }
            }
            if (!this.f.f) {
                arrayList.add(htc.q(arrayList.size(), 32));
                arrayList.add(htc.q(arrayList.size(), 32));
                arrayList.add(htc.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(htc.E(charSequence));
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void i0(htc htcVar, View view) {
        if (htcVar.J(eb.class)) {
            if (this.simpleActionBar.M()) {
                n0(htcVar, view);
                return;
            }
            finishFragment();
            this.n.a(ib.a((fi7) htcVar.I));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(htc htcVar, View view) {
        if (htcVar.J(eb.class)) {
            n0(htcVar, view);
            return true;
        }
        return false;
    }

    public final void m0() {
        this.simpleActionBar.L();
        this.x.clear();
        cn.e0(this.a, new ap0((byte) 0));
    }

    public final void n0(htc htcVar, View view) {
        fb fbVar = (fb) view;
        fi7 fi7Var = (fi7) htcVar.I;
        boolean p0 = p0(fi7Var);
        HashSet hashSet = this.x;
        boolean z = false;
        if (p0) {
            if (fi7Var != null) {
                hashSet.remove(Integer.valueOf(fi7Var.i1()));
            }
            fbVar.setChecked(false);
        } else {
            if (fi7Var != null) {
                hashSet.add(Integer.valueOf(fi7Var.i1()));
            }
            fbVar.setChecked(true);
        }
        this.simpleActionBar.Y(hashSet.size(), this.simpleActionBar.M());
        boolean isEmpty = hashSet.isEmpty();
        v4b v4bVar = this.simpleActionBar;
        if (isEmpty) {
            v4bVar.L();
        } else {
            v4bVar.f0();
        }
        c5b c5bVar = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        cn.T3(c5bVar, z, true);
    }

    public final void o0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = hwc.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        zu zuVar = this.h;
        if (zuVar != null) {
            zuVar.run();
        }
        cn.h3(new bp0(e, intValue, (byte) 0), 80L);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar != null && v4bVar.M()) {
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

    public final boolean p0(fi7 fi7Var) {
        if (fi7Var != null) {
            if (this.x.contains(Integer.valueOf(fi7Var.i1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void q0(HashSet hashSet) {
        pq7.v1(this.currentAccount).X(new ArrayList(hashSet), null, null, hwc.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        gb gbVar = this.f;
        if (gbVar != null) {
            gbVar.b(new ArrayList(hashSet));
        }
        this.x.clear();
        this.simpleActionBar.L();
        this.a.j3.O(true);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}

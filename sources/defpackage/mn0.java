package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class mn0 extends thc {
    public fb f;
    public final wt h;
    public final tt n;
    public xta r;
    public xta s;
    public String w;
    public final fb e = new fb(null, this.currentAccount, new tz(this, (byte) 16));
    public final HashSet x = new HashSet();
    public final HashSet y = new HashSet();

    public mn0(wt wtVar, tt ttVar) {
        this.h = wtVar;
        this.n = ttVar;
    }

    public static boolean l0(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        String lowerCase2 = str2.toLowerCase();
        if (!lowerCase.startsWith(lowerCase2) && !gp9.t(" ", lowerCase2, lowerCase) && !gp9.t(".", lowerCase2, lowerCase)) {
            String L3 = am.L3(lowerCase);
            String L32 = am.L3(lowerCase2);
            if (!L3.startsWith(L32) && !L3.contains(" ".concat(L32)) && !L3.contains(".".concat(L32))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void a0(ArrayList arrayList, rhc rhcVar) {
        CharSequence charSequence;
        TLRPC.WebPage webPage;
        String str;
        String str2;
        TLRPC.MessageMedia messageMedia;
        HashSet hashSet = this.y;
        hashSet.clear();
        boolean isEmpty = TextUtils.isEmpty(this.w);
        fb fbVar = this.e;
        if (isEmpty) {
            ArrayList arrayList2 = fbVar.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                ca7 ca7Var = (ca7) obj;
                String a = hb.a(ca7Var);
                if (!TextUtils.isEmpty(a) && !a.startsWith("#") && !a.startsWith("$") && !a.startsWith("@")) {
                    hashSet.add(a);
                    int i2 = db.b;
                    ggc L = ggc.L(db.class);
                    L.A = 3;
                    L.r = false;
                    L.I = ca7Var;
                    L.M(j0(ca7Var));
                    arrayList.add(L);
                }
            }
            charSequence = null;
            if (!fbVar.f) {
                arrayList.add(ggc.q(arrayList.size(), 32));
                arrayList.add(ggc.q(arrayList.size(), 32));
                arrayList.add(ggc.q(arrayList.size(), 32));
            }
        } else {
            charSequence = null;
            ArrayList arrayList3 = fbVar.a;
            int size2 = arrayList3.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                ca7 ca7Var2 = (ca7) obj2;
                String a2 = hb.a(ca7Var2);
                if (!TextUtils.isEmpty(a2) && !a2.startsWith("#") && !a2.startsWith("$") && !a2.startsWith("@")) {
                    hashSet.add(a2);
                    String K0 = am.K0(a2, true);
                    v6d b = qa4.c().b(K0);
                    TLRPC.Message message = ca7Var2.k;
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
                        int i4 = db.b;
                        ggc L2 = ggc.L(db.class);
                        L2.A = 3;
                        L2.r = false;
                        L2.I = ca7Var2;
                        L2.n = str3;
                        L2.M(j0(ca7Var2));
                        arrayList.add(L2);
                    }
                }
            }
            ArrayList arrayList4 = this.f.a;
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                ca7 ca7Var3 = (ca7) obj3;
                String a3 = hb.a(ca7Var3);
                if (!TextUtils.isEmpty(a3) && !a3.startsWith("#") && !a3.startsWith("$") && !a3.startsWith("@")) {
                    hashSet.add(a3);
                    String str4 = this.w;
                    int i6 = db.b;
                    ggc L3 = ggc.L(db.class);
                    L3.A = 3;
                    L3.r = false;
                    L3.I = ca7Var3;
                    L3.n = str4;
                    L3.M(j0(ca7Var3));
                    arrayList.add(L3);
                }
            }
            if (!this.f.f) {
                arrayList.add(ggc.q(arrayList.size(), 32));
                arrayList.add(ggc.q(arrayList.size(), 32));
                arrayList.add(ggc.q(arrayList.size(), 32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(ggc.D(charSequence));
        }
    }

    @Override
    public final void c0(ggc ggcVar, View view) {
        if (ggcVar.I(db.class)) {
            if (this.simpleActionBar.M()) {
                h0(ggcVar, view);
                return;
            }
            finishFragment();
            this.n.a(hb.a((ca7) ggcVar.I));
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        hxb.h(jwb.a7, getResourceProvider(), createView);
        this.a.y1();
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 8));
        wta A = this.simpleActionBar.A();
        this.s = A.b(2131296500, 2131232234, null, null, am.M(54.0f), jh6.M0(2131754873, null));
        A.c(2131296496, 2131232118, am.M(54.0f), jh6.M0(2131751557, null));
        wta D = this.simpleActionBar.D();
        getResourceProvider();
        xta a = D.a(0, 2131232512);
        a.N();
        a.E0 = new ln0(this);
        this.r = a;
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        this.r.setContentDescription(jh6.M0(2131745492, null));
        this.a.j(new y(this, (byte) 6));
        gbb gbbVar = new gbb(context, null, 1, null);
        gbbVar.d.setText(jh6.M0(2131742396, null));
        gbbVar.e.setVisibility(8);
        gbbVar.e(false, false);
        gbbVar.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(gbbVar, b1f.c(-1.0f, -1));
        this.a.setEmptyView(gbbVar);
        return this.fragmentView;
    }

    @Override
    public final boolean d0(ggc ggcVar, View view) {
        if (ggcVar.I(db.class)) {
            h0(ggcVar, view);
            return true;
        }
        return false;
    }

    public final void g0() {
        this.simpleActionBar.L();
        this.x.clear();
        am.e0(this.a, new jn0((byte) 0));
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(ggc ggcVar, View view) {
        eb ebVar = (eb) view;
        ca7 ca7Var = (ca7) ggcVar.I;
        boolean j0 = j0(ca7Var);
        HashSet hashSet = this.x;
        boolean z = false;
        if (j0) {
            if (ca7Var != null) {
                hashSet.remove(Integer.valueOf(ca7Var.f1()));
            }
            ebVar.setChecked(false);
        } else {
            if (ca7Var != null) {
                hashSet.add(Integer.valueOf(ca7Var.f1()));
            }
            ebVar.setChecked(true);
        }
        this.simpleActionBar.Z(hashSet.size(), this.simpleActionBar.M());
        boolean isEmpty = hashSet.isEmpty();
        qta qtaVar = this.simpleActionBar;
        if (isEmpty) {
            qtaVar.L();
        } else {
            qtaVar.g0();
        }
        xta xtaVar = this.s;
        if (hashSet.size() == 1) {
            z = true;
        }
        am.S3(xtaVar, z, true);
    }

    public final void i0() {
        HashSet hashSet = this.x;
        if (hashSet.size() != 1) {
            return;
        }
        long e = djc.h(this.currentAccount).e();
        int intValue = ((Integer) hashSet.iterator().next()).intValue();
        finishFragment();
        wt wtVar = this.h;
        if (wtVar != null) {
            wtVar.run();
        }
        am.g3(new kn0(e, intValue, (byte) 0), 80L);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(ca7 ca7Var) {
        if (ca7Var != null) {
            if (this.x.contains(Integer.valueOf(ca7Var.f1()))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void k0(HashSet hashSet) {
        li7.s1(this.currentAccount).X(new ArrayList(hashSet), null, null, djc.h(this.currentAccount).e(), 0, true, 0);
        this.e.b(new ArrayList(hashSet));
        fb fbVar = this.f;
        if (fbVar != null) {
            fbVar.b(new ArrayList(hashSet));
        }
        this.x.clear();
        this.simpleActionBar.L();
        this.a.h3.O(true);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        qta qtaVar = this.simpleActionBar;
        if (qtaVar != null && qtaVar.M()) {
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

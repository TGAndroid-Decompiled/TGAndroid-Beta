package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class jl9 extends e implements zu7 {
    public static final ArrayList R = new ArrayList();
    public int E;
    public int F;
    public final lk9 G;
    public hj9 H;
    public int I;
    public final HashMap J;
    public final HashSet K;
    public mi2 L;
    public TL_stars.StarGiftAttribute M;
    public long N;
    public boolean O;
    public int P;
    public LinearLayout Q;
    public final long a;
    public final long b;
    public final String c;
    public final al9 d;
    public glc e;
    public za f;
    public View h;
    public FrameLayout n;
    public mz8 r;
    public boolean s;
    public q05 w;
    public float x;
    public bn4 y;

    public jl9(long j) {
        super(null);
        this.G = new lk9(this);
        this.J = new HashMap();
        this.K = new HashSet();
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        al9 al9Var = new al9(this.currentAccount, 0L, new jk9(this, (byte) 2));
        al9Var.m(j);
        this.d = al9Var;
        al9Var.b.clear();
        al9Var.r(false);
    }

    public static jl9 c0(int i) {
        int i2 = 0;
        s5b v = s5b.v(i, false);
        ArrayList arrayList = v.H;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && starGift.availability_resale > 0) {
                return new jl9(njc.h(i).e());
            }
        }
        v.U();
        return null;
    }

    public static TLRPC.Document o0(ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        TL_stars.starGiftAttributeModel stargiftattributemodel = null;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) obj;
            if (stargiftattributemodel2.document != null) {
                int rarityPermille = stargiftattributemodel2.getRarityPermille();
                if (stargiftattributemodel == null || (rarityPermille > 0 && (stargiftattributemodel.getRarityPermille() <= 0 || rarityPermille < stargiftattributemodel.getRarityPermille()))) {
                    stargiftattributemodel = stargiftattributemodel2;
                }
            }
        }
        if (stargiftattributemodel == null) {
            return null;
        }
        return stargiftattributemodel.document;
    }

    public static double t0(long j) {
        if (j <= 0) {
            return -1.0d;
        }
        double c = ik.h(j, jk.a).e(jk.b).c();
        if (c <= 0.0d) {
            return -1.0d;
        }
        return c;
    }

    public final boolean Z(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        al9 al9Var = this.d;
        int i = 0;
        if (z6) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = al9Var.g;
                int size = arrayList.size();
                z4 = false;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    TLRPC.Document document2 = ((TL_stars.starGiftAttributeModel) obj).document;
                    if (document2 != null && document2.id == document.id) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z4 |= z5;
                }
            } else {
                z4 = false;
            }
            if (!z4) {
                return false;
            }
            ArrayList arrayList2 = al9Var.g;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        al9Var.k.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = al9Var.h;
            int size3 = arrayList3.size();
            boolean z7 = false;
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                if (((TL_stars.starGiftAttributeBackdrop) obj3).backdrop_id == i3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z7 |= z3;
            }
            if (!z7) {
                return false;
            }
            ArrayList arrayList4 = al9Var.h;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    al9Var.l.add(Integer.valueOf(i5));
                }
            }
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
            return false;
        } else {
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = al9Var.i;
                int size5 = arrayList5.size();
                z = false;
                int i6 = 0;
                while (i6 < size5) {
                    Object obj5 = arrayList5.get(i6);
                    i6++;
                    TLRPC.Document document5 = ((TL_stars.starGiftAttributePattern) obj5).document;
                    if (document5 != null && document5.id == document4.id) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z |= z2;
                }
            } else {
                z = false;
            }
            if (!z) {
                return false;
            }
            ArrayList arrayList6 = al9Var.i;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        al9Var.m.add(Long.valueOf(j2));
                    }
                }
            }
        }
        al9Var.s();
        return true;
    }

    public final void a0() {
        this.M = null;
        q05 q05Var = this.w;
        if (q05Var != null) {
            q05Var.j();
        }
        al9 al9Var = this.d;
        al9Var.k.clear();
        al9Var.l.clear();
        al9Var.m.clear();
        HashSet hashSet = new HashSet(al9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(al9Var.c);
        al9Var.w(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            al9Var.u(arrayList2);
        } else if (isEmpty) {
            al9Var.s();
        }
        w0();
    }

    public final ArrayList b0() {
        ArrayList arrayList = new ArrayList();
        ArrayList e0 = e0();
        int size = e0.size();
        int i = 0;
        while (i < size) {
            Object obj = e0.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            c05 c05Var = new c05();
            c05Var.a = starGift.id;
            c05Var.b = starGift.title;
            c05Var.d = starGift.getDocument();
            c05Var.c = (int) starGift.availability_resale;
            c05Var.h = t0(starGift.resell_min_stars);
            c05Var.j = starGift.is_new;
            c05Var.k = x0(starGift.id);
            arrayList.add(c05Var);
        }
        return arrayList;
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 8));
        this.simpleActionBar.setTitle(kh6.M0(2131742626, null));
        s5b.v(this.currentAccount, false).U();
        FrameLayout hvaVar = new hva(context, null);
        lxb.h(nwb.a7, getResourceProvider(), hvaVar);
        this.fragmentView = hvaVar;
        nh0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za(this, this, new mq8(this, (byte) 10), new ik9(this), new mc8(this, (byte) 22), (byte) 4);
        this.f = zaVar;
        zaVar.h3.r = false;
        zaVar.setSpanCount(3);
        this.f.i(new ms1((byte) 11));
        this.f.j(new no7(this, (byte) 14));
        hvaVar.addView(this.f, k1f.e(-1, -1, 119));
        mz8 mz8Var = new mz8(context, new zt8(this, (byte) 11), this.resourceProvider);
        this.r = mz8Var;
        this.s = false;
        mz8Var.setAlpha(0.0f);
        this.r.setScaleX(0.95f);
        this.r.setScaleY(0.95f);
        this.r.setVisibility(8);
        hvaVar.addView(this.r, k1f.e(-1, -1, 119));
        al9 al9Var = this.d;
        if (al9Var.e.isEmpty() && !al9Var.z && al9Var.A) {
            v0(true);
        }
        View view = new View(context);
        this.h = view;
        hvaVar.addView(view, k1f.e(-1, 0, 48));
        baseSimpleGlass.j(hvaVar, this.f, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.h;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        q05 q05Var = new q05(this, baseSimpleGlass, this.resourceProvider, this.G);
        this.w = q05Var;
        q05Var.g.addOnLayoutChangeListener(new bm1(this, (byte) 7));
        this.simpleActionBar.addView(this.w.g, k1f.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(bm.M(4.0f), 0, bm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        mi2 mi2Var = new mi2(24, this.resourceProvider, context);
        this.L = mi2Var;
        mi2Var.b(nwb.h7, nwb.j7, nwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(al9Var.p(), false);
        mi2Var.setDrawBackgroundAsArc(10);
        mi2Var.setTranslationX(bm.M(4.0f));
        mi2Var.setScaleX(0.8f);
        mi2Var.setScaleY(0.8f);
        linearLayout.addView(mi2Var, k1f.r(26, 26, 16));
        TextView textView = new TextView(context);
        lxb.X(textView, nwb.G6, this.resourceProvider);
        lu2.q(14.0f, 1, 2131749383, textView, null);
        linearLayout.addView(textView, k1f.t(-2, -2, 16, 9, 0, 0, 0));
        int M = bm.M(20.0f);
        int r1 = nwb.r1(0.1f, getThemedColor(nwb.Di));
        linearLayout.setBackground(nwb.i0(M, M, M, M, 0, r1, r1));
        this.Q = linearLayout;
        FrameLayout frameLayout = new FrameLayout(context);
        this.n = frameLayout;
        frameLayout.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        FrameLayout frameLayout2 = this.n;
        qm0 c = baseSimpleGlass.c.c(frameLayout2, null, false);
        c.q(v2e.l(this.resourceProvider));
        c.r(bm.M(8.0f));
        c.s(bm.M(20.0f));
        frameLayout2.setBackground(c);
        this.n.setOnClickListener(new px8(this, mi2Var, (byte) 7));
        this.n.addView(linearLayout, k1f.c(-1.0f, -2));
        w7f.b(this.n, 0.04f, 1.5f);
        hvaVar.addView(this.n, k1f.e(-2, 56, 81));
        if (!al9Var.g() || (!al9Var.h() && !al9Var.f())) {
            this.n.setVisibility(8);
        }
        int i = this.w.a;
        int M2 = bm.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M2;
        layoutParams.leftMargin = M2;
        hvaVar.addView(this.w.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M2;
        layoutParams2.leftMargin = M2;
        hvaVar.addView(this.w.i, layoutParams2);
        bn4 bn4Var = new bn4(getParentActivity());
        this.y = bn4Var;
        hvaVar.addView(bn4Var, k1f.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        w0();
        return hvaVar;
    }

    public final int d0() {
        al9 al9Var = this.d;
        int size = al9Var.h.size();
        int size2 = al9Var.i.size();
        int hashCode = al9Var.n.hashCode();
        int hashCode2 = al9Var.o.hashCode();
        return al9Var.p.hashCode() + ((hashCode2 + ((hashCode + ((size2 + ((size + (al9Var.g.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        q05 q05Var = this.w;
        if (q05Var != null) {
            if (i == dv7.B3) {
                q05Var.k();
            } else if (i == dv7.I3) {
                w0();
            }
        }
    }

    public final ArrayList e0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = s5b.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new bs7((byte) 18));
        return arrayList;
    }

    public final boolean f0() {
        al9 al9Var = this.d;
        HashSet hashSet = new HashSet(al9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        if (hashSet.equals(new HashSet(arrayList)) && al9Var.k.isEmpty() && al9Var.l.isEmpty() && al9Var.m.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean g0() {
        int M0;
        al9 al9Var = this.d;
        if (!al9Var.z && !al9Var.A && (this.f.getLayoutManager() instanceof ra6) && (M0 = ((ra6) this.f.getLayoutManager()).M0()) != -1 && M0 >= al9Var.e.size() - 1) {
            return true;
        }
        return false;
    }

    public final void h0(int i, int i2, int i3, int i4) {
        int i5 = i2 - i;
        if (i5 != i4 - i3) {
            this.simpleActionBar.setTitleMinSideInset(bm.M(6.0f) + i5);
        }
    }

    public final void i0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == njc.h(this.currentAccount).e()) {
            this.d.t(tL_starGiftUnique);
            if (j == njc.h(this.currentAccount).e()) {
                m41 b0 = m41.b0(this);
                TLRPC.Document document = tL_starGiftUnique.getDocument();
                String M0 = kh6.M0(2131752861, null);
                StringBuilder sb = new StringBuilder();
                sb.append(tL_starGiftUnique.title);
                sb.append(" #");
                e41 O = b0.O(document, M0, kh6.a0(null, null, 2131752862, j07.m(tL_starGiftUnique.num, ',', sb)));
                O.s = false;
                O.j();
            } else {
                e41 O2 = m41.b0(this).O(tL_starGiftUnique.getDocument(), kh6.M0(2131752859, null), kh6.a0(null, null, 2131752860, gi3.r(this.currentAccount, j)));
                O2.s = false;
                O2.j();
            }
            this.y.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        mk9 mk9Var = new mk9(bundle, tL_starGiftUnique, j);
        jq5 jq5Var = this.parentLayout;
        if (jq5Var != null && ((ActionBarLayout) jq5Var).b) {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof vy0) && z) {
                ((vy0) dialog).M0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(mk9Var, false, z);
            }
        } else {
            presentFragment(mk9Var, true, z);
        }
        glc glcVar = this.e;
        if (glcVar != null) {
            glcVar.a(Boolean.valueOf(z));
        }
    }

    @Override
    public final boolean isLightStatusBar() {
        if ((getLastStoryViewer() == null || getLastStoryViewer().H0) && vo2.h(getThemedColor(nwb.a7)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(HashSet hashSet) {
        al9 al9Var = this.d;
        if (hashSet.equals(new HashSet(al9Var.b))) {
            return;
        }
        this.M = null;
        ArrayList e0 = e0();
        ArrayList arrayList = new ArrayList();
        int size = e0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = e0.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (hashSet.contains(Long.valueOf(starGift.id))) {
                arrayList.add(Long.valueOf(starGift.id));
            }
        }
        if (arrayList.size() == e0.size()) {
            arrayList.clear();
        }
        int f = xi7.s1(this.currentAccount).n4.w.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                bh4.v(1, arrayList);
            }
            m41.b0(this).Q(2131623982, 36, kh6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!al9Var.b.contains(l)) {
                this.w.x.a(longValue);
            }
        }
        al9Var.u(arrayList);
        w0();
    }

    public final void k0(sgc sgcVar) {
        Object obj = sgcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            h3b h3bVar = new h3b(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            h3bVar.l2();
            h3bVar.J2 = new ik9(this);
            q05 q05Var = this.w;
            if (q05Var != null) {
                q05Var.i(q05Var.m.getText().toString().trim());
            }
            h3bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            h3bVar.I2 = new ik9(this);
            showDialog(h3bVar);
        }
    }

    public final void l0(int i) {
        boolean z;
        int i2;
        int i3;
        HashSet r0;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        Activity parentActivity = getParentActivity();
        if (z) {
            i2 = 2131749415;
        } else {
            i2 = 2131749396;
        }
        String M0 = kh6.M0(i2, null);
        if (z) {
            i3 = 2131749685;
        } else {
            i3 = 2131749682;
        }
        String M02 = kh6.M0(i3, null);
        if (z) {
            r0 = p0();
        } else {
            r0 = r0();
        }
        g05 g05Var = new g05(parentActivity, i, M0, M02, r0, new va((byte) 6, this, z), this.resourceProvider);
        ox6 ox6Var = new ox6(this, z, g05Var, (byte) 18);
        ox6Var.run();
        s0(g05Var, ox6Var);
    }

    public final void m0() {
        g05 g05Var = new g05(getParentActivity(), 0, kh6.M0(2131749690, null), kh6.M0(2131745500, null), new HashSet(this.d.b), new jk9(this, (byte) 1), this.resourceProvider);
        int f = xi7.s1(this.currentAccount).n4.w.f();
        String H = kh6.H(',', "Gift2ResaleCollectionsLimit", f);
        g05Var.m1 = Math.max(1, f);
        g05Var.n1 = H;
        g05Var.D0(b0());
        ArrayList arrayList = new ArrayList();
        ArrayList e0 = e0();
        int size = e0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = e0.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (x0(starGift.id) == null) {
                if (this.K.add(Long.valueOf(starGift.id))) {
                    arrayList.add(starGift);
                }
            }
            if (arrayList.size() >= 10) {
                break;
            }
        }
        if (!arrayList.isEmpty()) {
            int[] iArr = {arrayList.size()};
            int size2 = arrayList.size();
            while (i < size2) {
                int i3 = i + 1;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) arrayList.get(i);
                TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                getresalestargifts.gift_id = starGift2.id;
                getresalestargifts.offset = "";
                getresalestargifts.limit = 1;
                getresalestargifts.flags |= 1;
                getresalestargifts.attributes_hash = 0L;
                g05 g05Var2 = g05Var;
                int[] iArr2 = iArr;
                jl9 jl9Var = this;
                g05Var = g05Var2;
                this.getConnectionsManager().sendRequest(getresalestargifts, new jv0(jl9Var, starGift2, iArr2, g05Var2, (byte) 19));
                this = jl9Var;
                iArr = iArr2;
                i = i3;
            }
        }
        jl9 jl9Var2 = this;
        jl9Var2.s0(g05Var, new hj9(jl9Var2, g05Var, (byte) 4));
    }

    public final void n0() {
        al9 al9Var = this.d;
        if (al9Var.n()) {
            lu2.u(null, 2131749688, m41.b0(this), 2131624069, 36);
            return;
        }
        long longValue = ((Long) al9Var.b.get(0)).longValue();
        g05 g05Var = new g05(getParentActivity(), 1, kh6.M0(2131749398, null), kh6.M0(2131749683, null), q0(), new jk9(this, (byte) 0), this.resourceProvider);
        HashMap hashMap = new HashMap();
        boolean[] zArr = new boolean[1];
        wd8 wd8Var = new wd8(this, hashMap, g05Var, (byte) 23);
        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
        getresalestargifts.gift_id = longValue;
        getresalestargifts.offset = "";
        getresalestargifts.limit = 100;
        getresalestargifts.sort_by_price = true;
        getConnectionsManager().sendRequest(getresalestargifts, new jv0(hashMap, zArr, g05Var, wd8Var, (byte) 18));
        g05Var.l1 = new aq1(this, zArr, g05Var, longValue, hashMap, (byte) 1);
        wd8Var.run();
        s0(g05Var, wd8Var);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        q05 q05Var = this.w;
        if (q05Var != null && q05Var.m.hasFocus()) {
            if (z) {
                q05 q05Var2 = this.w;
                if (q05Var2.m.hasFocus()) {
                    bm.w1(q05Var2.m);
                    q05Var2.g();
                    return false;
                }
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, dv7.B3);
        getNotificationCenter().a(this, dv7.I3);
        s5b.v(this.currentAccount, false).m();
        s5b.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.d.i();
        this.H = null;
        this.M = null;
        this.O = true;
        getNotificationCenter().n(this, dv7.B3);
        getNotificationCenter().n(this, dv7.I3);
        q05 q05Var = this.w;
        if (q05Var != null) {
            bm.r(q05Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        xta xtaVar = this.simpleActionBar;
        if (xtaVar != null && xtaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, bm.m);
        }
        this.E = i2;
        this.F = Math.max(i4, bm.n);
        if (this.f == null) {
            return;
        }
        int M = bm.M(83.0f) + nh0.h(this.E);
        int i5 = -nh0.g(this.E);
        int i6 = -nh0.g(this.F);
        bm.y3(this.f, bm.M(8.67f), i5, bm.M(8.67f), i6);
        this.f.setPadding(0, (bm.M(10.0f) + M) - i5, 0, (bm.M(56.0f) + this.F) - i6);
        bm.y3(this.r, 0, M, 0, 0);
        ((FrameLayout.LayoutParams) this.n.getLayoutParams()).bottomMargin = this.F;
        this.n.requestLayout();
        u0();
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int r1 = nwb.r1(0.1f, getThemedColor(nwb.Di));
            if (r1 != this.P) {
                this.P = r1;
                LinearLayout linearLayout = this.Q;
                if (linearLayout != null) {
                    nwb.H1(linearLayout.getBackground(), r1, true);
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final HashSet p0() {
        HashSet hashSet = new HashSet();
        al9 al9Var = this.d;
        if (!al9Var.l.isEmpty()) {
            ArrayList arrayList = al9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                if (!al9Var.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id))) {
                    hashSet.add(Long.valueOf(stargiftattributebackdrop.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet q0() {
        HashSet hashSet = new HashSet();
        al9 al9Var = this.d;
        if (!al9Var.k.isEmpty()) {
            ArrayList arrayList = al9Var.g;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !al9Var.k.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet r0() {
        HashSet hashSet = new HashSet();
        al9 al9Var = this.d;
        if (!al9Var.m.isEmpty()) {
            ArrayList arrayList = al9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !al9Var.m.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void s0(g05 g05Var, Runnable runnable) {
        n05 n05Var;
        this.I = d0();
        hj9 hj9Var = new hj9(g05Var, runnable, (byte) 5);
        this.H = hj9Var;
        q05 q05Var = this.w;
        hj9 hj9Var2 = new hj9(this, hj9Var, (byte) 6);
        t7d t7dVar = q05Var.G;
        q05Var.G = null;
        final di4 di4Var = new di4(t7dVar, hj9Var2, (byte) 13);
        g05Var.Q0 = true;
        g05Var.G0 = new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                di4 di4Var2 = di4Var;
                switch (b) {
                    case 0:
                        di4Var2.run();
                        return;
                    default:
                        di4Var2.run();
                        return;
                }
            }
        };
        if (q05Var.b.showDialog(g05Var, new DialogInterface.OnDismissListener() {
            @Override
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b = r2;
                di4 di4Var2 = di4Var;
                switch (b) {
                    case 0:
                        di4Var2.run();
                        return;
                    default:
                        di4Var2.run();
                        return;
                }
            }
        }) == null) {
            if (this.H == hj9Var) {
                this.H = null;
            }
        } else if (t7dVar != null && (n05Var = (n05) t7dVar.d) != null) {
            n05Var.b(true);
        }
    }

    public final void u0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl9.u0():void");
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        float f;
        float f2;
        mz8 mz8Var = this.r;
        if (mz8Var == null || this.s == z) {
            return;
        }
        this.s = z;
        mz8Var.setVisibility(0);
        ViewPropertyAnimator animate = this.r.animate();
        float f3 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ViewPropertyAnimator alpha = animate.alpha(f);
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.95f;
        }
        ViewPropertyAnimator scaleX = alpha.scaleX(f2);
        if (!z) {
            f3 = 0.95f;
        }
        scaleX.scaleY(f3).setInterpolator(t63.h).setDuration(320L).setListener(new si4((byte) 27, this, z)).start();
    }

    public final void w0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl9.w0():void");
    }

    public final TLRPC.Document x0(long j) {
        TL_stars.starGiftAttributeModel stargiftattributemodel;
        TLRPC.Document document;
        TLRPC.Document o0;
        al9 al9Var = this.d;
        if (!al9Var.n() && al9Var.k(j) && (o0 = o0(al9Var.g)) != null) {
            return o0;
        }
        TLRPC.Document document2 = (TLRPC.Document) this.J.get(Long.valueOf(j));
        if (document2 != null) {
            return document2;
        }
        ArrayList arrayList = al9Var.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            if (tL_starGiftUnique.gift_id == j && (stargiftattributemodel = (TL_stars.starGiftAttributeModel) s5b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class)) != null && (document = stargiftattributemodel.document) != null) {
                return document;
            }
        }
        return null;
    }

    public jl9(long j, String str, long j2, iwb iwbVar) {
        super(null);
        this.G = new lk9(this);
        this.J = new HashMap();
        this.K = new HashSet();
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = iwbVar;
        al9 al9Var = new al9(this.currentAccount, j2, new jk9(this, (byte) 2));
        al9Var.m(j);
        this.d = al9Var;
        al9Var.r(false);
    }
}

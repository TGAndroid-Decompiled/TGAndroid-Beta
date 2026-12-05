package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class is0 extends FrameLayout implements evb, nt7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final hvb c;
    public final long d;
    public final zcb e;
    public final ArrayList f;
    public final ArrayList h;
    public final sr0 n;
    public final lqc r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public is0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = pl.q.y;
        this.E = Utilities.j(tla.p1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        hvb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(lvb.v(lvb.v0(lvb.d6, resourceProvider), lvb.p1(0.04f, lvb.v0(lvb.G6, resourceProvider))));
        LongSparseArray longSparseArray = G;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            G = longSparseArray;
        }
        long j2 = currentAccount;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j2);
        if (longSparseArray2 == null) {
            LongSparseArray longSparseArray3 = G;
            LongSparseArray longSparseArray4 = new LongSparseArray();
            longSparseArray3.put(j2, longSparseArray4);
            longSparseArray2 = longSparseArray4;
        }
        zcb zcbVar = (zcb) longSparseArray2.get(j);
        if (zcbVar == null) {
            zcb zcbVar2 = new zcb(currentAccount, j, "", null);
            longSparseArray2.put(j, zcbVar2);
            zcbVar = zcbVar2;
        }
        this.e = zcbVar;
        zma zmaVar = (zma) this;
        sr0 sr0Var = new sr0(zmaVar, context);
        this.n = sr0Var;
        sr0Var.setAllowDisallowInterceptTouch(true);
        sr0Var.setAdapter(new zn0((byte) 1, context, zmaVar));
        addView(sr0Var, j0f.e(-1, -1, 119));
        lqc k = sr0Var.k(9, true);
        this.r = k;
        k.r = 12;
        k.setPreTabClick(new bh0(zmaVar, (byte) 10));
        addView(k, j0f.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            w22 w22Var = new w22(eVar.getParentActivity(), eVar, false, false, false, this.c);
            w22Var.X0(1, false);
            w22Var.c2 = true;
            w22Var.b2 = false;
            w22Var.v2.setText(ag6.M0(2131752078, null));
            w22Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            w22Var.d3 = new z17(this, w22Var, str, (byte) 10);
            w22Var.v0();
            w22Var.show();
        }
    }

    public final void b(String str) {
        zcb zcbVar;
        TLRPC.MessageMedia messageMedia;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.e.G.remove(str);
        this.h.remove(str);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i < arrayList.size()) {
                zcbVar = (zcb) arrayList.get(i);
                if (zcbVar != null && TextUtils.equals(zcbVar.E, str)) {
                    break;
                }
                i++;
            } else {
                zcbVar = null;
                break;
            }
        }
        if (zcbVar != null) {
            ArrayList arrayList2 = zcbVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = kh7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((e97) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(kh7.o5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.e(-1, 0);
    }

    public abstract boolean c(e97 e97Var);

    public final boolean d() {
        zcb zcbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof es0) && (zcbVar = ((es0) currentView).a) != null) {
            ArrayList arrayList = zcbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((e97) arrayList.get(i))) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        View[] viewPages;
        int i3 = rt7.C5;
        sr0 sr0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            zcb zcbVar = this.e;
            if (obj == zcbVar) {
                i(true);
                View[] viewPages2 = sr0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof es0) {
                        es0 es0Var = (es0) view;
                        if (es0Var.a == zcbVar) {
                            es0Var.w.f();
                        }
                    }
                    i4++;
                }
            } else if (this.f.indexOf(obj) >= 0) {
                for (View view2 : sr0Var.getViewPages()) {
                    if (view2 instanceof es0) {
                        es0 es0Var2 = (es0) view2;
                        if (es0Var2.a == objArr[0]) {
                            es0Var2.w.f();
                        }
                    }
                }
            }
        } else if (i == rt7.A5) {
            i(true);
            View[] viewPages3 = sr0Var.getViewPages();
            int length2 = viewPages3.length;
            while (i4 < length2) {
                View view3 = viewPages3[i4];
                if (view3 instanceof es0) {
                    ((es0) view3).w.f();
                }
                i4++;
            }
        }
    }

    public abstract boolean e(e97 e97Var);

    public final void f() {
        zcb zcbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof es0) && (zcbVar = ((es0) currentView).a) != null) {
            ArrayList arrayList = zcbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((e97) arrayList.get(i))) {
                    e((e97) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(e97 e97Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof es0) {
            zcb zcbVar = ((es0) currentView).a;
            if (zcbVar != null) {
                ArrayList arrayList = zcbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    e97 e97Var = (e97) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = e97Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (e97.K4(messageMedia.document)) {
                            i2++;
                        } else if (e97Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return ag6.M0(2131752990, null);
            }
            if (i > 0) {
                sb.append(ag6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ag6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        zcb zcbVar;
        sr0 sr0Var = this.n;
        View[] viewPages = sr0Var.getViewPages();
        if (Math.abs(sr0Var.getCurrentPosition() - sr0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof es0) && (zcbVar = ((es0) view).a) != null) {
            return zcbVar.E;
        }
        return null;
    }

    public zcb getCurrentList() {
        zcb zcbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof es0) && (zcbVar = ((es0) currentView).a) != null) {
            return zcbVar;
        }
        return null;
    }

    public td9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof es0) {
            return ((es0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        zcb zcbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof es0) && (zcbVar = ((es0) currentView).a) != null) {
            return zcbVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        zcb zcbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof es0) && (zcbVar = ((es0) currentView).a) != null) {
            ArrayList arrayList = zcbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((e97) arrayList.get(i))) {
                    g((e97) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        zcb zcbVar;
        lfb lfbVar;
        ArrayList arrayList = new ArrayList(this.e.G);
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String str = (String) obj;
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        mdb O1 = kh7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                ldb ldbVar = (ldb) obj2;
                if (ldbVar != null && (lfbVar = ldbVar.c) != null && lfbVar.J0 == j && !TextUtils.isEmpty(lfbVar.K0) && !arrayList.contains(lfbVar.K0)) {
                    arrayList.add(lfbVar.K0);
                }
            }
        }
        ArrayList arrayList3 = this.f;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        arrayList3.clear();
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            String str2 = (String) obj3;
            int i4 = 0;
            while (true) {
                if (i4 < arrayList4.size()) {
                    if (TextUtils.equals(((zcb) arrayList4.get(i4)).E, str2)) {
                        zcbVar = (zcb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    zcbVar = null;
                    break;
                }
            }
            if (zcbVar == null) {
                zcb zcbVar2 = new zcb(this.b, this.d, str2, null);
                zcbVar2.H(null);
                zcbVar = zcbVar2;
            }
            arrayList3.add(zcbVar);
        }
        sr0 sr0Var = this.n;
        sr0Var.l(true);
        SpannableString spannableString = new SpannableString("+ ".concat(ag6.M0(2131746385, null)));
        no2 no2Var = new no2(2131232158, 0);
        no2Var.I = 0.9f;
        no2Var.J = 0.9f;
        no2Var.H = 0.85f;
        spannableString.setSpan(no2Var, 0, 1, 33);
        lqc lqcVar = this.r;
        lqcVar.a(-1, spannableString);
        lqcVar.y.f();
        if (arrayList3.size() + 1 > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        Boolean bool = this.s;
        if (bool != null && bool.booleanValue() == z2) {
            return;
        }
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.s = Boolean.valueOf(z2);
        float f2 = 1.0f;
        float f3 = 0.0f;
        if (!z) {
            if (!z2) {
                f2 = 0.0f;
            }
            this.x = f2;
            if (z2) {
                f = 0.0f;
            } else {
                f = -42.0f;
            }
            lqcVar.setTranslationY(pl.M(f));
            if (z2) {
                f3 = 42.0f;
            }
            sr0Var.setTranslationY(pl.M(f3));
            return;
        }
        float f4 = this.x;
        if (!z2) {
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new g0(this, (byte) 18));
        this.y.addListener(new z7((byte) 6, this, z2));
        this.y.setDuration(320L);
        this.y.setInterpolator(j63.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof es0) {
            es0 es0Var = (es0) currentView;
            wr0 wr0Var = es0Var.f;
            for (int i = 0; i < wr0Var.getChildCount(); i++) {
                View childAt = wr0Var.getChildAt(i);
                if (childAt instanceof fqa) {
                    fqa fqaVar = (fqa) childAt;
                    fqaVar.i(es0Var.a0.c(fqaVar.getMessageObject()), true);
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LongSparseArray longSparseArray = F;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            F = longSparseArray;
        }
        int i = this.b;
        long j = i;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            LongSparseArray longSparseArray3 = F;
            LongSparseArray longSparseArray4 = new LongSparseArray();
            longSparseArray3.put(j, longSparseArray4);
            longSparseArray2 = longSparseArray4;
        }
        longSparseArray2.put(this.d, this);
        rt7.f(i).b(this, rt7.C5);
        rt7.f(i).b(this, rt7.A5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LongSparseArray longSparseArray = F;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            F = longSparseArray;
        }
        int i = this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(i);
        if (longSparseArray2 != null) {
            longSparseArray2.remove(this.d);
        }
        rt7.f(i).n(this, rt7.C5);
        rt7.f(i).n(this, rt7.A5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof es0) {
                    ((es0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        hvb hvbVar = this.c;
        try {
            setBackgroundColor(lvb.v(lvb.v0(lvb.d6, hvbVar), lvb.p1(0.04f, lvb.v0(lvb.G6, hvbVar))));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

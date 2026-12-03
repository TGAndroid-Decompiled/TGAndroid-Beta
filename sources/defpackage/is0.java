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
public abstract class is0 extends FrameLayout implements ptb, as7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final stb c;
    public final long d;
    public final kbb e;
    public final ArrayList f;
    public final ArrayList h;
    public final sr0 n;
    public final voc r;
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
        this.E = Utilities.j(mka.p1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        stb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(wtb.v(wtb.v0(wtb.d6, resourceProvider), wtb.p1(0.04f, wtb.v0(wtb.G6, resourceProvider))));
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
        kbb kbbVar = (kbb) longSparseArray2.get(j);
        if (kbbVar == null) {
            kbb kbbVar2 = new kbb(currentAccount, j, "", null);
            longSparseArray2.put(j, kbbVar2);
            kbbVar = kbbVar2;
        }
        this.e = kbbVar;
        rla rlaVar = (rla) this;
        sr0 sr0Var = new sr0(rlaVar, context);
        this.n = sr0Var;
        sr0Var.setAllowDisallowInterceptTouch(true);
        sr0Var.setAdapter(new zn0((byte) 1, context, rlaVar));
        addView(sr0Var, sye.e(-1, -1, 119));
        voc k = sr0Var.k(9, true);
        this.r = k;
        k.r = 12;
        k.setPreTabClick(new bh0(rlaVar, (byte) 10));
        addView(k, sye.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            x22 x22Var = new x22(eVar.getParentActivity(), eVar, false, false, false, this.c);
            x22Var.X0(1, false);
            x22Var.c2 = true;
            x22Var.b2 = false;
            x22Var.v2.setText(qf6.M0(2131752078, null));
            x22Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            x22Var.d3 = new p17(this, x22Var, str, (byte) 10);
            x22Var.v0();
            x22Var.show();
        }
    }

    public final void b(String str) {
        kbb kbbVar;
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
                kbbVar = (kbb) arrayList.get(i);
                if (kbbVar != null && TextUtils.equals(kbbVar.E, str)) {
                    break;
                }
                i++;
            } else {
                kbbVar = null;
                break;
            }
        }
        if (kbbVar != null) {
            ArrayList arrayList2 = kbbVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = ah7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((u87) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(ah7.o5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.e(-1, 0);
    }

    public abstract boolean c(u87 u87Var);

    public final boolean d() {
        kbb kbbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof es0) && (kbbVar = ((es0) currentView).a) != null) {
            ArrayList arrayList = kbbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((u87) arrayList.get(i))) {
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
        int i3 = es7.A5;
        sr0 sr0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            kbb kbbVar = this.e;
            if (obj == kbbVar) {
                i(true);
                View[] viewPages2 = sr0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof es0) {
                        es0 es0Var = (es0) view;
                        if (es0Var.a == kbbVar) {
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
        } else if (i == es7.y5) {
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

    public abstract boolean e(u87 u87Var);

    public final void f() {
        kbb kbbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof es0) && (kbbVar = ((es0) currentView).a) != null) {
            ArrayList arrayList = kbbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((u87) arrayList.get(i))) {
                    e((u87) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(u87 u87Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof es0) {
            kbb kbbVar = ((es0) currentView).a;
            if (kbbVar != null) {
                ArrayList arrayList = kbbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    u87 u87Var = (u87) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = u87Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (u87.K4(messageMedia.document)) {
                            i2++;
                        } else if (u87Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return qf6.M0(2131752990, null);
            }
            if (i > 0) {
                sb.append(qf6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(qf6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        kbb kbbVar;
        sr0 sr0Var = this.n;
        View[] viewPages = sr0Var.getViewPages();
        if (Math.abs(sr0Var.getCurrentPosition() - sr0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof es0) && (kbbVar = ((es0) view).a) != null) {
            return kbbVar.E;
        }
        return null;
    }

    public kbb getCurrentList() {
        kbb kbbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof es0) && (kbbVar = ((es0) currentView).a) != null) {
            return kbbVar;
        }
        return null;
    }

    public mc9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof es0) {
            return ((es0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        kbb kbbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof es0) && (kbbVar = ((es0) currentView).a) != null) {
            return kbbVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        kbb kbbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof es0) && (kbbVar = ((es0) currentView).a) != null) {
            ArrayList arrayList = kbbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((u87) arrayList.get(i))) {
                    g((u87) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        kbb kbbVar;
        wdb wdbVar;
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
        xbb O1 = ah7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                wbb wbbVar = (wbb) obj2;
                if (wbbVar != null && (wdbVar = wbbVar.c) != null && wdbVar.J0 == j && !TextUtils.isEmpty(wdbVar.K0) && !arrayList.contains(wdbVar.K0)) {
                    arrayList.add(wdbVar.K0);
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
                    if (TextUtils.equals(((kbb) arrayList4.get(i4)).E, str2)) {
                        kbbVar = (kbb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    kbbVar = null;
                    break;
                }
            }
            if (kbbVar == null) {
                kbb kbbVar2 = new kbb(this.b, this.d, str2, null);
                kbbVar2.H(null);
                kbbVar = kbbVar2;
            }
            arrayList3.add(kbbVar);
        }
        sr0 sr0Var = this.n;
        sr0Var.l(true);
        SpannableString spannableString = new SpannableString("+ ".concat(qf6.M0(2131746425, null)));
        no2 no2Var = new no2(2131232158, 0);
        no2Var.I = 0.9f;
        no2Var.J = 0.9f;
        no2Var.H = 0.85f;
        spannableString.setSpan(no2Var, 0, 1, 33);
        voc vocVar = this.r;
        vocVar.a(-1, spannableString);
        vocVar.y.f();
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
            vocVar.setTranslationY(pl.M(f));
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
        this.y.addListener(new y7((byte) 6, this, z2));
        this.y.setDuration(320L);
        this.y.setInterpolator(k63.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof es0) {
            es0 es0Var = (es0) currentView;
            wr0 wr0Var = es0Var.f;
            for (int i = 0; i < wr0Var.getChildCount(); i++) {
                View childAt = wr0Var.getChildAt(i);
                if (childAt instanceof yoa) {
                    yoa yoaVar = (yoa) childAt;
                    yoaVar.i(es0Var.a0.c(yoaVar.getMessageObject()), true);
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
        es7.f(i).b(this, es7.A5);
        es7.f(i).b(this, es7.y5);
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
        es7.f(i).n(this, es7.A5);
        es7.f(i).n(this, es7.y5);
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
        stb stbVar = this.c;
        try {
            setBackgroundColor(wtb.v(wtb.v0(wtb.d6, stbVar), wtb.p1(0.04f, wtb.v0(wtb.G6, stbVar))));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

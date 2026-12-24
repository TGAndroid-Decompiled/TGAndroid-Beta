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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_bots_deletePreviewMedia;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class ps0 extends FrameLayout implements h0c, tw7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public static final int[] H = {2, 3, 4, 5, 6};
    public int E;
    public final e a;
    public final int b;
    public final k0c c;
    public final long d;
    public final lhb e;
    public final ArrayList f;
    public final ArrayList h;
    public final bs0 n;
    public final nwc r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public ps0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = bm.q.y;
        this.E = Utilities.j(hqa.r1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        k0c resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(p0c.s(p0c.u0(p0c.X5, resourceProvider), p0c.p1(0.04f, p0c.u0(p0c.A6, resourceProvider))));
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
        lhb lhbVar = (lhb) longSparseArray2.get(j);
        if (lhbVar == null) {
            lhb lhbVar2 = new lhb(currentAccount, j, "", null);
            longSparseArray2.put(j, lhbVar2);
            lhbVar = lhbVar2;
        }
        this.e = lhbVar;
        lra lraVar = (lra) this;
        bs0 bs0Var = new bs0(lraVar, context);
        this.n = bs0Var;
        bs0Var.setAllowDisallowInterceptTouch(true);
        bs0Var.setAdapter(new io0((byte) 1, context, lraVar));
        addView(bs0Var, o6f.e(-1, -1, 119));
        nwc n = bs0Var.n(9, true);
        this.r = n;
        n.r = 12;
        n.setPreTabClick(new mh0(lraVar, (byte) 10));
        addView(n, o6f.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            u22 u22Var = new u22(eVar.getParentActivity(), eVar, false, false, false, this.c);
            u22Var.X0(1, false);
            u22Var.c2 = true;
            u22Var.b2 = false;
            u22Var.v2.setText(wi6.M0(2131752077, null));
            u22Var.p1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            u22Var.d3 = new b57(this, u22Var, str, (byte) 10);
            u22Var.v0();
            u22Var.show();
        }
    }

    public final void b(String str) {
        lhb lhbVar;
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
                lhbVar = (lhb) arrayList.get(i);
                if (lhbVar != null && TextUtils.equals(lhbVar.E, str)) {
                    break;
                }
                i++;
            } else {
                lhbVar = null;
                break;
            }
        }
        if (lhbVar != null) {
            ArrayList arrayList2 = lhbVar.i;
            TLMethod_bots_deletePreviewMedia tLMethod_bots_deletePreviewMedia = new TLMethod_bots_deletePreviewMedia();
            int i2 = this.b;
            tLMethod_bots_deletePreviewMedia.bot = pk7.u1(i2).q1(this.d);
            tLMethod_bots_deletePreviewMedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((fc7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    tLMethod_bots_deletePreviewMedia.media.add(pk7.q5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_bots_deletePreviewMedia, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(fc7 fc7Var);

    public final boolean d() {
        lhb lhbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ls0) && (lhbVar = ((ls0) currentView).a) != null) {
            ArrayList arrayList = lhbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((fc7) arrayList.get(i))) {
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
        int i3 = xw7.F5;
        bs0 bs0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            lhb lhbVar = this.e;
            if (obj == lhbVar) {
                i(true);
                View[] viewPages2 = bs0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof ls0) {
                        ls0 ls0Var = (ls0) view;
                        if (ls0Var.a == lhbVar) {
                            ls0Var.n.f();
                        }
                    }
                    i4++;
                }
            } else if (this.f.indexOf(obj) >= 0) {
                for (View view2 : bs0Var.getViewPages()) {
                    if (view2 instanceof ls0) {
                        ls0 ls0Var2 = (ls0) view2;
                        if (ls0Var2.a == objArr[0]) {
                            ls0Var2.n.f();
                        }
                    }
                }
            }
        } else if (i == xw7.D5) {
            i(true);
            View[] viewPages3 = bs0Var.getViewPages();
            int length2 = viewPages3.length;
            while (i4 < length2) {
                View view3 = viewPages3[i4];
                if (view3 instanceof ls0) {
                    ((ls0) view3).n.f();
                }
                i4++;
            }
        }
    }

    public abstract boolean e(fc7 fc7Var);

    public final void f() {
        lhb lhbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ls0) && (lhbVar = ((ls0) currentView).a) != null) {
            ArrayList arrayList = lhbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((fc7) arrayList.get(i))) {
                    e((fc7) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(fc7 fc7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ls0) {
            lhb lhbVar = ((ls0) currentView).a;
            if (lhbVar != null) {
                ArrayList arrayList = lhbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    fc7 fc7Var = (fc7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = fc7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (fc7.U4(messageMedia.document)) {
                            i2++;
                        } else if (fc7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return wi6.M0(2131752992, null);
            }
            if (i > 0) {
                sb.append(wi6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(wi6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        lhb lhbVar;
        bs0 bs0Var = this.n;
        View[] viewPages = bs0Var.getViewPages();
        if (Math.abs(bs0Var.getCurrentPosition() - bs0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof ls0) && (lhbVar = ((ls0) view).a) != null) {
            return lhbVar.E;
        }
        return null;
    }

    public lhb getCurrentList() {
        lhb lhbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ls0) && (lhbVar = ((ls0) currentView).a) != null) {
            return lhbVar;
        }
        return null;
    }

    public bi9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ls0) {
            return ((ls0) currentView).c;
        }
        return null;
    }

    public int getItemsCount() {
        lhb lhbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ls0) && (lhbVar = ((ls0) currentView).a) != null) {
            return lhbVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        lhb lhbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ls0) && (lhbVar = ((ls0) currentView).a) != null) {
            ArrayList arrayList = lhbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((fc7) arrayList.get(i))) {
                    g((fc7) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        lhb lhbVar;
        hkb hkbVar;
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
        yhb Q1 = pk7.u1(this.b).Q1();
        long j = this.d;
        ArrayList E = Q1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                xhb xhbVar = (xhb) obj2;
                if (xhbVar != null && (hkbVar = xhbVar.c) != null && hkbVar.J0 == j && !TextUtils.isEmpty(hkbVar.K0) && !arrayList.contains(hkbVar.K0)) {
                    arrayList.add(hkbVar.K0);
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
                    if (TextUtils.equals(((lhb) arrayList4.get(i4)).E, str2)) {
                        lhbVar = (lhb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    lhbVar = null;
                    break;
                }
            }
            if (lhbVar == null) {
                lhb lhbVar2 = new lhb(this.b, this.d, str2, null);
                lhbVar2.H(null);
                lhbVar = lhbVar2;
            }
            arrayList3.add(lhbVar);
        }
        bs0 bs0Var = this.n;
        bs0Var.o(true);
        SpannableString spannableString = new SpannableString("+ ".concat(wi6.M0(2131746303, null)));
        gp2 gp2Var = new gp2(2131232164, 0);
        gp2Var.I = 0.9f;
        gp2Var.J = 0.9f;
        gp2Var.H = 0.85f;
        spannableString.setSpan(gp2Var, 0, 1, 33);
        nwc nwcVar = this.r;
        nwcVar.a(-1, spannableString);
        nwcVar.b();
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
            nwcVar.setTranslationY(bm.M(f));
            if (z2) {
                f3 = 42.0f;
            }
            bs0Var.setTranslationY(bm.M(f3));
            return;
        }
        float f4 = this.x;
        if (!z2) {
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new g0(this, (byte) 18));
        this.y.addListener(new a8((byte) 6, this, z2));
        this.y.setDuration(320L);
        this.y.setInterpolator(a73.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ls0) {
            ls0 ls0Var = (ls0) currentView;
            fs0 fs0Var = ls0Var.c;
            for (int i = 0; i < fs0Var.getChildCount(); i++) {
                View childAt = fs0Var.getChildAt(i);
                if (childAt instanceof nua) {
                    nua nuaVar = (nua) childAt;
                    nuaVar.j(ls0Var.G.c(nuaVar.getMessageObject()), true);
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
        xw7.f(i).b(this, xw7.F5);
        xw7.f(i).b(this, xw7.D5);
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
        xw7.f(i).n(this, xw7.F5);
        xw7.f(i).n(this, xw7.D5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof ls0) {
                    ((ls0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        k0c k0cVar = this.c;
        try {
            setBackgroundColor(p0c.s(p0c.u0(p0c.X5, k0cVar), p0c.p1(0.04f, p0c.u0(p0c.A6, k0cVar))));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

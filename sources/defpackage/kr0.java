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
public abstract class kr0 extends FrameLayout implements qrb, hq7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final trb c;
    public final long d;
    public final m9b e;
    public final ArrayList f;
    public final ArrayList h;
    public final uq0 n;
    public final tmc r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public kr0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = hl.q.y;
        this.E = Utilities.j(qia.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        trb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(xrb.v(xrb.v0(xrb.d6, resourceProvider), xrb.p1(0.04f, xrb.v0(xrb.G6, resourceProvider))));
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
        m9b m9bVar = (m9b) longSparseArray2.get(j);
        if (m9bVar == null) {
            m9b m9bVar2 = new m9b(currentAccount, j, "", null);
            longSparseArray2.put(j, m9bVar2);
            m9bVar = m9bVar2;
        }
        this.e = m9bVar;
        vja vjaVar = (vja) this;
        uq0 uq0Var = new uq0(vjaVar, context);
        this.n = uq0Var;
        uq0Var.setAllowDisallowInterceptTouch(true);
        uq0Var.setAdapter(new bn0((byte) 1, context, vjaVar));
        addView(uq0Var, rwe.e(-1, -1, 119));
        tmc l = uq0Var.l(9, true);
        this.r = l;
        l.r = 12;
        l.setPreTabClick(new tg0(vjaVar, (byte) 9));
        addView(l, rwe.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            s12 s12Var = new s12(eVar.getParentActivity(), eVar, false, false, false, this.c);
            s12Var.u1(1, false);
            s12Var.Q2 = true;
            s12Var.P2 = false;
            s12Var.g3.setText(xd6.M0(2131752078, null));
            s12Var.d2.getClass();
            ChatAttachAlertPhotoLayout.i0();
            s12Var.W3 = new wz6(this, s12Var, str, (byte) 10);
            s12Var.a1();
            s12Var.show();
        }
    }

    public final void b(String str) {
        m9b m9bVar;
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
                m9bVar = (m9b) arrayList.get(i);
                if (m9bVar != null && TextUtils.equals(m9bVar.E, str)) {
                    break;
                }
                i++;
            } else {
                m9bVar = null;
                break;
            }
        }
        if (m9bVar != null) {
            ArrayList arrayList2 = m9bVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = ef7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((a77) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(ef7.n5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.e(-1, 0);
    }

    public abstract boolean c(a77 a77Var);

    public final boolean d() {
        m9b m9bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof gr0) && (m9bVar = ((gr0) currentView).a) != null) {
            ArrayList arrayList = m9bVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((a77) arrayList.get(i))) {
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
        int i3 = lq7.A5;
        uq0 uq0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            m9b m9bVar = this.e;
            if (obj == m9bVar) {
                i(true);
                View[] viewPages2 = uq0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof gr0) {
                        gr0 gr0Var = (gr0) view;
                        if (gr0Var.a == m9bVar) {
                            gr0Var.w.f();
                        }
                    }
                    i4++;
                }
            } else if (this.f.indexOf(obj) >= 0) {
                for (View view2 : uq0Var.getViewPages()) {
                    if (view2 instanceof gr0) {
                        gr0 gr0Var2 = (gr0) view2;
                        if (gr0Var2.a == objArr[0]) {
                            gr0Var2.w.f();
                        }
                    }
                }
            }
        } else if (i == lq7.y5) {
            i(true);
            View[] viewPages3 = uq0Var.getViewPages();
            int length2 = viewPages3.length;
            while (i4 < length2) {
                View view3 = viewPages3[i4];
                if (view3 instanceof gr0) {
                    ((gr0) view3).w.f();
                }
                i4++;
            }
        }
    }

    public abstract boolean e(a77 a77Var);

    public final void f() {
        m9b m9bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof gr0) && (m9bVar = ((gr0) currentView).a) != null) {
            ArrayList arrayList = m9bVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((a77) arrayList.get(i))) {
                    e((a77) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(a77 a77Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof gr0) {
            m9b m9bVar = ((gr0) currentView).a;
            if (m9bVar != null) {
                ArrayList arrayList = m9bVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    a77 a77Var = (a77) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = a77Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (a77.J4(messageMedia.document)) {
                            i2++;
                        } else if (a77Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return xd6.M0(2131752990, null);
            }
            if (i > 0) {
                sb.append(xd6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xd6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        m9b m9bVar;
        uq0 uq0Var = this.n;
        View[] viewPages = uq0Var.getViewPages();
        if (Math.abs(uq0Var.getCurrentPosition() - uq0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof gr0) && (m9bVar = ((gr0) view).a) != null) {
            return m9bVar.E;
        }
        return null;
    }

    public m9b getCurrentList() {
        m9b m9bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof gr0) && (m9bVar = ((gr0) currentView).a) != null) {
            return m9bVar;
        }
        return null;
    }

    public ra9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof gr0) {
            return ((gr0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        m9b m9bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof gr0) && (m9bVar = ((gr0) currentView).a) != null) {
            return m9bVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        m9b m9bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof gr0) && (m9bVar = ((gr0) currentView).a) != null) {
            ArrayList arrayList = m9bVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((a77) arrayList.get(i))) {
                    g((a77) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        m9b m9bVar;
        zbb zbbVar;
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
        z9b O1 = ef7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                y9b y9bVar = (y9b) obj2;
                if (y9bVar != null && (zbbVar = y9bVar.c) != null && zbbVar.J0 == j && !TextUtils.isEmpty(zbbVar.K0) && !arrayList.contains(zbbVar.K0)) {
                    arrayList.add(zbbVar.K0);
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
                    if (TextUtils.equals(((m9b) arrayList4.get(i4)).E, str2)) {
                        m9bVar = (m9b) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    m9bVar = null;
                    break;
                }
            }
            if (m9bVar == null) {
                m9b m9bVar2 = new m9b(this.b, this.d, str2, null);
                m9bVar2.H(null);
                m9bVar = m9bVar2;
            }
            arrayList3.add(m9bVar);
        }
        uq0 uq0Var = this.n;
        uq0Var.m(true);
        SpannableString spannableString = new SpannableString("+ ".concat(xd6.M0(2131746430, null)));
        gn2 gn2Var = new gn2(2131232158, 0);
        gn2Var.I = 0.9f;
        gn2Var.J = 0.9f;
        gn2Var.H = 0.85f;
        spannableString.setSpan(gn2Var, 0, 1, 33);
        tmc tmcVar = this.r;
        tmcVar.a(-1, spannableString);
        tmcVar.y.f();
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
            tmcVar.setTranslationY(hl.M(f));
            if (z2) {
                f3 = 42.0f;
            }
            uq0Var.setTranslationY(hl.M(f3));
            return;
        }
        float f4 = this.x;
        if (!z2) {
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new g0(this, (byte) 17));
        this.y.addListener(new y7((byte) 6, this, z2));
        this.y.setDuration(320L);
        this.y.setInterpolator(v43.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof gr0) {
            gr0 gr0Var = (gr0) currentView;
            yq0 yq0Var = gr0Var.f;
            for (int i = 0; i < yq0Var.getChildCount(); i++) {
                View childAt = yq0Var.getChildAt(i);
                if (childAt instanceof cna) {
                    cna cnaVar = (cna) childAt;
                    cnaVar.i(gr0Var.a0.c(cnaVar.getMessageObject()), true);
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
        lq7.f(i).b(this, lq7.A5);
        lq7.f(i).b(this, lq7.y5);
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
        lq7.f(i).n(this, lq7.A5);
        lq7.f(i).n(this, lq7.y5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof gr0) {
                    ((gr0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        trb trbVar = this.c;
        try {
            setBackgroundColor(xrb.v(xrb.v0(xrb.d6, trbVar), xrb.p1(0.04f, xrb.v0(xrb.G6, trbVar))));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

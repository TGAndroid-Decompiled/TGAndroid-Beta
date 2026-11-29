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
public abstract class ks0 extends FrameLayout implements tqb, kp7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final wqb c;
    public final long d;
    public final m8b e;
    public final ArrayList f;
    public final ArrayList h;
    public final ur0 n;
    public final wlc r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public ks0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = hm.q.y;
        this.E = Utilities.j(rha.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        wqb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(brb.v(brb.v0(brb.d6, resourceProvider), brb.p1(0.04f, brb.v0(brb.G6, resourceProvider))));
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
        m8b m8bVar = (m8b) longSparseArray2.get(j);
        if (m8bVar == null) {
            m8b m8bVar2 = new m8b(currentAccount, j, "", null);
            longSparseArray2.put(j, m8bVar2);
            m8bVar = m8bVar2;
        }
        this.e = m8bVar;
        wia wiaVar = (wia) this;
        ur0 ur0Var = new ur0(wiaVar, context);
        this.n = ur0Var;
        ur0Var.setAllowDisallowInterceptTouch(true);
        ur0Var.setAdapter(new bo0((byte) 1, context, wiaVar));
        addView(ur0Var, dve.e(-1, -1, 119));
        wlc l = ur0Var.l(9, true);
        this.r = l;
        l.r = 12;
        l.setPreTabClick(new zg0(wiaVar, (byte) 11));
        addView(l, dve.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            o22 o22Var = new o22(eVar.getParentActivity(), eVar, false, false, false, this.c);
            o22Var.u1(1, false);
            o22Var.Q2 = true;
            o22Var.P2 = false;
            o22Var.g3.setText(nd6.M0(2131752054, null));
            o22Var.d2.getClass();
            ChatAttachAlertPhotoLayout.i0();
            o22Var.W3 = new oz6(this, o22Var, str, (byte) 10);
            o22Var.a1();
            o22Var.show();
        }
    }

    public final void b(String str) {
        m8b m8bVar;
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
                m8bVar = (m8b) arrayList.get(i);
                if (m8bVar != null && TextUtils.equals(m8bVar.E, str)) {
                    break;
                }
                i++;
            } else {
                m8bVar = null;
                break;
            }
        }
        if (m8bVar != null) {
            ArrayList arrayList2 = m8bVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = ye7.t1(i2).p1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((s67) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(ye7.o5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.e(-1, 0);
    }

    public abstract boolean c(s67 s67Var);

    public final boolean d() {
        m8b m8bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof gs0) && (m8bVar = ((gs0) currentView).a) != null) {
            ArrayList arrayList = m8bVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((s67) arrayList.get(i))) {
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
        int i3 = op7.A5;
        ur0 ur0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            m8b m8bVar = this.e;
            if (obj == m8bVar) {
                i(true);
                View[] viewPages2 = ur0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof gs0) {
                        gs0 gs0Var = (gs0) view;
                        if (gs0Var.a == m8bVar) {
                            gs0Var.w.f();
                        }
                    }
                    i4++;
                }
            } else if (this.f.indexOf(obj) >= 0) {
                for (View view2 : ur0Var.getViewPages()) {
                    if (view2 instanceof gs0) {
                        gs0 gs0Var2 = (gs0) view2;
                        if (gs0Var2.a == objArr[0]) {
                            gs0Var2.w.f();
                        }
                    }
                }
            }
        } else if (i == op7.y5) {
            i(true);
            View[] viewPages3 = ur0Var.getViewPages();
            int length2 = viewPages3.length;
            while (i4 < length2) {
                View view3 = viewPages3[i4];
                if (view3 instanceof gs0) {
                    ((gs0) view3).w.f();
                }
                i4++;
            }
        }
    }

    public abstract boolean e(s67 s67Var);

    public final void f() {
        m8b m8bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof gs0) && (m8bVar = ((gs0) currentView).a) != null) {
            ArrayList arrayList = m8bVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((s67) arrayList.get(i))) {
                    e((s67) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(s67 s67Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof gs0) {
            m8b m8bVar = ((gs0) currentView).a;
            if (m8bVar != null) {
                ArrayList arrayList = m8bVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    s67 s67Var = (s67) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = s67Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (s67.J4(messageMedia.document)) {
                            i2++;
                        } else if (s67Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return nd6.M0(2131752966, null);
            }
            if (i > 0) {
                sb.append(nd6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(nd6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        m8b m8bVar;
        ur0 ur0Var = this.n;
        View[] viewPages = ur0Var.getViewPages();
        if (Math.abs(ur0Var.getCurrentPosition() - ur0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof gs0) && (m8bVar = ((gs0) view).a) != null) {
            return m8bVar.E;
        }
        return null;
    }

    public m8b getCurrentList() {
        m8b m8bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof gs0) && (m8bVar = ((gs0) currentView).a) != null) {
            return m8bVar;
        }
        return null;
    }

    public u99 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof gs0) {
            return ((gs0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        m8b m8bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof gs0) && (m8bVar = ((gs0) currentView).a) != null) {
            return m8bVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        m8b m8bVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof gs0) && (m8bVar = ((gs0) currentView).a) != null) {
            ArrayList arrayList = m8bVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((s67) arrayList.get(i))) {
                    g((s67) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        m8b m8bVar;
        zab zabVar;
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
        z8b P1 = ye7.t1(this.b).P1();
        long j = this.d;
        ArrayList E = P1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                y8b y8bVar = (y8b) obj2;
                if (y8bVar != null && (zabVar = y8bVar.c) != null && zabVar.J0 == j && !TextUtils.isEmpty(zabVar.K0) && !arrayList.contains(zabVar.K0)) {
                    arrayList.add(zabVar.K0);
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
                    if (TextUtils.equals(((m8b) arrayList4.get(i4)).E, str2)) {
                        m8bVar = (m8b) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    m8bVar = null;
                    break;
                }
            }
            if (m8bVar == null) {
                m8b m8bVar2 = new m8b(this.b, this.d, str2, null);
                m8bVar2.H(null);
                m8bVar = m8bVar2;
            }
            arrayList3.add(m8bVar);
        }
        ur0 ur0Var = this.n;
        ur0Var.m(true);
        SpannableString spannableString = new SpannableString("+ ".concat(nd6.M0(2131746406, null)));
        do2 do2Var = new do2(2131232156, 0);
        do2Var.I = 0.9f;
        do2Var.J = 0.9f;
        do2Var.H = 0.85f;
        spannableString.setSpan(do2Var, 0, 1, 33);
        wlc wlcVar = this.r;
        wlcVar.a(-1, spannableString);
        wlcVar.y.f();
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
            wlcVar.setTranslationY(hm.L(f));
            if (z2) {
                f3 = 42.0f;
            }
            ur0Var.setTranslationY(hm.L(f3));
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
        this.y.setInterpolator(r53.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof gs0) {
            gs0 gs0Var = (gs0) currentView;
            yr0 yr0Var = gs0Var.f;
            for (int i = 0; i < yr0Var.getChildCount(); i++) {
                View childAt = yr0Var.getChildAt(i);
                if (childAt instanceof dma) {
                    dma dmaVar = (dma) childAt;
                    dmaVar.i(gs0Var.a0.c(dmaVar.getMessageObject()), true);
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
        op7.f(i).b(this, op7.A5);
        op7.f(i).b(this, op7.y5);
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
        op7.f(i).n(this, op7.A5);
        op7.f(i).n(this, op7.y5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof gs0) {
                    ((gs0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        wqb wqbVar = this.c;
        try {
            setBackgroundColor(brb.v(brb.v0(brb.d6, wqbVar), brb.p1(0.04f, brb.v0(brb.G6, wqbVar))));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

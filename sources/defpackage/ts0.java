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
public abstract class ts0 extends FrameLayout implements zxb, qv7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final cyb c;
    public final long d;
    public final rfb e;
    public final ArrayList f;
    public final ArrayList h;
    public final ds0 n;
    public final gtc r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public ts0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = bm.q.y;
        this.E = Utilities.j(joa.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        cyb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(gyb.s(gyb.u0(gyb.X5, resourceProvider), gyb.p1(0.04f, gyb.u0(gyb.A6, resourceProvider))));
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
        rfb rfbVar = (rfb) longSparseArray2.get(j);
        if (rfbVar == null) {
            rfb rfbVar2 = new rfb(currentAccount, j, "", null);
            longSparseArray2.put(j, rfbVar2);
            rfbVar = rfbVar2;
        }
        this.e = rfbVar;
        npa npaVar = (npa) this;
        ds0 ds0Var = new ds0(npaVar, context);
        this.n = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        ds0Var.setAdapter(new ko0((byte) 1, context, npaVar));
        addView(ds0Var, l3f.e(-1, -1, 119));
        gtc l = ds0Var.l(9, true);
        this.r = l;
        l.r = 12;
        l.setPreTabClick(new mh0(npaVar, (byte) 10));
        addView(l, l3f.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            b32 b32Var = new b32(eVar.getParentActivity(), eVar, false, false, false, this.c);
            b32Var.X0(1, false);
            b32Var.c2 = true;
            b32Var.b2 = false;
            b32Var.v2.setText(ki6.M0(2131752080, null));
            b32Var.p1.getClass();
            ChatAttachAlertPhotoLayout.E0();
            b32Var.d3 = new y37(this, b32Var, str, (byte) 10);
            b32Var.v0();
            b32Var.show();
        }
    }

    public final void b(String str) {
        rfb rfbVar;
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
                rfbVar = (rfb) arrayList.get(i);
                if (rfbVar != null && TextUtils.equals(rfbVar.E, str)) {
                    break;
                }
                i++;
            } else {
                rfbVar = null;
                break;
            }
        }
        if (rfbVar != null) {
            ArrayList arrayList2 = rfbVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = oj7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((db7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(oj7.o5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(db7 db7Var);

    public final boolean d() {
        rfb rfbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ps0) && (rfbVar = ((ps0) currentView).a) != null) {
            ArrayList arrayList = rfbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((db7) arrayList.get(i))) {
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
        int i3 = uv7.C5;
        ds0 ds0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            rfb rfbVar = this.e;
            if (obj == rfbVar) {
                i(true);
                View[] viewPages2 = ds0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof ps0) {
                        ps0 ps0Var = (ps0) view;
                        if (ps0Var.a == rfbVar) {
                            ps0Var.w.f();
                        }
                    }
                    i4++;
                }
            } else if (this.f.indexOf(obj) >= 0) {
                for (View view2 : ds0Var.getViewPages()) {
                    if (view2 instanceof ps0) {
                        ps0 ps0Var2 = (ps0) view2;
                        if (ps0Var2.a == objArr[0]) {
                            ps0Var2.w.f();
                        }
                    }
                }
            }
        } else if (i == uv7.A5) {
            i(true);
            View[] viewPages3 = ds0Var.getViewPages();
            int length2 = viewPages3.length;
            while (i4 < length2) {
                View view3 = viewPages3[i4];
                if (view3 instanceof ps0) {
                    ((ps0) view3).w.f();
                }
                i4++;
            }
        }
    }

    public abstract boolean e(db7 db7Var);

    public final void f() {
        rfb rfbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ps0) && (rfbVar = ((ps0) currentView).a) != null) {
            ArrayList arrayList = rfbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((db7) arrayList.get(i))) {
                    e((db7) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(db7 db7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ps0) {
            rfb rfbVar = ((ps0) currentView).a;
            if (rfbVar != null) {
                ArrayList arrayList = rfbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    db7 db7Var = (db7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = db7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (db7.M4(messageMedia.document)) {
                            i2++;
                        } else if (db7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return ki6.M0(2131752992, null);
            }
            if (i > 0) {
                sb.append(ki6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ki6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        rfb rfbVar;
        ds0 ds0Var = this.n;
        View[] viewPages = ds0Var.getViewPages();
        if (Math.abs(ds0Var.getCurrentPosition() - ds0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof ps0) && (rfbVar = ((ps0) view).a) != null) {
            return rfbVar.E;
        }
        return null;
    }

    public rfb getCurrentList() {
        rfb rfbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ps0) && (rfbVar = ((ps0) currentView).a) != null) {
            return rfbVar;
        }
        return null;
    }

    public gg9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ps0) {
            return ((ps0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        rfb rfbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ps0) && (rfbVar = ((ps0) currentView).a) != null) {
            return rfbVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        rfb rfbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof ps0) && (rfbVar = ((ps0) currentView).a) != null) {
            ArrayList arrayList = rfbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((db7) arrayList.get(i))) {
                    g((db7) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        rfb rfbVar;
        iib iibVar;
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
        egb O1 = oj7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                dgb dgbVar = (dgb) obj2;
                if (dgbVar != null && (iibVar = dgbVar.c) != null && iibVar.J0 == j && !TextUtils.isEmpty(iibVar.K0) && !arrayList.contains(iibVar.K0)) {
                    arrayList.add(iibVar.K0);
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
                    if (TextUtils.equals(((rfb) arrayList4.get(i4)).E, str2)) {
                        rfbVar = (rfb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    rfbVar = null;
                    break;
                }
            }
            if (rfbVar == null) {
                rfb rfbVar2 = new rfb(this.b, this.d, str2, null);
                rfbVar2.H(null);
                rfbVar = rfbVar2;
            }
            arrayList3.add(rfbVar);
        }
        ds0 ds0Var = this.n;
        ds0Var.m(true);
        SpannableString spannableString = new SpannableString("+ ".concat(ki6.M0(2131746353, null)));
        ip2 ip2Var = new ip2(2131232160, 0);
        ip2Var.I = 0.9f;
        ip2Var.J = 0.9f;
        ip2Var.H = 0.85f;
        spannableString.setSpan(ip2Var, 0, 1, 33);
        gtc gtcVar = this.r;
        gtcVar.a(-1, spannableString);
        gtcVar.b();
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
            gtcVar.setTranslationY(bm.M(f));
            if (z2) {
                f3 = 42.0f;
            }
            ds0Var.setTranslationY(bm.M(f3));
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
        this.y.setInterpolator(f73.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ps0) {
            ps0 ps0Var = (ps0) currentView;
            hs0 hs0Var = ps0Var.f;
            for (int i = 0; i < hs0Var.getChildCount(); i++) {
                View childAt = hs0Var.getChildAt(i);
                if (childAt instanceof wsa) {
                    wsa wsaVar = (wsa) childAt;
                    wsaVar.i(ps0Var.a0.c(wsaVar.getMessageObject()), true);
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
        uv7.f(i).b(this, uv7.C5);
        uv7.f(i).b(this, uv7.A5);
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
        uv7.f(i).n(this, uv7.C5);
        uv7.f(i).n(this, uv7.A5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof ps0) {
                    ((ps0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        cyb cybVar = this.c;
        try {
            setBackgroundColor(gyb.s(gyb.u0(gyb.X5, cybVar), gyb.p1(0.04f, gyb.u0(gyb.A6, cybVar))));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

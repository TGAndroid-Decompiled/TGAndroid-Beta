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
public abstract class vr0 extends FrameLayout implements ssb, gr7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final vsb c;
    public final long d;
    public final nab e;
    public final ArrayList f;
    public final ArrayList h;
    public final fr0 n;
    public final tnc r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public vr0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = gl.q.y;
        this.E = Utilities.j(sja.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        vsb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(zsb.v(zsb.v0(zsb.d6, resourceProvider), zsb.p1(0.04f, zsb.v0(zsb.G6, resourceProvider))));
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
        nab nabVar = (nab) longSparseArray2.get(j);
        if (nabVar == null) {
            nab nabVar2 = new nab(currentAccount, j, "", null);
            longSparseArray2.put(j, nabVar2);
            nabVar = nabVar2;
        }
        this.e = nabVar;
        xka xkaVar = (xka) this;
        fr0 fr0Var = new fr0(xkaVar, context);
        this.n = fr0Var;
        fr0Var.setAllowDisallowInterceptTouch(true);
        fr0Var.setAdapter(new mn0((byte) 1, context, xkaVar));
        addView(fr0Var, rxe.e(-1, -1, 119));
        tnc k = fr0Var.k(9, true);
        this.r = k;
        k.r = 12;
        k.setPreTabClick(new ng0(xkaVar, (byte) 10));
        addView(k, rxe.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            j22 j22Var = new j22(eVar.getParentActivity(), eVar, false, false, false, this.c);
            j22Var.X0(1, false);
            j22Var.c2 = true;
            j22Var.b2 = false;
            j22Var.v2.setText(ue6.M0(2131752078, null));
            j22Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            j22Var.d3 = new u07(this, j22Var, str, (byte) 10);
            j22Var.v0();
            j22Var.show();
        }
    }

    public final void b(String str) {
        nab nabVar;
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
                nabVar = (nab) arrayList.get(i);
                if (nabVar != null && TextUtils.equals(nabVar.E, str)) {
                    break;
                }
                i++;
            } else {
                nabVar = null;
                break;
            }
        }
        if (nabVar != null) {
            ArrayList arrayList2 = nabVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = fg7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((z77) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(fg7.n5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.e(-1, 0);
    }

    public abstract boolean c(z77 z77Var);

    public final boolean d() {
        nab nabVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof rr0) && (nabVar = ((rr0) currentView).a) != null) {
            ArrayList arrayList = nabVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((z77) arrayList.get(i))) {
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
        int i3 = kr7.A5;
        fr0 fr0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            nab nabVar = this.e;
            if (obj == nabVar) {
                i(true);
                View[] viewPages2 = fr0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof rr0) {
                        rr0 rr0Var = (rr0) view;
                        if (rr0Var.a == nabVar) {
                            rr0Var.w.f();
                        }
                    }
                    i4++;
                }
            } else if (this.f.indexOf(obj) >= 0) {
                for (View view2 : fr0Var.getViewPages()) {
                    if (view2 instanceof rr0) {
                        rr0 rr0Var2 = (rr0) view2;
                        if (rr0Var2.a == objArr[0]) {
                            rr0Var2.w.f();
                        }
                    }
                }
            }
        } else if (i == kr7.y5) {
            i(true);
            View[] viewPages3 = fr0Var.getViewPages();
            int length2 = viewPages3.length;
            while (i4 < length2) {
                View view3 = viewPages3[i4];
                if (view3 instanceof rr0) {
                    ((rr0) view3).w.f();
                }
                i4++;
            }
        }
    }

    public abstract boolean e(z77 z77Var);

    public final void f() {
        nab nabVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof rr0) && (nabVar = ((rr0) currentView).a) != null) {
            ArrayList arrayList = nabVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((z77) arrayList.get(i))) {
                    e((z77) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(z77 z77Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof rr0) {
            nab nabVar = ((rr0) currentView).a;
            if (nabVar != null) {
                ArrayList arrayList = nabVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    z77 z77Var = (z77) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = z77Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (z77.J4(messageMedia.document)) {
                            i2++;
                        } else if (z77Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return ue6.M0(2131752990, null);
            }
            if (i > 0) {
                sb.append(ue6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ue6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        nab nabVar;
        fr0 fr0Var = this.n;
        View[] viewPages = fr0Var.getViewPages();
        if (Math.abs(fr0Var.getCurrentPosition() - fr0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof rr0) && (nabVar = ((rr0) view).a) != null) {
            return nabVar.E;
        }
        return null;
    }

    public nab getCurrentList() {
        nab nabVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof rr0) && (nabVar = ((rr0) currentView).a) != null) {
            return nabVar;
        }
        return null;
    }

    public qb9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof rr0) {
            return ((rr0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        nab nabVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof rr0) && (nabVar = ((rr0) currentView).a) != null) {
            return nabVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        nab nabVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof rr0) && (nabVar = ((rr0) currentView).a) != null) {
            ArrayList arrayList = nabVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((z77) arrayList.get(i))) {
                    g((z77) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        nab nabVar;
        zcb zcbVar;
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
        abb O1 = fg7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                zab zabVar = (zab) obj2;
                if (zabVar != null && (zcbVar = zabVar.c) != null && zcbVar.J0 == j && !TextUtils.isEmpty(zcbVar.K0) && !arrayList.contains(zcbVar.K0)) {
                    arrayList.add(zcbVar.K0);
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
                    if (TextUtils.equals(((nab) arrayList4.get(i4)).E, str2)) {
                        nabVar = (nab) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    nabVar = null;
                    break;
                }
            }
            if (nabVar == null) {
                nab nabVar2 = new nab(this.b, this.d, str2, null);
                nabVar2.H(null);
                nabVar = nabVar2;
            }
            arrayList3.add(nabVar);
        }
        fr0 fr0Var = this.n;
        fr0Var.l(true);
        SpannableString spannableString = new SpannableString("+ ".concat(ue6.M0(2131746430, null)));
        zn2 zn2Var = new zn2(2131232158, 0);
        zn2Var.I = 0.9f;
        zn2Var.J = 0.9f;
        zn2Var.H = 0.85f;
        spannableString.setSpan(zn2Var, 0, 1, 33);
        tnc tncVar = this.r;
        tncVar.a(-1, spannableString);
        tncVar.y.f();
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
            tncVar.setTranslationY(gl.M(f));
            if (z2) {
                f3 = 42.0f;
            }
            fr0Var.setTranslationY(gl.M(f3));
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
        this.y.setInterpolator(q53.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof rr0) {
            rr0 rr0Var = (rr0) currentView;
            jr0 jr0Var = rr0Var.f;
            for (int i = 0; i < jr0Var.getChildCount(); i++) {
                View childAt = jr0Var.getChildAt(i);
                if (childAt instanceof foa) {
                    foa foaVar = (foa) childAt;
                    foaVar.i(rr0Var.a0.c(foaVar.getMessageObject()), true);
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
        kr7.f(i).b(this, kr7.A5);
        kr7.f(i).b(this, kr7.y5);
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
        kr7.f(i).n(this, kr7.A5);
        kr7.f(i).n(this, kr7.y5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof rr0) {
                    ((rr0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        vsb vsbVar = this.c;
        try {
            setBackgroundColor(zsb.v(zsb.v0(zsb.d6, vsbVar), zsb.p1(0.04f, zsb.v0(zsb.G6, vsbVar))));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

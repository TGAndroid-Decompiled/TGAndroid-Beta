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
public abstract class vr0 extends FrameLayout implements vsb, jr7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final ysb c;
    public final long d;
    public final qab e;
    public final ArrayList f;
    public final ArrayList h;
    public final fr0 n;
    public final wnc r;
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
        this.E = Utilities.j(vja.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        ysb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(ctb.v(ctb.v0(ctb.d6, resourceProvider), ctb.p1(0.04f, ctb.v0(ctb.G6, resourceProvider))));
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
        qab qabVar = (qab) longSparseArray2.get(j);
        if (qabVar == null) {
            qab qabVar2 = new qab(currentAccount, j, "", null);
            longSparseArray2.put(j, qabVar2);
            qabVar = qabVar2;
        }
        this.e = qabVar;
        ala alaVar = (ala) this;
        fr0 fr0Var = new fr0(alaVar, context);
        this.n = fr0Var;
        fr0Var.setAllowDisallowInterceptTouch(true);
        fr0Var.setAdapter(new mn0((byte) 1, context, alaVar));
        addView(fr0Var, uxe.e(-1, -1, 119));
        wnc k = fr0Var.k(9, true);
        this.r = k;
        k.r = 12;
        k.setPreTabClick(new ng0(alaVar, (byte) 10));
        addView(k, uxe.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            j22 j22Var = new j22(eVar.getParentActivity(), eVar, false, false, false, this.c);
            j22Var.X0(1, false);
            j22Var.c2 = true;
            j22Var.b2 = false;
            j22Var.v2.setText(ve6.M0(2131752078, null));
            j22Var.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            j22Var.d3 = new v07(this, j22Var, str, (byte) 10);
            j22Var.v0();
            j22Var.show();
        }
    }

    public final void b(String str) {
        qab qabVar;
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
                qabVar = (qab) arrayList.get(i);
                if (qabVar != null && TextUtils.equals(qabVar.E, str)) {
                    break;
                }
                i++;
            } else {
                qabVar = null;
                break;
            }
        }
        if (qabVar != null) {
            ArrayList arrayList2 = qabVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = fg7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((a87) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(fg7.n5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.e(-1, 0);
    }

    public abstract boolean c(a87 a87Var);

    public final boolean d() {
        qab qabVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof rr0) && (qabVar = ((rr0) currentView).a) != null) {
            ArrayList arrayList = qabVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((a87) arrayList.get(i))) {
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
        int i3 = nr7.A5;
        fr0 fr0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            qab qabVar = this.e;
            if (obj == qabVar) {
                i(true);
                View[] viewPages2 = fr0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof rr0) {
                        rr0 rr0Var = (rr0) view;
                        if (rr0Var.a == qabVar) {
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
        } else if (i == nr7.y5) {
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

    public abstract boolean e(a87 a87Var);

    public final void f() {
        qab qabVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof rr0) && (qabVar = ((rr0) currentView).a) != null) {
            ArrayList arrayList = qabVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((a87) arrayList.get(i))) {
                    e((a87) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(a87 a87Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof rr0) {
            qab qabVar = ((rr0) currentView).a;
            if (qabVar != null) {
                ArrayList arrayList = qabVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    a87 a87Var = (a87) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = a87Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (a87.J4(messageMedia.document)) {
                            i2++;
                        } else if (a87Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return ve6.M0(2131752990, null);
            }
            if (i > 0) {
                sb.append(ve6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ve6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        qab qabVar;
        fr0 fr0Var = this.n;
        View[] viewPages = fr0Var.getViewPages();
        if (Math.abs(fr0Var.getCurrentPosition() - fr0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof rr0) && (qabVar = ((rr0) view).a) != null) {
            return qabVar.E;
        }
        return null;
    }

    public qab getCurrentList() {
        qab qabVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof rr0) && (qabVar = ((rr0) currentView).a) != null) {
            return qabVar;
        }
        return null;
    }

    public tb9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof rr0) {
            return ((rr0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        qab qabVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof rr0) && (qabVar = ((rr0) currentView).a) != null) {
            return qabVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        qab qabVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof rr0) && (qabVar = ((rr0) currentView).a) != null) {
            ArrayList arrayList = qabVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((a87) arrayList.get(i))) {
                    g((a87) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        qab qabVar;
        cdb cdbVar;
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
        dbb O1 = fg7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                cbb cbbVar = (cbb) obj2;
                if (cbbVar != null && (cdbVar = cbbVar.c) != null && cdbVar.J0 == j && !TextUtils.isEmpty(cdbVar.K0) && !arrayList.contains(cdbVar.K0)) {
                    arrayList.add(cdbVar.K0);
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
                    if (TextUtils.equals(((qab) arrayList4.get(i4)).E, str2)) {
                        qabVar = (qab) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    qabVar = null;
                    break;
                }
            }
            if (qabVar == null) {
                qab qabVar2 = new qab(this.b, this.d, str2, null);
                qabVar2.H(null);
                qabVar = qabVar2;
            }
            arrayList3.add(qabVar);
        }
        fr0 fr0Var = this.n;
        fr0Var.l(true);
        SpannableString spannableString = new SpannableString("+ ".concat(ve6.M0(2131746430, null)));
        zn2 zn2Var = new zn2(2131232158, 0);
        zn2Var.I = 0.9f;
        zn2Var.J = 0.9f;
        zn2Var.H = 0.85f;
        spannableString.setSpan(zn2Var, 0, 1, 33);
        wnc wncVar = this.r;
        wncVar.a(-1, spannableString);
        wncVar.y.f();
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
            wncVar.setTranslationY(gl.M(f));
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
                if (childAt instanceof ioa) {
                    ioa ioaVar = (ioa) childAt;
                    ioaVar.i(rr0Var.a0.c(ioaVar.getMessageObject()), true);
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
        nr7.f(i).b(this, nr7.A5);
        nr7.f(i).b(this, nr7.y5);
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
        nr7.f(i).n(this, nr7.A5);
        nr7.f(i).n(this, nr7.y5);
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
        ysb ysbVar = this.c;
        try {
            setBackgroundColor(ctb.v(ctb.v0(ctb.d6, ysbVar), ctb.p1(0.04f, ctb.v0(ctb.G6, ysbVar))));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

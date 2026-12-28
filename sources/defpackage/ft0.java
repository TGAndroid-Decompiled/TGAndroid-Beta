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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public abstract class ft0 extends FrameLayout implements tie, uv7 {
    public static LongSparseArray I;
    public static LongSparseArray J;
    public static final int[] K = {2, 3, 4, 5, 6};
    public int H;
    public final e a;
    public final int b;
    public final wie c;
    public final long d;
    public final qdb e;
    public final ArrayList f;
    public final ArrayList h;
    public final qs0 n;
    public final sff r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public ft0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = nm.q.y;
        this.H = Utilities.j(fna.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        wie resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(aje.s(aje.u0(aje.X5, resourceProvider), aje.q1(0.04f, aje.u0(aje.A6, resourceProvider))));
        LongSparseArray longSparseArray = J;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            J = longSparseArray;
        }
        long j2 = currentAccount;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j2);
        if (longSparseArray2 == null) {
            LongSparseArray longSparseArray3 = J;
            LongSparseArray longSparseArray4 = new LongSparseArray();
            longSparseArray3.put(j2, longSparseArray4);
            longSparseArray2 = longSparseArray4;
        }
        qdb qdbVar = (qdb) longSparseArray2.get(j);
        if (qdbVar == null) {
            qdb qdbVar2 = new qdb(currentAccount, j, "", null);
            longSparseArray2.put(j, qdbVar2);
            qdbVar = qdbVar2;
        }
        this.e = qdbVar;
        koa koaVar = (koa) this;
        qs0 qs0Var = new qs0(koaVar, context);
        this.n = qs0Var;
        qs0Var.setAllowDisallowInterceptTouch(true);
        qs0Var.setAdapter(new ap0((byte) 1, context, koaVar));
        addView(qs0Var, nqh.e(-1, -1, 119));
        sff l = qs0Var.l(9, true);
        this.r = l;
        l.r = 12;
        l.setPreTabClick(new ag0(koaVar, (byte) 12));
        addView(l, nqh.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            v22 v22Var = new v22(eVar.getParentActivity(), eVar, false, false, false, this.c);
            v22Var.X0(1, false);
            v22Var.f2 = true;
            v22Var.e2 = false;
            v22Var.y2.setText(ki6.M0(2131752044, null));
            v22Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            v22Var.g3 = new w37(this, v22Var, str, (byte) 11);
            v22Var.v0();
            v22Var.show();
        }
    }

    public final void b(String str) {
        qdb qdbVar;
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
                qdbVar = (qdb) arrayList.get(i);
                if (qdbVar != null && TextUtils.equals(qdbVar.E, str)) {
                    break;
                }
                i++;
            } else {
                qdbVar = null;
                break;
            }
        }
        if (qdbVar != null) {
            ArrayList arrayList2 = qdbVar.i;
            ipd ipdVar = new ipd();
            int i2 = this.b;
            ipdVar.bot = gj7.w1(i2).s1(this.d);
            ipdVar.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((xa7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    ipdVar.media.add(gj7.u5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(ipdVar, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(xa7 xa7Var);

    public final boolean d() {
        qdb qdbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof bt0) && (qdbVar = ((bt0) currentView).a) != null) {
            ArrayList arrayList = qdbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((xa7) arrayList.get(i))) {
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
        int i3 = yv7.G5;
        qs0 qs0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            qdb qdbVar = this.e;
            if (obj == qdbVar) {
                i(true);
                View[] viewPages2 = qs0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof bt0) {
                        bt0 bt0Var = (bt0) view;
                        if (bt0Var.a == qdbVar) {
                            bt0Var.n.f();
                        }
                    }
                    i4++;
                }
            } else if (this.f.indexOf(obj) >= 0) {
                for (View view2 : qs0Var.getViewPages()) {
                    if (view2 instanceof bt0) {
                        bt0 bt0Var2 = (bt0) view2;
                        if (bt0Var2.a == objArr[0]) {
                            bt0Var2.n.f();
                        }
                    }
                }
            }
        } else if (i == yv7.E5) {
            i(true);
            View[] viewPages3 = qs0Var.getViewPages();
            int length2 = viewPages3.length;
            while (i4 < length2) {
                View view3 = viewPages3[i4];
                if (view3 instanceof bt0) {
                    ((bt0) view3).n.f();
                }
                i4++;
            }
        }
    }

    public abstract boolean e(xa7 xa7Var);

    public final void f() {
        qdb qdbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof bt0) && (qdbVar = ((bt0) currentView).a) != null) {
            ArrayList arrayList = qdbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((xa7) arrayList.get(i))) {
                    e((xa7) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(xa7 xa7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof bt0) {
            qdb qdbVar = ((bt0) currentView).a;
            if (qdbVar != null) {
                ArrayList arrayList = qdbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    xa7 xa7Var = (xa7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = xa7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (xa7.X4(messageMedia.document)) {
                            i2++;
                        } else if (xa7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return ki6.M0(2131752960, null);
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
        qdb qdbVar;
        qs0 qs0Var = this.n;
        View[] viewPages = qs0Var.getViewPages();
        if (Math.abs(qs0Var.getCurrentPosition() - qs0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof bt0) && (qdbVar = ((bt0) view).a) != null) {
            return qdbVar.E;
        }
        return null;
    }

    public qdb getCurrentList() {
        qdb qdbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof bt0) && (qdbVar = ((bt0) currentView).a) != null) {
            return qdbVar;
        }
        return null;
    }

    public kf9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof bt0) {
            return ((bt0) currentView).c;
        }
        return null;
    }

    public int getItemsCount() {
        qdb qdbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof bt0) && (qdbVar = ((bt0) currentView).a) != null) {
            return qdbVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        qdb qdbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof bt0) && (qdbVar = ((bt0) currentView).a) != null) {
            ArrayList arrayList = qdbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((xa7) arrayList.get(i))) {
                    g((xa7) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        qdb qdbVar;
        kgb kgbVar;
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
        deb S1 = gj7.w1(this.b).S1();
        long j = this.d;
        ArrayList E = S1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                ceb cebVar = (ceb) obj2;
                if (cebVar != null && (kgbVar = cebVar.c) != null && kgbVar.J0 == j && !TextUtils.isEmpty(kgbVar.K0) && !arrayList.contains(kgbVar.K0)) {
                    arrayList.add(kgbVar.K0);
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
                    if (TextUtils.equals(((qdb) arrayList4.get(i4)).E, str2)) {
                        qdbVar = (qdb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    qdbVar = null;
                    break;
                }
            }
            if (qdbVar == null) {
                qdb qdbVar2 = new qdb(this.b, this.d, str2, null);
                qdbVar2.H(null);
                qdbVar = qdbVar2;
            }
            arrayList3.add(qdbVar);
        }
        qs0 qs0Var = this.n;
        qs0Var.n(true);
        SpannableString spannableString = new SpannableString("+ ".concat(ki6.M0(2131746275, null)));
        so2 so2Var = new so2(2131232165, 0);
        so2Var.L = 0.9f;
        so2Var.M = 0.9f;
        so2Var.K = 0.85f;
        spannableString.setSpan(so2Var, 0, 1, 33);
        sff sffVar = this.r;
        sffVar.a(-1, spannableString);
        sffVar.b();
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
            sffVar.setTranslationY(nm.M(f));
            if (z2) {
                f3 = 42.0f;
            }
            qs0Var.setTranslationY(nm.M(f3));
            return;
        }
        float f4 = this.x;
        if (!z2) {
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new f0(this, (byte) 19));
        this.y.addListener(new y7(this, z2, (byte) 6));
        this.y.setDuration(320L);
        this.y.setInterpolator(h63.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof bt0) {
            bt0 bt0Var = (bt0) currentView;
            us0 us0Var = bt0Var.c;
            for (int i = 0; i < us0Var.getChildCount(); i++) {
                View childAt = us0Var.getChildAt(i);
                if (childAt instanceof xqa) {
                    xqa xqaVar = (xqa) childAt;
                    xqaVar.j(bt0Var.J.c(xqaVar.getMessageObject()), true);
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LongSparseArray longSparseArray = I;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            I = longSparseArray;
        }
        int i = this.b;
        long j = i;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            LongSparseArray longSparseArray3 = I;
            LongSparseArray longSparseArray4 = new LongSparseArray();
            longSparseArray3.put(j, longSparseArray4);
            longSparseArray2 = longSparseArray4;
        }
        longSparseArray2.put(this.d, this);
        yv7.f(i).b(this, yv7.G5);
        yv7.f(i).b(this, yv7.E5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LongSparseArray longSparseArray = I;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            I = longSparseArray;
        }
        int i = this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(i);
        if (longSparseArray2 != null) {
            longSparseArray2.remove(this.d);
        }
        yv7.f(i).n(this, yv7.G5);
        yv7.f(i).n(this, yv7.E5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof bt0) {
                    ((bt0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        wie wieVar = this.c;
        try {
            setBackgroundColor(aje.s(aje.u0(aje.X5, wieVar), aje.q1(0.04f, aje.u0(aje.A6, wieVar))));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

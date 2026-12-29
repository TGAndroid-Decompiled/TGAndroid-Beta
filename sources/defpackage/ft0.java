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
public abstract class ft0 extends FrameLayout implements rle, ax7 {
    public static LongSparseArray I;
    public static LongSparseArray J;
    public static final int[] K = {2, 3, 4, 5, 6};
    public int H;
    public final e a;
    public final int b;
    public final ule c;
    public final long d;
    public final jfb e;
    public final ArrayList f;
    public final ArrayList h;
    public final qs0 n;
    public final pjf r;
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
        this.H = Utilities.j(apa.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        ule resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(yle.s(yle.u0(yle.X5, resourceProvider), yle.q1(0.04f, yle.u0(yle.A6, resourceProvider))));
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
        jfb jfbVar = (jfb) longSparseArray2.get(j);
        if (jfbVar == null) {
            jfb jfbVar2 = new jfb(currentAccount, j, "", null);
            longSparseArray2.put(j, jfbVar2);
            jfbVar = jfbVar2;
        }
        this.e = jfbVar;
        dqa dqaVar = (dqa) this;
        qs0 qs0Var = new qs0(dqaVar, context);
        this.n = qs0Var;
        qs0Var.setAllowDisallowInterceptTouch(true);
        qs0Var.setAdapter(new ap0((byte) 1, context, dqaVar));
        addView(qs0Var, euh.e(-1, -1, 119));
        pjf l = qs0Var.l(9, true);
        this.r = l;
        l.r = 12;
        l.setPreTabClick(new ag0(dqaVar, (byte) 12));
        addView(l, euh.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            w22 w22Var = new w22(eVar.getParentActivity(), eVar, false, false, false, this.c);
            w22Var.X0(1, false);
            w22Var.f2 = true;
            w22Var.e2 = false;
            w22Var.y2.setText(fj6.M0(2131752044, null));
            w22Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            w22Var.g3 = new d57(this, w22Var, str, (byte) 11);
            w22Var.v0();
            w22Var.show();
        }
    }

    public final void b(String str) {
        jfb jfbVar;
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
                jfbVar = (jfb) arrayList.get(i);
                if (jfbVar != null && TextUtils.equals(jfbVar.E, str)) {
                    break;
                }
                i++;
            } else {
                jfbVar = null;
                break;
            }
        }
        if (jfbVar != null) {
            ArrayList arrayList2 = jfbVar.i;
            dsd dsdVar = new dsd();
            int i2 = this.b;
            dsdVar.bot = mk7.w1(i2).s1(this.d);
            dsdVar.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((dc7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    dsdVar.media.add(mk7.s5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(dsdVar, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(dc7 dc7Var);

    public final boolean d() {
        jfb jfbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof bt0) && (jfbVar = ((bt0) currentView).a) != null) {
            ArrayList arrayList = jfbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((dc7) arrayList.get(i))) {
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
        int i3 = ex7.G5;
        qs0 qs0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            jfb jfbVar = this.e;
            if (obj == jfbVar) {
                i(true);
                View[] viewPages2 = qs0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof bt0) {
                        bt0 bt0Var = (bt0) view;
                        if (bt0Var.a == jfbVar) {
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
        } else if (i == ex7.E5) {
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

    public abstract boolean e(dc7 dc7Var);

    public final void f() {
        jfb jfbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof bt0) && (jfbVar = ((bt0) currentView).a) != null) {
            ArrayList arrayList = jfbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((dc7) arrayList.get(i))) {
                    e((dc7) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(dc7 dc7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof bt0) {
            jfb jfbVar = ((bt0) currentView).a;
            if (jfbVar != null) {
                ArrayList arrayList = jfbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    dc7 dc7Var = (dc7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = dc7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (dc7.Y4(messageMedia.document)) {
                            i2++;
                        } else if (dc7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return fj6.M0(2131752960, null);
            }
            if (i > 0) {
                sb.append(fj6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fj6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        jfb jfbVar;
        qs0 qs0Var = this.n;
        View[] viewPages = qs0Var.getViewPages();
        if (Math.abs(qs0Var.getCurrentPosition() - qs0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof bt0) && (jfbVar = ((bt0) view).a) != null) {
            return jfbVar.E;
        }
        return null;
    }

    public jfb getCurrentList() {
        jfb jfbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof bt0) && (jfbVar = ((bt0) currentView).a) != null) {
            return jfbVar;
        }
        return null;
    }

    public ch9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof bt0) {
            return ((bt0) currentView).c;
        }
        return null;
    }

    public int getItemsCount() {
        jfb jfbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof bt0) && (jfbVar = ((bt0) currentView).a) != null) {
            return jfbVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        jfb jfbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof bt0) && (jfbVar = ((bt0) currentView).a) != null) {
            ArrayList arrayList = jfbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((dc7) arrayList.get(i))) {
                    g((dc7) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        jfb jfbVar;
        fib fibVar;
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
        xfb S1 = mk7.w1(this.b).S1();
        long j = this.d;
        ArrayList E = S1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                wfb wfbVar = (wfb) obj2;
                if (wfbVar != null && (fibVar = wfbVar.c) != null && fibVar.J0 == j && !TextUtils.isEmpty(fibVar.K0) && !arrayList.contains(fibVar.K0)) {
                    arrayList.add(fibVar.K0);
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
                    if (TextUtils.equals(((jfb) arrayList4.get(i4)).E, str2)) {
                        jfbVar = (jfb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    jfbVar = null;
                    break;
                }
            }
            if (jfbVar == null) {
                jfb jfbVar2 = new jfb(this.b, this.d, str2, null);
                jfbVar2.H(null);
                jfbVar = jfbVar2;
            }
            arrayList3.add(jfbVar);
        }
        qs0 qs0Var = this.n;
        qs0Var.n(true);
        SpannableString spannableString = new SpannableString("+ ".concat(fj6.M0(2131746242, null)));
        to2 to2Var = new to2(2131232165, 0);
        to2Var.L = 0.9f;
        to2Var.M = 0.9f;
        to2Var.K = 0.85f;
        spannableString.setSpan(to2Var, 0, 1, 33);
        pjf pjfVar = this.r;
        pjfVar.a(-1, spannableString);
        pjfVar.b();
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
            pjfVar.setTranslationY(nm.M(f));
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
        this.y.setInterpolator(i63.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof bt0) {
            bt0 bt0Var = (bt0) currentView;
            us0 us0Var = bt0Var.c;
            for (int i = 0; i < us0Var.getChildCount(); i++) {
                View childAt = us0Var.getChildAt(i);
                if (childAt instanceof qsa) {
                    qsa qsaVar = (qsa) childAt;
                    qsaVar.j(bt0Var.J.c(qsaVar.getMessageObject()), true);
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
        ex7.f(i).b(this, ex7.G5);
        ex7.f(i).b(this, ex7.E5);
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
        ex7.f(i).n(this, ex7.G5);
        ex7.f(i).n(this, ex7.E5);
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
        ule uleVar = this.c;
        try {
            setBackgroundColor(yle.s(yle.u0(yle.X5, uleVar), yle.q1(0.04f, yle.u0(yle.A6, uleVar))));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

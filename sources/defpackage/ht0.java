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
public abstract class ht0 extends FrameLayout implements c6c, r18 {
    public static LongSparseArray I;
    public static LongSparseArray J;
    public static final int[] K = {2, 3, 4, 5, 6};
    public int H;
    public final e a;
    public final int b;
    public final f6c c;
    public final long d;
    public final inb e;
    public final ArrayList f;
    public final ArrayList h;
    public final ts0 n;
    public final o3d r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public ht0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = cm.q.y;
        this.H = Utilities.j(hwa.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        f6c resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(j6c.s(j6c.u0(j6c.X5, resourceProvider), j6c.p1(0.04f, j6c.u0(j6c.A6, resourceProvider))));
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
        inb inbVar = (inb) longSparseArray2.get(j);
        if (inbVar == null) {
            inb inbVar2 = new inb(currentAccount, j, "", null);
            longSparseArray2.put(j, inbVar2);
            inbVar = inbVar2;
        }
        this.e = inbVar;
        lxa lxaVar = (lxa) this;
        ts0 ts0Var = new ts0(lxaVar, context);
        this.n = ts0Var;
        ts0Var.setAllowDisallowInterceptTouch(true);
        ts0Var.setAdapter(new ap0((byte) 1, context, lxaVar));
        addView(ts0Var, zdf.e(-1, -1, 119));
        o3d n = ts0Var.n(9, true);
        this.r = n;
        n.r = 12;
        n.setPreTabClick(new xh0(lxaVar, (byte) 10));
        addView(n, zdf.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar != null && eVar.getParentActivity() != null) {
            d42 d42Var = new d42(eVar.getParentActivity(), eVar, false, false, false, this.c);
            d42Var.X0(1, false);
            d42Var.f2 = true;
            d42Var.e2 = false;
            d42Var.y2.setText(on6.M0(2131752080, null));
            d42Var.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            d42Var.g3 = new p97(this, d42Var, str, (byte) 10);
            d42Var.u0();
            d42Var.show();
        }
    }

    public final void b(String str) {
        inb inbVar;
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
                inbVar = (inb) arrayList.get(i);
                if (inbVar != null && TextUtils.equals(inbVar.E, str)) {
                    break;
                }
                i++;
            } else {
                inbVar = null;
                break;
            }
        }
        if (inbVar != null) {
            ArrayList arrayList2 = inbVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = ep7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((ug7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(ep7.o5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(ug7 ug7Var);

    public final boolean d() {
        inb inbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof dt0) && (inbVar = ((dt0) currentView).a) != null) {
            ArrayList arrayList = inbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((ug7) arrayList.get(i))) {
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
        int i3 = v18.C5;
        ts0 ts0Var = this.n;
        int i4 = 0;
        if (i == i3) {
            Object obj = objArr[0];
            inb inbVar = this.e;
            if (obj == inbVar) {
                i(true);
                View[] viewPages2 = ts0Var.getViewPages();
                int length = viewPages2.length;
                while (i4 < length) {
                    View view = viewPages2[i4];
                    if (view instanceof dt0) {
                        dt0 dt0Var = (dt0) view;
                        if (dt0Var.a == inbVar) {
                            dt0Var.n.f();
                        }
                    }
                    i4++;
                }
            } else if (this.f.indexOf(obj) >= 0) {
                for (View view2 : ts0Var.getViewPages()) {
                    if (view2 instanceof dt0) {
                        dt0 dt0Var2 = (dt0) view2;
                        if (dt0Var2.a == objArr[0]) {
                            dt0Var2.n.f();
                        }
                    }
                }
            }
        } else if (i == v18.A5) {
            i(true);
            View[] viewPages3 = ts0Var.getViewPages();
            int length2 = viewPages3.length;
            while (i4 < length2) {
                View view3 = viewPages3[i4];
                if (view3 instanceof dt0) {
                    ((dt0) view3).n.f();
                }
                i4++;
            }
        }
    }

    public abstract boolean e(ug7 ug7Var);

    public final void f() {
        inb inbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof dt0) && (inbVar = ((dt0) currentView).a) != null) {
            ArrayList arrayList = inbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (!c((ug7) arrayList.get(i))) {
                    e((ug7) arrayList.get(i));
                }
            }
        }
    }

    public abstract boolean g(ug7 ug7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof dt0) {
            inb inbVar = ((dt0) currentView).a;
            if (inbVar != null) {
                ArrayList arrayList = inbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ug7 ug7Var = (ug7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = ug7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (ug7.P4(messageMedia.document)) {
                            i2++;
                        } else if (ug7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return on6.M0(2131752992, null);
            }
            if (i > 0) {
                sb.append(on6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(on6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        inb inbVar;
        ts0 ts0Var = this.n;
        View[] viewPages = ts0Var.getViewPages();
        if (Math.abs(ts0Var.getCurrentPosition() - ts0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if ((view instanceof dt0) && (inbVar = ((dt0) view).a) != null) {
            return inbVar.E;
        }
        return null;
    }

    public inb getCurrentList() {
        inb inbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof dt0) && (inbVar = ((dt0) currentView).a) != null) {
            return inbVar;
        }
        return null;
    }

    public bn9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof dt0) {
            return ((dt0) currentView).c;
        }
        return null;
    }

    public int getItemsCount() {
        inb inbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof dt0) && (inbVar = ((dt0) currentView).a) != null) {
            return inbVar.i.size();
        }
        return 0;
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        inb inbVar;
        View currentView = this.n.getCurrentView();
        if ((currentView instanceof dt0) && (inbVar = ((dt0) currentView).a) != null) {
            ArrayList arrayList = inbVar.i;
            for (int i = 0; i < arrayList.size(); i++) {
                if (c((ug7) arrayList.get(i))) {
                    g((ug7) arrayList.get(i));
                }
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        float f;
        inb inbVar;
        aqb aqbVar;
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
        vnb O1 = ep7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                unb unbVar = (unb) obj2;
                if (unbVar != null && (aqbVar = unbVar.c) != null && aqbVar.J0 == j && !TextUtils.isEmpty(aqbVar.K0) && !arrayList.contains(aqbVar.K0)) {
                    arrayList.add(aqbVar.K0);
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
                    if (TextUtils.equals(((inb) arrayList4.get(i4)).E, str2)) {
                        inbVar = (inb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                } else {
                    inbVar = null;
                    break;
                }
            }
            if (inbVar == null) {
                inb inbVar2 = new inb(this.b, this.d, str2, null);
                inbVar2.H(null);
                inbVar = inbVar2;
            }
            arrayList3.add(inbVar);
        }
        ts0 ts0Var = this.n;
        ts0Var.o(true);
        SpannableString spannableString = new SpannableString("+ ".concat(on6.M0(2131746317, null)));
        mq2 mq2Var = new mq2(2131232164, 0);
        mq2Var.L = 0.9f;
        mq2Var.M = 0.9f;
        mq2Var.K = 0.85f;
        spannableString.setSpan(mq2Var, 0, 1, 33);
        o3d o3dVar = this.r;
        o3dVar.a(-1, spannableString);
        o3dVar.b();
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
            o3dVar.setTranslationY(cm.M(f));
            if (z2) {
                f3 = 42.0f;
            }
            ts0Var.setTranslationY(cm.M(f3));
            return;
        }
        float f4 = this.x;
        if (!z2) {
            f2 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, f2);
        this.y = ofFloat;
        ofFloat.addUpdateListener(new f0(this, (byte) 18));
        this.y.addListener(new a8((byte) 6, this, z2));
        this.y.setDuration(320L);
        this.y.setInterpolator(i83.h);
        this.y.start();
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof dt0) {
            dt0 dt0Var = (dt0) currentView;
            xs0 xs0Var = dt0Var.c;
            for (int i = 0; i < xs0Var.getChildCount(); i++) {
                View childAt = xs0Var.getChildAt(i);
                if (childAt instanceof p0b) {
                    p0b p0bVar = (p0b) childAt;
                    p0bVar.j(dt0Var.J.c(p0bVar.getMessageObject()), true);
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
        v18.f(i).b(this, v18.C5);
        v18.f(i).b(this, v18.A5);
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
        v18.f(i).n(this, v18.C5);
        v18.f(i).n(this, v18.A5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof dt0) {
                    ((dt0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override
    public final void updateColors() {
        f6c f6cVar = this.c;
        try {
            setBackgroundColor(j6c.s(j6c.u0(j6c.X5, f6cVar), j6c.p1(0.04f, j6c.u0(j6c.A6, f6cVar))));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}

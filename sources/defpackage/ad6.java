package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public abstract class ad6 extends FrameLayout implements ss7 {
    public boolean H;
    public zv5 I;
    public int J;
    public boolean K;
    public long L;
    public final oh2 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public c2c S;
    public id6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final pv c;
    public final lc6 c0;
    public final l86 d;
    public c41 d0;
    public final zb e;
    public w31 e0;
    public final pve f;
    public a41 f0;
    public v31 g0;
    public final l86 h;
    public final lc6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final lc6 k0;
    public final kgf n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public ad6(Context context, efb efbVar, ueb uebVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        this.K = true;
        this.M = new oh2((byte) 20);
        int i = zhf.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final ra8 ra8Var = (ra8) this;
        this.c0 = new lc6(ra8Var, (byte) 1);
        this.h0 = new lc6(ra8Var, (byte) 2);
        this.j0 = false;
        this.k0 = new lc6(ra8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        pv pvVar = new pv((byte) 27, context, ra8Var);
        this.c = pvVar;
        pvVar.setWillNotDraw(false);
        l86 l86Var = new l86(1, true);
        this.d = l86Var;
        pvVar.setLayoutManager(l86Var);
        zb zbVar = new zb(ra8Var, pvVar, context, i, new rjf() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                ra8 ra8Var2 = ra8Var;
                ArrayList arrayList = (ArrayList) obj;
                kgf kgfVar = (kgf) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = ra8Var2.r;
                        id6 id6Var = ra8Var2.T;
                        if (id6Var == null) {
                            m = 0;
                        } else {
                            m = id6Var.m();
                        }
                        ra8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            yc6 yc6Var = (yc6) arrayList2.get(i2);
                            if (yc6Var.b || !yc6Var.e || yc6Var.g >= m) {
                                int i3 = sc6.b;
                                aff M = aff.M(sc6.class);
                                M.H = yc6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = ra8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = wc6.b;
                            aff M2 = aff.M(wc6.class);
                            M2.H = (zc6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, new j63(), (byte) 2);
        this.e = zbVar;
        pvVar.setAdapter(zbVar);
        zbVar.r = false;
        pvVar.setPadding(pm.M(8.0f), pm.M(7.5f), pm.M(8.0f), pm.M(7.5f));
        pvVar.setClipToPadding(false);
        addView(pvVar, g2i.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        pvVar.setOnItemClickListener(new ws(ra8Var, uebVar, efbVar, (byte) 2));
        nc6 nc6Var = new nc6(ra8Var);
        nc6Var.m = false;
        nc6Var.C = false;
        t43 t43Var = t43.h;
        nc6Var.o(t43Var);
        nc6Var.n(280L);
        nc6Var.D = (byte) 14;
        pvVar.setItemAnimator(nc6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232074);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(ave.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new c15(ra8Var, (byte) 25));
        pve pveVar = new pve(context, null, (byte) 8);
        this.f = pveVar;
        pveVar.setWillNotDraw(false);
        l86 l86Var2 = new l86(0, false);
        this.h = l86Var2;
        pveVar.setLayoutManager(l86Var2);
        kgf kgfVar = new kgf(pveVar, context, i, 0, false, new rjf() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                ra8 ra8Var2 = ra8Var;
                ArrayList arrayList = (ArrayList) obj;
                kgf kgfVar2 = (kgf) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = ra8Var2.r;
                        id6 id6Var = ra8Var2.T;
                        if (id6Var == null) {
                            m = 0;
                        } else {
                            m = id6Var.m();
                        }
                        ra8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            yc6 yc6Var = (yc6) arrayList2.get(i2);
                            if (yc6Var.b || !yc6Var.e || yc6Var.g >= m) {
                                int i3 = sc6.b;
                                aff M = aff.M(sc6.class);
                                M.H = yc6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = ra8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = wc6.b;
                            aff M2 = aff.M(wc6.class);
                            M2.H = (zc6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = kgfVar;
        pveVar.setAdapter(kgfVar);
        kgfVar.r = false;
        pveVar.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        pveVar.setClipToPadding(false);
        addView(pveVar, g2i.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        pveVar.setOnItemClickListener(new kc6(ra8Var));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43Var);
        ad3Var.n(350L);
        pveVar.setItemAnimator(ad3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        bnc defaultSendAs = getDefaultSendAs();
        id6 id6Var = this.T;
        if (id6Var != null && id6Var.o()) {
            tyb tybVar = this.T.s;
            if (tybVar == null) {
                z = false;
            } else {
                z = !tybVar.messages_enabled;
            }
            if (z) {
                return this.Q;
            }
        }
        if (defaultSendAs == null) {
            return zhf.h(this.R).e();
        }
        return nth.n(defaultSendAs);
    }

    private int getListViewTop() {
        pv pvVar = this.c;
        int height = pvVar.getHeight();
        for (int i = 0; i < pvVar.getChildCount(); i++) {
            height = Math.min(pvVar.getChildAt(i).getTop(), height);
        }
        return pvVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return pm.X2(rf6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return rf6.M0(2131744443, null);
    }

    private int getTotalMyStars() {
        int i = (int) this.V;
        for (int i2 = 0; i2 < this.a0.size(); i2++) {
            if (((uyb) this.a0.get(i2)).my) {
                i = (int) (i + ((uyb) this.a0.get(i2)).stars);
            }
        }
        return i;
    }

    public final void a() {
        this.V = 0L;
        g(getDefaultPeerId());
        f18 f18Var = ((ra8) this).m0.D1;
        e18 e18Var = f18Var.a;
        e18Var.c(f18Var);
        e18Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        yc6 yc6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((yc6) arrayList.get(i2)).a == i) {
                    yc6Var = (yc6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                yc6Var = null;
                break;
            }
        }
        if (yc6Var != null) {
            if (yc6Var.a < 0 && yc6Var.e) {
                long j = yc6Var.g;
                if (j > 0) {
                    this.U -= j;
                    i();
                }
            }
            int i3 = 0;
            while (true) {
                arrayList2 = this.s;
                if (i3 >= arrayList2.size()) {
                    break;
                } else if (((zc6) arrayList2.get(i3)).f.contains(yc6Var)) {
                    ((zc6) arrayList2.get(i3)).f.remove(yc6Var);
                    if (((zc6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((zc6) arrayList2.get(i3)).c();
                        l();
                    }
                } else {
                    i3++;
                }
            }
            arrayList.remove(i2);
            this.e.O(true);
            if (z) {
                ConnectionsManager.getInstance(this.R).getCurrentTime();
                Collections.sort(arrayList2, new ic6(this, (byte) 2));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final tc6 c(int i) {
        tc6 tc6Var;
        yc6 yc6Var;
        int i2 = 0;
        while (true) {
            pv pvVar = this.c;
            if (i2 < pvVar.getChildCount()) {
                View childAt = pvVar.getChildAt(i2);
                if ((childAt instanceof tc6) && (yc6Var = (tc6Var = (tc6) childAt).O) != null && yc6Var.a == i) {
                    return tc6Var;
                }
                i2++;
            } else {
                return null;
            }
        }
    }

    public final int d(long j) {
        return ((Integer) Map.EL.getOrDefault(this.w, Long.valueOf(j), 0)).intValue();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof m4d) {
                m4d m4dVar = (m4d) tLObject;
                c2c c2cVar = this.S;
                if (c2cVar != null && c2cVar.id == longValue) {
                    vyb vybVar = m4dVar.message;
                    int i4 = vybVar.date;
                    int i5 = vybVar.id;
                    boolean z = vybVar.from_admin;
                    long n = nth.n(vybVar.from_id);
                    vyb vybVar2 = m4dVar.message;
                    k(i4, i5, z, n, vybVar2.message, vybVar2.paid_message_stars, booleanValue);
                }
            } else if (tLObject instanceof j3d) {
                j3d j3dVar = (j3d) tLObject;
                c2c c2cVar2 = this.S;
                if (c2cVar2 != null && c2cVar2.id == longValue) {
                    ArrayList<Integer> arrayList = j3dVar.messages;
                    int size = arrayList.size();
                    while (i3 < size) {
                        Integer num = arrayList.get(i3);
                        i3++;
                        b(num.intValue());
                    }
                }
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.K) {
            return false;
        }
        if (motionEvent.getAction() == 0 && motionEvent.getY() < r()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pv pvVar = this.c;
        if (view == pvVar) {
            if (pvVar.getAlpha() <= 0.0f) {
                return true;
            }
            float max = Math.max(0.0f, this.O - pvVar.getTop()) + pvVar.getY();
            canvas.saveLayerAlpha(pvVar.getX(), pvVar.getY(), pvVar.getX() + pvVar.getWidth(), pvVar.getY() + pvVar.getHeight(), 255, 31);
            canvas.save();
            canvas.translate(0.0f, Math.min((pvVar.getY() + pvVar.getHeight()) - max, getListViewTop()) * (1.0f - pvVar.getAlpha()));
            canvas.clipRect(0.0f, max, getWidth(), getHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            RectF rectF = pm.P;
            rectF.set(0.0f, max, getWidth(), pm.M(12.0f) + max);
            oh2 oh2Var = this.M;
            oh2Var.l(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (pvVar.getY() + pvVar.getHeight()) - pm.M(12.0f), getWidth(), pvVar.getHeight() + pvVar.getBottom());
            oh2Var.l(canvas, rectF, 3, 1.0f);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final boolean e() {
        c2c c2cVar;
        tyb tybVar;
        if (getDefaultPeerId() >= 0 || getDefaultPeerId() == this.Q) {
            long j = this.Q;
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = this.R;
            if (i >= 0) {
                if (j == zhf.h(i2).e()) {
                    return true;
                }
                return false;
            }
            id6 id6Var = this.T;
            if (id6Var != null && (c2cVar = this.S) != null && c2cVar.id == id6Var.j() && (tybVar = this.T.s) != null && tybVar.creator) {
                return true;
            }
            return gd2.w(14, gg7.w1(i2).O0(Long.valueOf(-this.Q)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        c41 I = new j41(this.b, new j63()).I(2131624238, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.V = 0L;
        this.W = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        id6 id6Var = this.T;
        if (id6Var != null) {
            j = id6Var.m();
        }
        if (getDefaultPeerId() == this.Q && e()) {
            z = true;
        }
        if (l.longValue() < j && !z) {
            return Integer.MIN_VALUE;
        }
        return Integer.valueOf(n);
    }

    public abstract void g(long j);

    public bnc getDefaultSendAs() {
        return null;
    }

    public int getListViewContentTop() {
        pv pvVar = this.c;
        int height = pvVar.getHeight();
        for (int i = 0; i < pvVar.getChildCount(); i++) {
            height = Math.min(pvVar.getChildAt(i).getTop(), height);
        }
        return height;
    }

    public int getMessagesCount() {
        return this.r.size();
    }

    public long getStarsCount() {
        return this.U + this.V;
    }

    public int getUnreadMessagesCount() {
        long m;
        int i = 0;
        if (this.J < 0) {
            return 0;
        }
        id6 id6Var = this.T;
        if (id6Var == null) {
            m = 0;
        } else {
            m = id6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                yc6 yc6Var = (yc6) arrayList.get(i);
                int i3 = yc6Var.a;
                if (i3 >= 0 && i3 > this.J && (yc6Var.b || !yc6Var.e || yc6Var.g >= m)) {
                    i2++;
                }
                i++;
            } else {
                return i2;
            }
        }
    }

    public abstract void h(int i, int i2, long j);

    public abstract void i();

    public final void j(boolean z) {
        this.h0.run();
        ArrayList arrayList = new ArrayList();
        if (this.a0 != null) {
            for (int i = 0; i < this.a0.size(); i++) {
                uyb uybVar = (uyb) this.a0.get(i);
                ?? tLObject = new TLObject();
                tLObject.anonymous = uybVar.anonymous;
                tLObject.my = uybVar.my;
                tLObject.count = (int) uybVar.stars;
                tLObject.peer_id = uybVar.peer_id;
                arrayList.add(tLObject);
            }
        }
        long e = zhf.h(this.R).e();
        bnc defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = nth.n(defaultSendAs);
        }
        i63 i63Var = new i63((byte) 1);
        int i2 = this.R;
        e3b e3bVar = new e3b(getContext(), i2, this.Q, null, null, arrayList, !z, true, e, i63Var);
        ra8 ra8Var = (ra8) this;
        e3bVar.I1 = ra8Var;
        e3bVar.K1 = new kc6(ra8Var);
        e3bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        ?? r11;
        zc6 zc6Var;
        boolean z3;
        zc6 zc6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((yc6) arrayList.get(i4)).a != i2) {
                    i4++;
                } else {
                    return;
                }
            } else {
                int i5 = this.R;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                ?? obj = new Object();
                obj.d = i;
                obj.b = z;
                obj.c = j;
                obj.f = tL_textWithEntities;
                obj.g = j2;
                obj.a = i2;
                obj.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = pj5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((zc6) arrayList2.get(i7)).b == j) {
                                zc6Var = (zc6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            zc6Var = null;
                            break;
                        }
                    }
                    if (zc6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        zc6Var2 = obj2;
                    } else {
                        zc6Var.f.add(obj);
                        this.f.n1();
                        z3 = false;
                        zc6Var2 = zc6Var;
                    }
                    zc6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new ic6(this, (byte) 2));
                    if (!z2) {
                        this.n.O(true);
                    }
                    if (z3) {
                        this.h.m0(0);
                    }
                } else {
                    j3 = 0;
                }
                if (!z2 && obj.e) {
                    long j5 = obj.g;
                    if (j5 > j3) {
                        this.U += j5;
                        i();
                    }
                }
                if (obj.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (obj.a < ((yc6) arrayList.get(size)).a) {
                            i3 = size + 1;
                            break;
                        }
                    }
                }
                i3 = 0;
                arrayList.add(i3, obj);
                if (!z2) {
                    if (arrayList.size() > 2000) {
                        arrayList.subList(2000, arrayList.size()).clear();
                    }
                    this.e.O(true);
                }
                if (i3 <= 0 && !z2 && (!this.c.canScrollVertically(1) || obj.a < 0)) {
                    this.d.g1(0, pm.M(100.0f));
                    int i8 = obj.a;
                    if (i8 > 0) {
                        this.J = i8;
                    }
                }
                invalidate();
                ra8 ra8Var = (ra8) this;
                ln2 ln2Var = ra8Var.m0.B1;
                if (ln2Var != null) {
                    ln2Var.setCount(ra8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.a0.size()) {
                            if (nth.n(((uyb) this.a0.get(i9)).peer_id) == obj.c) {
                                r11 = (uyb) this.a0.get(i9);
                                break;
                            }
                            i9++;
                        } else {
                            r11 = 0;
                            break;
                        }
                    }
                    if (r11 == 0) {
                        r11 = new TLObject();
                        if (zhf.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        r11.my = z4;
                        r11.peer_id = gg7.w1(i5).C1(obj.c);
                        r11.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((zc6) arrayList2.get(i10)).b == obj.c) {
                                ((zc6) arrayList2.get(i10)).b();
                                r11.stars += ((zc6) arrayList2.get(i10)).d;
                            }
                        }
                        this.a0.add(r11);
                    }
                    long j6 = r11.stars;
                    long j7 = obj.g;
                    long j8 = j6 + j7;
                    r11.stars = j8;
                    h((int) j8, (int) j7, obj.c);
                }
                s();
                if (z2) {
                    lc6 lc6Var = this.k0;
                    pm.r(lc6Var);
                    pm.i3(lc6Var, 100L);
                }
                id6 id6Var = this.T;
                if (id6Var != null) {
                    id6Var.O = arrayList;
                    id6Var.P = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        zv5 zv5Var = this.I;
        if (zv5Var != null) {
            pm.r(zv5Var);
            this.I = null;
        }
        int currentTime = ConnectionsManager.getInstance(this.R).getCurrentTime();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i3 = 0;
        long j = Long.MAX_VALUE;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            zc6 zc6Var = (zc6) obj;
            ArrayList arrayList2 = zc6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                yc6 yc6Var = (yc6) obj2;
                long j2 = yc6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, pj5.b(zc6Var.a, (int) j2, 0) + yc6Var.d);
                } else {
                    i2 = currentTime;
                }
                currentTime = i2;
            }
            j = Math.min(j, Math.max(0, i4 - i) * 1000);
            currentTime = currentTime;
        }
        if (j >= Long.MAX_VALUE) {
            return;
        }
        zv5 zv5Var2 = new zv5(this, (byte) 10);
        this.I = zv5Var2;
        pm.i3(zv5Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        uyb uybVar;
        int i2 = this.R;
        final int i3 = zhf.h(i2).i();
        final ?? tLMethod = new TLMethod();
        tLMethod.call = this.S;
        tLMethod.message = tL_textWithEntities;
        int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i4 > 0) {
            tLMethod.flags |= 1;
            tLMethod.allow_paid_stars = j2;
        }
        tLMethod.random_id = Utilities.b.nextLong();
        tLMethod.flags |= 2;
        tLMethod.send_as = gg7.w1(i2).n1(j);
        ConnectionsManager.getInstance(zhf.w0).sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, jxb jxbVar) {
                boolean z2 = tLObject instanceof g8d;
                ad6 ad6Var = ad6.this;
                int i5 = i3;
                if (z2) {
                    g8d g8dVar = (g8d) tLObject;
                    ArrayList A0 = gg7.A0(g8dVar, v4d.class);
                    int size = A0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = A0.get(i6);
                        i6++;
                        v4d v4dVar = (v4d) obj;
                        if (tLMethod.random_id == v4dVar.random_id) {
                            int i7 = v4dVar.id;
                            ArrayList arrayList = ad6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    yc6 yc6Var = (yc6) obj2;
                                    if (yc6Var.a == i5) {
                                        yc6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    gg7.w1(ad6Var.R).d4(g8dVar, false);
                } else if (jxbVar != null) {
                    pm.h3(new sc2(ad6Var, i5, jxbVar, j2, j, tL_textWithEntities));
                }
            }
        });
        if (this.a0 != null && i4 > 0) {
            int i5 = 0;
            while (true) {
                if (i5 < this.a0.size()) {
                    if (((uyb) this.a0.get(i5)).my) {
                        uybVar = (uyb) this.a0.get(i5);
                        break;
                    }
                    i5++;
                } else {
                    uybVar = null;
                    break;
                }
            }
            if (uybVar != null) {
                uybVar.stars += j2;
            } else {
                ?? tLObject = new TLObject();
                tLObject.my = true;
                tLObject.anonymous = false;
                tLObject.peer_id = gg7.w1(i2).C1(j);
                tLObject.stars = j2;
                this.a0.add(tLObject);
            }
        }
        int currentTime = ConnectionsManager.getInstance(zhf.w0).getCurrentTime();
        if (j != this.Q && !e()) {
            i = i3;
            z = false;
        } else {
            i = i3;
            z = true;
        }
        k(currentTime, i, z, j, tL_textWithEntities, j2, false);
        int i6 = i;
        p(false, true);
        return i6;
    }

    public final int n(TLRPC.TL_textWithEntities tL_textWithEntities, long j) {
        return m(getDefaultPeerId(), tL_textWithEntities, j);
    }

    public final void o() {
        int[] iArr;
        c41 c41Var = this.d0;
        lc6 lc6Var = this.h0;
        if (c41Var == null || !c41Var.m) {
            j63 j63Var = new j63();
            w31 w31Var = new w31(getContext(), j63Var);
            this.e0 = w31Var;
            w31Var.a.f(2131624238, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            a41 a41Var = new a41(j63Var, getContext(), true, false);
            this.f0 = a41Var;
            a41Var.e(rf6.M0(2131744441, null));
            this.f0.b = new lc6((ra8) this, (byte) 0);
            v31 v31Var = new v31(getContext(), j63Var);
            this.g0 = v31Var;
            v31Var.b = 5000L;
            v31Var.setColor(ave.u0(ave.pj, j63Var));
            this.f0.addView(this.g0, g2i.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(30.0f), pm.M(8.0f));
            this.e0.setButton(this.f0);
            c41 f = c41.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = lc6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        pm.r(lc6Var);
        pm.i3(lc6Var, 5000L);
        long j = this.V;
        f18 f18Var = ((ra8) this).m0.D1;
        e18 e18Var = f18Var.a;
        e18Var.c(f18Var);
        if (e18Var.s) {
            e18Var.s = false;
            e18Var.a(1.0f, null);
        }
        ArrayList arrayList = e18Var.e;
        while (arrayList.size() > 4) {
            ((a79) arrayList.remove(0)).y(true);
        }
        int[] iArr2 = e18Var.f;
        a79 a79Var = new a79(iArr2[Utilities.c.nextInt(iArr2.length)], pm.M(70.0f), pm.M(70.0f));
        a79Var.N(e18Var);
        a79Var.F(true);
        a79Var.G(0);
        a79Var.start();
        arrayList.add(a79Var);
        e18Var.invalidate();
        wo woVar = e18Var.c;
        woVar.a();
        woVar.t("+".concat(rf6.E(j, ',')), true, true);
        c18 c18Var = e18Var.d;
        pm.r(c18Var);
        pm.i3(c18Var, 1500L);
        f18Var.getLocationInWindow(f18Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - f18Var.H;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = f18Var.I;
        if (i < 0) {
            f18Var.I = f2 + 0.5f;
        } else {
            f18Var.I = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.b0((f18Var.getWidth() / 2.0f) + iArr[0], (f18Var.getHeight() / 2.0f) + iArr[1], Utilities.i(f18Var.I, 0.9f, 0.3f));
            f18Var.I = 0.0f;
            f18Var.H = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            lc6 lc6Var = this.c0;
            pm.r(lc6Var);
            pm.h3(lc6Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.S != null) {
            pm.r(this.c0);
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < r()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < r()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public abstract void p(boolean z, boolean z2);

    public final boolean q(long j, c2c c2cVar) {
        long j2;
        boolean z;
        c2c c2cVar2 = this.S;
        long j3 = 0;
        if (c2cVar2 == null) {
            j2 = 0;
        } else {
            j2 = c2cVar2.id;
        }
        if (c2cVar != null) {
            j3 = c2cVar.id;
        }
        if (j2 != j3) {
            this.r.clear();
            z = true;
            this.e.O(true);
        } else {
            z = false;
        }
        c2c c2cVar3 = this.S;
        int i = ws7.I2;
        int i2 = this.R;
        if (c2cVar3 != null) {
            ws7.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = c2cVar;
        if (c2cVar != null) {
            ws7.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            lc6 lc6Var = this.c0;
            if (c2cVar == null) {
                pm.r(lc6Var);
                return z;
            }
            lc6Var.run();
        }
        return z;
    }

    public final float r() {
        pv pvVar = this.c;
        return Math.max(Math.max(0.0f, this.O - pvVar.getTop()), getListViewContentTop()) + pvVar.getY();
    }

    public final void s() {
        xc6 xc6Var;
        zc6 zc6Var;
        tc6 tc6Var;
        yc6 yc6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new ic6((byte) 1));
        int size = arrayList.size();
        int i = 0;
        int i2 = Integer.MIN_VALUE;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            uyb uybVar = (uyb) obj;
            int i5 = (int) uybVar.stars;
            if (i5 != i2) {
                i3++;
                i2 = i5;
            }
            if (i3 > 3) {
                break;
            }
            hashMap.put(Long.valueOf(nth.n(uybVar.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            pv pvVar = this.c;
            if (i6 >= pvVar.getChildCount()) {
                break;
            }
            View childAt = pvVar.getChildAt(i6);
            if ((childAt instanceof tc6) && (yc6Var = (tc6Var = (tc6) childAt).O) != null) {
                int d = d(yc6Var.c);
                yc6 yc6Var2 = tc6Var.O;
                if (d != yc6Var2.h) {
                    yc6Var2.h = d;
                    tc6Var.set(yc6Var2);
                }
            }
            i6++;
        }
        int i7 = 0;
        while (true) {
            ArrayList arrayList3 = this.r;
            if (i7 >= arrayList3.size()) {
                break;
            }
            yc6 yc6Var3 = (yc6) arrayList3.get(i7);
            int d2 = d(yc6Var3.c);
            if (d2 != yc6Var3.h) {
                yc6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            pve pveVar = this.f;
            if (i8 >= pveVar.getChildCount()) {
                break;
            }
            View childAt2 = pveVar.getChildAt(i8);
            if ((childAt2 instanceof xc6) && (zc6Var = (xc6Var = (xc6) childAt2).f) != null) {
                int d3 = d(zc6Var.b);
                zc6 zc6Var2 = xc6Var.f;
                if (d3 != zc6Var2.e) {
                    zc6Var2.e = d3;
                    xc6Var.set(zc6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                zc6 zc6Var3 = (zc6) arrayList4.get(i);
                int d4 = d(zc6Var3.b);
                if (d4 != zc6Var3.e) {
                    zc6Var3.e = d4;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setAllowTouches(boolean z) {
        this.K = z;
    }

    public void setLivePlayer(id6 id6Var) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        if (this.T == null) {
            z = true;
        } else {
            z = false;
        }
        this.T = id6Var;
        if (z && id6Var != null && (arrayList = id6Var.O) != null && (arrayList2 = id6Var.P) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(id6Var.O);
            arrayList4.addAll(id6Var.P);
            this.e.O(true);
            ConnectionsManager.getInstance(this.R).getCurrentTime();
            Collections.sort(arrayList4, new ic6(this, (byte) 2));
            this.n.O(true);
            t(false);
        }
    }

    public final void t(boolean z) {
        float M;
        float M2;
        float M3;
        float M4;
        ArrayList arrayList = this.s;
        if (z && this.N == (!arrayList.isEmpty())) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        this.N = !isEmpty;
        float f = 1.0f;
        pve pveVar = this.f;
        pv pvVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = pvVar.animate();
            if (this.N) {
                M3 = 0.0f;
            } else {
                M3 = pm.M(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M3);
            t43 t43Var = t43.h;
            translationY.setInterpolator(t43Var).setUpdateListener(new c76(this, (byte) 3)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = pveVar.animate();
            if (this.N) {
                M4 = 0.0f;
            } else {
                M4 = pm.M(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(M4);
            if (!this.N) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(t43Var).setDuration(420L).start();
            return;
        }
        if (!isEmpty) {
            M = 0.0f;
        } else {
            M = pm.M(35.0f);
        }
        pvVar.setTranslationY(M);
        if (this.N) {
            M2 = 0.0f;
        } else {
            M2 = pm.M(35.0f);
        }
        pveVar.setTranslationY(M2);
        if (!this.N) {
            f = 0.0f;
        }
        pveVar.setAlpha(f);
        invalidate();
    }
}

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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;
public abstract class og6 extends FrameLayout implements ax7 {
    public boolean H;
    public yy5 I;
    public int J;
    public boolean K;
    public long L;
    public final cl2 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public y6c S;
    public wg6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final ov c;
    public final zf6 c0;
    public final xb6 d;
    public o41 d0;
    public final xb e;
    public i41 e0;
    public final ome f;
    public m41 f0;
    public h41 g0;
    public final xb6 h;
    public final zf6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final zf6 k0;
    public final f8f n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public og6(Context context, lmb lmbVar, amb ambVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        this.K = true;
        this.M = new cl2((byte) 17);
        int i = t9f.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final if8 if8Var = (if8) this;
        this.c0 = new zf6(if8Var, (byte) 1);
        this.h0 = new zf6(if8Var, (byte) 2);
        this.j0 = false;
        this.k0 = new zf6(if8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        ov ovVar = new ov((byte) 27, context, if8Var);
        this.c = ovVar;
        ovVar.setWillNotDraw(false);
        xb6 xb6Var = new xb6(1, true);
        this.d = xb6Var;
        ovVar.setLayoutManager(xb6Var);
        xb xbVar = new xb(if8Var, ovVar, context, i, new nbf() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                if8 if8Var2 = if8Var;
                ArrayList arrayList = (ArrayList) obj;
                f8f f8fVar = (f8f) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = if8Var2.r;
                        wg6 wg6Var = if8Var2.T;
                        if (wg6Var == null) {
                            m = 0;
                        } else {
                            m = wg6Var.m();
                        }
                        if8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            mg6 mg6Var = (mg6) arrayList2.get(i2);
                            if (mg6Var.b || !mg6Var.e || mg6Var.g >= m) {
                                int i3 = gg6.b;
                                v6f M = v6f.M(gg6.class);
                                M.H = mg6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = if8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = kg6.b;
                            v6f M2 = v6f.M(kg6.class);
                            M2.H = (ng6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, new y73(), (byte) 2);
        this.e = xbVar;
        ovVar.setAdapter(xbVar);
        xbVar.r = false;
        ovVar.setPadding(nm.M(8.0f), nm.M(7.5f), nm.M(8.0f), nm.M(7.5f));
        ovVar.setClipToPadding(false);
        addView(ovVar, euh.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        ovVar.setOnItemClickListener(new us(if8Var, ambVar, lmbVar, (byte) 2));
        bg6 bg6Var = new bg6(if8Var);
        bg6Var.m = false;
        bg6Var.C = false;
        i63 i63Var = i63.h;
        bg6Var.o(i63Var);
        bg6Var.n(280L);
        bg6Var.D = (byte) 14;
        ovVar.setItemAnimator(bg6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232074);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(yle.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new t35(if8Var, (byte) 25));
        ome omeVar = new ome(context, null, (byte) 8);
        this.f = omeVar;
        omeVar.setWillNotDraw(false);
        xb6 xb6Var2 = new xb6(0, false);
        this.h = xb6Var2;
        omeVar.setLayoutManager(xb6Var2);
        f8f f8fVar = new f8f(omeVar, context, i, 0, false, new nbf() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                if8 if8Var2 = if8Var;
                ArrayList arrayList = (ArrayList) obj;
                f8f f8fVar2 = (f8f) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = if8Var2.r;
                        wg6 wg6Var = if8Var2.T;
                        if (wg6Var == null) {
                            m = 0;
                        } else {
                            m = wg6Var.m();
                        }
                        if8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            mg6 mg6Var = (mg6) arrayList2.get(i2);
                            if (mg6Var.b || !mg6Var.e || mg6Var.g >= m) {
                                int i3 = gg6.b;
                                v6f M = v6f.M(gg6.class);
                                M.H = mg6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = if8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = kg6.b;
                            v6f M2 = v6f.M(kg6.class);
                            M2.H = (ng6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = f8fVar;
        omeVar.setAdapter(f8fVar);
        f8fVar.r = false;
        omeVar.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        omeVar.setClipToPadding(false);
        addView(omeVar, euh.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        omeVar.setOnItemClickListener(new yf6(if8Var));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63Var);
        re3Var.n(350L);
        omeVar.setItemAnimator(re3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        ukc defaultSendAs = getDefaultSendAs();
        wg6 wg6Var = this.T;
        if (wg6Var != null && wg6Var.o()) {
            r3c r3cVar = this.T.s;
            if (r3cVar == null) {
                z = false;
            } else {
                z = !r3cVar.messages_enabled;
            }
            if (z) {
                return this.Q;
            }
        }
        if (defaultSendAs == null) {
            return t9f.h(this.R).e();
        }
        return gj3.n(defaultSendAs);
    }

    private int getListViewTop() {
        ov ovVar = this.c;
        int height = ovVar.getHeight();
        for (int i = 0; i < ovVar.getChildCount(); i++) {
            height = Math.min(ovVar.getChildAt(i).getTop(), height);
        }
        return ovVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return nm.X2(fj6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return fj6.M0(2131744445, null);
    }

    private int getTotalMyStars() {
        int i = (int) this.V;
        for (int i2 = 0; i2 < this.a0.size(); i2++) {
            if (((TL_phone.groupCallDonor) this.a0.get(i2)).my) {
                i = (int) (i + ((TL_phone.groupCallDonor) this.a0.get(i2)).stars);
            }
        }
        return i;
    }

    public final void a() {
        this.V = 0L;
        g(getDefaultPeerId());
        p58 p58Var = ((if8) this).m0.D1;
        o58 o58Var = p58Var.a;
        o58Var.c(p58Var);
        o58Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        mg6 mg6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((mg6) arrayList.get(i2)).a == i) {
                    mg6Var = (mg6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                mg6Var = null;
                break;
            }
        }
        if (mg6Var != null) {
            if (mg6Var.a < 0 && mg6Var.e) {
                long j = mg6Var.g;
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
                } else if (((ng6) arrayList2.get(i3)).f.contains(mg6Var)) {
                    ((ng6) arrayList2.get(i3)).f.remove(mg6Var);
                    if (((ng6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((ng6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new wf6(this, (byte) 2));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final hg6 c(int i) {
        hg6 hg6Var;
        mg6 mg6Var;
        int i2 = 0;
        while (true) {
            ov ovVar = this.c;
            if (i2 < ovVar.getChildCount()) {
                View childAt = ovVar.getChildAt(i2);
                if ((childAt instanceof hg6) && (mg6Var = (hg6Var = (hg6) childAt).O) != null && mg6Var.a == i) {
                    return hg6Var;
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
        if (i == ex7.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof eyc) {
                eyc eycVar = (eyc) tLObject;
                y6c y6cVar = this.S;
                if (y6cVar != null && y6cVar.id == longValue) {
                    s3c s3cVar = eycVar.message;
                    int i4 = s3cVar.date;
                    int i5 = s3cVar.id;
                    boolean z = s3cVar.from_admin;
                    long n = gj3.n(s3cVar.from_id);
                    s3c s3cVar2 = eycVar.message;
                    k(i4, i5, z, n, s3cVar2.message, s3cVar2.paid_message_stars, booleanValue);
                }
            } else if (tLObject instanceof axc) {
                axc axcVar = (axc) tLObject;
                y6c y6cVar2 = this.S;
                if (y6cVar2 != null && y6cVar2.id == longValue) {
                    ArrayList<Integer> arrayList = axcVar.messages;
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
        ov ovVar = this.c;
        if (view == ovVar) {
            if (ovVar.getAlpha() <= 0.0f) {
                return true;
            }
            float max = Math.max(0.0f, this.O - ovVar.getTop()) + ovVar.getY();
            canvas.saveLayerAlpha(ovVar.getX(), ovVar.getY(), ovVar.getX() + ovVar.getWidth(), ovVar.getY() + ovVar.getHeight(), 255, 31);
            canvas.save();
            canvas.translate(0.0f, Math.min((ovVar.getY() + ovVar.getHeight()) - max, getListViewTop()) * (1.0f - ovVar.getAlpha()));
            canvas.clipRect(0.0f, max, getWidth(), getHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            RectF rectF = nm.P;
            rectF.set(0.0f, max, getWidth(), nm.M(12.0f) + max);
            cl2 cl2Var = this.M;
            cl2Var.l(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (ovVar.getY() + ovVar.getHeight()) - nm.M(12.0f), getWidth(), ovVar.getHeight() + ovVar.getBottom());
            cl2Var.l(canvas, rectF, 3, 1.0f);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final boolean e() {
        y6c y6cVar;
        r3c r3cVar;
        if (getDefaultPeerId() >= 0 || getDefaultPeerId() == this.Q) {
            long j = this.Q;
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = this.R;
            if (i >= 0) {
                if (j == t9f.h(i2).e()) {
                    return true;
                }
                return false;
            }
            wg6 wg6Var = this.T;
            if (wg6Var != null && (y6cVar = this.S) != null && y6cVar.id == wg6Var.j() && (r3cVar = this.T.s) != null && r3cVar.creator) {
                return true;
            }
            return qe2.w(14, mk7.w1(i2).O0(Long.valueOf(-this.Q)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        o41 I = new v41(this.b, new y73()).I(2131624238, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.V = 0L;
        this.W = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        wg6 wg6Var = this.T;
        if (wg6Var != null) {
            j = wg6Var.m();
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

    public ukc getDefaultSendAs() {
        return null;
    }

    public int getListViewContentTop() {
        ov ovVar = this.c;
        int height = ovVar.getHeight();
        for (int i = 0; i < ovVar.getChildCount(); i++) {
            height = Math.min(ovVar.getChildAt(i).getTop(), height);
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
        wg6 wg6Var = this.T;
        if (wg6Var == null) {
            m = 0;
        } else {
            m = wg6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                mg6 mg6Var = (mg6) arrayList.get(i);
                int i3 = mg6Var.a;
                if (i3 >= 0 && i3 > this.J && (mg6Var.b || !mg6Var.e || mg6Var.g >= m)) {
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
                TL_phone.groupCallDonor groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i);
                ?? tLObject = new TLObject();
                tLObject.anonymous = groupcalldonor.anonymous;
                tLObject.my = groupcalldonor.my;
                tLObject.count = (int) groupcalldonor.stars;
                tLObject.peer_id = groupcalldonor.peer_id;
                arrayList.add(tLObject);
            }
        }
        long e = t9f.h(this.R).e();
        ukc defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = gj3.n(defaultSendAs);
        }
        x73 x73Var = new x73((byte) 1);
        int i2 = this.R;
        cab cabVar = new cab(getContext(), i2, this.Q, null, null, arrayList, !z, true, e, x73Var);
        if8 if8Var = (if8) this;
        cabVar.I1 = if8Var;
        cabVar.K1 = new yf6(if8Var);
        cabVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        ng6 ng6Var;
        boolean z3;
        ng6 ng6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((mg6) arrayList.get(i4)).a != i2) {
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
                int b = tm5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((ng6) arrayList2.get(i7)).b == j) {
                                ng6Var = (ng6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            ng6Var = null;
                            break;
                        }
                    }
                    if (ng6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        ng6Var2 = obj2;
                    } else {
                        ng6Var.f.add(obj);
                        this.f.n1();
                        z3 = false;
                        ng6Var2 = ng6Var;
                    }
                    ng6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new wf6(this, (byte) 2));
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
                        if (obj.a < ((mg6) arrayList.get(size)).a) {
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
                    this.d.g1(0, nm.M(100.0f));
                    int i8 = obj.a;
                    if (i8 > 0) {
                        this.J = i8;
                    }
                }
                invalidate();
                if8 if8Var = (if8) this;
                zo2 zo2Var = if8Var.m0.B1;
                if (zo2Var != null) {
                    zo2Var.setCount(if8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.a0.size()) {
                            if (gj3.n(((TL_phone.groupCallDonor) this.a0.get(i9)).peer_id) == obj.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i9);
                                break;
                            }
                            i9++;
                        } else {
                            groupcalldonor = null;
                            break;
                        }
                    }
                    if (groupcalldonor == null) {
                        groupcalldonor = new TL_phone.groupCallDonor();
                        if (t9f.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = mk7.w1(i5).C1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((ng6) arrayList2.get(i10)).b == obj.c) {
                                ((ng6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((ng6) arrayList2.get(i10)).d;
                            }
                        }
                        this.a0.add(groupcalldonor);
                    }
                    long j6 = groupcalldonor.stars;
                    long j7 = obj.g;
                    long j8 = j6 + j7;
                    groupcalldonor.stars = j8;
                    h((int) j8, (int) j7, obj.c);
                }
                s();
                if (z2) {
                    zf6 zf6Var = this.k0;
                    nm.r(zf6Var);
                    nm.i3(zf6Var, 100L);
                }
                wg6 wg6Var = this.T;
                if (wg6Var != null) {
                    wg6Var.O = arrayList;
                    wg6Var.P = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        yy5 yy5Var = this.I;
        if (yy5Var != null) {
            nm.r(yy5Var);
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
            ng6 ng6Var = (ng6) obj;
            ArrayList arrayList2 = ng6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                mg6 mg6Var = (mg6) obj2;
                long j2 = mg6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, tm5.b(ng6Var.a, (int) j2, 0) + mg6Var.d);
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
        yy5 yy5Var2 = new yy5(this, (byte) 13);
        this.I = yy5Var2;
        nm.i3(yy5Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.R;
        final int i3 = t9f.h(i2).i();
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
        tLMethod.send_as = mk7.w1(i2).n1(j);
        ConnectionsManager.getInstance(t9f.w0).sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof y1d;
                og6 og6Var = og6.this;
                int i5 = i3;
                if (z2) {
                    y1d y1dVar = (y1d) tLObject;
                    ArrayList A0 = mk7.A0(y1dVar, nyc.class);
                    int size = A0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = A0.get(i6);
                        i6++;
                        nyc nycVar = (nyc) obj;
                        if (tLMethod.random_id == nycVar.random_id) {
                            int i7 = nycVar.id;
                            ArrayList arrayList = og6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    mg6 mg6Var = (mg6) obj2;
                                    if (mg6Var.a == i5) {
                                        mg6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    mk7.w1(og6Var.R).d4(y1dVar, false);
                } else if (tL_error != null) {
                    nm.h3(new ce2(og6Var, i5, tL_error, j2, j, tL_textWithEntities));
                }
            }
        });
        if (this.a0 != null && i4 > 0) {
            int i5 = 0;
            while (true) {
                if (i5 < this.a0.size()) {
                    if (((TL_phone.groupCallDonor) this.a0.get(i5)).my) {
                        groupcalldonor = (TL_phone.groupCallDonor) this.a0.get(i5);
                        break;
                    }
                    i5++;
                } else {
                    groupcalldonor = null;
                    break;
                }
            }
            if (groupcalldonor != null) {
                groupcalldonor.stars += j2;
            } else {
                TL_phone.groupCallDonor groupcalldonor2 = new TL_phone.groupCallDonor();
                groupcalldonor2.my = true;
                groupcalldonor2.anonymous = false;
                groupcalldonor2.peer_id = mk7.w1(i2).C1(j);
                groupcalldonor2.stars = j2;
                this.a0.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(t9f.w0).getCurrentTime();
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
        o41 o41Var = this.d0;
        zf6 zf6Var = this.h0;
        if (o41Var == null || !o41Var.m) {
            y73 y73Var = new y73();
            i41 i41Var = new i41(getContext(), y73Var);
            this.e0 = i41Var;
            i41Var.a.f(2131624238, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            m41 m41Var = new m41(y73Var, getContext(), true, false);
            this.f0 = m41Var;
            m41Var.e(fj6.M0(2131744443, null));
            this.f0.b = new zf6((if8) this, (byte) 0);
            h41 h41Var = new h41(getContext(), y73Var);
            this.g0 = h41Var;
            h41Var.b = 5000L;
            h41Var.setColor(yle.u0(yle.pj, y73Var));
            this.f0.addView(this.g0, euh.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(30.0f), nm.M(8.0f));
            this.e0.setButton(this.f0);
            o41 f = o41.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = zf6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        nm.r(zf6Var);
        nm.i3(zf6Var, 5000L);
        long j = this.V;
        p58 p58Var = ((if8) this).m0.D1;
        o58 o58Var = p58Var.a;
        o58Var.c(p58Var);
        if (o58Var.s) {
            o58Var.s = false;
            o58Var.a(1.0f, null);
        }
        ArrayList arrayList = o58Var.e;
        while (arrayList.size() > 4) {
            ((ic9) arrayList.remove(0)).y(true);
        }
        int[] iArr2 = o58Var.f;
        ic9 ic9Var = new ic9(iArr2[Utilities.c.nextInt(iArr2.length)], nm.M(70.0f), nm.M(70.0f));
        ic9Var.N(o58Var);
        ic9Var.F(true);
        ic9Var.G(0);
        ic9Var.start();
        arrayList.add(ic9Var);
        o58Var.invalidate();
        uo uoVar = o58Var.c;
        uoVar.a();
        uoVar.t("+".concat(fj6.E(j, ',')), true, true);
        m58 m58Var = o58Var.d;
        nm.r(m58Var);
        nm.i3(m58Var, 1500L);
        p58Var.getLocationInWindow(p58Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - p58Var.H;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = p58Var.I;
        if (i < 0) {
            p58Var.I = f2 + 0.5f;
        } else {
            p58Var.I = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.b0((p58Var.getWidth() / 2.0f) + iArr[0], (p58Var.getHeight() / 2.0f) + iArr[1], Utilities.i(p58Var.I, 0.9f, 0.3f));
            p58Var.I = 0.0f;
            p58Var.H = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            zf6 zf6Var = this.c0;
            nm.r(zf6Var);
            nm.h3(zf6Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.S != null) {
            nm.r(this.c0);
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

    public final boolean q(long j, y6c y6cVar) {
        long j2;
        boolean z;
        y6c y6cVar2 = this.S;
        long j3 = 0;
        if (y6cVar2 == null) {
            j2 = 0;
        } else {
            j2 = y6cVar2.id;
        }
        if (y6cVar != null) {
            j3 = y6cVar.id;
        }
        if (j2 != j3) {
            this.r.clear();
            z = true;
            this.e.O(true);
        } else {
            z = false;
        }
        y6c y6cVar3 = this.S;
        int i = ex7.I2;
        int i2 = this.R;
        if (y6cVar3 != null) {
            ex7.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = y6cVar;
        if (y6cVar != null) {
            ex7.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            zf6 zf6Var = this.c0;
            if (y6cVar == null) {
                nm.r(zf6Var);
                return z;
            }
            zf6Var.run();
        }
        return z;
    }

    public final float r() {
        ov ovVar = this.c;
        return Math.max(Math.max(0.0f, this.O - ovVar.getTop()), getListViewContentTop()) + ovVar.getY();
    }

    public final void s() {
        lg6 lg6Var;
        ng6 ng6Var;
        hg6 hg6Var;
        mg6 mg6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new wf6((byte) 1));
        int size = arrayList.size();
        int i = 0;
        int i2 = Integer.MIN_VALUE;
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            TL_phone.groupCallDonor groupcalldonor = (TL_phone.groupCallDonor) obj;
            int i5 = (int) groupcalldonor.stars;
            if (i5 != i2) {
                i3++;
                i2 = i5;
            }
            if (i3 > 3) {
                break;
            }
            hashMap.put(Long.valueOf(gj3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            ov ovVar = this.c;
            if (i6 >= ovVar.getChildCount()) {
                break;
            }
            View childAt = ovVar.getChildAt(i6);
            if ((childAt instanceof hg6) && (mg6Var = (hg6Var = (hg6) childAt).O) != null) {
                int d = d(mg6Var.c);
                mg6 mg6Var2 = hg6Var.O;
                if (d != mg6Var2.h) {
                    mg6Var2.h = d;
                    hg6Var.set(mg6Var2);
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
            mg6 mg6Var3 = (mg6) arrayList3.get(i7);
            int d2 = d(mg6Var3.c);
            if (d2 != mg6Var3.h) {
                mg6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            ome omeVar = this.f;
            if (i8 >= omeVar.getChildCount()) {
                break;
            }
            View childAt2 = omeVar.getChildAt(i8);
            if ((childAt2 instanceof lg6) && (ng6Var = (lg6Var = (lg6) childAt2).f) != null) {
                int d3 = d(ng6Var.b);
                ng6 ng6Var2 = lg6Var.f;
                if (d3 != ng6Var2.e) {
                    ng6Var2.e = d3;
                    lg6Var.set(ng6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                ng6 ng6Var3 = (ng6) arrayList4.get(i);
                int d4 = d(ng6Var3.b);
                if (d4 != ng6Var3.e) {
                    ng6Var3.e = d4;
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

    public void setLivePlayer(wg6 wg6Var) {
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
        this.T = wg6Var;
        if (z && wg6Var != null && (arrayList = wg6Var.O) != null && (arrayList2 = wg6Var.P) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(wg6Var.O);
            arrayList4.addAll(wg6Var.P);
            this.e.O(true);
            ConnectionsManager.getInstance(this.R).getCurrentTime();
            Collections.sort(arrayList4, new wf6(this, (byte) 2));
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
        ome omeVar = this.f;
        ov ovVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = ovVar.animate();
            if (this.N) {
                M3 = 0.0f;
            } else {
                M3 = nm.M(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M3);
            i63 i63Var = i63.h;
            translationY.setInterpolator(i63Var).setUpdateListener(new na6(this, (byte) 3)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = omeVar.animate();
            if (this.N) {
                M4 = 0.0f;
            } else {
                M4 = nm.M(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(M4);
            if (!this.N) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(i63Var).setDuration(420L).start();
            return;
        }
        if (!isEmpty) {
            M = 0.0f;
        } else {
            M = nm.M(35.0f);
        }
        ovVar.setTranslationY(M);
        if (this.N) {
            M2 = 0.0f;
        } else {
            M2 = nm.M(35.0f);
        }
        omeVar.setTranslationY(M2);
        if (!this.N) {
            f = 0.0f;
        }
        omeVar.setAlpha(f);
        invalidate();
    }
}

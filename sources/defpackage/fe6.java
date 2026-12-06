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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.LaunchActivity;
public abstract class fe6 extends FrameLayout implements ut7 {
    public boolean E;
    public pa6 F;
    public int G;
    public boolean H;
    public long I;
    public final uo3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public ne6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final od6 W;
    public final View a;
    public z31 a0;
    public final FrameLayout b;
    public t31 b0;
    public final xu c;
    public x31 c0;
    public final l96 d;
    public s31 d0;
    public final yb e;
    public final od6 e0;
    public final iwb f;
    public ValueAnimator f0;
    public boolean g0;
    public final l96 h;
    public final od6 h0;
    public final hhc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public fe6(Context context, dkb dkbVar, sjb sjbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        this.H = true;
        this.J = new uo3((byte) 8);
        int i = uic.t0;
        this.O = i;
        this.U = new ArrayList();
        final rb8 rb8Var = (rb8) this;
        this.W = new od6(rb8Var, (byte) 1);
        this.e0 = new od6(rb8Var, (byte) 2);
        this.g0 = false;
        this.h0 = new od6(rb8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        xu xuVar = new xu((byte) 24, context, rb8Var);
        this.c = xuVar;
        xuVar.setWillNotDraw(false);
        l96 l96Var = new l96(1, true);
        this.d = l96Var;
        xuVar.setLayoutManager(l96Var);
        yb ybVar = new yb(rb8Var, xuVar, context, i, new fkc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                rb8 rb8Var2 = rb8Var;
                ArrayList arrayList = (ArrayList) obj;
                hhc hhcVar = (hhc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = rb8Var2.r;
                        ne6 ne6Var = rb8Var2.Q;
                        if (ne6Var == null) {
                            m = 0;
                        } else {
                            m = ne6Var.m();
                        }
                        rb8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            de6 de6Var = (de6) arrayList2.get(i2);
                            if (de6Var.b || !de6Var.e || de6Var.g >= m) {
                                int i3 = xd6.b;
                                yfc L = yfc.L(xd6.class);
                                L.H = de6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = rb8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = be6.b;
                            yfc L2 = yfc.L(be6.class);
                            L2.H = (ee6) arrayList3.get(i2);
                            arrayList.add(L2);
                            i2++;
                        }
                        return;
                }
            }
        }, new b83(), (byte) 2);
        this.e = ybVar;
        xuVar.setAdapter(ybVar);
        ybVar.r = false;
        xuVar.setPadding(ul.M(8.0f), ul.M(7.5f), ul.M(8.0f), ul.M(7.5f));
        xuVar.setClipToPadding(false);
        addView(xuVar, n0f.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        xuVar.setOnItemClickListener(new as(rb8Var, sjbVar, dkbVar, (byte) 2));
        qd6 qd6Var = new qd6(rb8Var);
        qd6Var.m = false;
        qd6Var.C = false;
        n63 n63Var = n63.h;
        qd6Var.o(n63Var);
        qd6Var.n(280L);
        qd6Var.D = (byte) 14;
        xuVar.setItemAnimator(qd6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232067);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(svb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new bf5(rb8Var, (byte) 19));
        iwb iwbVar = new iwb(context, null, (byte) 8);
        this.f = iwbVar;
        iwbVar.setWillNotDraw(false);
        l96 l96Var2 = new l96(0, false);
        this.h = l96Var2;
        iwbVar.setLayoutManager(l96Var2);
        hhc hhcVar = new hhc(iwbVar, context, i, 0, false, new fkc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                rb8 rb8Var2 = rb8Var;
                ArrayList arrayList = (ArrayList) obj;
                hhc hhcVar2 = (hhc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = rb8Var2.r;
                        ne6 ne6Var = rb8Var2.Q;
                        if (ne6Var == null) {
                            m = 0;
                        } else {
                            m = ne6Var.m();
                        }
                        rb8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            de6 de6Var = (de6) arrayList2.get(i2);
                            if (de6Var.b || !de6Var.e || de6Var.g >= m) {
                                int i3 = xd6.b;
                                yfc L = yfc.L(xd6.class);
                                L.H = de6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = rb8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = be6.b;
                            yfc L2 = yfc.L(be6.class);
                            L2.H = (ee6) arrayList3.get(i2);
                            arrayList.add(L2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = hhcVar;
        iwbVar.setAdapter(hhcVar);
        hhcVar.r = false;
        iwbVar.setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        iwbVar.setClipToPadding(false);
        addView(iwbVar, n0f.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        iwbVar.setOnItemClickListener(new nd6(rb8Var));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63Var);
        ee3Var.n(350L);
        iwbVar.setItemAnimator(ee3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        ne6 ne6Var = this.Q;
        if (ne6Var != null && ne6Var.o()) {
            TLRPC.GroupCall groupCall = this.Q.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (z) {
                return this.N;
            }
        }
        if (defaultSendAs == null) {
            return uic.h(this.O).e();
        }
        return ai3.n(defaultSendAs);
    }

    private int getListViewTop() {
        xu xuVar = this.c;
        int height = xuVar.getHeight();
        for (int i = 0; i < xuVar.getChildCount(); i++) {
            height = Math.min(xuVar.getChildAt(i).getTop(), height);
        }
        return xuVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return ul.U2(fg6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return fg6.M0(2131744624, null);
    }

    private int getTotalMyStars() {
        int i = (int) this.S;
        for (int i2 = 0; i2 < this.U.size(); i2++) {
            if (((TL_phone.groupCallDonor) this.U.get(i2)).my) {
                i = (int) (i + ((TL_phone.groupCallDonor) this.U.get(i2)).stars);
            }
        }
        return i;
    }

    public final void a() {
        this.S = 0L;
        g(getDefaultPeerId());
        o18 o18Var = ((rb8) this).j0.z1;
        n18 n18Var = o18Var.a;
        n18Var.c(o18Var);
        n18Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        de6 de6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((de6) arrayList.get(i2)).a == i) {
                    de6Var = (de6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                de6Var = null;
                break;
            }
        }
        if (de6Var != null) {
            if (de6Var.a < 0 && de6Var.e) {
                long j = de6Var.g;
                if (j > 0) {
                    this.R -= j;
                    i();
                }
            }
            int i3 = 0;
            while (true) {
                arrayList2 = this.s;
                if (i3 >= arrayList2.size()) {
                    break;
                } else if (((ee6) arrayList2.get(i3)).f.contains(de6Var)) {
                    ((ee6) arrayList2.get(i3)).f.remove(de6Var);
                    if (((ee6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((ee6) arrayList2.get(i3)).c();
                        l();
                    }
                } else {
                    i3++;
                }
            }
            arrayList.remove(i2);
            this.e.O(true);
            if (z) {
                ConnectionsManager.getInstance(this.O).getCurrentTime();
                Collections.sort(arrayList2, new g23(this, (byte) 29));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final yd6 c(int i) {
        yd6 yd6Var;
        de6 de6Var;
        int i2 = 0;
        while (true) {
            xu xuVar = this.c;
            if (i2 < xuVar.getChildCount()) {
                View childAt = xuVar.getChildAt(i2);
                if ((childAt instanceof yd6) && (de6Var = (yd6Var = (yd6) childAt).L) != null && de6Var.a == i) {
                    return yd6Var;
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
        if (i == yt7.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof TL_update.TL_updateGroupCallMessage) {
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) tLObject;
                TLRPC.InputGroupCall inputGroupCall = this.P;
                if (inputGroupCall != null && inputGroupCall.id == longValue) {
                    TLRPC.GroupCallMessage groupCallMessage = tL_updateGroupCallMessage.message;
                    int i4 = groupCallMessage.date;
                    int i5 = groupCallMessage.id;
                    boolean z = groupCallMessage.from_admin;
                    long n = ai3.n(groupCallMessage.from_id);
                    TLRPC.GroupCallMessage groupCallMessage2 = tL_updateGroupCallMessage.message;
                    k(i4, i5, z, n, groupCallMessage2.message, groupCallMessage2.paid_message_stars, booleanValue);
                }
            } else if (tLObject instanceof TL_update.TL_updateDeleteGroupCallMessages) {
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) tLObject;
                TLRPC.InputGroupCall inputGroupCall2 = this.P;
                if (inputGroupCall2 != null && inputGroupCall2.id == longValue) {
                    ArrayList<Integer> arrayList = tL_updateDeleteGroupCallMessages.messages;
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
        if (!this.H) {
            return false;
        }
        if (motionEvent.getAction() == 0 && motionEvent.getY() < r()) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        xu xuVar = this.c;
        if (view == xuVar) {
            if (xuVar.getAlpha() <= 0.0f) {
                return true;
            }
            float max = Math.max(0.0f, this.L - xuVar.getTop()) + xuVar.getY();
            canvas.saveLayerAlpha(xuVar.getX(), xuVar.getY(), xuVar.getX() + xuVar.getWidth(), xuVar.getY() + xuVar.getHeight(), 255, 31);
            canvas.save();
            canvas.translate(0.0f, Math.min((xuVar.getY() + xuVar.getHeight()) - max, getListViewTop()) * (1.0f - xuVar.getAlpha()));
            canvas.clipRect(0.0f, max, getWidth(), getHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            RectF rectF = ul.P;
            rectF.set(0.0f, max, getWidth(), ul.M(12.0f) + max);
            uo3 uo3Var = this.J;
            uo3Var.r(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (xuVar.getY() + xuVar.getHeight()) - ul.M(12.0f), getWidth(), xuVar.getHeight() + xuVar.getBottom());
            uo3Var.r(canvas, rectF, 3, 1.0f);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final boolean e() {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.GroupCall groupCall;
        if (getDefaultPeerId() >= 0 || getDefaultPeerId() == this.N) {
            long j = this.N;
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = this.O;
            if (i >= 0) {
                if (j == uic.h(i2).e()) {
                    return true;
                }
                return false;
            }
            ne6 ne6Var = this.Q;
            if (ne6Var != null && (inputGroupCall = this.P) != null && inputGroupCall.id == ne6Var.j() && (groupCall = this.Q.s) != null && groupCall.creator) {
                return true;
            }
            return se2.w(14, qh7.s1(i2).M0(Long.valueOf(-this.N)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        z31 I = new h41(this.b, new b83()).I(2131624224, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        ne6 ne6Var = this.Q;
        if (ne6Var != null) {
            j = ne6Var.m();
        }
        if (getDefaultPeerId() == this.N && e()) {
            z = true;
        }
        if (l.longValue() < j && !z) {
            return Integer.MIN_VALUE;
        }
        return Integer.valueOf(n);
    }

    public abstract void g(long j);

    public TLRPC.Peer getDefaultSendAs() {
        return null;
    }

    public int getListViewContentTop() {
        xu xuVar = this.c;
        int height = xuVar.getHeight();
        for (int i = 0; i < xuVar.getChildCount(); i++) {
            height = Math.min(xuVar.getChildAt(i).getTop(), height);
        }
        return height;
    }

    public int getMessagesCount() {
        return this.r.size();
    }

    public long getStarsCount() {
        return this.R + this.S;
    }

    public int getUnreadMessagesCount() {
        long m;
        int i = 0;
        if (this.G < 0) {
            return 0;
        }
        ne6 ne6Var = this.Q;
        if (ne6Var == null) {
            m = 0;
        } else {
            m = ne6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                de6 de6Var = (de6) arrayList.get(i);
                int i3 = de6Var.a;
                if (i3 >= 0 && i3 > this.G && (de6Var.b || !de6Var.e || de6Var.g >= m)) {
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
        this.e0.run();
        ArrayList arrayList = new ArrayList();
        if (this.U != null) {
            for (int i = 0; i < this.U.size(); i++) {
                TL_phone.groupCallDonor groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i);
                TLRPC.TL_messageReactor tL_messageReactor = new TLRPC.TL_messageReactor();
                tL_messageReactor.anonymous = groupcalldonor.anonymous;
                tL_messageReactor.my = groupcalldonor.my;
                tL_messageReactor.count = (int) groupcalldonor.stars;
                tL_messageReactor.peer_id = groupcalldonor.peer_id;
                arrayList.add(tL_messageReactor);
            }
        }
        long e = uic.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = ai3.n(defaultSendAs);
        }
        a83 a83Var = new a83((byte) 1);
        int i2 = this.O;
        t7b t7bVar = new t7b(getContext(), i2, this.N, null, null, arrayList, !z, true, e, a83Var);
        rb8 rb8Var = (rb8) this;
        t7bVar.F1 = rb8Var;
        t7bVar.H1 = new nd6(rb8Var);
        t7bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        ee6 ee6Var;
        boolean z3;
        ee6 ee6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((de6) arrayList.get(i4)).a != i2) {
                    i4++;
                } else {
                    return;
                }
            } else {
                int i5 = this.O;
                int currentTime = ConnectionsManager.getInstance(i5).getCurrentTime();
                ?? obj = new Object();
                obj.d = i;
                obj.b = z;
                obj.c = j;
                obj.f = tL_textWithEntities;
                obj.g = j2;
                obj.a = i2;
                obj.e = TextUtils.isEmpty(tL_textWithEntities.text);
                int b = nk5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((ee6) arrayList2.get(i7)).b == j) {
                                ee6Var = (ee6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            ee6Var = null;
                            break;
                        }
                    }
                    if (ee6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        ee6Var2 = obj2;
                    } else {
                        ee6Var.f.add(obj);
                        this.f.m1();
                        z3 = false;
                        ee6Var2 = ee6Var;
                    }
                    ee6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new g23(this, (byte) 29));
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
                        this.R += j5;
                        i();
                    }
                }
                if (obj.a >= 0) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (obj.a < ((de6) arrayList.get(size)).a) {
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
                    this.d.g1(0, ul.M(100.0f));
                    int i8 = obj.a;
                    if (i8 > 0) {
                        this.G = i8;
                    }
                }
                invalidate();
                rb8 rb8Var = (rb8) this;
                xo2 xo2Var = rb8Var.j0.x1;
                if (xo2Var != null) {
                    xo2Var.setCount(rb8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.U.size()) {
                            if (ai3.n(((TL_phone.groupCallDonor) this.U.get(i9)).peer_id) == obj.c) {
                                groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i9);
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
                        if (uic.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = qh7.s1(i5).y1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((ee6) arrayList2.get(i10)).b == obj.c) {
                                ((ee6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((ee6) arrayList2.get(i10)).d;
                            }
                        }
                        this.U.add(groupcalldonor);
                    }
                    long j6 = groupcalldonor.stars;
                    long j7 = obj.g;
                    long j8 = j6 + j7;
                    groupcalldonor.stars = j8;
                    h((int) j8, (int) j7, obj.c);
                }
                s();
                if (z2) {
                    od6 od6Var = this.h0;
                    ul.r(od6Var);
                    ul.f3(od6Var, 100L);
                }
                ne6 ne6Var = this.Q;
                if (ne6Var != null) {
                    ne6Var.L = arrayList;
                    ne6Var.M = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        pa6 pa6Var = this.F;
        if (pa6Var != null) {
            ul.r(pa6Var);
            this.F = null;
        }
        int currentTime = ConnectionsManager.getInstance(this.O).getCurrentTime();
        ArrayList arrayList = this.s;
        int size = arrayList.size();
        int i3 = 0;
        long j = Long.MAX_VALUE;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ee6 ee6Var = (ee6) obj;
            ArrayList arrayList2 = ee6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                de6 de6Var = (de6) obj2;
                long j2 = de6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, nk5.b(ee6Var.a, (int) j2, 0) + de6Var.d);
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
        pa6 pa6Var2 = new pa6(this, (byte) 3);
        this.F = pa6Var2;
        ul.f3(pa6Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = uic.h(i2).i();
        final TL_phone.sendGroupCallMessage sendgroupcallmessage = new TL_phone.sendGroupCallMessage();
        sendgroupcallmessage.call = this.P;
        sendgroupcallmessage.message = tL_textWithEntities;
        int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i4 > 0) {
            sendgroupcallmessage.flags |= 1;
            sendgroupcallmessage.allow_paid_stars = j2;
        }
        sendgroupcallmessage.random_id = Utilities.b.nextLong();
        sendgroupcallmessage.flags |= 2;
        sendgroupcallmessage.send_as = qh7.s1(i2).j1(j);
        ConnectionsManager.getInstance(uic.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                fe6 fe6Var = fe6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = qh7.z0(updates, TL_update.TL_updateMessageID.class);
                    int size = z0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = z0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = fe6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    de6 de6Var = (de6) obj2;
                                    if (de6Var.a == i5) {
                                        de6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    qh7.s1(fe6Var.O).Z3(updates, false);
                } else if (tL_error != null) {
                    ul.e3(new ce2(fe6Var, i5, tL_error, j2, j, tL_textWithEntities));
                }
            }
        });
        if (this.U != null && i4 > 0) {
            int i5 = 0;
            while (true) {
                if (i5 < this.U.size()) {
                    if (((TL_phone.groupCallDonor) this.U.get(i5)).my) {
                        groupcalldonor = (TL_phone.groupCallDonor) this.U.get(i5);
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
                groupcalldonor2.peer_id = qh7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(uic.t0).getCurrentTime();
        if (j != this.N && !e()) {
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
        z31 z31Var = this.a0;
        od6 od6Var = this.e0;
        if (z31Var == null || !z31Var.m) {
            b83 b83Var = new b83();
            t31 t31Var = new t31(getContext(), b83Var);
            this.b0 = t31Var;
            t31Var.a.f(2131624224, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            x31 x31Var = new x31(b83Var, getContext(), true, false);
            this.c0 = x31Var;
            x31Var.e(fg6.M0(2131744622, null));
            this.c0.b = new od6((rb8) this, (byte) 0);
            s31 s31Var = new s31(getContext(), b83Var);
            this.d0 = s31Var;
            s31Var.b = 5000L;
            s31Var.setColor(svb.w0(svb.vj, b83Var));
            this.c0.addView(this.d0, n0f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(30.0f), ul.M(8.0f));
            this.b0.setButton(this.c0);
            z31 f = z31.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = od6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        ul.r(od6Var);
        ul.f3(od6Var, 5000L);
        long j = this.S;
        o18 o18Var = ((rb8) this).j0.z1;
        n18 n18Var = o18Var.a;
        n18Var.c(o18Var);
        if (n18Var.s) {
            n18Var.s = false;
            n18Var.a(1.0f, null);
        }
        ArrayList arrayList = n18Var.e;
        while (arrayList.size() > 4) {
            ((d99) arrayList.remove(0)).y(true);
        }
        int[] iArr2 = n18Var.f;
        d99 d99Var = new d99(iArr2[Utilities.c.nextInt(iArr2.length)], ul.M(70.0f), ul.M(70.0f));
        d99Var.N(n18Var);
        d99Var.F(true);
        d99Var.G(0);
        d99Var.start();
        arrayList.add(d99Var);
        n18Var.invalidate();
        zn znVar = n18Var.c;
        znVar.a();
        znVar.t("+".concat(fg6.E(j, ',')), true, true);
        l18 l18Var = n18Var.d;
        ul.r(l18Var);
        ul.f3(l18Var, 1500L);
        o18Var.getLocationInWindow(o18Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - o18Var.E;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = o18Var.F;
        if (i < 0) {
            o18Var.F = f2 + 0.5f;
        } else {
            o18Var.F = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((o18Var.getWidth() / 2.0f) + iArr[0], (o18Var.getHeight() / 2.0f) + iArr[1], Utilities.i(o18Var.F, 0.9f, 0.3f));
            o18Var.F = 0.0f;
            o18Var.E = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            od6 od6Var = this.W;
            ul.r(od6Var);
            ul.e3(od6Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P != null) {
            ul.r(this.W);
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

    public final boolean q(long j, TLRPC.InputGroupCall inputGroupCall) {
        long j2;
        boolean z;
        TLRPC.InputGroupCall inputGroupCall2 = this.P;
        long j3 = 0;
        if (inputGroupCall2 == null) {
            j2 = 0;
        } else {
            j2 = inputGroupCall2.id;
        }
        if (inputGroupCall != null) {
            j3 = inputGroupCall.id;
        }
        if (j2 != j3) {
            this.r.clear();
            z = true;
            this.e.O(true);
        } else {
            z = false;
        }
        TLRPC.InputGroupCall inputGroupCall3 = this.P;
        int i = yt7.I2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            yt7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            yt7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            od6 od6Var = this.W;
            if (inputGroupCall == null) {
                ul.r(od6Var);
                return z;
            }
            od6Var.run();
        }
        return z;
    }

    public final float r() {
        xu xuVar = this.c;
        return Math.max(Math.max(0.0f, this.L - xuVar.getTop()), getListViewContentTop()) + xuVar.getY();
    }

    public final void s() {
        ce6 ce6Var;
        ee6 ee6Var;
        yd6 yd6Var;
        de6 de6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new g23((byte) 28));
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
            hashMap.put(Long.valueOf(ai3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            xu xuVar = this.c;
            if (i6 >= xuVar.getChildCount()) {
                break;
            }
            View childAt = xuVar.getChildAt(i6);
            if ((childAt instanceof yd6) && (de6Var = (yd6Var = (yd6) childAt).L) != null) {
                int d = d(de6Var.c);
                de6 de6Var2 = yd6Var.L;
                if (d != de6Var2.h) {
                    de6Var2.h = d;
                    yd6Var.set(de6Var2);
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
            de6 de6Var3 = (de6) arrayList3.get(i7);
            int d2 = d(de6Var3.c);
            if (d2 != de6Var3.h) {
                de6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            iwb iwbVar = this.f;
            if (i8 >= iwbVar.getChildCount()) {
                break;
            }
            View childAt2 = iwbVar.getChildAt(i8);
            if ((childAt2 instanceof ce6) && (ee6Var = (ce6Var = (ce6) childAt2).f) != null) {
                int d3 = d(ee6Var.b);
                ee6 ee6Var2 = ce6Var.f;
                if (d3 != ee6Var2.e) {
                    ee6Var2.e = d3;
                    ce6Var.set(ee6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                ee6 ee6Var3 = (ee6) arrayList4.get(i);
                int d4 = d(ee6Var3.b);
                if (d4 != ee6Var3.e) {
                    ee6Var3.e = d4;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setAllowTouches(boolean z) {
        this.H = z;
    }

    public void setLivePlayer(ne6 ne6Var) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        if (this.Q == null) {
            z = true;
        } else {
            z = false;
        }
        this.Q = ne6Var;
        if (z && ne6Var != null && (arrayList = ne6Var.L) != null && (arrayList2 = ne6Var.M) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(ne6Var.L);
            arrayList4.addAll(ne6Var.M);
            this.e.O(true);
            ConnectionsManager.getInstance(this.O).getCurrentTime();
            Collections.sort(arrayList4, new g23(this, (byte) 29));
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
        if (z && this.K == (!arrayList.isEmpty())) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        this.K = !isEmpty;
        float f = 1.0f;
        iwb iwbVar = this.f;
        xu xuVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = xuVar.animate();
            if (this.K) {
                M3 = 0.0f;
            } else {
                M3 = ul.M(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M3);
            n63 n63Var = n63.h;
            translationY.setInterpolator(n63Var).setUpdateListener(new dc4(this, (byte) 28)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = iwbVar.animate();
            if (this.K) {
                M4 = 0.0f;
            } else {
                M4 = ul.M(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(M4);
            if (!this.K) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(n63Var).setDuration(420L).start();
            return;
        }
        if (!isEmpty) {
            M = 0.0f;
        } else {
            M = ul.M(35.0f);
        }
        xuVar.setTranslationY(M);
        if (this.K) {
            M2 = 0.0f;
        } else {
            M2 = ul.M(35.0f);
        }
        iwbVar.setTranslationY(M2);
        if (!this.K) {
            f = 0.0f;
        }
        iwbVar.setAlpha(f);
        invalidate();
    }
}

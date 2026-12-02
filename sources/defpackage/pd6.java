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
public abstract class pd6 extends FrameLayout implements as7 {
    public boolean E;
    public qc6 F;
    public int G;
    public boolean H;
    public long I;
    public final no3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public xd6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final zc6 W;
    public final View a;
    public t31 a0;
    public final FrameLayout b;
    public n31 b0;
    public final ru c;
    public r31 c0;
    public final v86 d;
    public m31 d0;
    public final wb e;
    public final zc6 e0;
    public final nub f;
    public ValueAnimator f0;
    public boolean g0;
    public final v86 h;
    public final zc6 h0;
    public final lfc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public pd6(Context context, hib hibVar, whb whbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        this.H = true;
        this.J = new no3((byte) 8);
        int i = ygc.t0;
        this.O = i;
        this.U = new ArrayList();
        final ba8 ba8Var = (ba8) this;
        this.W = new zc6(ba8Var, (byte) 1);
        this.e0 = new zc6(ba8Var, (byte) 2);
        this.g0 = false;
        this.h0 = new zc6(ba8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        ru ruVar = new ru((byte) 24, context, ba8Var);
        this.c = ruVar;
        ruVar.setWillNotDraw(false);
        v86 v86Var = new v86(1, true);
        this.d = v86Var;
        ruVar.setLayoutManager(v86Var);
        wb wbVar = new wb(ba8Var, ruVar, context, i, new jic() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                ba8 ba8Var2 = ba8Var;
                ArrayList arrayList = (ArrayList) obj;
                lfc lfcVar = (lfc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = ba8Var2.r;
                        xd6 xd6Var = ba8Var2.Q;
                        if (xd6Var == null) {
                            m = 0;
                        } else {
                            m = xd6Var.m();
                        }
                        ba8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            nd6 nd6Var = (nd6) arrayList2.get(i2);
                            if (nd6Var.b || !nd6Var.e || nd6Var.g >= m) {
                                int i3 = hd6.b;
                                cec L = cec.L(hd6.class);
                                L.H = nd6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = ba8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = ld6.b;
                            cec L2 = cec.L(ld6.class);
                            L2.H = (od6) arrayList3.get(i2);
                            arrayList.add(L2);
                            i2++;
                        }
                        return;
                }
            }
        }, new w73(), (byte) 2);
        this.e = wbVar;
        ruVar.setAdapter(wbVar);
        wbVar.r = false;
        ruVar.setPadding(ol.M(8.0f), ol.M(7.5f), ol.M(8.0f), ol.M(7.5f));
        ruVar.setClipToPadding(false);
        addView(ruVar, tye.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        ruVar.setOnItemClickListener(new ur(ba8Var, whbVar, hibVar, (byte) 2));
        bd6 bd6Var = new bd6(ba8Var);
        bd6Var.m = false;
        bd6Var.C = false;
        j63 j63Var = j63.h;
        bd6Var.o(j63Var);
        bd6Var.n(280L);
        bd6Var.D = (byte) 14;
        ruVar.setItemAnimator(bd6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232067);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(xtb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new ne5(ba8Var, (byte) 19));
        nub nubVar = new nub(context, null, (byte) 8);
        this.f = nubVar;
        nubVar.setWillNotDraw(false);
        v86 v86Var2 = new v86(0, false);
        this.h = v86Var2;
        nubVar.setLayoutManager(v86Var2);
        lfc lfcVar = new lfc(nubVar, context, i, 0, false, new jic() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                ba8 ba8Var2 = ba8Var;
                ArrayList arrayList = (ArrayList) obj;
                lfc lfcVar2 = (lfc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = ba8Var2.r;
                        xd6 xd6Var = ba8Var2.Q;
                        if (xd6Var == null) {
                            m = 0;
                        } else {
                            m = xd6Var.m();
                        }
                        ba8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            nd6 nd6Var = (nd6) arrayList2.get(i2);
                            if (nd6Var.b || !nd6Var.e || nd6Var.g >= m) {
                                int i3 = hd6.b;
                                cec L = cec.L(hd6.class);
                                L.H = nd6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = ba8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = ld6.b;
                            cec L2 = cec.L(ld6.class);
                            L2.H = (od6) arrayList3.get(i2);
                            arrayList.add(L2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = lfcVar;
        nubVar.setAdapter(lfcVar);
        lfcVar.r = false;
        nubVar.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        nubVar.setClipToPadding(false);
        addView(nubVar, tye.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        nubVar.setOnItemClickListener(new yc6(ba8Var));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63Var);
        yd3Var.n(350L);
        nubVar.setItemAnimator(yd3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        xd6 xd6Var = this.Q;
        if (xd6Var != null && xd6Var.o()) {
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
            return ygc.h(this.O).e();
        }
        return uh3.n(defaultSendAs);
    }

    private int getListViewTop() {
        ru ruVar = this.c;
        int height = ruVar.getHeight();
        for (int i = 0; i < ruVar.getChildCount(); i++) {
            height = Math.min(ruVar.getChildAt(i).getTop(), height);
        }
        return ruVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return ol.T2(pf6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return pf6.M0(2131744668, null);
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
        a08 a08Var = ((ba8) this).j0.T1;
        zz7 zz7Var = a08Var.a;
        zz7Var.c(a08Var);
        zz7Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        nd6 nd6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((nd6) arrayList.get(i2)).a == i) {
                    nd6Var = (nd6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                nd6Var = null;
                break;
            }
        }
        if (nd6Var != null) {
            if (nd6Var.a < 0 && nd6Var.e) {
                long j = nd6Var.g;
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
                } else if (((od6) arrayList2.get(i3)).f.contains(nd6Var)) {
                    ((od6) arrayList2.get(i3)).f.remove(nd6Var);
                    if (((od6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((od6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new b23(this, (byte) 29));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final id6 c(int i) {
        id6 id6Var;
        nd6 nd6Var;
        int i2 = 0;
        while (true) {
            ru ruVar = this.c;
            if (i2 < ruVar.getChildCount()) {
                View childAt = ruVar.getChildAt(i2);
                if ((childAt instanceof id6) && (nd6Var = (id6Var = (id6) childAt).L) != null && nd6Var.a == i) {
                    return id6Var;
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
        if (i == es7.G2) {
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
                    long n = uh3.n(groupCallMessage.from_id);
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
        ru ruVar = this.c;
        if (view == ruVar) {
            if (ruVar.getAlpha() <= 0.0f) {
                return true;
            }
            float max = Math.max(0.0f, this.L - ruVar.getTop()) + ruVar.getY();
            canvas.saveLayerAlpha(ruVar.getX(), ruVar.getY(), ruVar.getX() + ruVar.getWidth(), ruVar.getY() + ruVar.getHeight(), 255, 31);
            canvas.save();
            canvas.translate(0.0f, Math.min((ruVar.getY() + ruVar.getHeight()) - max, getListViewTop()) * (1.0f - ruVar.getAlpha()));
            canvas.clipRect(0.0f, max, getWidth(), getHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            RectF rectF = ol.P;
            rectF.set(0.0f, max, getWidth(), ol.M(12.0f) + max);
            no3 no3Var = this.J;
            no3Var.r(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (ruVar.getY() + ruVar.getHeight()) - ol.M(12.0f), getWidth(), ruVar.getHeight() + ruVar.getBottom());
            no3Var.r(canvas, rectF, 3, 1.0f);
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
                if (j == ygc.h(i2).e()) {
                    return true;
                }
                return false;
            }
            xd6 xd6Var = this.Q;
            if (xd6Var != null && (inputGroupCall = this.P) != null && inputGroupCall.id == xd6Var.j() && (groupCall = this.Q.s) != null && groupCall.creator) {
                return true;
            }
            return ne2.w(14, zg7.s1(i2).M0(Long.valueOf(-this.N)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        t31 I = new b41(this.b, new w73()).I(2131624223, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        xd6 xd6Var = this.Q;
        if (xd6Var != null) {
            j = xd6Var.m();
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
        ru ruVar = this.c;
        int height = ruVar.getHeight();
        for (int i = 0; i < ruVar.getChildCount(); i++) {
            height = Math.min(ruVar.getChildAt(i).getTop(), height);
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
        xd6 xd6Var = this.Q;
        if (xd6Var == null) {
            m = 0;
        } else {
            m = xd6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                nd6 nd6Var = (nd6) arrayList.get(i);
                int i3 = nd6Var.a;
                if (i3 >= 0 && i3 > this.G && (nd6Var.b || !nd6Var.e || nd6Var.g >= m)) {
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
        long e = ygc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = uh3.n(defaultSendAs);
        }
        v73 v73Var = new v73((byte) 1);
        int i2 = this.O;
        w5b w5bVar = new w5b(getContext(), i2, this.N, null, null, arrayList, !z, true, e, v73Var);
        ba8 ba8Var = (ba8) this;
        w5bVar.F1 = ba8Var;
        w5bVar.H1 = new yc6(ba8Var);
        w5bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        od6 od6Var;
        boolean z3;
        od6 od6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((nd6) arrayList.get(i4)).a != i2) {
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
                int b = yj5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((od6) arrayList2.get(i7)).b == j) {
                                od6Var = (od6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            od6Var = null;
                            break;
                        }
                    }
                    if (od6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        od6Var2 = obj2;
                    } else {
                        od6Var.f.add(obj);
                        this.f.m1();
                        z3 = false;
                        od6Var2 = od6Var;
                    }
                    od6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new b23(this, (byte) 29));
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
                        if (obj.a < ((nd6) arrayList.get(size)).a) {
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
                    this.d.g1(0, ol.M(100.0f));
                    int i8 = obj.a;
                    if (i8 > 0) {
                        this.G = i8;
                    }
                }
                invalidate();
                ba8 ba8Var = (ba8) this;
                so2 so2Var = ba8Var.j0.R1;
                if (so2Var != null) {
                    so2Var.setCount(ba8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.U.size()) {
                            if (uh3.n(((TL_phone.groupCallDonor) this.U.get(i9)).peer_id) == obj.c) {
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
                        if (ygc.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = zg7.s1(i5).y1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((od6) arrayList2.get(i10)).b == obj.c) {
                                ((od6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((od6) arrayList2.get(i10)).d;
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
                    zc6 zc6Var = this.h0;
                    ol.r(zc6Var);
                    ol.e3(zc6Var, 100L);
                }
                xd6 xd6Var = this.Q;
                if (xd6Var != null) {
                    xd6Var.L = arrayList;
                    xd6Var.M = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        qc6 qc6Var = this.F;
        if (qc6Var != null) {
            ol.r(qc6Var);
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
            od6 od6Var = (od6) obj;
            ArrayList arrayList2 = od6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                nd6 nd6Var = (nd6) obj2;
                long j2 = nd6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, yj5.b(od6Var.a, (int) j2, 0) + nd6Var.d);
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
        qc6 qc6Var2 = new qc6(this, (byte) 2);
        this.F = qc6Var2;
        ol.e3(qc6Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = ygc.h(i2).i();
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
        sendgroupcallmessage.send_as = zg7.s1(i2).j1(j);
        ConnectionsManager.getInstance(ygc.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                pd6 pd6Var = pd6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = zg7.z0(updates, TL_update.TL_updateMessageID.class);
                    int size = z0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = z0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = pd6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    nd6 nd6Var = (nd6) obj2;
                                    if (nd6Var.a == i5) {
                                        nd6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    zg7.s1(pd6Var.O).X3(updates, false);
                } else if (tL_error != null) {
                    ol.d3(new xd2(pd6Var, i5, tL_error, j2, j, tL_textWithEntities));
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
                groupcalldonor2.peer_id = zg7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(ygc.t0).getCurrentTime();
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
        t31 t31Var = this.a0;
        zc6 zc6Var = this.e0;
        if (t31Var == null || !t31Var.m) {
            w73 w73Var = new w73();
            n31 n31Var = new n31(getContext(), w73Var);
            this.b0 = n31Var;
            n31Var.a.f(2131624223, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            r31 r31Var = new r31(w73Var, getContext(), true, false);
            this.c0 = r31Var;
            r31Var.e(pf6.M0(2131744666, null));
            this.c0.b = new zc6((ba8) this, (byte) 0);
            m31 m31Var = new m31(getContext(), w73Var);
            this.d0 = m31Var;
            m31Var.b = 5000L;
            m31Var.setColor(xtb.v0(xtb.xj, w73Var));
            this.c0.addView(this.d0, tye.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(30.0f), ol.M(8.0f));
            this.b0.setButton(this.c0);
            t31 f = t31.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = zc6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        ol.r(zc6Var);
        ol.e3(zc6Var, 5000L);
        long j = this.S;
        a08 a08Var = ((ba8) this).j0.T1;
        zz7 zz7Var = a08Var.a;
        zz7Var.c(a08Var);
        if (zz7Var.s) {
            zz7Var.s = false;
            zz7Var.a(1.0f, null);
        }
        ArrayList arrayList = zz7Var.e;
        while (arrayList.size() > 4) {
            ((l79) arrayList.remove(0)).x(true);
        }
        int[] iArr2 = zz7Var.f;
        l79 l79Var = new l79(iArr2[Utilities.c.nextInt(iArr2.length)], ol.M(70.0f), ol.M(70.0f));
        l79Var.M(zz7Var);
        l79Var.E(true);
        l79Var.F(0);
        l79Var.start();
        arrayList.add(l79Var);
        zz7Var.invalidate();
        tn tnVar = zz7Var.c;
        tnVar.a();
        tnVar.t("+".concat(pf6.E(j, ',')), true, true);
        xz7 xz7Var = zz7Var.d;
        ol.r(xz7Var);
        ol.e3(xz7Var, 1500L);
        a08Var.getLocationInWindow(a08Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - a08Var.E;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = a08Var.F;
        if (i < 0) {
            a08Var.F = f2 + 0.5f;
        } else {
            a08Var.F = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((a08Var.getWidth() / 2.0f) + iArr[0], (a08Var.getHeight() / 2.0f) + iArr[1], Utilities.i(a08Var.F, 0.9f, 0.3f));
            a08Var.F = 0.0f;
            a08Var.E = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            zc6 zc6Var = this.W;
            ol.r(zc6Var);
            ol.d3(zc6Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P != null) {
            ol.r(this.W);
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
        int i = es7.G2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            es7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            es7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            zc6 zc6Var = this.W;
            if (inputGroupCall == null) {
                ol.r(zc6Var);
                return z;
            }
            zc6Var.run();
        }
        return z;
    }

    public final float r() {
        ru ruVar = this.c;
        return Math.max(Math.max(0.0f, this.L - ruVar.getTop()), getListViewContentTop()) + ruVar.getY();
    }

    public final void s() {
        md6 md6Var;
        od6 od6Var;
        id6 id6Var;
        nd6 nd6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new b23((byte) 28));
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
            hashMap.put(Long.valueOf(uh3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            ru ruVar = this.c;
            if (i6 >= ruVar.getChildCount()) {
                break;
            }
            View childAt = ruVar.getChildAt(i6);
            if ((childAt instanceof id6) && (nd6Var = (id6Var = (id6) childAt).L) != null) {
                int d = d(nd6Var.c);
                nd6 nd6Var2 = id6Var.L;
                if (d != nd6Var2.h) {
                    nd6Var2.h = d;
                    id6Var.set(nd6Var2);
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
            nd6 nd6Var3 = (nd6) arrayList3.get(i7);
            int d2 = d(nd6Var3.c);
            if (d2 != nd6Var3.h) {
                nd6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            nub nubVar = this.f;
            if (i8 >= nubVar.getChildCount()) {
                break;
            }
            View childAt2 = nubVar.getChildAt(i8);
            if ((childAt2 instanceof md6) && (od6Var = (md6Var = (md6) childAt2).f) != null) {
                int d3 = d(od6Var.b);
                od6 od6Var2 = md6Var.f;
                if (d3 != od6Var2.e) {
                    od6Var2.e = d3;
                    md6Var.set(od6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                od6 od6Var3 = (od6) arrayList4.get(i);
                int d4 = d(od6Var3.b);
                if (d4 != od6Var3.e) {
                    od6Var3.e = d4;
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

    public void setLivePlayer(xd6 xd6Var) {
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
        this.Q = xd6Var;
        if (z && xd6Var != null && (arrayList = xd6Var.L) != null && (arrayList2 = xd6Var.M) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(xd6Var.L);
            arrayList4.addAll(xd6Var.M);
            this.e.O(true);
            ConnectionsManager.getInstance(this.O).getCurrentTime();
            Collections.sort(arrayList4, new b23(this, (byte) 29));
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
        nub nubVar = this.f;
        ru ruVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = ruVar.animate();
            if (this.K) {
                M3 = 0.0f;
            } else {
                M3 = ol.M(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M3);
            j63 j63Var = j63.h;
            translationY.setInterpolator(j63Var).setUpdateListener(new yh4(this, (byte) 24)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = nubVar.animate();
            if (this.K) {
                M4 = 0.0f;
            } else {
                M4 = ol.M(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(M4);
            if (!this.K) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(j63Var).setDuration(420L).start();
            return;
        }
        if (!isEmpty) {
            M = 0.0f;
        } else {
            M = ol.M(35.0f);
        }
        ruVar.setTranslationY(M);
        if (this.K) {
            M2 = 0.0f;
        } else {
            M2 = ol.M(35.0f);
        }
        nubVar.setTranslationY(M2);
        if (!this.K) {
            f = 0.0f;
        }
        nubVar.setAlpha(f);
        invalidate();
    }
}

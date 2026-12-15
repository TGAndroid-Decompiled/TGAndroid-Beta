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
public abstract class fg6 extends FrameLayout implements kv7 {
    public boolean E;
    public d86 F;
    public int G;
    public boolean H;
    public long I;
    public final jp3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public ng6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final of6 W;
    public final View a;
    public e41 a0;
    public final FrameLayout b;
    public y31 b0;
    public final cv c;
    public c41 c0;
    public final lb6 d;
    public x31 d0;
    public final zb e;
    public final of6 e0;
    public final lyb f;
    public ValueAnimator f0;
    public boolean g0;
    public final lb6 h;
    public final of6 h0;
    public final kjc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public fg6(Context context, gmb gmbVar, vlb vlbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        this.H = true;
        this.J = new jp3((byte) 8);
        int i = wkc.t0;
        this.O = i;
        this.U = new ArrayList();
        final pd8 pd8Var = (pd8) this;
        this.W = new of6(pd8Var, (byte) 1);
        this.e0 = new of6(pd8Var, (byte) 2);
        this.g0 = false;
        this.h0 = new of6(pd8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        cv cvVar = new cv((byte) 26, context, pd8Var);
        this.c = cvVar;
        cvVar.setWillNotDraw(false);
        lb6 lb6Var = new lb6(1, true);
        this.d = lb6Var;
        cvVar.setLayoutManager(lb6Var);
        zb zbVar = new zb(pd8Var, cvVar, context, i, new jmc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                pd8 pd8Var2 = pd8Var;
                ArrayList arrayList = (ArrayList) obj;
                kjc kjcVar = (kjc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = pd8Var2.r;
                        ng6 ng6Var = pd8Var2.Q;
                        if (ng6Var == null) {
                            m = 0;
                        } else {
                            m = ng6Var.m();
                        }
                        pd8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            dg6 dg6Var = (dg6) arrayList2.get(i2);
                            if (dg6Var.b || !dg6Var.e || dg6Var.g >= m) {
                                int i3 = xf6.b;
                                zhc M = zhc.M(xf6.class);
                                M.H = dg6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = pd8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = bg6.b;
                            zhc M2 = zhc.M(bg6.class);
                            M2.H = (eg6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, new s83(), (byte) 2);
        this.e = zbVar;
        cvVar.setAdapter(zbVar);
        zbVar.r = false;
        cvVar.setPadding(bm.M(8.0f), bm.M(7.5f), bm.M(8.0f), bm.M(7.5f));
        cvVar.setClipToPadding(false);
        addView(cvVar, x2f.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        cvVar.setOnItemClickListener(new is(pd8Var, vlbVar, gmbVar, (byte) 2));
        sf6 sf6Var = new sf6(pd8Var);
        sf6Var.m = false;
        sf6Var.C = false;
        f73 f73Var = f73.h;
        sf6Var.o(f73Var);
        sf6Var.n(280L);
        sf6Var.D = (byte) 14;
        cvVar.setItemAnimator(sf6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232069);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(vxb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new og5(pd8Var, (byte) 22));
        lyb lybVar = new lyb(context, null, (byte) 8);
        this.f = lybVar;
        lybVar.setWillNotDraw(false);
        lb6 lb6Var2 = new lb6(0, false);
        this.h = lb6Var2;
        lybVar.setLayoutManager(lb6Var2);
        kjc kjcVar = new kjc(lybVar, context, i, 0, false, new jmc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                pd8 pd8Var2 = pd8Var;
                ArrayList arrayList = (ArrayList) obj;
                kjc kjcVar2 = (kjc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = pd8Var2.r;
                        ng6 ng6Var = pd8Var2.Q;
                        if (ng6Var == null) {
                            m = 0;
                        } else {
                            m = ng6Var.m();
                        }
                        pd8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            dg6 dg6Var = (dg6) arrayList2.get(i2);
                            if (dg6Var.b || !dg6Var.e || dg6Var.g >= m) {
                                int i3 = xf6.b;
                                zhc M = zhc.M(xf6.class);
                                M.H = dg6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = pd8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = bg6.b;
                            zhc M2 = zhc.M(bg6.class);
                            M2.H = (eg6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = kjcVar;
        lybVar.setAdapter(kjcVar);
        kjcVar.r = false;
        lybVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        lybVar.setClipToPadding(false);
        addView(lybVar, x2f.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        lybVar.setOnItemClickListener(new nf6(pd8Var));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73Var);
        ve3Var.n(350L);
        lybVar.setItemAnimator(ve3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        ng6 ng6Var = this.Q;
        if (ng6Var != null && ng6Var.o()) {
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
            return wkc.h(this.O).e();
        }
        return ri3.n(defaultSendAs);
    }

    private int getListViewTop() {
        cv cvVar = this.c;
        int height = cvVar.getHeight();
        for (int i = 0; i < cvVar.getChildCount(); i++) {
            height = Math.min(cvVar.getChildAt(i).getTop(), height);
        }
        return cvVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return bm.V2(fi6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return fi6.M0(2131744585, null);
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
        k38 k38Var = ((pd8) this).j0.A1;
        j38 j38Var = k38Var.a;
        j38Var.c(k38Var);
        j38Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        dg6 dg6Var;
        ArrayList arrayList2;
        boolean z;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((dg6) arrayList.get(i2)).a == i) {
                    dg6Var = (dg6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                dg6Var = null;
                break;
            }
        }
        if (dg6Var != null) {
            if (dg6Var.a < 0 && dg6Var.e) {
                long j = dg6Var.g;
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
                } else if (((eg6) arrayList2.get(i3)).f.contains(dg6Var)) {
                    ((eg6) arrayList2.get(i3)).f.remove(dg6Var);
                    if (((eg6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((eg6) arrayList2.get(i3)).c();
                        l();
                    }
                } else {
                    i3++;
                }
            }
            z = false;
            arrayList.remove(i2);
            this.e.O(true);
            if (z) {
                ConnectionsManager.getInstance(this.O).getCurrentTime();
                Collections.sort(arrayList2, new rf6(this, (byte) 0));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final yf6 c(int i) {
        yf6 yf6Var;
        dg6 dg6Var;
        int i2 = 0;
        while (true) {
            cv cvVar = this.c;
            if (i2 < cvVar.getChildCount()) {
                View childAt = cvVar.getChildAt(i2);
                if ((childAt instanceof yf6) && (dg6Var = (yf6Var = (yf6) childAt).L) != null && dg6Var.a == i) {
                    return yf6Var;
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
        if (i == ov7.I2) {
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
                    long n = ri3.n(groupCallMessage.from_id);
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
        cv cvVar = this.c;
        if (view == cvVar) {
            if (cvVar.getAlpha() <= 0.0f) {
                return true;
            }
            float max = Math.max(0.0f, this.L - cvVar.getTop()) + cvVar.getY();
            canvas.saveLayerAlpha(cvVar.getX(), cvVar.getY(), cvVar.getX() + cvVar.getWidth(), cvVar.getY() + cvVar.getHeight(), 255, 31);
            canvas.save();
            canvas.translate(0.0f, Math.min((cvVar.getY() + cvVar.getHeight()) - max, getListViewTop()) * (1.0f - cvVar.getAlpha()));
            canvas.clipRect(0.0f, max, getWidth(), getHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            RectF rectF = bm.P;
            rectF.set(0.0f, max, getWidth(), bm.M(12.0f) + max);
            jp3 jp3Var = this.J;
            jp3Var.q(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (cvVar.getY() + cvVar.getHeight()) - bm.M(12.0f), getWidth(), cvVar.getHeight() + cvVar.getBottom());
            jp3Var.q(canvas, rectF, 3, 1.0f);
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
                if (j == wkc.h(i2).e()) {
                    return true;
                }
                return false;
            }
            ng6 ng6Var = this.Q;
            if (ng6Var != null && (inputGroupCall = this.P) != null && inputGroupCall.id == ng6Var.j() && (groupCall = this.Q.s) != null && groupCall.creator) {
                return true;
            }
            return bf2.w(14, ij7.s1(i2).M0(Long.valueOf(-this.N)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        e41 I = new m41(this.b, new s83()).I(2131624224, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        ng6 ng6Var = this.Q;
        if (ng6Var != null) {
            j = ng6Var.m();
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
        cv cvVar = this.c;
        int height = cvVar.getHeight();
        for (int i = 0; i < cvVar.getChildCount(); i++) {
            height = Math.min(cvVar.getChildAt(i).getTop(), height);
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
        ng6 ng6Var = this.Q;
        if (ng6Var == null) {
            m = 0;
        } else {
            m = ng6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                dg6 dg6Var = (dg6) arrayList.get(i);
                int i3 = dg6Var.a;
                if (i3 >= 0 && i3 > this.G && (dg6Var.b || !dg6Var.e || dg6Var.g >= m)) {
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
        long e = wkc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = ri3.n(defaultSendAs);
        }
        r83 r83Var = new r83((byte) 1);
        int i2 = this.O;
        x9b x9bVar = new x9b(getContext(), i2, this.N, null, null, arrayList, !z, true, e, r83Var);
        pd8 pd8Var = (pd8) this;
        x9bVar.F1 = pd8Var;
        x9bVar.H1 = new nf6(pd8Var);
        x9bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        eg6 eg6Var;
        boolean z3;
        eg6 eg6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((dg6) arrayList.get(i4)).a != i2) {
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
                int b = lm5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((eg6) arrayList2.get(i7)).b == j) {
                                eg6Var = (eg6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            eg6Var = null;
                            break;
                        }
                    }
                    if (eg6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        eg6Var2 = obj2;
                    } else {
                        eg6Var.f.add(obj);
                        this.f.m1();
                        z3 = false;
                        eg6Var2 = eg6Var;
                    }
                    eg6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new rf6(this, (byte) 0));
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
                        if (obj.a < ((dg6) arrayList.get(size)).a) {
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
                    this.d.g1(0, bm.M(100.0f));
                    int i8 = obj.a;
                    if (i8 > 0) {
                        this.G = i8;
                    }
                }
                invalidate();
                pd8 pd8Var = (pd8) this;
                op2 op2Var = pd8Var.j0.y1;
                if (op2Var != null) {
                    op2Var.setCount(pd8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.U.size()) {
                            if (ri3.n(((TL_phone.groupCallDonor) this.U.get(i9)).peer_id) == obj.c) {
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
                        if (wkc.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = ij7.s1(i5).y1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((eg6) arrayList2.get(i10)).b == obj.c) {
                                ((eg6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((eg6) arrayList2.get(i10)).d;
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
                    of6 of6Var = this.h0;
                    bm.r(of6Var);
                    bm.g3(of6Var, 100L);
                }
                ng6 ng6Var = this.Q;
                if (ng6Var != null) {
                    ng6Var.L = arrayList;
                    ng6Var.M = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        d86 d86Var = this.F;
        if (d86Var != null) {
            bm.r(d86Var);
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
            eg6 eg6Var = (eg6) obj;
            ArrayList arrayList2 = eg6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                dg6 dg6Var = (dg6) obj2;
                long j2 = dg6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, lm5.b(eg6Var.a, (int) j2, 0) + dg6Var.d);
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
        d86 d86Var2 = new d86(this, (byte) 6);
        this.F = d86Var2;
        bm.g3(d86Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = wkc.h(i2).i();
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
        sendgroupcallmessage.send_as = ij7.s1(i2).j1(j);
        ConnectionsManager.getInstance(wkc.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                fg6 fg6Var = fg6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = ij7.z0(updates, TL_update.TL_updateMessageID.class);
                    int size = z0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = z0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = fg6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    dg6 dg6Var = (dg6) obj2;
                                    if (dg6Var.a == i5) {
                                        dg6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    ij7.s1(fg6Var.O).Z3(updates, false);
                } else if (tL_error != null) {
                    bm.f3(new le2(fg6Var, i5, tL_error, j2, j, tL_textWithEntities));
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
                groupcalldonor2.peer_id = ij7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(wkc.t0).getCurrentTime();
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
        e41 e41Var = this.a0;
        of6 of6Var = this.e0;
        if (e41Var == null || !e41Var.m) {
            s83 s83Var = new s83();
            y31 y31Var = new y31(getContext(), s83Var);
            this.b0 = y31Var;
            y31Var.a.f(2131624224, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            c41 c41Var = new c41(s83Var, getContext(), true, false);
            this.c0 = c41Var;
            c41Var.e(fi6.M0(2131744583, null));
            this.c0.b = new of6((pd8) this, (byte) 0);
            x31 x31Var = new x31(getContext(), s83Var);
            this.d0 = x31Var;
            x31Var.b = 5000L;
            x31Var.setColor(vxb.u0(vxb.pj, s83Var));
            this.c0.addView(this.d0, x2f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
            this.b0.setButton(this.c0);
            e41 f = e41.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = of6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        bm.r(of6Var);
        bm.g3(of6Var, 5000L);
        long j = this.S;
        k38 k38Var = ((pd8) this).j0.A1;
        j38 j38Var = k38Var.a;
        j38Var.c(k38Var);
        if (j38Var.s) {
            j38Var.s = false;
            j38Var.a(1.0f, null);
        }
        ArrayList arrayList = j38Var.e;
        while (arrayList.size() > 4) {
            ((ab9) arrayList.remove(0)).y(true);
        }
        int[] iArr2 = j38Var.f;
        ab9 ab9Var = new ab9(iArr2[Utilities.c.nextInt(iArr2.length)], bm.M(70.0f), bm.M(70.0f));
        ab9Var.N(j38Var);
        ab9Var.F(true);
        ab9Var.G(0);
        ab9Var.start();
        arrayList.add(ab9Var);
        j38Var.invalidate();
        io ioVar = j38Var.c;
        ioVar.a();
        ioVar.t("+".concat(fi6.E(j, ',')), true, true);
        h38 h38Var = j38Var.d;
        bm.r(h38Var);
        bm.g3(h38Var, 1500L);
        k38Var.getLocationInWindow(k38Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - k38Var.E;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = k38Var.F;
        if (i < 0) {
            k38Var.F = f2 + 0.5f;
        } else {
            k38Var.F = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((k38Var.getWidth() / 2.0f) + iArr[0], (k38Var.getHeight() / 2.0f) + iArr[1], Utilities.i(k38Var.F, 0.9f, 0.3f));
            k38Var.F = 0.0f;
            k38Var.E = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            of6 of6Var = this.W;
            bm.r(of6Var);
            bm.f3(of6Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P != null) {
            bm.r(this.W);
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
        int i = ov7.I2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            ov7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            ov7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            of6 of6Var = this.W;
            if (inputGroupCall == null) {
                bm.r(of6Var);
                return z;
            }
            of6Var.run();
        }
        return z;
    }

    public final float r() {
        cv cvVar = this.c;
        return Math.max(Math.max(0.0f, this.L - cvVar.getTop()), getListViewContentTop()) + cvVar.getY();
    }

    public final void s() {
        cg6 cg6Var;
        eg6 eg6Var;
        yf6 yf6Var;
        dg6 dg6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new v23((byte) 29));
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
            hashMap.put(Long.valueOf(ri3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            cv cvVar = this.c;
            if (i6 >= cvVar.getChildCount()) {
                break;
            }
            View childAt = cvVar.getChildAt(i6);
            if ((childAt instanceof yf6) && (dg6Var = (yf6Var = (yf6) childAt).L) != null) {
                int d = d(dg6Var.c);
                dg6 dg6Var2 = yf6Var.L;
                if (d != dg6Var2.h) {
                    dg6Var2.h = d;
                    yf6Var.set(dg6Var2);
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
            dg6 dg6Var3 = (dg6) arrayList3.get(i7);
            int d2 = d(dg6Var3.c);
            if (d2 != dg6Var3.h) {
                dg6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            lyb lybVar = this.f;
            if (i8 >= lybVar.getChildCount()) {
                break;
            }
            View childAt2 = lybVar.getChildAt(i8);
            if ((childAt2 instanceof cg6) && (eg6Var = (cg6Var = (cg6) childAt2).f) != null) {
                int d3 = d(eg6Var.b);
                eg6 eg6Var2 = cg6Var.f;
                if (d3 != eg6Var2.e) {
                    eg6Var2.e = d3;
                    cg6Var.set(eg6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                eg6 eg6Var3 = (eg6) arrayList4.get(i);
                int d4 = d(eg6Var3.b);
                if (d4 != eg6Var3.e) {
                    eg6Var3.e = d4;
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

    public void setLivePlayer(ng6 ng6Var) {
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
        this.Q = ng6Var;
        if (z && ng6Var != null && (arrayList = ng6Var.L) != null && (arrayList2 = ng6Var.M) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(ng6Var.L);
            arrayList4.addAll(ng6Var.M);
            this.e.O(true);
            ConnectionsManager.getInstance(this.O).getCurrentTime();
            Collections.sort(arrayList4, new rf6(this, (byte) 0));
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
        lyb lybVar = this.f;
        cv cvVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = cvVar.animate();
            if (this.K) {
                M3 = 0.0f;
            } else {
                M3 = bm.M(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M3);
            f73 f73Var = f73.h;
            translationY.setInterpolator(f73Var).setUpdateListener(new qf6(this, (byte) 0)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = lybVar.animate();
            if (this.K) {
                M4 = 0.0f;
            } else {
                M4 = bm.M(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(M4);
            if (!this.K) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(f73Var).setDuration(420L).start();
            return;
        }
        if (!isEmpty) {
            M = 0.0f;
        } else {
            M = bm.M(35.0f);
        }
        cvVar.setTranslationY(M);
        if (this.K) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(35.0f);
        }
        lybVar.setTranslationY(M2);
        if (!this.K) {
            f = 0.0f;
        }
        lybVar.setAlpha(f);
        invalidate();
    }
}

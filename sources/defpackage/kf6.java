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
public abstract class kf6 extends FrameLayout implements zu7 {
    public boolean E;
    public l66 F;
    public int G;
    public boolean H;
    public long I;
    public final xo3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public sf6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final ue6 W;
    public final View a;
    public e41 a0;
    public final FrameLayout b;
    public y31 b0;
    public final cv c;
    public c41 c0;
    public final ra6 d;
    public x31 d0;
    public final zb e;
    public final ue6 e0;
    public final dxb f;
    public ValueAnimator f0;
    public boolean g0;
    public final ra6 h;
    public final ue6 h0;
    public final bic n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public kf6(Context context, zkb zkbVar, okb okbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        this.H = true;
        this.J = new xo3((byte) 8);
        int i = njc.t0;
        this.O = i;
        this.U = new ArrayList();
        final wc8 wc8Var = (wc8) this;
        this.W = new ue6(wc8Var, (byte) 1);
        this.e0 = new ue6(wc8Var, (byte) 2);
        this.g0 = false;
        this.h0 = new ue6(wc8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        cv cvVar = new cv((byte) 25, context, wc8Var);
        this.c = cvVar;
        cvVar.setWillNotDraw(false);
        ra6 ra6Var = new ra6(1, true);
        this.d = ra6Var;
        cvVar.setLayoutManager(ra6Var);
        zb zbVar = new zb(wc8Var, cvVar, context, i, new zkc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                wc8 wc8Var2 = wc8Var;
                ArrayList arrayList = (ArrayList) obj;
                bic bicVar = (bic) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = wc8Var2.r;
                        sf6 sf6Var = wc8Var2.Q;
                        if (sf6Var == null) {
                            m = 0;
                        } else {
                            m = sf6Var.m();
                        }
                        wc8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            if6 if6Var = (if6) arrayList2.get(i2);
                            if (if6Var.b || !if6Var.e || if6Var.g >= m) {
                                int i3 = cf6.b;
                                sgc L = sgc.L(cf6.class);
                                L.H = if6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = wc8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = gf6.b;
                            sgc L2 = sgc.L(gf6.class);
                            L2.H = (jf6) arrayList3.get(i2);
                            arrayList.add(L2);
                            i2++;
                        }
                        return;
                }
            }
        }, new g83(), (byte) 2);
        this.e = zbVar;
        cvVar.setAdapter(zbVar);
        zbVar.r = false;
        cvVar.setPadding(bm.M(8.0f), bm.M(7.5f), bm.M(8.0f), bm.M(7.5f));
        cvVar.setClipToPadding(false);
        addView(cvVar, k1f.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        cvVar.setOnItemClickListener(new hs(wc8Var, okbVar, zkbVar, (byte) 2));
        xe6 xe6Var = new xe6(wc8Var);
        xe6Var.m = false;
        xe6Var.C = false;
        t63 t63Var = t63.h;
        xe6Var.o(t63Var);
        xe6Var.n(280L);
        xe6Var.D = (byte) 14;
        cvVar.setItemAnimator(xe6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232069);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(nwb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new tf5(wc8Var, (byte) 21));
        dxb dxbVar = new dxb(context, null, (byte) 8);
        this.f = dxbVar;
        dxbVar.setWillNotDraw(false);
        ra6 ra6Var2 = new ra6(0, false);
        this.h = ra6Var2;
        dxbVar.setLayoutManager(ra6Var2);
        bic bicVar = new bic(dxbVar, context, i, 0, false, new zkc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                wc8 wc8Var2 = wc8Var;
                ArrayList arrayList = (ArrayList) obj;
                bic bicVar2 = (bic) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = wc8Var2.r;
                        sf6 sf6Var = wc8Var2.Q;
                        if (sf6Var == null) {
                            m = 0;
                        } else {
                            m = sf6Var.m();
                        }
                        wc8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            if6 if6Var = (if6) arrayList2.get(i2);
                            if (if6Var.b || !if6Var.e || if6Var.g >= m) {
                                int i3 = cf6.b;
                                sgc L = sgc.L(cf6.class);
                                L.H = if6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = wc8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = gf6.b;
                            sgc L2 = sgc.L(gf6.class);
                            L2.H = (jf6) arrayList3.get(i2);
                            arrayList.add(L2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = bicVar;
        dxbVar.setAdapter(bicVar);
        bicVar.r = false;
        dxbVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        dxbVar.setClipToPadding(false);
        addView(dxbVar, k1f.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        dxbVar.setOnItemClickListener(new te6(wc8Var));
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63Var);
        je3Var.n(350L);
        dxbVar.setItemAnimator(je3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        sf6 sf6Var = this.Q;
        if (sf6Var != null && sf6Var.o()) {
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
            return njc.h(this.O).e();
        }
        return gi3.n(defaultSendAs);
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
        return bm.V2(kh6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return kh6.M0(2131744615, null);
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
        u28 u28Var = ((wc8) this).j0.z1;
        t28 t28Var = u28Var.a;
        t28Var.c(u28Var);
        t28Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        if6 if6Var;
        ArrayList arrayList2;
        boolean z;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((if6) arrayList.get(i2)).a == i) {
                    if6Var = (if6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                if6Var = null;
                break;
            }
        }
        if (if6Var != null) {
            if (if6Var.a < 0 && if6Var.e) {
                long j = if6Var.g;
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
                } else if (((jf6) arrayList2.get(i3)).f.contains(if6Var)) {
                    ((jf6) arrayList2.get(i3)).f.remove(if6Var);
                    if (((jf6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((jf6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new we6(this, (byte) 0));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final df6 c(int i) {
        df6 df6Var;
        if6 if6Var;
        int i2 = 0;
        while (true) {
            cv cvVar = this.c;
            if (i2 < cvVar.getChildCount()) {
                View childAt = cvVar.getChildAt(i2);
                if ((childAt instanceof df6) && (if6Var = (df6Var = (df6) childAt).L) != null && if6Var.a == i) {
                    return df6Var;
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
        if (i == dv7.I2) {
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
                    long n = gi3.n(groupCallMessage.from_id);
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
            xo3 xo3Var = this.J;
            xo3Var.r(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (cvVar.getY() + cvVar.getHeight()) - bm.M(12.0f), getWidth(), cvVar.getHeight() + cvVar.getBottom());
            xo3Var.r(canvas, rectF, 3, 1.0f);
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
                if (j == njc.h(i2).e()) {
                    return true;
                }
                return false;
            }
            sf6 sf6Var = this.Q;
            if (sf6Var != null && (inputGroupCall = this.P) != null && inputGroupCall.id == sf6Var.j() && (groupCall = this.Q.s) != null && groupCall.creator) {
                return true;
            }
            return we2.w(14, xi7.s1(i2).M0(Long.valueOf(-this.N)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        e41 I = new m41(this.b, new g83()).I(2131624224, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        sf6 sf6Var = this.Q;
        if (sf6Var != null) {
            j = sf6Var.m();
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
        sf6 sf6Var = this.Q;
        if (sf6Var == null) {
            m = 0;
        } else {
            m = sf6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                if6 if6Var = (if6) arrayList.get(i);
                int i3 = if6Var.a;
                if (i3 >= 0 && i3 > this.G && (if6Var.b || !if6Var.e || if6Var.g >= m)) {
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
        long e = njc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = gi3.n(defaultSendAs);
        }
        f83 f83Var = new f83((byte) 1);
        int i2 = this.O;
        p8b p8bVar = new p8b(getContext(), i2, this.N, null, null, arrayList, !z, true, e, f83Var);
        wc8 wc8Var = (wc8) this;
        p8bVar.F1 = wc8Var;
        p8bVar.H1 = new te6(wc8Var);
        p8bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        jf6 jf6Var;
        boolean z3;
        jf6 jf6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((if6) arrayList.get(i4)).a != i2) {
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
                int b = rl5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((jf6) arrayList2.get(i7)).b == j) {
                                jf6Var = (jf6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            jf6Var = null;
                            break;
                        }
                    }
                    if (jf6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        jf6Var2 = obj2;
                    } else {
                        jf6Var.f.add(obj);
                        this.f.m1();
                        z3 = false;
                        jf6Var2 = jf6Var;
                    }
                    jf6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new we6(this, (byte) 0));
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
                        if (obj.a < ((if6) arrayList.get(size)).a) {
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
                wc8 wc8Var = (wc8) this;
                cp2 cp2Var = wc8Var.j0.x1;
                if (cp2Var != null) {
                    cp2Var.setCount(wc8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.U.size()) {
                            if (gi3.n(((TL_phone.groupCallDonor) this.U.get(i9)).peer_id) == obj.c) {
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
                        if (njc.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = xi7.s1(i5).y1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((jf6) arrayList2.get(i10)).b == obj.c) {
                                ((jf6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((jf6) arrayList2.get(i10)).d;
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
                    ue6 ue6Var = this.h0;
                    bm.r(ue6Var);
                    bm.g3(ue6Var, 100L);
                }
                sf6 sf6Var = this.Q;
                if (sf6Var != null) {
                    sf6Var.L = arrayList;
                    sf6Var.M = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        l66 l66Var = this.F;
        if (l66Var != null) {
            bm.r(l66Var);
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
            jf6 jf6Var = (jf6) obj;
            ArrayList arrayList2 = jf6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                if6 if6Var = (if6) obj2;
                long j2 = if6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, rl5.b(jf6Var.a, (int) j2, 0) + if6Var.d);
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
        l66 l66Var2 = new l66(this, (byte) 7);
        this.F = l66Var2;
        bm.g3(l66Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = njc.h(i2).i();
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
        sendgroupcallmessage.send_as = xi7.s1(i2).j1(j);
        ConnectionsManager.getInstance(njc.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                kf6 kf6Var = kf6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = xi7.z0(updates, TL_update.TL_updateMessageID.class);
                    int size = z0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = z0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = kf6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    if6 if6Var = (if6) obj2;
                                    if (if6Var.a == i5) {
                                        if6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    xi7.s1(kf6Var.O).Z3(updates, false);
                } else if (tL_error != null) {
                    bm.f3(new he2(kf6Var, i5, tL_error, j2, j, tL_textWithEntities));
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
                groupcalldonor2.peer_id = xi7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(njc.t0).getCurrentTime();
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
        ue6 ue6Var = this.e0;
        if (e41Var == null || !e41Var.m) {
            g83 g83Var = new g83();
            y31 y31Var = new y31(getContext(), g83Var);
            this.b0 = y31Var;
            y31Var.a.f(2131624224, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            c41 c41Var = new c41(g83Var, getContext(), true, false);
            this.c0 = c41Var;
            c41Var.e(kh6.M0(2131744613, null));
            this.c0.b = new ue6((wc8) this, (byte) 0);
            x31 x31Var = new x31(getContext(), g83Var);
            this.d0 = x31Var;
            x31Var.b = 5000L;
            x31Var.setColor(nwb.w0(nwb.vj, g83Var));
            this.c0.addView(this.d0, k1f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
            this.b0.setButton(this.c0);
            e41 f = e41.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = ue6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        bm.r(ue6Var);
        bm.g3(ue6Var, 5000L);
        long j = this.S;
        u28 u28Var = ((wc8) this).j0.z1;
        t28 t28Var = u28Var.a;
        t28Var.c(u28Var);
        if (t28Var.s) {
            t28Var.s = false;
            t28Var.a(1.0f, null);
        }
        ArrayList arrayList = t28Var.e;
        while (arrayList.size() > 4) {
            ((ia9) arrayList.remove(0)).y(true);
        }
        int[] iArr2 = t28Var.f;
        ia9 ia9Var = new ia9(iArr2[Utilities.c.nextInt(iArr2.length)], bm.M(70.0f), bm.M(70.0f));
        ia9Var.N(t28Var);
        ia9Var.F(true);
        ia9Var.G(0);
        ia9Var.start();
        arrayList.add(ia9Var);
        t28Var.invalidate();
        ho hoVar = t28Var.c;
        hoVar.a();
        hoVar.t("+".concat(kh6.E(j, ',')), true, true);
        r28 r28Var = t28Var.d;
        bm.r(r28Var);
        bm.g3(r28Var, 1500L);
        u28Var.getLocationInWindow(u28Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - u28Var.E;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = u28Var.F;
        if (i < 0) {
            u28Var.F = f2 + 0.5f;
        } else {
            u28Var.F = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((u28Var.getWidth() / 2.0f) + iArr[0], (u28Var.getHeight() / 2.0f) + iArr[1], Utilities.i(u28Var.F, 0.9f, 0.3f));
            u28Var.F = 0.0f;
            u28Var.E = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            ue6 ue6Var = this.W;
            bm.r(ue6Var);
            bm.f3(ue6Var);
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
        int i = dv7.I2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            dv7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            dv7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            ue6 ue6Var = this.W;
            if (inputGroupCall == null) {
                bm.r(ue6Var);
                return z;
            }
            ue6Var.run();
        }
        return z;
    }

    public final float r() {
        cv cvVar = this.c;
        return Math.max(Math.max(0.0f, this.L - cvVar.getTop()), getListViewContentTop()) + cvVar.getY();
    }

    public final void s() {
        hf6 hf6Var;
        jf6 jf6Var;
        df6 df6Var;
        if6 if6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new l23((byte) 29));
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
            hashMap.put(Long.valueOf(gi3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            cv cvVar = this.c;
            if (i6 >= cvVar.getChildCount()) {
                break;
            }
            View childAt = cvVar.getChildAt(i6);
            if ((childAt instanceof df6) && (if6Var = (df6Var = (df6) childAt).L) != null) {
                int d = d(if6Var.c);
                if6 if6Var2 = df6Var.L;
                if (d != if6Var2.h) {
                    if6Var2.h = d;
                    df6Var.set(if6Var2);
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
            if6 if6Var3 = (if6) arrayList3.get(i7);
            int d2 = d(if6Var3.c);
            if (d2 != if6Var3.h) {
                if6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            dxb dxbVar = this.f;
            if (i8 >= dxbVar.getChildCount()) {
                break;
            }
            View childAt2 = dxbVar.getChildAt(i8);
            if ((childAt2 instanceof hf6) && (jf6Var = (hf6Var = (hf6) childAt2).f) != null) {
                int d3 = d(jf6Var.b);
                jf6 jf6Var2 = hf6Var.f;
                if (d3 != jf6Var2.e) {
                    jf6Var2.e = d3;
                    hf6Var.set(jf6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                jf6 jf6Var3 = (jf6) arrayList4.get(i);
                int d4 = d(jf6Var3.b);
                if (d4 != jf6Var3.e) {
                    jf6Var3.e = d4;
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

    public void setLivePlayer(sf6 sf6Var) {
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
        this.Q = sf6Var;
        if (z && sf6Var != null && (arrayList = sf6Var.L) != null && (arrayList2 = sf6Var.M) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(sf6Var.L);
            arrayList4.addAll(sf6Var.M);
            this.e.O(true);
            ConnectionsManager.getInstance(this.O).getCurrentTime();
            Collections.sort(arrayList4, new we6(this, (byte) 0));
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
        dxb dxbVar = this.f;
        cv cvVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = cvVar.animate();
            if (this.K) {
                M3 = 0.0f;
            } else {
                M3 = bm.M(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M3);
            t63 t63Var = t63.h;
            translationY.setInterpolator(t63Var).setUpdateListener(new oe6(this, (byte) 2)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = dxbVar.animate();
            if (this.K) {
                M4 = 0.0f;
            } else {
                M4 = bm.M(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(M4);
            if (!this.K) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(t63Var).setDuration(420L).start();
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
        dxbVar.setTranslationY(M2);
        if (!this.K) {
            f = 0.0f;
        }
        dxbVar.setAlpha(f);
        invalidate();
    }
}

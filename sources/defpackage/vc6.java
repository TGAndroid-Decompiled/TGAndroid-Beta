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
public abstract class vc6 extends FrameLayout implements jr7 {
    public boolean E;
    public ac6 F;
    public int G;
    public boolean H;
    public long I;
    public final vn3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public dd6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final fc6 W;
    public final View a;
    public h31 a0;
    public final FrameLayout b;
    public b31 b0;
    public final eu c;
    public f31 c0;
    public final b86 d;
    public a31 d0;
    public final vb e;
    public final fc6 e0;
    public final stb f;
    public ValueAnimator f0;
    public boolean g0;
    public final b86 h;
    public final fc6 h0;
    public final oec n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public vc6(Context context, nhb nhbVar, chb chbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        this.H = true;
        this.J = new vn3((byte) 8);
        int i = bgc.t0;
        this.O = i;
        this.U = new ArrayList();
        final k98 k98Var = (k98) this;
        this.W = new fc6(k98Var, (byte) 1);
        this.e0 = new fc6(k98Var, (byte) 2);
        this.g0 = false;
        this.h0 = new fc6(k98Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        eu euVar = new eu((byte) 24, context, k98Var);
        this.c = euVar;
        euVar.setWillNotDraw(false);
        b86 b86Var = new b86(1, true);
        this.d = b86Var;
        euVar.setLayoutManager(b86Var);
        vb vbVar = new vb(k98Var, euVar, context, i, new lhc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                k98 k98Var2 = k98Var;
                ArrayList arrayList = (ArrayList) obj;
                oec oecVar = (oec) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = k98Var2.r;
                        dd6 dd6Var = k98Var2.Q;
                        if (dd6Var == null) {
                            m = 0;
                        } else {
                            m = dd6Var.m();
                        }
                        k98Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            tc6 tc6Var = (tc6) arrayList2.get(i2);
                            if (tc6Var.b || !tc6Var.e || tc6Var.g >= m) {
                                int i3 = nc6.b;
                                fdc L = fdc.L(nc6.class);
                                L.H = tc6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = k98Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = rc6.b;
                            fdc L2 = fdc.L(rc6.class);
                            L2.H = (uc6) arrayList3.get(i2);
                            arrayList.add(L2);
                            i2++;
                        }
                        return;
                }
            }
        }, new d73(), (byte) 2);
        this.e = vbVar;
        euVar.setAdapter(vbVar);
        vbVar.r = false;
        euVar.setPadding(gl.M(8.0f), gl.M(7.5f), gl.M(8.0f), gl.M(7.5f));
        euVar.setClipToPadding(false);
        addView(euVar, uxe.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        euVar.setOnItemClickListener(new hr(k98Var, chbVar, nhbVar, (byte) 2));
        hc6 hc6Var = new hc6(k98Var);
        hc6Var.m = false;
        hc6Var.C = false;
        q53 q53Var = q53.h;
        hc6Var.o(q53Var);
        hc6Var.n(280L);
        hc6Var.D = (byte) 14;
        euVar.setItemAnimator(hc6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232067);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(ctb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new td5(k98Var, (byte) 19));
        stb stbVar = new stb(context, null, (byte) 8);
        this.f = stbVar;
        stbVar.setWillNotDraw(false);
        b86 b86Var2 = new b86(0, false);
        this.h = b86Var2;
        stbVar.setLayoutManager(b86Var2);
        oec oecVar = new oec(stbVar, context, i, 0, false, new lhc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                k98 k98Var2 = k98Var;
                ArrayList arrayList = (ArrayList) obj;
                oec oecVar2 = (oec) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = k98Var2.r;
                        dd6 dd6Var = k98Var2.Q;
                        if (dd6Var == null) {
                            m = 0;
                        } else {
                            m = dd6Var.m();
                        }
                        k98Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            tc6 tc6Var = (tc6) arrayList2.get(i2);
                            if (tc6Var.b || !tc6Var.e || tc6Var.g >= m) {
                                int i3 = nc6.b;
                                fdc L = fdc.L(nc6.class);
                                L.H = tc6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = k98Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = rc6.b;
                            fdc L2 = fdc.L(rc6.class);
                            L2.H = (uc6) arrayList3.get(i2);
                            arrayList.add(L2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = oecVar;
        stbVar.setAdapter(oecVar);
        oecVar.r = false;
        stbVar.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        stbVar.setClipToPadding(false);
        addView(stbVar, uxe.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        stbVar.setOnItemClickListener(new ec6(k98Var));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53Var);
        fd3Var.n(350L);
        stbVar.setItemAnimator(fd3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        dd6 dd6Var = this.Q;
        if (dd6Var != null && dd6Var.o()) {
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
            return bgc.h(this.O).e();
        }
        return bh3.n(defaultSendAs);
    }

    private int getListViewTop() {
        eu euVar = this.c;
        int height = euVar.getHeight();
        for (int i = 0; i < euVar.getChildCount(); i++) {
            height = Math.min(euVar.getChildAt(i).getTop(), height);
        }
        return euVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return gl.T2(ve6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return ve6.M0(2131744674, null);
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
        jz7 jz7Var = ((k98) this).j0.P1;
        iz7 iz7Var = jz7Var.a;
        iz7Var.c(jz7Var);
        iz7Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        tc6 tc6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((tc6) arrayList.get(i2)).a == i) {
                    tc6Var = (tc6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                tc6Var = null;
                break;
            }
        }
        if (tc6Var != null) {
            if (tc6Var.a < 0 && tc6Var.e) {
                long j = tc6Var.g;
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
                } else if (((uc6) arrayList2.get(i3)).f.contains(tc6Var)) {
                    ((uc6) arrayList2.get(i3)).f.remove(tc6Var);
                    if (((uc6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((uc6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new i13(this, (byte) 29));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final oc6 c(int i) {
        oc6 oc6Var;
        tc6 tc6Var;
        int i2 = 0;
        while (true) {
            eu euVar = this.c;
            if (i2 < euVar.getChildCount()) {
                View childAt = euVar.getChildAt(i2);
                if ((childAt instanceof oc6) && (tc6Var = (oc6Var = (oc6) childAt).L) != null && tc6Var.a == i) {
                    return oc6Var;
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
        if (i == nr7.G2) {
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
                    long n = bh3.n(groupCallMessage.from_id);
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
        eu euVar = this.c;
        if (view == euVar) {
            if (euVar.getAlpha() <= 0.0f) {
                return true;
            }
            float max = Math.max(0.0f, this.L - euVar.getTop()) + euVar.getY();
            canvas.saveLayerAlpha(euVar.getX(), euVar.getY(), euVar.getX() + euVar.getWidth(), euVar.getY() + euVar.getHeight(), 255, 31);
            canvas.save();
            canvas.translate(0.0f, Math.min((euVar.getY() + euVar.getHeight()) - max, getListViewTop()) * (1.0f - euVar.getAlpha()));
            canvas.clipRect(0.0f, max, getWidth(), getHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            RectF rectF = gl.P;
            rectF.set(0.0f, max, getWidth(), gl.M(12.0f) + max);
            vn3 vn3Var = this.J;
            vn3Var.s(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (euVar.getY() + euVar.getHeight()) - gl.M(12.0f), getWidth(), euVar.getHeight() + euVar.getBottom());
            vn3Var.s(canvas, rectF, 3, 1.0f);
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
                if (j == bgc.h(i2).e()) {
                    return true;
                }
                return false;
            }
            dd6 dd6Var = this.Q;
            if (dd6Var != null && (inputGroupCall = this.P) != null && inputGroupCall.id == dd6Var.j() && (groupCall = this.Q.s) != null && groupCall.creator) {
                return true;
            }
            return ae2.w(14, fg7.s1(i2).M0(Long.valueOf(-this.N)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        h31 I = new p31(this.b, new d73()).I(2131624223, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        dd6 dd6Var = this.Q;
        if (dd6Var != null) {
            j = dd6Var.m();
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
        eu euVar = this.c;
        int height = euVar.getHeight();
        for (int i = 0; i < euVar.getChildCount(); i++) {
            height = Math.min(euVar.getChildAt(i).getTop(), height);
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
        dd6 dd6Var = this.Q;
        if (dd6Var == null) {
            m = 0;
        } else {
            m = dd6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                tc6 tc6Var = (tc6) arrayList.get(i);
                int i3 = tc6Var.a;
                if (i3 >= 0 && i3 > this.G && (tc6Var.b || !tc6Var.e || tc6Var.g >= m)) {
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
        long e = bgc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = bh3.n(defaultSendAs);
        }
        c73 c73Var = new c73((byte) 1);
        int i2 = this.O;
        c5b c5bVar = new c5b(getContext(), i2, this.N, null, null, arrayList, !z, true, e, c73Var);
        k98 k98Var = (k98) this;
        c5bVar.F1 = k98Var;
        c5bVar.H1 = new ec6(k98Var);
        c5bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        uc6 uc6Var;
        boolean z3;
        uc6 uc6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((tc6) arrayList.get(i4)).a != i2) {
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
                int b = ej5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((uc6) arrayList2.get(i7)).b == j) {
                                uc6Var = (uc6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            uc6Var = null;
                            break;
                        }
                    }
                    if (uc6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        uc6Var2 = obj2;
                    } else {
                        uc6Var.f.add(obj);
                        this.f.l1();
                        z3 = false;
                        uc6Var2 = uc6Var;
                    }
                    uc6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new i13(this, (byte) 29));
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
                        if (obj.a < ((tc6) arrayList.get(size)).a) {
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
                    this.d.g1(0, gl.M(100.0f));
                    int i8 = obj.a;
                    if (i8 > 0) {
                        this.G = i8;
                    }
                }
                invalidate();
                k98 k98Var = (k98) this;
                fo2 fo2Var = k98Var.j0.N1;
                if (fo2Var != null) {
                    fo2Var.setCount(k98Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.U.size()) {
                            if (bh3.n(((TL_phone.groupCallDonor) this.U.get(i9)).peer_id) == obj.c) {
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
                        if (bgc.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = fg7.s1(i5).y1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((uc6) arrayList2.get(i10)).b == obj.c) {
                                ((uc6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((uc6) arrayList2.get(i10)).d;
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
                    fc6 fc6Var = this.h0;
                    gl.r(fc6Var);
                    gl.e3(fc6Var, 100L);
                }
                dd6 dd6Var = this.Q;
                if (dd6Var != null) {
                    dd6Var.L = arrayList;
                    dd6Var.M = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        ac6 ac6Var = this.F;
        if (ac6Var != null) {
            gl.r(ac6Var);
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
            uc6 uc6Var = (uc6) obj;
            ArrayList arrayList2 = uc6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                tc6 tc6Var = (tc6) obj2;
                long j2 = tc6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, ej5.b(uc6Var.a, (int) j2, 0) + tc6Var.d);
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
        ac6 ac6Var2 = new ac6(this, (byte) 1);
        this.F = ac6Var2;
        gl.e3(ac6Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = bgc.h(i2).i();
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
        sendgroupcallmessage.send_as = fg7.s1(i2).j1(j);
        ConnectionsManager.getInstance(bgc.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                vc6 vc6Var = vc6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = fg7.z0(updates, TL_update.TL_updateMessageID.class);
                    int size = z0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = z0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = vc6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    tc6 tc6Var = (tc6) obj2;
                                    if (tc6Var.a == i5) {
                                        tc6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    fg7.s1(vc6Var.O).Y3(updates, false);
                } else if (tL_error != null) {
                    gl.d3(new kd2(vc6Var, i5, tL_error, j2, j, tL_textWithEntities));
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
                groupcalldonor2.peer_id = fg7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(bgc.t0).getCurrentTime();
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
        h31 h31Var = this.a0;
        fc6 fc6Var = this.e0;
        if (h31Var == null || !h31Var.m) {
            d73 d73Var = new d73();
            b31 b31Var = new b31(getContext(), d73Var);
            this.b0 = b31Var;
            b31Var.a.f(2131624223, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            f31 f31Var = new f31(d73Var, getContext(), true, false);
            this.c0 = f31Var;
            f31Var.e(ve6.M0(2131744672, null));
            this.c0.b = new fc6((k98) this, (byte) 0);
            a31 a31Var = new a31(getContext(), d73Var);
            this.d0 = a31Var;
            a31Var.b = 5000L;
            a31Var.setColor(ctb.v0(ctb.xj, d73Var));
            this.c0.addView(this.d0, uxe.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(30.0f), gl.M(8.0f));
            this.b0.setButton(this.c0);
            h31 f = h31.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = fc6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        gl.r(fc6Var);
        gl.e3(fc6Var, 5000L);
        long j = this.S;
        jz7 jz7Var = ((k98) this).j0.P1;
        iz7 iz7Var = jz7Var.a;
        iz7Var.c(jz7Var);
        if (iz7Var.s) {
            iz7Var.s = false;
            iz7Var.a(1.0f, null);
        }
        ArrayList arrayList = iz7Var.e;
        while (arrayList.size() > 4) {
            ((r69) arrayList.remove(0)).x(true);
        }
        int[] iArr2 = iz7Var.f;
        r69 r69Var = new r69(iArr2[Utilities.c.nextInt(iArr2.length)], gl.M(70.0f), gl.M(70.0f));
        r69Var.M(iz7Var);
        r69Var.E(true);
        r69Var.F(0);
        r69Var.start();
        arrayList.add(r69Var);
        iz7Var.invalidate();
        gn gnVar = iz7Var.c;
        gnVar.a();
        gnVar.t("+".concat(ve6.E(j, ',')), true, true);
        gz7 gz7Var = iz7Var.d;
        gl.r(gz7Var);
        gl.e3(gz7Var, 1500L);
        jz7Var.getLocationInWindow(jz7Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - jz7Var.E;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = jz7Var.F;
        if (i < 0) {
            jz7Var.F = f2 + 0.5f;
        } else {
            jz7Var.F = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((jz7Var.getWidth() / 2.0f) + iArr[0], (jz7Var.getHeight() / 2.0f) + iArr[1], Utilities.i(jz7Var.F, 0.9f, 0.3f));
            jz7Var.F = 0.0f;
            jz7Var.E = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            fc6 fc6Var = this.W;
            gl.r(fc6Var);
            gl.d3(fc6Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P != null) {
            gl.r(this.W);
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
        int i = nr7.G2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            nr7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            nr7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            fc6 fc6Var = this.W;
            if (inputGroupCall == null) {
                gl.r(fc6Var);
                return z;
            }
            fc6Var.run();
        }
        return z;
    }

    public final float r() {
        eu euVar = this.c;
        return Math.max(Math.max(0.0f, this.L - euVar.getTop()), getListViewContentTop()) + euVar.getY();
    }

    public final void s() {
        sc6 sc6Var;
        uc6 uc6Var;
        oc6 oc6Var;
        tc6 tc6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new i13((byte) 28));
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
            hashMap.put(Long.valueOf(bh3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            eu euVar = this.c;
            if (i6 >= euVar.getChildCount()) {
                break;
            }
            View childAt = euVar.getChildAt(i6);
            if ((childAt instanceof oc6) && (tc6Var = (oc6Var = (oc6) childAt).L) != null) {
                int d = d(tc6Var.c);
                tc6 tc6Var2 = oc6Var.L;
                if (d != tc6Var2.h) {
                    tc6Var2.h = d;
                    oc6Var.set(tc6Var2);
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
            tc6 tc6Var3 = (tc6) arrayList3.get(i7);
            int d2 = d(tc6Var3.c);
            if (d2 != tc6Var3.h) {
                tc6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            stb stbVar = this.f;
            if (i8 >= stbVar.getChildCount()) {
                break;
            }
            View childAt2 = stbVar.getChildAt(i8);
            if ((childAt2 instanceof sc6) && (uc6Var = (sc6Var = (sc6) childAt2).f) != null) {
                int d3 = d(uc6Var.b);
                uc6 uc6Var2 = sc6Var.f;
                if (d3 != uc6Var2.e) {
                    uc6Var2.e = d3;
                    sc6Var.set(uc6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                uc6 uc6Var3 = (uc6) arrayList4.get(i);
                int d4 = d(uc6Var3.b);
                if (d4 != uc6Var3.e) {
                    uc6Var3.e = d4;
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

    public void setLivePlayer(dd6 dd6Var) {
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
        this.Q = dd6Var;
        if (z && dd6Var != null && (arrayList = dd6Var.L) != null && (arrayList2 = dd6Var.M) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(dd6Var.L);
            arrayList4.addAll(dd6Var.M);
            this.e.O(true);
            ConnectionsManager.getInstance(this.O).getCurrentTime();
            Collections.sort(arrayList4, new i13(this, (byte) 29));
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
        stb stbVar = this.f;
        eu euVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = euVar.animate();
            if (this.K) {
                M3 = 0.0f;
            } else {
                M3 = gl.M(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M3);
            q53 q53Var = q53.h;
            translationY.setInterpolator(q53Var).setUpdateListener(new dh4(this, (byte) 24)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = stbVar.animate();
            if (this.K) {
                M4 = 0.0f;
            } else {
                M4 = gl.M(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(M4);
            if (!this.K) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(q53Var).setDuration(420L).start();
            return;
        }
        if (!isEmpty) {
            M = 0.0f;
        } else {
            M = gl.M(35.0f);
        }
        euVar.setTranslationY(M);
        if (this.K) {
            M2 = 0.0f;
        } else {
            M2 = gl.M(35.0f);
        }
        stbVar.setTranslationY(M2);
        if (!this.K) {
            f = 0.0f;
        }
        stbVar.setAlpha(f);
        invalidate();
    }
}

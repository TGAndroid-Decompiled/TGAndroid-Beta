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
import org.telegram.tlgen.TLMethod_phone_sendGroupCallMessage;
import org.telegram.ui.LaunchActivity;
public abstract class um6 extends FrameLayout implements r28 {
    public boolean H;
    public q46 I;
    public int J;
    public boolean K;
    public long L;
    public final z63 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public TLRPC.InputGroupCall S;
    public cn6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final ew c;
    public final em6 c0;
    public final bi6 d;
    public u51 d0;
    public final zb e;
    public o51 e0;
    public final t7c f;
    public s51 f0;
    public n51 g0;
    public final bi6 h;
    public final em6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final em6 k0;
    public final jtc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public um6(Context context, nvb nvbVar, cvb cvbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        this.K = true;
        this.M = new z63((byte) 13);
        int i = yuc.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final yk8 yk8Var = (yk8) this;
        this.c0 = new em6(yk8Var, (byte) 1);
        this.h0 = new em6(yk8Var, (byte) 2);
        this.j0 = false;
        this.k0 = new em6(yk8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        ew ewVar = new ew((byte) 25, context, yk8Var);
        this.c = ewVar;
        ewVar.setWillNotDraw(false);
        bi6 bi6Var = new bi6(1, true);
        this.d = bi6Var;
        ewVar.setLayoutManager(bi6Var);
        zb zbVar = new zb(yk8Var, ewVar, context, i, new vwc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                yk8 yk8Var2 = yk8Var;
                ArrayList arrayList = (ArrayList) obj;
                jtc jtcVar = (jtc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = yk8Var2.r;
                        cn6 cn6Var = yk8Var2.T;
                        if (cn6Var == null) {
                            m = 0;
                        } else {
                            m = cn6Var.m();
                        }
                        yk8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            sm6 sm6Var = (sm6) arrayList2.get(i2);
                            if (sm6Var.b || !sm6Var.e || sm6Var.g >= m) {
                                int i3 = mm6.b;
                                yrc M = yrc.M(mm6.class);
                                M.H = sm6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = yk8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = qm6.b;
                            yrc M2 = yrc.M(qm6.class);
                            M2.H = (tm6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, new ab3(), (byte) 2);
        this.e = zbVar;
        ewVar.setAdapter(zbVar);
        zbVar.r = false;
        ewVar.setPadding(cn.M(8.0f), cn.M(7.5f), cn.M(8.0f), cn.M(7.5f));
        ewVar.setClipToPadding(false);
        addView(ewVar, eff.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        ewVar.setOnItemClickListener(new kt(yk8Var, cvbVar, nvbVar, (byte) 2));
        hm6 hm6Var = new hm6(yk8Var);
        hm6Var.m = false;
        hm6Var.C = false;
        k93 k93Var = k93.h;
        hm6Var.o(k93Var);
        hm6Var.n(280L);
        hm6Var.D = (byte) 14;
        ewVar.setItemAnimator(hm6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232074);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(d7c.d0(1090519039, 1, -1));
        imageView.setOnClickListener(new w75(yk8Var, (byte) 25));
        t7c t7cVar = new t7c(context, null, (byte) 8);
        this.f = t7cVar;
        t7cVar.setWillNotDraw(false);
        bi6 bi6Var2 = new bi6(0, false);
        this.h = bi6Var2;
        t7cVar.setLayoutManager(bi6Var2);
        jtc jtcVar = new jtc(t7cVar, context, i, 0, false, new vwc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                yk8 yk8Var2 = yk8Var;
                ArrayList arrayList = (ArrayList) obj;
                jtc jtcVar2 = (jtc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = yk8Var2.r;
                        cn6 cn6Var = yk8Var2.T;
                        if (cn6Var == null) {
                            m = 0;
                        } else {
                            m = cn6Var.m();
                        }
                        yk8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            sm6 sm6Var = (sm6) arrayList2.get(i2);
                            if (sm6Var.b || !sm6Var.e || sm6Var.g >= m) {
                                int i3 = mm6.b;
                                yrc M = yrc.M(mm6.class);
                                M.H = sm6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = yk8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = qm6.b;
                            yrc M2 = yrc.M(qm6.class);
                            M2.H = (tm6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = jtcVar;
        t7cVar.setAdapter(jtcVar);
        jtcVar.r = false;
        t7cVar.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        t7cVar.setClipToPadding(false);
        addView(t7cVar, eff.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        t7cVar.setOnItemClickListener(new dm6(yk8Var));
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93Var);
        rh3Var.n(350L);
        t7cVar.setItemAnimator(rh3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        cn6 cn6Var = this.T;
        if (cn6Var != null && cn6Var.o()) {
            TLRPC.GroupCall groupCall = this.T.s;
            if (groupCall == null) {
                z = false;
            } else {
                z = !groupCall.messages_enabled;
            }
            if (z) {
                return this.Q;
            }
        }
        if (defaultSendAs == null) {
            return yuc.h(this.R).e();
        }
        return im3.n(defaultSendAs);
    }

    private int getListViewTop() {
        ew ewVar = this.c;
        int height = ewVar.getHeight();
        for (int i = 0; i < ewVar.getChildCount(); i++) {
            height = Math.min(ewVar.getChildAt(i).getTop(), height);
        }
        return ewVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return cn.W2(uo6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return uo6.M0(2131744478, null);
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
        ua8 ua8Var = ((yk8) this).m0.D1;
        ta8 ta8Var = ua8Var.a;
        ta8Var.c(ua8Var);
        ta8Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        sm6 sm6Var;
        ArrayList arrayList2;
        boolean z;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((sm6) arrayList.get(i2)).a == i) {
                    sm6Var = (sm6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                sm6Var = null;
                break;
            }
        }
        if (sm6Var != null) {
            if (sm6Var.a < 0 && sm6Var.e) {
                long j = sm6Var.g;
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
                } else if (((tm6) arrayList2.get(i3)).f.contains(sm6Var)) {
                    ((tm6) arrayList2.get(i3)).f.remove(sm6Var);
                    if (((tm6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((tm6) arrayList2.get(i3)).c();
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
                ConnectionsManager.getInstance(this.R).getCurrentTime();
                Collections.sort(arrayList2, new gm6(this, (byte) 0));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final nm6 c(int i) {
        nm6 nm6Var;
        sm6 sm6Var;
        int i2 = 0;
        while (true) {
            ew ewVar = this.c;
            if (i2 < ewVar.getChildCount()) {
                View childAt = ewVar.getChildAt(i2);
                if ((childAt instanceof nm6) && (sm6Var = (nm6Var = (nm6) childAt).O) != null && sm6Var.a == i) {
                    return nm6Var;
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
        if (i == v28.I2) {
            int i3 = 0;
            long longValue = ((Long) objArr[0]).longValue();
            TLObject tLObject = (TLObject) objArr[1];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (tLObject instanceof TL_update.TL_updateGroupCallMessage) {
                TL_update.TL_updateGroupCallMessage tL_updateGroupCallMessage = (TL_update.TL_updateGroupCallMessage) tLObject;
                TLRPC.InputGroupCall inputGroupCall = this.S;
                if (inputGroupCall != null && inputGroupCall.id == longValue) {
                    TLRPC.GroupCallMessage groupCallMessage = tL_updateGroupCallMessage.message;
                    int i4 = groupCallMessage.date;
                    int i5 = groupCallMessage.id;
                    boolean z = groupCallMessage.from_admin;
                    long n = im3.n(groupCallMessage.from_id);
                    TLRPC.GroupCallMessage groupCallMessage2 = tL_updateGroupCallMessage.message;
                    k(i4, i5, z, n, groupCallMessage2.message, groupCallMessage2.paid_message_stars, booleanValue);
                }
            } else if (tLObject instanceof TL_update.TL_updateDeleteGroupCallMessages) {
                TL_update.TL_updateDeleteGroupCallMessages tL_updateDeleteGroupCallMessages = (TL_update.TL_updateDeleteGroupCallMessages) tLObject;
                TLRPC.InputGroupCall inputGroupCall2 = this.S;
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
        ew ewVar = this.c;
        if (view == ewVar) {
            if (ewVar.getAlpha() <= 0.0f) {
                return true;
            }
            float max = Math.max(0.0f, this.O - ewVar.getTop()) + ewVar.getY();
            canvas.saveLayerAlpha(ewVar.getX(), ewVar.getY(), ewVar.getX() + ewVar.getWidth(), ewVar.getY() + ewVar.getHeight(), 255, 31);
            canvas.save();
            canvas.translate(0.0f, Math.min((ewVar.getY() + ewVar.getHeight()) - max, getListViewTop()) * (1.0f - ewVar.getAlpha()));
            canvas.clipRect(0.0f, max, getWidth(), getHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            RectF rectF = cn.P;
            rectF.set(0.0f, max, getWidth(), cn.M(12.0f) + max);
            z63 z63Var = this.M;
            z63Var.l(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (ewVar.getY() + ewVar.getHeight()) - cn.M(12.0f), getWidth(), ewVar.getHeight() + ewVar.getBottom());
            z63Var.l(canvas, rectF, 3, 1.0f);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    public final boolean e() {
        TLRPC.InputGroupCall inputGroupCall;
        TLRPC.GroupCall groupCall;
        if (getDefaultPeerId() >= 0 || getDefaultPeerId() == this.Q) {
            long j = this.Q;
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            int i2 = this.R;
            if (i >= 0) {
                if (j == yuc.h(i2).e()) {
                    return true;
                }
                return false;
            }
            cn6 cn6Var = this.T;
            if (cn6Var != null && (inputGroupCall = this.S) != null && inputGroupCall.id == cn6Var.j() && (groupCall = this.T.s) != null && groupCall.creator) {
                return true;
            }
            return fh2.w(14, cq7.w1(i2).O0(Long.valueOf(-this.Q)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        u51 I = new b61(this.b, new ab3()).I(2131624238, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.V = 0L;
        this.W = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        cn6 cn6Var = this.T;
        if (cn6Var != null) {
            j = cn6Var.m();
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

    public TLRPC.Peer getDefaultSendAs() {
        return null;
    }

    public int getListViewContentTop() {
        ew ewVar = this.c;
        int height = ewVar.getHeight();
        for (int i = 0; i < ewVar.getChildCount(); i++) {
            height = Math.min(ewVar.getChildAt(i).getTop(), height);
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
        cn6 cn6Var = this.T;
        if (cn6Var == null) {
            m = 0;
        } else {
            m = cn6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                sm6 sm6Var = (sm6) arrayList.get(i);
                int i3 = sm6Var.a;
                if (i3 >= 0 && i3 > this.J && (sm6Var.b || !sm6Var.e || sm6Var.g >= m)) {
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
                TLRPC.TL_messageReactor tL_messageReactor = new TLRPC.TL_messageReactor();
                tL_messageReactor.anonymous = groupcalldonor.anonymous;
                tL_messageReactor.my = groupcalldonor.my;
                tL_messageReactor.count = (int) groupcalldonor.stars;
                tL_messageReactor.peer_id = groupcalldonor.peer_id;
                arrayList.add(tL_messageReactor);
            }
        }
        long e = yuc.h(this.R).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = im3.n(defaultSendAs);
        }
        za3 za3Var = new za3((byte) 1);
        int i2 = this.R;
        vib vibVar = new vib(getContext(), i2, this.Q, null, null, arrayList, !z, true, e, za3Var);
        yk8 yk8Var = (yk8) this;
        vibVar.I1 = yk8Var;
        vibVar.K1 = new dm6(yk8Var);
        vibVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        tm6 tm6Var;
        boolean z3;
        tm6 tm6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((sm6) arrayList.get(i4)).a != i2) {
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
                int b = ls5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((tm6) arrayList2.get(i7)).b == j) {
                                tm6Var = (tm6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            tm6Var = null;
                            break;
                        }
                    }
                    if (tm6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        tm6Var2 = obj2;
                    } else {
                        tm6Var.f.add(obj);
                        this.f.n1();
                        z3 = false;
                        tm6Var2 = tm6Var;
                    }
                    tm6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new gm6(this, (byte) 0));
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
                        if (obj.a < ((sm6) arrayList.get(size)).a) {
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
                    this.d.g1(0, cn.M(100.0f));
                    int i8 = obj.a;
                    if (i8 > 0) {
                        this.J = i8;
                    }
                }
                invalidate();
                yk8 yk8Var = (yk8) this;
                tr2 tr2Var = yk8Var.m0.B1;
                if (tr2Var != null) {
                    tr2Var.setCount(yk8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.a0.size()) {
                            if (im3.n(((TL_phone.groupCallDonor) this.a0.get(i9)).peer_id) == obj.c) {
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
                        if (yuc.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = cq7.w1(i5).C1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((tm6) arrayList2.get(i10)).b == obj.c) {
                                ((tm6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((tm6) arrayList2.get(i10)).d;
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
                    em6 em6Var = this.k0;
                    cn.r(em6Var);
                    cn.h3(em6Var, 100L);
                }
                cn6 cn6Var = this.T;
                if (cn6Var != null) {
                    cn6Var.O = arrayList;
                    cn6Var.P = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        q46 q46Var = this.I;
        if (q46Var != null) {
            cn.r(q46Var);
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
            tm6 tm6Var = (tm6) obj;
            ArrayList arrayList2 = tm6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                sm6 sm6Var = (sm6) obj2;
                long j2 = sm6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, ls5.b(tm6Var.a, (int) j2, 0) + sm6Var.d);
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
        q46 q46Var2 = new q46(this, (byte) 13);
        this.I = q46Var2;
        cn.h3(q46Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.R;
        final int i3 = yuc.h(i2).i();
        final TLMethod_phone_sendGroupCallMessage tLMethod_phone_sendGroupCallMessage = new TLMethod_phone_sendGroupCallMessage();
        tLMethod_phone_sendGroupCallMessage.call = this.S;
        tLMethod_phone_sendGroupCallMessage.message = tL_textWithEntities;
        int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i4 > 0) {
            tLMethod_phone_sendGroupCallMessage.flags |= 1;
            tLMethod_phone_sendGroupCallMessage.allow_paid_stars = j2;
        }
        tLMethod_phone_sendGroupCallMessage.random_id = Utilities.b.nextLong();
        tLMethod_phone_sendGroupCallMessage.flags |= 2;
        tLMethod_phone_sendGroupCallMessage.send_as = cq7.w1(i2).n1(j);
        ConnectionsManager.getInstance(yuc.w0).sendRequest(tLMethod_phone_sendGroupCallMessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                um6 um6Var = um6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList A0 = cq7.A0(updates, TL_update.TL_updateMessageID.class);
                    int size = A0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = A0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (tLMethod_phone_sendGroupCallMessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = um6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    sm6 sm6Var = (sm6) obj2;
                                    if (sm6Var.a == i5) {
                                        sm6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    cq7.w1(um6Var.R).e4(updates, false);
                } else if (tL_error != null) {
                    cn.g3(new qg2(um6Var, i5, tL_error, j2, j, tL_textWithEntities));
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
                groupcalldonor2.peer_id = cq7.w1(i2).C1(j);
                groupcalldonor2.stars = j2;
                this.a0.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(yuc.w0).getCurrentTime();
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
        u51 u51Var = this.d0;
        em6 em6Var = this.h0;
        if (u51Var == null || !u51Var.m) {
            ab3 ab3Var = new ab3();
            o51 o51Var = new o51(getContext(), ab3Var);
            this.e0 = o51Var;
            o51Var.a.f(2131624238, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            s51 s51Var = new s51(ab3Var, getContext(), true, false);
            this.f0 = s51Var;
            s51Var.e(uo6.M0(2131744476, null));
            this.f0.b = new em6((yk8) this, (byte) 0);
            n51 n51Var = new n51(getContext(), ab3Var);
            this.g0 = n51Var;
            n51Var.b = 5000L;
            n51Var.setColor(d7c.u0(d7c.pj, ab3Var));
            this.f0.addView(this.g0, eff.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(30.0f), cn.M(8.0f));
            this.e0.setButton(this.f0);
            u51 f = u51.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = em6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        cn.r(em6Var);
        cn.h3(em6Var, 5000L);
        long j = this.V;
        ua8 ua8Var = ((yk8) this).m0.D1;
        ta8 ta8Var = ua8Var.a;
        ta8Var.c(ua8Var);
        if (ta8Var.s) {
            ta8Var.s = false;
            ta8Var.a(1.0f, null);
        }
        ArrayList arrayList = ta8Var.e;
        while (arrayList.size() > 4) {
            ((vi9) arrayList.remove(0)).y(true);
        }
        int[] iArr2 = ta8Var.f;
        vi9 vi9Var = new vi9(iArr2[Utilities.c.nextInt(iArr2.length)], cn.M(70.0f), cn.M(70.0f));
        vi9Var.N(ta8Var);
        vi9Var.F(true);
        vi9Var.G(0);
        vi9Var.start();
        arrayList.add(vi9Var);
        ta8Var.invalidate();
        jp jpVar = ta8Var.c;
        jpVar.a();
        jpVar.t("+".concat(uo6.E(j, ',')), true, true);
        ra8 ra8Var = ta8Var.d;
        cn.r(ra8Var);
        cn.h3(ra8Var, 1500L);
        ua8Var.getLocationInWindow(ua8Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - ua8Var.H;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = ua8Var.I;
        if (i < 0) {
            ua8Var.I = f2 + 0.5f;
        } else {
            ua8Var.I = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.b0((ua8Var.getWidth() / 2.0f) + iArr[0], (ua8Var.getHeight() / 2.0f) + iArr[1], Utilities.i(ua8Var.I, 0.9f, 0.3f));
            ua8Var.I = 0.0f;
            ua8Var.H = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            em6 em6Var = this.c0;
            cn.r(em6Var);
            cn.g3(em6Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.S != null) {
            cn.r(this.c0);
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
        TLRPC.InputGroupCall inputGroupCall2 = this.S;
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
        TLRPC.InputGroupCall inputGroupCall3 = this.S;
        int i = v28.I2;
        int i2 = this.R;
        if (inputGroupCall3 != null) {
            v28.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = inputGroupCall;
        if (inputGroupCall != null) {
            v28.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            em6 em6Var = this.c0;
            if (inputGroupCall == null) {
                cn.r(em6Var);
                return z;
            }
            em6Var.run();
        }
        return z;
    }

    public final float r() {
        ew ewVar = this.c;
        return Math.max(Math.max(0.0f, this.O - ewVar.getTop()), getListViewContentTop()) + ewVar.getY();
    }

    public final void s() {
        rm6 rm6Var;
        tm6 tm6Var;
        nm6 nm6Var;
        sm6 sm6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new b53((byte) 29));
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
            hashMap.put(Long.valueOf(im3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            ew ewVar = this.c;
            if (i6 >= ewVar.getChildCount()) {
                break;
            }
            View childAt = ewVar.getChildAt(i6);
            if ((childAt instanceof nm6) && (sm6Var = (nm6Var = (nm6) childAt).O) != null) {
                int d = d(sm6Var.c);
                sm6 sm6Var2 = nm6Var.O;
                if (d != sm6Var2.h) {
                    sm6Var2.h = d;
                    nm6Var.set(sm6Var2);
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
            sm6 sm6Var3 = (sm6) arrayList3.get(i7);
            int d2 = d(sm6Var3.c);
            if (d2 != sm6Var3.h) {
                sm6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            t7c t7cVar = this.f;
            if (i8 >= t7cVar.getChildCount()) {
                break;
            }
            View childAt2 = t7cVar.getChildAt(i8);
            if ((childAt2 instanceof rm6) && (tm6Var = (rm6Var = (rm6) childAt2).f) != null) {
                int d3 = d(tm6Var.b);
                tm6 tm6Var2 = rm6Var.f;
                if (d3 != tm6Var2.e) {
                    tm6Var2.e = d3;
                    rm6Var.set(tm6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                tm6 tm6Var3 = (tm6) arrayList4.get(i);
                int d4 = d(tm6Var3.b);
                if (d4 != tm6Var3.e) {
                    tm6Var3.e = d4;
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

    public void setLivePlayer(cn6 cn6Var) {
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
        this.T = cn6Var;
        if (z && cn6Var != null && (arrayList = cn6Var.O) != null && (arrayList2 = cn6Var.P) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(cn6Var.O);
            arrayList4.addAll(cn6Var.P);
            this.e.O(true);
            ConnectionsManager.getInstance(this.R).getCurrentTime();
            Collections.sort(arrayList4, new gm6(this, (byte) 0));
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
        t7c t7cVar = this.f;
        ew ewVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = ewVar.animate();
            if (this.N) {
                M3 = 0.0f;
            } else {
                M3 = cn.M(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M3);
            k93 k93Var = k93.h;
            translationY.setInterpolator(k93Var).setUpdateListener(new qg6(this, (byte) 3)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = t7cVar.animate();
            if (this.N) {
                M4 = 0.0f;
            } else {
                M4 = cn.M(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(M4);
            if (!this.N) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(k93Var).setDuration(420L).start();
            return;
        }
        if (!isEmpty) {
            M = 0.0f;
        } else {
            M = cn.M(35.0f);
        }
        ewVar.setTranslationY(M);
        if (this.N) {
            M2 = 0.0f;
        } else {
            M2 = cn.M(35.0f);
        }
        t7cVar.setTranslationY(M2);
        if (!this.N) {
            f = 0.0f;
        }
        t7cVar.setAlpha(f);
        invalidate();
    }
}

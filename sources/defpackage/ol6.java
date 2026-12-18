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
public abstract class ol6 extends FrameLayout implements r18 {
    public boolean H;
    public nd6 I;
    public int J;
    public boolean K;
    public long L;
    public final re3 M;
    public boolean N;
    public float O;
    public float P;
    public long Q;
    public final int R;
    public TLRPC.InputGroupCall S;
    public wl6 T;
    public long U;
    public long V;
    public boolean W;
    public final View a;
    public ArrayList a0;
    public final FrameLayout b;
    public boolean b0;
    public final ev c;
    public final xk6 c0;
    public final ug6 d;
    public w41 d0;
    public final zb e;
    public q41 e0;
    public final a7c f;
    public u41 f0;
    public p41 g0;
    public final ug6 h;
    public final xk6 h0;
    public ValueAnimator i0;
    public boolean j0;
    public final xk6 k0;
    public final ksc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public ol6(Context context, kub kubVar, ztb ztbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.J = -1;
        this.K = true;
        this.M = new re3((byte) 12);
        int i = ztc.w0;
        this.R = i;
        this.a0 = new ArrayList();
        final mk8 mk8Var = (mk8) this;
        this.c0 = new xk6(mk8Var, (byte) 1);
        this.h0 = new xk6(mk8Var, (byte) 2);
        this.j0 = false;
        this.k0 = new xk6(mk8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        ev evVar = new ev((byte) 25, context, mk8Var);
        this.c = evVar;
        evVar.setWillNotDraw(false);
        ug6 ug6Var = new ug6(1, true);
        this.d = ug6Var;
        evVar.setLayoutManager(ug6Var);
        zb zbVar = new zb(mk8Var, evVar, context, i, new rvc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                mk8 mk8Var2 = mk8Var;
                ArrayList arrayList = (ArrayList) obj;
                ksc kscVar = (ksc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = mk8Var2.r;
                        wl6 wl6Var = mk8Var2.T;
                        if (wl6Var == null) {
                            m = 0;
                        } else {
                            m = wl6Var.m();
                        }
                        mk8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            ml6 ml6Var = (ml6) arrayList2.get(i2);
                            if (ml6Var.b || !ml6Var.e || ml6Var.g >= m) {
                                int i3 = gl6.b;
                                zqc M = zqc.M(gl6.class);
                                M.H = ml6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = mk8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = kl6.b;
                            zqc M2 = zqc.M(kl6.class);
                            M2.H = (nl6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, new y93(), (byte) 2);
        this.e = zbVar;
        evVar.setAdapter(zbVar);
        zbVar.r = false;
        evVar.setPadding(cm.M(8.0f), cm.M(7.5f), cm.M(8.0f), cm.M(7.5f));
        evVar.setClipToPadding(false);
        addView(evVar, zdf.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        evVar.setOnItemClickListener(new js(mk8Var, ztbVar, kubVar, (byte) 2));
        bl6 bl6Var = new bl6(mk8Var);
        bl6Var.m = false;
        bl6Var.C = false;
        i83 i83Var = i83.h;
        bl6Var.o(i83Var);
        bl6Var.n(280L);
        bl6Var.D = (byte) 14;
        evVar.setItemAnimator(bl6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232073);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(j6c.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new ck5(mk8Var, (byte) 23));
        a7c a7cVar = new a7c(context, null, (byte) 8);
        this.f = a7cVar;
        a7cVar.setWillNotDraw(false);
        ug6 ug6Var2 = new ug6(0, false);
        this.h = ug6Var2;
        a7cVar.setLayoutManager(ug6Var2);
        ksc kscVar = new ksc(a7cVar, context, i, 0, false, new rvc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                mk8 mk8Var2 = mk8Var;
                ArrayList arrayList = (ArrayList) obj;
                ksc kscVar2 = (ksc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = mk8Var2.r;
                        wl6 wl6Var = mk8Var2.T;
                        if (wl6Var == null) {
                            m = 0;
                        } else {
                            m = wl6Var.m();
                        }
                        mk8Var2.L = m;
                        while (i2 < arrayList2.size()) {
                            ml6 ml6Var = (ml6) arrayList2.get(i2);
                            if (ml6Var.b || !ml6Var.e || ml6Var.g >= m) {
                                int i3 = gl6.b;
                                zqc M = zqc.M(gl6.class);
                                M.H = ml6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = mk8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = kl6.b;
                            zqc M2 = zqc.M(kl6.class);
                            M2.H = (nl6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = kscVar;
        a7cVar.setAdapter(kscVar);
        kscVar.r = false;
        a7cVar.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        a7cVar.setClipToPadding(false);
        addView(a7cVar, zdf.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        a7cVar.setOnItemClickListener(new wk6(mk8Var));
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83Var);
        pg3Var.n(350L);
        a7cVar.setItemAnimator(pg3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        wl6 wl6Var = this.T;
        if (wl6Var != null && wl6Var.o()) {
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
            return ztc.h(this.R).e();
        }
        return gl3.n(defaultSendAs);
    }

    private int getListViewTop() {
        ev evVar = this.c;
        int height = evVar.getHeight();
        for (int i = 0; i < evVar.getChildCount(); i++) {
            height = Math.min(evVar.getChildAt(i).getTop(), height);
        }
        return evVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return cm.V2(on6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.V)));
    }

    private String getStarsToastTitle() {
        return on6.M0(2131744549, null);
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
        ea8 ea8Var = ((mk8) this).m0.D1;
        da8 da8Var = ea8Var.a;
        da8Var.c(ea8Var);
        da8Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        ml6 ml6Var;
        ArrayList arrayList2;
        boolean z;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((ml6) arrayList.get(i2)).a == i) {
                    ml6Var = (ml6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                ml6Var = null;
                break;
            }
        }
        if (ml6Var != null) {
            if (ml6Var.a < 0 && ml6Var.e) {
                long j = ml6Var.g;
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
                } else if (((nl6) arrayList2.get(i3)).f.contains(ml6Var)) {
                    ((nl6) arrayList2.get(i3)).f.remove(ml6Var);
                    if (((nl6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((nl6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new al6(this, (byte) 0));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final hl6 c(int i) {
        hl6 hl6Var;
        ml6 ml6Var;
        int i2 = 0;
        while (true) {
            ev evVar = this.c;
            if (i2 < evVar.getChildCount()) {
                View childAt = evVar.getChildAt(i2);
                if ((childAt instanceof hl6) && (ml6Var = (hl6Var = (hl6) childAt).O) != null && ml6Var.a == i) {
                    return hl6Var;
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
        if (i == v18.I2) {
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
                    long n = gl3.n(groupCallMessage.from_id);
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
        ev evVar = this.c;
        if (view == evVar) {
            if (evVar.getAlpha() <= 0.0f) {
                return true;
            }
            float max = Math.max(0.0f, this.O - evVar.getTop()) + evVar.getY();
            canvas.saveLayerAlpha(evVar.getX(), evVar.getY(), evVar.getX() + evVar.getWidth(), evVar.getY() + evVar.getHeight(), 255, 31);
            canvas.save();
            canvas.translate(0.0f, Math.min((evVar.getY() + evVar.getHeight()) - max, getListViewTop()) * (1.0f - evVar.getAlpha()));
            canvas.clipRect(0.0f, max, getWidth(), getHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            RectF rectF = cm.P;
            rectF.set(0.0f, max, getWidth(), cm.M(12.0f) + max);
            re3 re3Var = this.M;
            re3Var.n(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (evVar.getY() + evVar.getHeight()) - cm.M(12.0f), getWidth(), evVar.getHeight() + evVar.getBottom());
            re3Var.n(canvas, rectF, 3, 1.0f);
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
                if (j == ztc.h(i2).e()) {
                    return true;
                }
                return false;
            }
            wl6 wl6Var = this.T;
            if (wl6Var != null && (inputGroupCall = this.S) != null && inputGroupCall.id == wl6Var.j() && (groupCall = this.T.s) != null && groupCall.creator) {
                return true;
            }
            return dg2.w(14, ep7.s1(i2).M0(Long.valueOf(-this.Q)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.h0.run();
        this.V = l.longValue();
        w41 I = new d51(this.b, new y93()).I(2131624237, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.V = 0L;
        this.W = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        wl6 wl6Var = this.T;
        if (wl6Var != null) {
            j = wl6Var.m();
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
        ev evVar = this.c;
        int height = evVar.getHeight();
        for (int i = 0; i < evVar.getChildCount(); i++) {
            height = Math.min(evVar.getChildAt(i).getTop(), height);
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
        wl6 wl6Var = this.T;
        if (wl6Var == null) {
            m = 0;
        } else {
            m = wl6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                ml6 ml6Var = (ml6) arrayList.get(i);
                int i3 = ml6Var.a;
                if (i3 >= 0 && i3 > this.J && (ml6Var.b || !ml6Var.e || ml6Var.g >= m)) {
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
        long e = ztc.h(this.R).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = gl3.n(defaultSendAs);
        }
        x93 x93Var = new x93((byte) 1);
        int i2 = this.R;
        whb whbVar = new whb(getContext(), i2, this.Q, null, null, arrayList, !z, true, e, x93Var);
        mk8 mk8Var = (mk8) this;
        whbVar.I1 = mk8Var;
        whbVar.K1 = new wk6(mk8Var);
        whbVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        nl6 nl6Var;
        boolean z3;
        nl6 nl6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((ml6) arrayList.get(i4)).a != i2) {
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
                int b = ir5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((nl6) arrayList2.get(i7)).b == j) {
                                nl6Var = (nl6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            nl6Var = null;
                            break;
                        }
                    }
                    if (nl6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        nl6Var2 = obj2;
                    } else {
                        nl6Var.f.add(obj);
                        this.f.m1();
                        z3 = false;
                        nl6Var2 = nl6Var;
                    }
                    nl6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new al6(this, (byte) 0));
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
                        if (obj.a < ((ml6) arrayList.get(size)).a) {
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
                    this.d.g1(0, cm.M(100.0f));
                    int i8 = obj.a;
                    if (i8 > 0) {
                        this.J = i8;
                    }
                }
                invalidate();
                mk8 mk8Var = (mk8) this;
                sq2 sq2Var = mk8Var.m0.B1;
                if (sq2Var != null) {
                    sq2Var.setCount(mk8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.a0.size()) {
                            if (gl3.n(((TL_phone.groupCallDonor) this.a0.get(i9)).peer_id) == obj.c) {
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
                        if (ztc.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = ep7.s1(i5).y1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((nl6) arrayList2.get(i10)).b == obj.c) {
                                ((nl6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((nl6) arrayList2.get(i10)).d;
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
                    xk6 xk6Var = this.k0;
                    cm.r(xk6Var);
                    cm.g3(xk6Var, 100L);
                }
                wl6 wl6Var = this.T;
                if (wl6Var != null) {
                    wl6Var.O = arrayList;
                    wl6Var.P = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        nd6 nd6Var = this.I;
        if (nd6Var != null) {
            cm.r(nd6Var);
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
            nl6 nl6Var = (nl6) obj;
            ArrayList arrayList2 = nl6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                ml6 ml6Var = (ml6) obj2;
                long j2 = ml6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, ir5.b(nl6Var.a, (int) j2, 0) + ml6Var.d);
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
        nd6 nd6Var2 = new nd6(this, (byte) 5);
        this.I = nd6Var2;
        cm.g3(nd6Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.R;
        final int i3 = ztc.h(i2).i();
        final TL_phone.sendGroupCallMessage sendgroupcallmessage = new TL_phone.sendGroupCallMessage();
        sendgroupcallmessage.call = this.S;
        sendgroupcallmessage.message = tL_textWithEntities;
        int i4 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        if (i4 > 0) {
            sendgroupcallmessage.flags |= 1;
            sendgroupcallmessage.allow_paid_stars = j2;
        }
        sendgroupcallmessage.random_id = Utilities.b.nextLong();
        sendgroupcallmessage.flags |= 2;
        sendgroupcallmessage.send_as = ep7.s1(i2).j1(j);
        ConnectionsManager.getInstance(ztc.w0).sendRequest(sendgroupcallmessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                ol6 ol6Var = ol6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = ep7.z0(updates, TL_update.TL_updateMessageID.class);
                    int size = z0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = z0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = ol6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    ml6 ml6Var = (ml6) obj2;
                                    if (ml6Var.a == i5) {
                                        ml6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    ep7.s1(ol6Var.R).Z3(updates, false);
                } else if (tL_error != null) {
                    cm.f3(new of2(ol6Var, i5, tL_error, j2, j, tL_textWithEntities));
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
                groupcalldonor2.peer_id = ep7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.a0.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(ztc.w0).getCurrentTime();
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
        w41 w41Var = this.d0;
        xk6 xk6Var = this.h0;
        if (w41Var == null || !w41Var.m) {
            y93 y93Var = new y93();
            q41 q41Var = new q41(getContext(), y93Var);
            this.e0 = q41Var;
            q41Var.a.f(2131624237, 32, 32, null);
            this.e0.b.setText(getStarsToastTitle());
            u41 u41Var = new u41(y93Var, getContext(), true, false);
            this.f0 = u41Var;
            u41Var.e(on6.M0(2131744547, null));
            this.f0.b = new xk6((mk8) this, (byte) 0);
            p41 p41Var = new p41(getContext(), y93Var);
            this.g0 = p41Var;
            p41Var.b = 5000L;
            p41Var.setColor(j6c.u0(j6c.pj, y93Var));
            this.f0.addView(this.g0, zdf.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.f0.e.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(30.0f), cm.M(8.0f));
            this.e0.setButton(this.f0);
            w41 f = w41.f(this.b, this.e0, -1);
            this.d0 = f;
            f.s = false;
            f.k(true);
            this.d0.w = xk6Var;
        }
        this.V++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.V, getDefaultPeerId());
        this.e0.b.setText(getStarsToastTitle());
        this.e0.c.setText(getStarsToastSubtitle());
        this.g0.b = 5000L;
        cm.r(xk6Var);
        cm.g3(xk6Var, 5000L);
        long j = this.V;
        ea8 ea8Var = ((mk8) this).m0.D1;
        da8 da8Var = ea8Var.a;
        da8Var.c(ea8Var);
        if (da8Var.s) {
            da8Var.s = false;
            da8Var.a(1.0f, null);
        }
        ArrayList arrayList = da8Var.e;
        while (arrayList.size() > 4) {
            ((bi9) arrayList.remove(0)).y(true);
        }
        int[] iArr2 = da8Var.f;
        bi9 bi9Var = new bi9(iArr2[Utilities.c.nextInt(iArr2.length)], cm.M(70.0f), cm.M(70.0f));
        bi9Var.N(da8Var);
        bi9Var.F(true);
        bi9Var.G(0);
        bi9Var.start();
        arrayList.add(bi9Var);
        da8Var.invalidate();
        jo joVar = da8Var.c;
        joVar.a();
        joVar.t("+".concat(on6.E(j, ',')), true, true);
        ba8 ba8Var = da8Var.d;
        cm.r(ba8Var);
        cm.g3(ba8Var, 1500L);
        ea8Var.getLocationInWindow(ea8Var.J);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - ea8Var.H;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = ea8Var.I;
        if (i < 0) {
            ea8Var.I = f2 + 0.5f;
        } else {
            ea8Var.I = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((ea8Var.getWidth() / 2.0f) + iArr[0], (ea8Var.getHeight() / 2.0f) + iArr[1], Utilities.i(ea8Var.I, 0.9f, 0.3f));
            ea8Var.I = 0.0f;
            ea8Var.H = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.S != null) {
            xk6 xk6Var = this.c0;
            cm.r(xk6Var);
            cm.f3(xk6Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.S != null) {
            cm.r(this.c0);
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
        int i = v18.I2;
        int i2 = this.R;
        if (inputGroupCall3 != null) {
            v18.f(i2).n(this, i);
        }
        this.Q = j;
        this.S = inputGroupCall;
        if (inputGroupCall != null) {
            v18.f(i2).b(this, i);
        }
        if (z) {
            this.h0.run();
            xk6 xk6Var = this.c0;
            if (inputGroupCall == null) {
                cm.r(xk6Var);
                return z;
            }
            xk6Var.run();
        }
        return z;
    }

    public final float r() {
        ev evVar = this.c;
        return Math.max(Math.max(0.0f, this.O - evVar.getTop()), getListViewContentTop()) + evVar.getY();
    }

    public final void s() {
        ll6 ll6Var;
        nl6 nl6Var;
        hl6 hl6Var;
        ml6 ml6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a0;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new a43((byte) 29));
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
            hashMap.put(Long.valueOf(gl3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            ev evVar = this.c;
            if (i6 >= evVar.getChildCount()) {
                break;
            }
            View childAt = evVar.getChildAt(i6);
            if ((childAt instanceof hl6) && (ml6Var = (hl6Var = (hl6) childAt).O) != null) {
                int d = d(ml6Var.c);
                ml6 ml6Var2 = hl6Var.O;
                if (d != ml6Var2.h) {
                    ml6Var2.h = d;
                    hl6Var.set(ml6Var2);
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
            ml6 ml6Var3 = (ml6) arrayList3.get(i7);
            int d2 = d(ml6Var3.c);
            if (d2 != ml6Var3.h) {
                ml6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            a7c a7cVar = this.f;
            if (i8 >= a7cVar.getChildCount()) {
                break;
            }
            View childAt2 = a7cVar.getChildAt(i8);
            if ((childAt2 instanceof ll6) && (nl6Var = (ll6Var = (ll6) childAt2).f) != null) {
                int d3 = d(nl6Var.b);
                nl6 nl6Var2 = ll6Var.f;
                if (d3 != nl6Var2.e) {
                    nl6Var2.e = d3;
                    ll6Var.set(nl6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                nl6 nl6Var3 = (nl6) arrayList4.get(i);
                int d4 = d(nl6Var3.b);
                if (d4 != nl6Var3.e) {
                    nl6Var3.e = d4;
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

    public void setLivePlayer(wl6 wl6Var) {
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
        this.T = wl6Var;
        if (z && wl6Var != null && (arrayList = wl6Var.O) != null && (arrayList2 = wl6Var.P) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(wl6Var.O);
            arrayList4.addAll(wl6Var.P);
            this.e.O(true);
            ConnectionsManager.getInstance(this.R).getCurrentTime();
            Collections.sort(arrayList4, new al6(this, (byte) 0));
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
        a7c a7cVar = this.f;
        ev evVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = evVar.animate();
            if (this.N) {
                M3 = 0.0f;
            } else {
                M3 = cm.M(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M3);
            i83 i83Var = i83.h;
            translationY.setInterpolator(i83Var).setUpdateListener(new yk6(this, (byte) 1)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = a7cVar.animate();
            if (this.N) {
                M4 = 0.0f;
            } else {
                M4 = cm.M(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(M4);
            if (!this.N) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(i83Var).setDuration(420L).start();
            return;
        }
        if (!isEmpty) {
            M = 0.0f;
        } else {
            M = cm.M(35.0f);
        }
        evVar.setTranslationY(M);
        if (this.N) {
            M2 = 0.0f;
        } else {
            M2 = cm.M(35.0f);
        }
        a7cVar.setTranslationY(M2);
        if (!this.N) {
            f = 0.0f;
        }
        a7cVar.setAlpha(f);
        invalidate();
    }
}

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
public abstract class ob6 extends FrameLayout implements kp7 {
    public boolean E;
    public z76 F;
    public int G;
    public boolean H;
    public long I;
    public final wn3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public wb6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final ya6 W;
    public final View a;
    public v31 a0;
    public final FrameLayout b;
    public p31 b0;
    public final fv c;
    public t31 c0;
    public final v66 d;
    public o31 d0;
    public final wb e;
    public final ya6 e0;
    public final srb f;
    public ValueAnimator f0;
    public boolean g0;
    public final v66 h;
    public final ya6 h0;
    public final ncc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public ob6(Context context, lfb lfbVar, afb afbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        this.H = true;
        this.J = new wn3((byte) 8);
        int i = aec.t0;
        this.O = i;
        this.U = new ArrayList();
        final k78 k78Var = (k78) this;
        this.W = new ya6(k78Var, (byte) 1);
        this.e0 = new ya6(k78Var, (byte) 2);
        this.g0 = false;
        this.h0 = new ya6(k78Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        fv fvVar = new fv((byte) 24, context, k78Var);
        this.c = fvVar;
        fvVar.setWillNotDraw(false);
        v66 v66Var = new v66(1, true);
        this.d = v66Var;
        fvVar.setLayoutManager(v66Var);
        wb wbVar = new wb(k78Var, fvVar, context, i, new kfc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                k78 k78Var2 = k78Var;
                ArrayList arrayList = (ArrayList) obj;
                ncc nccVar = (ncc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = k78Var2.r;
                        wb6 wb6Var = k78Var2.Q;
                        if (wb6Var == null) {
                            m = 0;
                        } else {
                            m = wb6Var.m();
                        }
                        k78Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            mb6 mb6Var = (mb6) arrayList2.get(i2);
                            if (mb6Var.b || !mb6Var.e || mb6Var.g >= m) {
                                int i3 = gb6.b;
                                ebc K = ebc.K(gb6.class);
                                K.H = mb6Var;
                                arrayList.add(K);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = k78Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = kb6.b;
                            ebc K2 = ebc.K(kb6.class);
                            K2.H = (nb6) arrayList3.get(i2);
                            arrayList.add(K2);
                            i2++;
                        }
                        return;
                }
            }
        }, new f73(), (byte) 2);
        this.e = wbVar;
        fvVar.setAdapter(wbVar);
        wbVar.r = false;
        fvVar.setPadding(hm.L(8.0f), hm.L(7.5f), hm.L(8.0f), hm.L(7.5f));
        fvVar.setClipToPadding(false);
        addView(fvVar, dve.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        fvVar.setOnItemClickListener(new is(k78Var, afbVar, lfbVar, (byte) 2));
        ab6 ab6Var = new ab6(k78Var);
        ab6Var.m = false;
        ab6Var.C = false;
        r53 r53Var = r53.h;
        ab6Var.o(r53Var);
        ab6Var.n(280L);
        ab6Var.D = (byte) 14;
        fvVar.setItemAnimator(ab6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232065);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(brb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new fc5(k78Var, (byte) 20));
        srb srbVar = new srb(context, null, (byte) 8);
        this.f = srbVar;
        srbVar.setWillNotDraw(false);
        v66 v66Var2 = new v66(0, false);
        this.h = v66Var2;
        srbVar.setLayoutManager(v66Var2);
        ncc nccVar = new ncc(srbVar, context, i, 0, false, new kfc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                k78 k78Var2 = k78Var;
                ArrayList arrayList = (ArrayList) obj;
                ncc nccVar2 = (ncc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = k78Var2.r;
                        wb6 wb6Var = k78Var2.Q;
                        if (wb6Var == null) {
                            m = 0;
                        } else {
                            m = wb6Var.m();
                        }
                        k78Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            mb6 mb6Var = (mb6) arrayList2.get(i2);
                            if (mb6Var.b || !mb6Var.e || mb6Var.g >= m) {
                                int i3 = gb6.b;
                                ebc K = ebc.K(gb6.class);
                                K.H = mb6Var;
                                arrayList.add(K);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = k78Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = kb6.b;
                            ebc K2 = ebc.K(kb6.class);
                            K2.H = (nb6) arrayList3.get(i2);
                            arrayList.add(K2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = nccVar;
        srbVar.setAdapter(nccVar);
        nccVar.r = false;
        srbVar.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        srbVar.setClipToPadding(false);
        addView(srbVar, dve.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        srbVar.setOnItemClickListener(new xa6(k78Var));
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53Var);
        hd3Var.n(350L);
        srbVar.setItemAnimator(hd3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        wb6 wb6Var = this.Q;
        if (wb6Var != null && wb6Var.o()) {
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
            return aec.h(this.O).e();
        }
        return fh3.n(defaultSendAs);
    }

    private int getListViewTop() {
        fv fvVar = this.c;
        int height = fvVar.getHeight();
        for (int i = 0; i < fvVar.getChildCount(); i++) {
            height = Math.min(fvVar.getChildAt(i).getTop(), height);
        }
        return fvVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return hm.S2(nd6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return nd6.M0(2131744650, null);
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
        jx7 jx7Var = ((k78) this).j0.P1;
        ix7 ix7Var = jx7Var.a;
        ix7Var.c(jx7Var);
        ix7Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        mb6 mb6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((mb6) arrayList.get(i2)).a == i) {
                    mb6Var = (mb6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                mb6Var = null;
                break;
            }
        }
        if (mb6Var != null) {
            if (mb6Var.a < 0 && mb6Var.e) {
                long j = mb6Var.g;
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
                } else if (((nb6) arrayList2.get(i3)).f.contains(mb6Var)) {
                    ((nb6) arrayList2.get(i3)).f.remove(mb6Var);
                    if (((nb6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((nb6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new k13(this, (byte) 29));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final hb6 c(int i) {
        hb6 hb6Var;
        mb6 mb6Var;
        int i2 = 0;
        while (true) {
            fv fvVar = this.c;
            if (i2 < fvVar.getChildCount()) {
                View childAt = fvVar.getChildAt(i2);
                if ((childAt instanceof hb6) && (mb6Var = (hb6Var = (hb6) childAt).L) != null && mb6Var.a == i) {
                    return hb6Var;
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
        if (i == op7.G2) {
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
                    long n = fh3.n(groupCallMessage.from_id);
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
        fv fvVar = this.c;
        if (view == fvVar) {
            if (fvVar.getAlpha() <= 0.0f) {
                return true;
            }
            float max = Math.max(0.0f, this.L - fvVar.getTop()) + fvVar.getY();
            canvas.saveLayerAlpha(fvVar.getX(), fvVar.getY(), fvVar.getX() + fvVar.getWidth(), fvVar.getY() + fvVar.getHeight(), 255, 31);
            canvas.save();
            canvas.translate(0.0f, Math.min((fvVar.getY() + fvVar.getHeight()) - max, getListViewTop()) * (1.0f - fvVar.getAlpha()));
            canvas.clipRect(0.0f, max, getWidth(), getHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            RectF rectF = hm.P;
            rectF.set(0.0f, max, getWidth(), hm.L(12.0f) + max);
            wn3 wn3Var = this.J;
            wn3Var.r(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (fvVar.getY() + fvVar.getHeight()) - hm.L(12.0f), getWidth(), fvVar.getHeight() + fvVar.getBottom());
            wn3Var.r(canvas, rectF, 3, 1.0f);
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
                if (j == aec.h(i2).e()) {
                    return true;
                }
                return false;
            }
            wb6 wb6Var = this.Q;
            if (wb6Var != null && (inputGroupCall = this.P) != null && inputGroupCall.id == wb6Var.j() && (groupCall = this.Q.s) != null && groupCall.creator) {
                return true;
            }
            return de2.w(14, ye7.t1(i2).N0(Long.valueOf(-this.N)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        v31 I = new d41(this.b, new f73()).I(2131624221, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        wb6 wb6Var = this.Q;
        if (wb6Var != null) {
            j = wb6Var.m();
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
        fv fvVar = this.c;
        int height = fvVar.getHeight();
        for (int i = 0; i < fvVar.getChildCount(); i++) {
            height = Math.min(fvVar.getChildAt(i).getTop(), height);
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
        wb6 wb6Var = this.Q;
        if (wb6Var == null) {
            m = 0;
        } else {
            m = wb6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                mb6 mb6Var = (mb6) arrayList.get(i);
                int i3 = mb6Var.a;
                if (i3 >= 0 && i3 > this.G && (mb6Var.b || !mb6Var.e || mb6Var.g >= m)) {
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
        long e = aec.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = fh3.n(defaultSendAs);
        }
        e73 e73Var = new e73((byte) 1);
        int i2 = this.O;
        y2b y2bVar = new y2b(getContext(), i2, this.N, null, null, arrayList, !z, true, e, e73Var);
        k78 k78Var = (k78) this;
        y2bVar.J1 = k78Var;
        y2bVar.L1 = new xa6(k78Var);
        y2bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        nb6 nb6Var;
        boolean z3;
        nb6 nb6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((mb6) arrayList.get(i4)).a != i2) {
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
                int b = xh5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((nb6) arrayList2.get(i7)).b == j) {
                                nb6Var = (nb6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            nb6Var = null;
                            break;
                        }
                    }
                    if (nb6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        nb6Var2 = obj2;
                    } else {
                        nb6Var.f.add(obj);
                        this.f.j1();
                        z3 = false;
                        nb6Var2 = nb6Var;
                    }
                    nb6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new k13(this, (byte) 29));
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
                        if (obj.a < ((mb6) arrayList.get(size)).a) {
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
                    this.d.g1(0, hm.L(100.0f));
                    int i8 = obj.a;
                    if (i8 > 0) {
                        this.G = i8;
                    }
                }
                invalidate();
                k78 k78Var = (k78) this;
                jo2 jo2Var = k78Var.j0.N1;
                if (jo2Var != null) {
                    jo2Var.setCount(k78Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.U.size()) {
                            if (fh3.n(((TL_phone.groupCallDonor) this.U.get(i9)).peer_id) == obj.c) {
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
                        if (aec.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = ye7.t1(i5).z1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((nb6) arrayList2.get(i10)).b == obj.c) {
                                ((nb6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((nb6) arrayList2.get(i10)).d;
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
                    ya6 ya6Var = this.h0;
                    hm.r(ya6Var);
                    hm.d3(ya6Var, 100L);
                }
                wb6 wb6Var = this.Q;
                if (wb6Var != null) {
                    wb6Var.L = arrayList;
                    wb6Var.M = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        z76 z76Var = this.F;
        if (z76Var != null) {
            hm.r(z76Var);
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
            nb6 nb6Var = (nb6) obj;
            ArrayList arrayList2 = nb6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                mb6 mb6Var = (mb6) obj2;
                long j2 = mb6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, xh5.b(nb6Var.a, (int) j2, 0) + mb6Var.d);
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
        z76 z76Var2 = new z76(this, (byte) 3);
        this.F = z76Var2;
        hm.d3(z76Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = aec.h(i2).i();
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
        sendgroupcallmessage.send_as = ye7.t1(i2).k1(j);
        ConnectionsManager.getInstance(aec.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                ob6 ob6Var = ob6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = ye7.z0(updates, TL_update.TL_updateMessageID.class);
                    int size = z0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = z0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = ob6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    mb6 mb6Var = (mb6) obj2;
                                    if (mb6Var.a == i5) {
                                        mb6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    ye7.t1(ob6Var.O).Z3(updates, false);
                } else if (tL_error != null) {
                    hm.c3(new nd2(ob6Var, i5, tL_error, j2, j, tL_textWithEntities));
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
                groupcalldonor2.peer_id = ye7.t1(i2).z1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(aec.t0).getCurrentTime();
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
        v31 v31Var = this.a0;
        ya6 ya6Var = this.e0;
        if (v31Var == null || !v31Var.m) {
            f73 f73Var = new f73();
            p31 p31Var = new p31(getContext(), f73Var);
            this.b0 = p31Var;
            p31Var.a.f(2131624221, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            t31 t31Var = new t31(f73Var, getContext(), true, false);
            this.c0 = t31Var;
            t31Var.e(nd6.M0(2131744648, null));
            this.c0.b = new ya6((k78) this, (byte) 0);
            o31 o31Var = new o31(getContext(), f73Var);
            this.d0 = o31Var;
            o31Var.b = 5000L;
            o31Var.setColor(brb.v0(brb.xj, f73Var));
            this.c0.addView(this.d0, dve.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(30.0f), hm.L(8.0f));
            this.b0.setButton(this.c0);
            v31 f = v31.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = ya6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        hm.r(ya6Var);
        hm.d3(ya6Var, 5000L);
        long j = this.S;
        jx7 jx7Var = ((k78) this).j0.P1;
        ix7 ix7Var = jx7Var.a;
        ix7Var.c(jx7Var);
        if (ix7Var.s) {
            ix7Var.s = false;
            ix7Var.a(1.0f, null);
        }
        ArrayList arrayList = ix7Var.e;
        while (arrayList.size() > 4) {
            ((q49) arrayList.remove(0)).x(true);
        }
        int[] iArr2 = ix7Var.f;
        q49 q49Var = new q49(iArr2[Utilities.c.nextInt(iArr2.length)], hm.L(70.0f), hm.L(70.0f));
        q49Var.M(ix7Var);
        q49Var.E(true);
        q49Var.F(0);
        q49Var.start();
        arrayList.add(q49Var);
        ix7Var.invalidate();
        io ioVar = ix7Var.c;
        ioVar.a();
        ioVar.t("+".concat(nd6.E(j, ',')), true, true);
        gx7 gx7Var = ix7Var.d;
        hm.r(gx7Var);
        hm.d3(gx7Var, 1500L);
        jx7Var.getLocationInWindow(jx7Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - jx7Var.E;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = jx7Var.F;
        if (i < 0) {
            jx7Var.F = f2 + 0.5f;
        } else {
            jx7Var.F = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((jx7Var.getWidth() / 2.0f) + iArr[0], (jx7Var.getHeight() / 2.0f) + iArr[1], Utilities.i(jx7Var.F, 0.9f, 0.3f));
            jx7Var.F = 0.0f;
            jx7Var.E = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            ya6 ya6Var = this.W;
            hm.r(ya6Var);
            hm.c3(ya6Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.P != null) {
            hm.r(this.W);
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
        int i = op7.G2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            op7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            op7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            ya6 ya6Var = this.W;
            if (inputGroupCall == null) {
                hm.r(ya6Var);
                return z;
            }
            ya6Var.run();
        }
        return z;
    }

    public final float r() {
        fv fvVar = this.c;
        return Math.max(Math.max(0.0f, this.L - fvVar.getTop()), getListViewContentTop()) + fvVar.getY();
    }

    public final void s() {
        lb6 lb6Var;
        nb6 nb6Var;
        hb6 hb6Var;
        mb6 mb6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new k13((byte) 28));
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
            hashMap.put(Long.valueOf(fh3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            fv fvVar = this.c;
            if (i6 >= fvVar.getChildCount()) {
                break;
            }
            View childAt = fvVar.getChildAt(i6);
            if ((childAt instanceof hb6) && (mb6Var = (hb6Var = (hb6) childAt).L) != null) {
                int d = d(mb6Var.c);
                mb6 mb6Var2 = hb6Var.L;
                if (d != mb6Var2.h) {
                    mb6Var2.h = d;
                    hb6Var.set(mb6Var2);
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
            mb6 mb6Var3 = (mb6) arrayList3.get(i7);
            int d2 = d(mb6Var3.c);
            if (d2 != mb6Var3.h) {
                mb6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            srb srbVar = this.f;
            if (i8 >= srbVar.getChildCount()) {
                break;
            }
            View childAt2 = srbVar.getChildAt(i8);
            if ((childAt2 instanceof lb6) && (nb6Var = (lb6Var = (lb6) childAt2).f) != null) {
                int d3 = d(nb6Var.b);
                nb6 nb6Var2 = lb6Var.f;
                if (d3 != nb6Var2.e) {
                    nb6Var2.e = d3;
                    lb6Var.set(nb6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                nb6 nb6Var3 = (nb6) arrayList4.get(i);
                int d4 = d(nb6Var3.b);
                if (d4 != nb6Var3.e) {
                    nb6Var3.e = d4;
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

    public void setLivePlayer(wb6 wb6Var) {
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
        this.Q = wb6Var;
        if (z && wb6Var != null && (arrayList = wb6Var.L) != null && (arrayList2 = wb6Var.M) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(wb6Var.L);
            arrayList4.addAll(wb6Var.M);
            this.e.O(true);
            ConnectionsManager.getInstance(this.O).getCurrentTime();
            Collections.sort(arrayList4, new k13(this, (byte) 29));
            this.n.O(true);
            t(false);
        }
    }

    public final void t(boolean z) {
        float L;
        float L2;
        float L3;
        float L4;
        ArrayList arrayList = this.s;
        if (z && this.K == (!arrayList.isEmpty())) {
            return;
        }
        boolean isEmpty = arrayList.isEmpty();
        this.K = !isEmpty;
        float f = 1.0f;
        srb srbVar = this.f;
        fv fvVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = fvVar.animate();
            if (this.K) {
                L3 = 0.0f;
            } else {
                L3 = hm.L(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(L3);
            r53 r53Var = r53.h;
            translationY.setInterpolator(r53Var).setUpdateListener(new ah4(this, (byte) 22)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = srbVar.animate();
            if (this.K) {
                L4 = 0.0f;
            } else {
                L4 = hm.L(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(L4);
            if (!this.K) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(r53Var).setDuration(420L).start();
            return;
        }
        if (!isEmpty) {
            L = 0.0f;
        } else {
            L = hm.L(35.0f);
        }
        fvVar.setTranslationY(L);
        if (this.K) {
            L2 = 0.0f;
        } else {
            L2 = hm.L(35.0f);
        }
        srbVar.setTranslationY(L2);
        if (!this.K) {
            f = 0.0f;
        }
        srbVar.setAlpha(f);
        invalidate();
    }
}

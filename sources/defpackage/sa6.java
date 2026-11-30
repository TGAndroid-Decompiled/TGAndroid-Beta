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
public abstract class sa6 extends FrameLayout implements ap7 {
    public boolean E;
    public ib5 F;
    public int G;
    public boolean H;
    public long I;
    public final zm3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public ab6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final da6 W;
    public final View a;
    public w21 a0;
    public final FrameLayout b;
    public q21 b0;
    public final fu c;
    public u21 c0;
    public final a66 d;
    public p21 d0;
    public final vb e;
    public final da6 e0;
    public final frb f;
    public ValueAnimator f0;
    public boolean g0;
    public final a66 h;
    public final da6 h0;
    public final ccc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public sa6(Context context, cfb cfbVar, reb rebVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        this.H = true;
        this.J = new zm3((byte) 7);
        int i = pdc.t0;
        this.O = i;
        this.U = new ArrayList();
        final a78 a78Var = (a78) this;
        this.W = new da6(a78Var, (byte) 1);
        this.e0 = new da6(a78Var, (byte) 2);
        this.g0 = false;
        this.h0 = new da6(a78Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        fu fuVar = new fu((byte) 24, context, a78Var);
        this.c = fuVar;
        fuVar.setWillNotDraw(false);
        a66 a66Var = new a66(1, true);
        this.d = a66Var;
        fuVar.setLayoutManager(a66Var);
        vb vbVar = new vb(a78Var, fuVar, context, i, new zec() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                a78 a78Var2 = a78Var;
                ArrayList arrayList = (ArrayList) obj;
                ccc cccVar = (ccc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = a78Var2.r;
                        ab6 ab6Var = a78Var2.Q;
                        if (ab6Var == null) {
                            m = 0;
                        } else {
                            m = ab6Var.m();
                        }
                        a78Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            qa6 qa6Var = (qa6) arrayList2.get(i2);
                            if (qa6Var.b || !qa6Var.e || qa6Var.g >= m) {
                                int i3 = ka6.b;
                                tac K = tac.K(ka6.class);
                                K.H = qa6Var;
                                arrayList.add(K);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = a78Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = oa6.b;
                            tac K2 = tac.K(oa6.class);
                            K2.H = (ra6) arrayList3.get(i2);
                            arrayList.add(K2);
                            i2++;
                        }
                        return;
                }
            }
        }, new g63(), (byte) 2);
        this.e = vbVar;
        fuVar.setAdapter(vbVar);
        vbVar.r = false;
        fuVar.setPadding(gl.M(8.0f), gl.M(7.5f), gl.M(8.0f), gl.M(7.5f));
        fuVar.setClipToPadding(false);
        addView(fuVar, que.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        fuVar.setOnItemClickListener(new ir(a78Var, rebVar, cfbVar, (byte) 2));
        fa6 fa6Var = new fa6(a78Var);
        fa6Var.m = false;
        fa6Var.C = false;
        t43 t43Var = t43.h;
        fa6Var.o(t43Var);
        fa6Var.n(280L);
        fa6Var.D = (byte) 14;
        fuVar.setItemAnimator(fa6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232067);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(pqb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new qb5(a78Var, (byte) 19));
        frb frbVar = new frb(context, null, (byte) 8);
        this.f = frbVar;
        frbVar.setWillNotDraw(false);
        a66 a66Var2 = new a66(0, false);
        this.h = a66Var2;
        frbVar.setLayoutManager(a66Var2);
        ccc cccVar = new ccc(frbVar, context, i, 0, false, new zec() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                a78 a78Var2 = a78Var;
                ArrayList arrayList = (ArrayList) obj;
                ccc cccVar2 = (ccc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = a78Var2.r;
                        ab6 ab6Var = a78Var2.Q;
                        if (ab6Var == null) {
                            m = 0;
                        } else {
                            m = ab6Var.m();
                        }
                        a78Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            qa6 qa6Var = (qa6) arrayList2.get(i2);
                            if (qa6Var.b || !qa6Var.e || qa6Var.g >= m) {
                                int i3 = ka6.b;
                                tac K = tac.K(ka6.class);
                                K.H = qa6Var;
                                arrayList.add(K);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = a78Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = oa6.b;
                            tac K2 = tac.K(oa6.class);
                            K2.H = (ra6) arrayList3.get(i2);
                            arrayList.add(K2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = cccVar;
        frbVar.setAdapter(cccVar);
        cccVar.r = false;
        frbVar.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        frbVar.setClipToPadding(false);
        addView(frbVar, que.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        frbVar.setOnItemClickListener(new ca6(a78Var));
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43Var);
        ic3Var.n(350L);
        frbVar.setItemAnimator(ic3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        ab6 ab6Var = this.Q;
        if (ab6Var != null && ab6Var.o()) {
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
            return pdc.h(this.O).e();
        }
        return fg3.n(defaultSendAs);
    }

    private int getListViewTop() {
        fu fuVar = this.c;
        int height = fuVar.getHeight();
        for (int i = 0; i < fuVar.getChildCount(); i++) {
            height = Math.min(fuVar.getChildAt(i).getTop(), height);
        }
        return fuVar.getHeight() - height;
    }

    private CharSequence getStarsToastSubtitle() {
        return gl.T2(sc6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return sc6.M0(2131744674, null);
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
        yw7 yw7Var = ((a78) this).j0.J1;
        xw7 xw7Var = yw7Var.a;
        xw7Var.c(yw7Var);
        xw7Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        qa6 qa6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((qa6) arrayList.get(i2)).a == i) {
                    qa6Var = (qa6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                qa6Var = null;
                break;
            }
        }
        if (qa6Var != null) {
            if (qa6Var.a < 0 && qa6Var.e) {
                long j = qa6Var.g;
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
                } else if (((ra6) arrayList2.get(i3)).f.contains(qa6Var)) {
                    ((ra6) arrayList2.get(i3)).f.remove(qa6Var);
                    if (((ra6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((ra6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new o03(this, (byte) 27));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final la6 c(int i) {
        la6 la6Var;
        qa6 qa6Var;
        int i2 = 0;
        while (true) {
            fu fuVar = this.c;
            if (i2 < fuVar.getChildCount()) {
                View childAt = fuVar.getChildAt(i2);
                if ((childAt instanceof la6) && (qa6Var = (la6Var = (la6) childAt).L) != null && qa6Var.a == i) {
                    return la6Var;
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
        if (i == ep7.H2) {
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
                    long n = fg3.n(groupCallMessage.from_id);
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
        fu fuVar = this.c;
        if (view == fuVar) {
            if (fuVar.getAlpha() <= 0.0f) {
                return true;
            }
            float max = Math.max(0.0f, this.L - fuVar.getTop()) + fuVar.getY();
            canvas.saveLayerAlpha(fuVar.getX(), fuVar.getY(), fuVar.getX() + fuVar.getWidth(), fuVar.getY() + fuVar.getHeight(), 255, 31);
            canvas.save();
            canvas.translate(0.0f, Math.min((fuVar.getY() + fuVar.getHeight()) - max, getListViewTop()) * (1.0f - fuVar.getAlpha()));
            canvas.clipRect(0.0f, max, getWidth(), getHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            RectF rectF = gl.P;
            rectF.set(0.0f, max, getWidth(), gl.M(12.0f) + max);
            zm3 zm3Var = this.J;
            zm3Var.r(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (fuVar.getY() + fuVar.getHeight()) - gl.M(12.0f), getWidth(), fuVar.getHeight() + fuVar.getBottom());
            zm3Var.r(canvas, rectF, 3, 1.0f);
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
                if (j == pdc.h(i2).e()) {
                    return true;
                }
                return false;
            }
            ab6 ab6Var = this.Q;
            if (ab6Var != null && (inputGroupCall = this.P) != null && inputGroupCall.id == ab6Var.j() && (groupCall = this.Q.s) != null && groupCall.creator) {
                return true;
            }
            return fd2.w(14, ce7.s1(i2).M0(Long.valueOf(-this.N)));
        }
        return false;
    }

    public final Integer f(Long l) {
        this.e0.run();
        this.S = l.longValue();
        w21 I = new e31(this.b, new g63()).I(2131624223, getStarsToastTitle(), getStarsToastSubtitle());
        boolean z = false;
        I.s = false;
        I.k(true);
        long j = 0;
        this.S = 0L;
        this.T = true;
        int n = n(new TLRPC.TL_textWithEntities(), l.longValue());
        ab6 ab6Var = this.Q;
        if (ab6Var != null) {
            j = ab6Var.m();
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
        fu fuVar = this.c;
        int height = fuVar.getHeight();
        for (int i = 0; i < fuVar.getChildCount(); i++) {
            height = Math.min(fuVar.getChildAt(i).getTop(), height);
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
        ab6 ab6Var = this.Q;
        if (ab6Var == null) {
            m = 0;
        } else {
            m = ab6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                qa6 qa6Var = (qa6) arrayList.get(i);
                int i3 = qa6Var.a;
                if (i3 >= 0 && i3 > this.G && (qa6Var.b || !qa6Var.e || qa6Var.g >= m)) {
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
        long e = pdc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = fg3.n(defaultSendAs);
        }
        f63 f63Var = new f63((byte) 1);
        int i2 = this.O;
        s2b s2bVar = new s2b(getContext(), i2, this.N, null, null, arrayList, !z, true, e, f63Var);
        a78 a78Var = (a78) this;
        s2bVar.J1 = a78Var;
        s2bVar.L1 = new ca6(a78Var);
        s2bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        ra6 ra6Var;
        boolean z3;
        ra6 ra6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((qa6) arrayList.get(i4)).a != i2) {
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
                int b = ch5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((ra6) arrayList2.get(i7)).b == j) {
                                ra6Var = (ra6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            ra6Var = null;
                            break;
                        }
                    }
                    if (ra6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        ra6Var2 = obj2;
                    } else {
                        ra6Var.f.add(obj);
                        this.f.k1();
                        z3 = false;
                        ra6Var2 = ra6Var;
                    }
                    ra6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new o03(this, (byte) 27));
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
                        if (obj.a < ((qa6) arrayList.get(size)).a) {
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
                a78 a78Var = (a78) this;
                mn2 mn2Var = a78Var.j0.H1;
                if (mn2Var != null) {
                    mn2Var.setCount(a78Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.U.size()) {
                            if (fg3.n(((TL_phone.groupCallDonor) this.U.get(i9)).peer_id) == obj.c) {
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
                        if (pdc.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = ce7.s1(i5).y1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((ra6) arrayList2.get(i10)).b == obj.c) {
                                ((ra6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((ra6) arrayList2.get(i10)).d;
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
                    da6 da6Var = this.h0;
                    gl.r(da6Var);
                    gl.e3(da6Var, 100L);
                }
                ab6 ab6Var = this.Q;
                if (ab6Var != null) {
                    ab6Var.L = arrayList;
                    ab6Var.M = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        ib5 ib5Var = this.F;
        if (ib5Var != null) {
            gl.r(ib5Var);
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
            ra6 ra6Var = (ra6) obj;
            ArrayList arrayList2 = ra6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                qa6 qa6Var = (qa6) obj2;
                long j2 = qa6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, ch5.b(ra6Var.a, (int) j2, 0) + qa6Var.d);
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
        ib5 ib5Var2 = new ib5(this, (byte) 28);
        this.F = ib5Var2;
        gl.e3(ib5Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = pdc.h(i2).i();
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
        sendgroupcallmessage.send_as = ce7.s1(i2).j1(j);
        ConnectionsManager.getInstance(pdc.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                sa6 sa6Var = sa6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = ce7.z0(updates, TL_update.TL_updateMessageID.class);
                    int size = z0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = z0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = sa6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    qa6 qa6Var = (qa6) obj2;
                                    if (qa6Var.a == i5) {
                                        qa6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    ce7.s1(sa6Var.O).Y3(updates, false);
                } else if (tL_error != null) {
                    gl.d3(new qc2(sa6Var, i5, tL_error, j2, j, tL_textWithEntities));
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
                groupcalldonor2.peer_id = ce7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(pdc.t0).getCurrentTime();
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
        w21 w21Var = this.a0;
        da6 da6Var = this.e0;
        if (w21Var == null || !w21Var.m) {
            g63 g63Var = new g63();
            q21 q21Var = new q21(getContext(), g63Var);
            this.b0 = q21Var;
            q21Var.a.f(2131624223, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            u21 u21Var = new u21(g63Var, getContext(), true, false);
            this.c0 = u21Var;
            u21Var.e(sc6.M0(2131744672, null));
            this.c0.b = new da6((a78) this, (byte) 0);
            p21 p21Var = new p21(getContext(), g63Var);
            this.d0 = p21Var;
            p21Var.b = 5000L;
            p21Var.setColor(pqb.v0(pqb.xj, g63Var));
            this.c0.addView(this.d0, que.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(30.0f), gl.M(8.0f));
            this.b0.setButton(this.c0);
            w21 f = w21.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = da6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        gl.r(da6Var);
        gl.e3(da6Var, 5000L);
        long j = this.S;
        yw7 yw7Var = ((a78) this).j0.J1;
        xw7 xw7Var = yw7Var.a;
        xw7Var.c(yw7Var);
        if (xw7Var.s) {
            xw7Var.s = false;
            xw7Var.a(1.0f, null);
        }
        ArrayList arrayList = xw7Var.e;
        while (arrayList.size() > 4) {
            ((j49) arrayList.remove(0)).x(true);
        }
        int[] iArr2 = xw7Var.f;
        j49 j49Var = new j49(iArr2[Utilities.c.nextInt(iArr2.length)], gl.M(70.0f), gl.M(70.0f));
        j49Var.M(xw7Var);
        j49Var.E(true);
        j49Var.F(0);
        j49Var.start();
        arrayList.add(j49Var);
        xw7Var.invalidate();
        gn gnVar = xw7Var.c;
        gnVar.a();
        gnVar.t("+".concat(sc6.E(j, ',')), true, true);
        vw7 vw7Var = xw7Var.d;
        gl.r(vw7Var);
        gl.e3(vw7Var, 1500L);
        yw7Var.getLocationInWindow(yw7Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - yw7Var.E;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = yw7Var.F;
        if (i < 0) {
            yw7Var.F = f2 + 0.5f;
        } else {
            yw7Var.F = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((yw7Var.getWidth() / 2.0f) + iArr[0], (yw7Var.getHeight() / 2.0f) + iArr[1], Utilities.i(yw7Var.F, 0.9f, 0.3f));
            yw7Var.F = 0.0f;
            yw7Var.E = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            da6 da6Var = this.W;
            gl.r(da6Var);
            gl.d3(da6Var);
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
        int i = ep7.H2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            ep7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            ep7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            da6 da6Var = this.W;
            if (inputGroupCall == null) {
                gl.r(da6Var);
                return z;
            }
            da6Var.run();
        }
        return z;
    }

    public final float r() {
        fu fuVar = this.c;
        return Math.max(Math.max(0.0f, this.L - fuVar.getTop()), getListViewContentTop()) + fuVar.getY();
    }

    public final void s() {
        pa6 pa6Var;
        ra6 ra6Var;
        la6 la6Var;
        qa6 qa6Var;
        HashMap hashMap = this.w;
        hashMap.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.U;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
        }
        Collections.sort(arrayList, new o03((byte) 26));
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
            hashMap.put(Long.valueOf(fg3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            fu fuVar = this.c;
            if (i6 >= fuVar.getChildCount()) {
                break;
            }
            View childAt = fuVar.getChildAt(i6);
            if ((childAt instanceof la6) && (qa6Var = (la6Var = (la6) childAt).L) != null) {
                int d = d(qa6Var.c);
                qa6 qa6Var2 = la6Var.L;
                if (d != qa6Var2.h) {
                    qa6Var2.h = d;
                    la6Var.set(qa6Var2);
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
            qa6 qa6Var3 = (qa6) arrayList3.get(i7);
            int d2 = d(qa6Var3.c);
            if (d2 != qa6Var3.h) {
                qa6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            frb frbVar = this.f;
            if (i8 >= frbVar.getChildCount()) {
                break;
            }
            View childAt2 = frbVar.getChildAt(i8);
            if ((childAt2 instanceof pa6) && (ra6Var = (pa6Var = (pa6) childAt2).f) != null) {
                int d3 = d(ra6Var.b);
                ra6 ra6Var2 = pa6Var.f;
                if (d3 != ra6Var2.e) {
                    ra6Var2.e = d3;
                    pa6Var.set(ra6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                ra6 ra6Var3 = (ra6) arrayList4.get(i);
                int d4 = d(ra6Var3.b);
                if (d4 != ra6Var3.e) {
                    ra6Var3.e = d4;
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

    public void setLivePlayer(ab6 ab6Var) {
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
        this.Q = ab6Var;
        if (z && ab6Var != null && (arrayList = ab6Var.L) != null && (arrayList2 = ab6Var.M) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(ab6Var.L);
            arrayList4.addAll(ab6Var.M);
            this.e.O(true);
            ConnectionsManager.getInstance(this.O).getCurrentTime();
            Collections.sort(arrayList4, new o03(this, (byte) 27));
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
        frb frbVar = this.f;
        fu fuVar = this.c;
        if (z) {
            ViewPropertyAnimator animate = fuVar.animate();
            if (this.K) {
                M3 = 0.0f;
            } else {
                M3 = gl.M(35.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M3);
            t43 t43Var = t43.h;
            translationY.setInterpolator(t43Var).setUpdateListener(new zh4(this, (byte) 21)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = frbVar.animate();
            if (this.K) {
                M4 = 0.0f;
            } else {
                M4 = gl.M(35.0f);
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(M4);
            if (!this.K) {
                f = 0.0f;
            }
            translationY2.alpha(f).setInterpolator(t43Var).setDuration(420L).start();
            return;
        }
        if (!isEmpty) {
            M = 0.0f;
        } else {
            M = gl.M(35.0f);
        }
        fuVar.setTranslationY(M);
        if (this.K) {
            M2 = 0.0f;
        } else {
            M2 = gl.M(35.0f);
        }
        frbVar.setTranslationY(M2);
        if (!this.K) {
            f = 0.0f;
        }
        frbVar.setAlpha(f);
        invalidate();
    }
}

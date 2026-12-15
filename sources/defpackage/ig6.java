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
public abstract class ig6 extends FrameLayout implements ov7 {
    public boolean E;
    public g86 F;
    public int G;
    public boolean H;
    public long I;
    public final lp3 J;
    public boolean K;
    public float L;
    public float M;
    public long N;
    public final int O;
    public TLRPC.InputGroupCall P;
    public qg6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final rf6 W;
    public final View a;
    public e41 a0;
    public final FrameLayout b;
    public y31 b0;
    public final cv c;
    public c41 c0;
    public final ob6 d;
    public x31 d0;
    public final zb e;
    public final rf6 e0;
    public final uyb f;
    public ValueAnimator f0;
    public boolean g0;
    public final ob6 h;
    public final rf6 h0;
    public final tjc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public ig6(Context context, qmb qmbVar, fmb fmbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        this.H = true;
        this.J = new lp3((byte) 8);
        int i = glc.t0;
        this.O = i;
        this.U = new ArrayList();
        final td8 td8Var = (td8) this;
        this.W = new rf6(td8Var, (byte) 1);
        this.e0 = new rf6(td8Var, (byte) 2);
        this.g0 = false;
        this.h0 = new rf6(td8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        cv cvVar = new cv((byte) 26, context, td8Var);
        this.c = cvVar;
        cvVar.setWillNotDraw(false);
        ob6 ob6Var = new ob6(1, true);
        this.d = ob6Var;
        cvVar.setLayoutManager(ob6Var);
        zb zbVar = new zb(td8Var, cvVar, context, i, new smc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                td8 td8Var2 = td8Var;
                ArrayList arrayList = (ArrayList) obj;
                tjc tjcVar = (tjc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = td8Var2.r;
                        qg6 qg6Var = td8Var2.Q;
                        if (qg6Var == null) {
                            m = 0;
                        } else {
                            m = qg6Var.m();
                        }
                        td8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            gg6 gg6Var = (gg6) arrayList2.get(i2);
                            if (gg6Var.b || !gg6Var.e || gg6Var.g >= m) {
                                int i3 = ag6.b;
                                iic M = iic.M(ag6.class);
                                M.H = gg6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = td8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = eg6.b;
                            iic M2 = iic.M(eg6.class);
                            M2.H = (hg6) arrayList3.get(i2);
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
        addView(cvVar, j3f.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        cvVar.setOnItemClickListener(new is(td8Var, fmbVar, qmbVar, (byte) 2));
        vf6 vf6Var = new vf6(td8Var);
        vf6Var.m = false;
        vf6Var.C = false;
        f73 f73Var = f73.h;
        vf6Var.o(f73Var);
        vf6Var.n(280L);
        vf6Var.D = (byte) 14;
        cvVar.setItemAnimator(vf6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232069);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(eyb.c0(1090519039, 1, -1));
        imageView.setOnClickListener(new rg5(td8Var, (byte) 22));
        uyb uybVar = new uyb(context, null, (byte) 8);
        this.f = uybVar;
        uybVar.setWillNotDraw(false);
        ob6 ob6Var2 = new ob6(0, false);
        this.h = ob6Var2;
        uybVar.setLayoutManager(ob6Var2);
        tjc tjcVar = new tjc(uybVar, context, i, 0, false, new smc() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                td8 td8Var2 = td8Var;
                ArrayList arrayList = (ArrayList) obj;
                tjc tjcVar2 = (tjc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = td8Var2.r;
                        qg6 qg6Var = td8Var2.Q;
                        if (qg6Var == null) {
                            m = 0;
                        } else {
                            m = qg6Var.m();
                        }
                        td8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            gg6 gg6Var = (gg6) arrayList2.get(i2);
                            if (gg6Var.b || !gg6Var.e || gg6Var.g >= m) {
                                int i3 = ag6.b;
                                iic M = iic.M(ag6.class);
                                M.H = gg6Var;
                                arrayList.add(M);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = td8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = eg6.b;
                            iic M2 = iic.M(eg6.class);
                            M2.H = (hg6) arrayList3.get(i2);
                            arrayList.add(M2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = tjcVar;
        uybVar.setAdapter(tjcVar);
        tjcVar.r = false;
        uybVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        uybVar.setClipToPadding(false);
        addView(uybVar, j3f.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        uybVar.setOnItemClickListener(new qf6(td8Var));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73Var);
        ve3Var.n(350L);
        uybVar.setItemAnimator(ve3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        qg6 qg6Var = this.Q;
        if (qg6Var != null && qg6Var.o()) {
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
            return glc.h(this.O).e();
        }
        return si3.n(defaultSendAs);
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
        return bm.V2(ii6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return ii6.M0(2131744585, null);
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
        p38 p38Var = ((td8) this).j0.A1;
        o38 o38Var = p38Var.a;
        o38Var.c(p38Var);
        o38Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        gg6 gg6Var;
        ArrayList arrayList2;
        boolean z;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((gg6) arrayList.get(i2)).a == i) {
                    gg6Var = (gg6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                gg6Var = null;
                break;
            }
        }
        if (gg6Var != null) {
            if (gg6Var.a < 0 && gg6Var.e) {
                long j = gg6Var.g;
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
                } else if (((hg6) arrayList2.get(i3)).f.contains(gg6Var)) {
                    ((hg6) arrayList2.get(i3)).f.remove(gg6Var);
                    if (((hg6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((hg6) arrayList2.get(i3)).c();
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
                Collections.sort(arrayList2, new uf6(this, (byte) 0));
                this.n.O(true);
                s();
                t(true);
            }
        }
    }

    public final bg6 c(int i) {
        bg6 bg6Var;
        gg6 gg6Var;
        int i2 = 0;
        while (true) {
            cv cvVar = this.c;
            if (i2 < cvVar.getChildCount()) {
                View childAt = cvVar.getChildAt(i2);
                if ((childAt instanceof bg6) && (gg6Var = (bg6Var = (bg6) childAt).L) != null && gg6Var.a == i) {
                    return bg6Var;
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
        if (i == sv7.I2) {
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
                    long n = si3.n(groupCallMessage.from_id);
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
            lp3 lp3Var = this.J;
            lp3Var.q(canvas, rectF, 1, 1.0f);
            rectF.set(0.0f, (cvVar.getY() + cvVar.getHeight()) - bm.M(12.0f), getWidth(), cvVar.getHeight() + cvVar.getBottom());
            lp3Var.q(canvas, rectF, 3, 1.0f);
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
                if (j == glc.h(i2).e()) {
                    return true;
                }
                return false;
            }
            qg6 qg6Var = this.Q;
            if (qg6Var != null && (inputGroupCall = this.P) != null && inputGroupCall.id == qg6Var.j() && (groupCall = this.Q.s) != null && groupCall.creator) {
                return true;
            }
            return bf2.w(14, mj7.s1(i2).M0(Long.valueOf(-this.N)));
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
        qg6 qg6Var = this.Q;
        if (qg6Var != null) {
            j = qg6Var.m();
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
        qg6 qg6Var = this.Q;
        if (qg6Var == null) {
            m = 0;
        } else {
            m = qg6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                gg6 gg6Var = (gg6) arrayList.get(i);
                int i3 = gg6Var.a;
                if (i3 >= 0 && i3 > this.G && (gg6Var.b || !gg6Var.e || gg6Var.g >= m)) {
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
        long e = glc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = si3.n(defaultSendAs);
        }
        r83 r83Var = new r83((byte) 1);
        int i2 = this.O;
        bab babVar = new bab(getContext(), i2, this.N, null, null, arrayList, !z, true, e, r83Var);
        td8 td8Var = (td8) this;
        babVar.F1 = td8Var;
        babVar.H1 = new qf6(td8Var);
        babVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        hg6 hg6Var;
        boolean z3;
        hg6 hg6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((gg6) arrayList.get(i4)).a != i2) {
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
                int b = om5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((hg6) arrayList2.get(i7)).b == j) {
                                hg6Var = (hg6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            hg6Var = null;
                            break;
                        }
                    }
                    if (hg6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        hg6Var2 = obj2;
                    } else {
                        hg6Var.f.add(obj);
                        this.f.m1();
                        z3 = false;
                        hg6Var2 = hg6Var;
                    }
                    hg6Var2.c();
                    t(true);
                    l();
                    Collections.sort(arrayList2, new uf6(this, (byte) 0));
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
                        if (obj.a < ((gg6) arrayList.get(size)).a) {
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
                td8 td8Var = (td8) this;
                op2 op2Var = td8Var.j0.y1;
                if (op2Var != null) {
                    op2Var.setCount(td8Var.getUnreadMessagesCount());
                }
                if (!z2 && i2 > 0 && obj.g > j3) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < this.U.size()) {
                            if (si3.n(((TL_phone.groupCallDonor) this.U.get(i9)).peer_id) == obj.c) {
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
                        if (glc.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = mj7.s1(i5).y1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((hg6) arrayList2.get(i10)).b == obj.c) {
                                ((hg6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((hg6) arrayList2.get(i10)).d;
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
                    rf6 rf6Var = this.h0;
                    bm.r(rf6Var);
                    bm.g3(rf6Var, 100L);
                }
                qg6 qg6Var = this.Q;
                if (qg6Var != null) {
                    qg6Var.L = arrayList;
                    qg6Var.M = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        g86 g86Var = this.F;
        if (g86Var != null) {
            bm.r(g86Var);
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
            hg6 hg6Var = (hg6) obj;
            ArrayList arrayList2 = hg6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                gg6 gg6Var = (gg6) obj2;
                long j2 = gg6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, om5.b(hg6Var.a, (int) j2, 0) + gg6Var.d);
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
        g86 g86Var2 = new g86(this, (byte) 5);
        this.F = g86Var2;
        bm.g3(g86Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = glc.h(i2).i();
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
        sendgroupcallmessage.send_as = mj7.s1(i2).j1(j);
        ConnectionsManager.getInstance(glc.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                ig6 ig6Var = ig6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = mj7.z0(updates, TL_update.TL_updateMessageID.class);
                    int size = z0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = z0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = ig6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    gg6 gg6Var = (gg6) obj2;
                                    if (gg6Var.a == i5) {
                                        gg6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    mj7.s1(ig6Var.O).Z3(updates, false);
                } else if (tL_error != null) {
                    bm.f3(new le2(ig6Var, i5, tL_error, j2, j, tL_textWithEntities));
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
                groupcalldonor2.peer_id = mj7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(glc.t0).getCurrentTime();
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
        rf6 rf6Var = this.e0;
        if (e41Var == null || !e41Var.m) {
            s83 s83Var = new s83();
            y31 y31Var = new y31(getContext(), s83Var);
            this.b0 = y31Var;
            y31Var.a.f(2131624224, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            c41 c41Var = new c41(s83Var, getContext(), true, false);
            this.c0 = c41Var;
            c41Var.e(ii6.M0(2131744583, null));
            this.c0.b = new rf6((td8) this, (byte) 0);
            x31 x31Var = new x31(getContext(), s83Var);
            this.d0 = x31Var;
            x31Var.b = 5000L;
            x31Var.setColor(eyb.u0(eyb.pj, s83Var));
            this.c0.addView(this.d0, j3f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
            this.b0.setButton(this.c0);
            e41 f = e41.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = rf6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        bm.r(rf6Var);
        bm.g3(rf6Var, 5000L);
        long j = this.S;
        p38 p38Var = ((td8) this).j0.A1;
        o38 o38Var = p38Var.a;
        o38Var.c(p38Var);
        if (o38Var.s) {
            o38Var.s = false;
            o38Var.a(1.0f, null);
        }
        ArrayList arrayList = o38Var.e;
        while (arrayList.size() > 4) {
            ((eb9) arrayList.remove(0)).y(true);
        }
        int[] iArr2 = o38Var.f;
        eb9 eb9Var = new eb9(iArr2[Utilities.c.nextInt(iArr2.length)], bm.M(70.0f), bm.M(70.0f));
        eb9Var.N(o38Var);
        eb9Var.F(true);
        eb9Var.G(0);
        eb9Var.start();
        arrayList.add(eb9Var);
        o38Var.invalidate();
        io ioVar = o38Var.c;
        ioVar.a();
        ioVar.t("+".concat(ii6.E(j, ',')), true, true);
        m38 m38Var = o38Var.d;
        bm.r(m38Var);
        bm.g3(m38Var, 1500L);
        p38Var.getLocationInWindow(p38Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - p38Var.E;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = p38Var.F;
        if (i < 0) {
            p38Var.F = f2 + 0.5f;
        } else {
            p38Var.F = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((p38Var.getWidth() / 2.0f) + iArr[0], (p38Var.getHeight() / 2.0f) + iArr[1], Utilities.i(p38Var.F, 0.9f, 0.3f));
            p38Var.F = 0.0f;
            p38Var.E = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            rf6 rf6Var = this.W;
            bm.r(rf6Var);
            bm.f3(rf6Var);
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
        int i = sv7.I2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            sv7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            sv7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            rf6 rf6Var = this.W;
            if (inputGroupCall == null) {
                bm.r(rf6Var);
                return z;
            }
            rf6Var.run();
        }
        return z;
    }

    public final float r() {
        cv cvVar = this.c;
        return Math.max(Math.max(0.0f, this.L - cvVar.getTop()), getListViewContentTop()) + cvVar.getY();
    }

    public final void s() {
        fg6 fg6Var;
        hg6 hg6Var;
        bg6 bg6Var;
        gg6 gg6Var;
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
            hashMap.put(Long.valueOf(si3.n(groupcalldonor.peer_id)), Integer.valueOf(i3));
        }
        int i6 = 0;
        while (true) {
            cv cvVar = this.c;
            if (i6 >= cvVar.getChildCount()) {
                break;
            }
            View childAt = cvVar.getChildAt(i6);
            if ((childAt instanceof bg6) && (gg6Var = (bg6Var = (bg6) childAt).L) != null) {
                int d = d(gg6Var.c);
                gg6 gg6Var2 = bg6Var.L;
                if (d != gg6Var2.h) {
                    gg6Var2.h = d;
                    bg6Var.set(gg6Var2);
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
            gg6 gg6Var3 = (gg6) arrayList3.get(i7);
            int d2 = d(gg6Var3.c);
            if (d2 != gg6Var3.h) {
                gg6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            uyb uybVar = this.f;
            if (i8 >= uybVar.getChildCount()) {
                break;
            }
            View childAt2 = uybVar.getChildAt(i8);
            if ((childAt2 instanceof fg6) && (hg6Var = (fg6Var = (fg6) childAt2).f) != null) {
                int d3 = d(hg6Var.b);
                hg6 hg6Var2 = fg6Var.f;
                if (d3 != hg6Var2.e) {
                    hg6Var2.e = d3;
                    fg6Var.set(hg6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                hg6 hg6Var3 = (hg6) arrayList4.get(i);
                int d4 = d(hg6Var3.b);
                if (d4 != hg6Var3.e) {
                    hg6Var3.e = d4;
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

    public void setLivePlayer(qg6 qg6Var) {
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
        this.Q = qg6Var;
        if (z && qg6Var != null && (arrayList = qg6Var.L) != null && (arrayList2 = qg6Var.M) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(qg6Var.L);
            arrayList4.addAll(qg6Var.M);
            this.e.O(true);
            ConnectionsManager.getInstance(this.O).getCurrentTime();
            Collections.sort(arrayList4, new uf6(this, (byte) 0));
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
        uyb uybVar = this.f;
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
            translationY.setInterpolator(f73Var).setUpdateListener(new tf6(this, (byte) 0)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = uybVar.animate();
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
        uybVar.setTranslationY(M2);
        if (!this.K) {
            f = 0.0f;
        }
        uybVar.setAlpha(f);
        invalidate();
    }
}

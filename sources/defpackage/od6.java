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
public abstract class od6 extends FrameLayout implements zr7 {
    public boolean E;
    public pc6 F;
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
    public wd6 Q;
    public long R;
    public long S;
    public boolean T;
    public ArrayList U;
    public boolean V;
    public final yc6 W;
    public final View a;
    public t31 a0;
    public final FrameLayout b;
    public n31 b0;
    public final ru c;
    public r31 c0;
    public final u86 d;
    public m31 d0;
    public final wb e;
    public final yc6 e0;
    public final mub f;
    public ValueAnimator f0;
    public boolean g0;
    public final u86 h;
    public final yc6 h0;
    public final kfc n;
    public final ArrayList r;
    public final ArrayList s;
    public final HashMap w;
    public long x;
    public int y;

    public od6(Context context, gib gibVar, vhb vhbVar, View view, FrameLayout frameLayout) {
        super(context);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = new HashMap();
        this.G = -1;
        this.H = true;
        this.J = new no3((byte) 8);
        int i = xgc.t0;
        this.O = i;
        this.U = new ArrayList();
        final aa8 aa8Var = (aa8) this;
        this.W = new yc6(aa8Var, (byte) 1);
        this.e0 = new yc6(aa8Var, (byte) 2);
        this.g0 = false;
        this.h0 = new yc6(aa8Var, (byte) 3);
        this.a = view;
        this.b = frameLayout;
        view.setAlpha(0.5f);
        ru ruVar = new ru((byte) 24, context, aa8Var);
        this.c = ruVar;
        ruVar.setWillNotDraw(false);
        u86 u86Var = new u86(1, true);
        this.d = u86Var;
        ruVar.setLayoutManager(u86Var);
        wb wbVar = new wb(aa8Var, ruVar, context, i, new iic() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                aa8 aa8Var2 = aa8Var;
                ArrayList arrayList = (ArrayList) obj;
                kfc kfcVar = (kfc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = aa8Var2.r;
                        wd6 wd6Var = aa8Var2.Q;
                        if (wd6Var == null) {
                            m = 0;
                        } else {
                            m = wd6Var.m();
                        }
                        aa8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            md6 md6Var = (md6) arrayList2.get(i2);
                            if (md6Var.b || !md6Var.e || md6Var.g >= m) {
                                int i3 = gd6.b;
                                bec L = bec.L(gd6.class);
                                L.H = md6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = aa8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = kd6.b;
                            bec L2 = bec.L(kd6.class);
                            L2.H = (nd6) arrayList3.get(i2);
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
        addView(ruVar, sye.d(-1, -1.0f, 87, 0.0f, 0.0f, 0.0f, 34.0f));
        ruVar.setOnItemClickListener(new ur(aa8Var, vhbVar, gibVar, (byte) 2));
        ad6 ad6Var = new ad6(aa8Var);
        ad6Var.m = false;
        ad6Var.C = false;
        j63 j63Var = j63.h;
        ad6Var.o(j63Var);
        ad6Var.n(280L);
        ad6Var.D = (byte) 14;
        ruVar.setItemAnimator(ad6Var);
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232067);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setRotation(90.0f);
        imageView.setBackground(wtb.f0(1090519039, 1, -1));
        imageView.setOnClickListener(new me5(aa8Var, (byte) 19));
        mub mubVar = new mub(context, null, (byte) 8);
        this.f = mubVar;
        mubVar.setWillNotDraw(false);
        u86 u86Var2 = new u86(0, false);
        this.h = u86Var2;
        mubVar.setLayoutManager(u86Var2);
        kfc kfcVar = new kfc(mubVar, context, i, 0, false, new iic() {
            @Override
            public final void a(Object obj, Object obj2) {
                long m;
                byte b = r2;
                int i2 = 0;
                aa8 aa8Var2 = aa8Var;
                ArrayList arrayList = (ArrayList) obj;
                kfc kfcVar2 = (kfc) obj2;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = aa8Var2.r;
                        wd6 wd6Var = aa8Var2.Q;
                        if (wd6Var == null) {
                            m = 0;
                        } else {
                            m = wd6Var.m();
                        }
                        aa8Var2.I = m;
                        while (i2 < arrayList2.size()) {
                            md6 md6Var = (md6) arrayList2.get(i2);
                            if (md6Var.b || !md6Var.e || md6Var.g >= m) {
                                int i3 = gd6.b;
                                bec L = bec.L(gd6.class);
                                L.H = md6Var;
                                arrayList.add(L);
                            }
                            i2++;
                        }
                        return;
                    default:
                        ArrayList arrayList3 = aa8Var2.s;
                        while (i2 < arrayList3.size()) {
                            int i4 = kd6.b;
                            bec L2 = bec.L(kd6.class);
                            L2.H = (nd6) arrayList3.get(i2);
                            arrayList.add(L2);
                            i2++;
                        }
                        return;
                }
            }
        }, null);
        this.n = kfcVar;
        mubVar.setAdapter(kfcVar);
        kfcVar.r = false;
        mubVar.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        mubVar.setClipToPadding(false);
        addView(mubVar, sye.d(-1, 26.0f, 87, 0.0f, 0.0f, 0.0f, 9.66f));
        mubVar.setOnItemClickListener(new xc6(aa8Var));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63Var);
        yd3Var.n(350L);
        mubVar.setItemAnimator(yd3Var);
        t(false);
    }

    private long getDefaultPeerId() {
        boolean z;
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        wd6 wd6Var = this.Q;
        if (wd6Var != null && wd6Var.o()) {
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
            return xgc.h(this.O).e();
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
        return ol.T2(of6.H(',', "PaidMessageSentSubtitle", Math.max(0, (int) this.S)));
    }

    private String getStarsToastTitle() {
        return of6.M0(2131744668, null);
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
        zz7 zz7Var = ((aa8) this).j0.T1;
        yz7 yz7Var = zz7Var.a;
        yz7Var.c(zz7Var);
        yz7Var.b();
        i();
    }

    public final void b(int i) {
        ArrayList arrayList;
        md6 md6Var;
        ArrayList arrayList2;
        boolean z = false;
        int i2 = 0;
        while (true) {
            arrayList = this.r;
            if (i2 < arrayList.size()) {
                if (((md6) arrayList.get(i2)).a == i) {
                    md6Var = (md6) arrayList.get(i2);
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                md6Var = null;
                break;
            }
        }
        if (md6Var != null) {
            if (md6Var.a < 0 && md6Var.e) {
                long j = md6Var.g;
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
                } else if (((nd6) arrayList2.get(i3)).f.contains(md6Var)) {
                    ((nd6) arrayList2.get(i3)).f.remove(md6Var);
                    if (((nd6) arrayList2.get(i3)).f.isEmpty()) {
                        arrayList2.remove(i3);
                        z = true;
                    } else {
                        ((nd6) arrayList2.get(i3)).c();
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

    public final hd6 c(int i) {
        hd6 hd6Var;
        md6 md6Var;
        int i2 = 0;
        while (true) {
            ru ruVar = this.c;
            if (i2 < ruVar.getChildCount()) {
                View childAt = ruVar.getChildAt(i2);
                if ((childAt instanceof hd6) && (md6Var = (hd6Var = (hd6) childAt).L) != null && md6Var.a == i) {
                    return hd6Var;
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
        if (i == ds7.G2) {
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
                if (j == xgc.h(i2).e()) {
                    return true;
                }
                return false;
            }
            wd6 wd6Var = this.Q;
            if (wd6Var != null && (inputGroupCall = this.P) != null && inputGroupCall.id == wd6Var.j() && (groupCall = this.Q.s) != null && groupCall.creator) {
                return true;
            }
            return ne2.w(14, yg7.s1(i2).M0(Long.valueOf(-this.N)));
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
        wd6 wd6Var = this.Q;
        if (wd6Var != null) {
            j = wd6Var.m();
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
        wd6 wd6Var = this.Q;
        if (wd6Var == null) {
            m = 0;
        } else {
            m = wd6Var.m();
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i < arrayList.size()) {
                md6 md6Var = (md6) arrayList.get(i);
                int i3 = md6Var.a;
                if (i3 >= 0 && i3 > this.G && (md6Var.b || !md6Var.e || md6Var.g >= m)) {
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
        long e = xgc.h(this.O).e();
        TLRPC.Peer defaultSendAs = getDefaultSendAs();
        if (defaultSendAs != null) {
            e = uh3.n(defaultSendAs);
        }
        v73 v73Var = new v73((byte) 1);
        int i2 = this.O;
        v5b v5bVar = new v5b(getContext(), i2, this.N, null, null, arrayList, !z, true, e, v73Var);
        aa8 aa8Var = (aa8) this;
        v5bVar.F1 = aa8Var;
        v5bVar.H1 = new xc6(aa8Var);
        v5bVar.show();
    }

    public final void k(int i, int i2, boolean z, long j, TLRPC.TL_textWithEntities tL_textWithEntities, long j2, boolean z2) {
        long j3;
        int i3;
        TL_phone.groupCallDonor groupcalldonor;
        nd6 nd6Var;
        boolean z3;
        nd6 nd6Var2;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.r;
            if (i4 < arrayList.size()) {
                if (((md6) arrayList.get(i4)).a != i2) {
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
                int b = xj5.b(i5, (int) obj.g, 0);
                long j4 = 0;
                int i6 = (obj.g > 0L ? 1 : (obj.g == 0L ? 0 : -1));
                ArrayList arrayList2 = this.s;
                boolean z4 = true;
                if (i6 > 0 && b > 0 && currentTime - obj.d <= b) {
                    int i7 = 0;
                    while (true) {
                        if (i7 < arrayList2.size()) {
                            j3 = j4;
                            if (((nd6) arrayList2.get(i7)).b == j) {
                                nd6Var = (nd6) arrayList2.get(i7);
                                break;
                            } else {
                                i7++;
                                j4 = j3;
                            }
                        } else {
                            j3 = j4;
                            nd6Var = null;
                            break;
                        }
                    }
                    if (nd6Var == null) {
                        ?? obj2 = new Object();
                        ArrayList arrayList3 = new ArrayList();
                        obj2.f = arrayList3;
                        obj2.a = i5;
                        obj2.b = j;
                        arrayList3.add(obj);
                        arrayList2.add(0, obj2);
                        z3 = true;
                        nd6Var2 = obj2;
                    } else {
                        nd6Var.f.add(obj);
                        this.f.m1();
                        z3 = false;
                        nd6Var2 = nd6Var;
                    }
                    nd6Var2.c();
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
                        if (obj.a < ((md6) arrayList.get(size)).a) {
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
                aa8 aa8Var = (aa8) this;
                so2 so2Var = aa8Var.j0.R1;
                if (so2Var != null) {
                    so2Var.setCount(aa8Var.getUnreadMessagesCount());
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
                        if (xgc.h(i5).e() != obj.c) {
                            z4 = false;
                        }
                        groupcalldonor.my = z4;
                        groupcalldonor.peer_id = yg7.s1(i5).y1(obj.c);
                        groupcalldonor.stars = j3;
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            if (((nd6) arrayList2.get(i10)).b == obj.c) {
                                ((nd6) arrayList2.get(i10)).b();
                                groupcalldonor.stars += ((nd6) arrayList2.get(i10)).d;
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
                    yc6 yc6Var = this.h0;
                    ol.r(yc6Var);
                    ol.e3(yc6Var, 100L);
                }
                wd6 wd6Var = this.Q;
                if (wd6Var != null) {
                    wd6Var.L = arrayList;
                    wd6Var.M = arrayList2;
                    return;
                }
                return;
            }
        }
    }

    public final void l() {
        int i;
        int i2;
        pc6 pc6Var = this.F;
        if (pc6Var != null) {
            ol.r(pc6Var);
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
            nd6 nd6Var = (nd6) obj;
            ArrayList arrayList2 = nd6Var.f;
            int size2 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList2.get(i5);
                i5++;
                md6 md6Var = (md6) obj2;
                long j2 = md6Var.g;
                if (j2 > 0) {
                    i2 = currentTime;
                    i4 = Math.max(i4, xj5.b(nd6Var.a, (int) j2, 0) + md6Var.d);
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
        pc6 pc6Var2 = new pc6(this, (byte) 2);
        this.F = pc6Var2;
        ol.e3(pc6Var2, j);
    }

    public final int m(final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final long j2) {
        int i;
        boolean z;
        TL_phone.groupCallDonor groupcalldonor;
        int i2 = this.O;
        final int i3 = xgc.h(i2).i();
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
        sendgroupcallmessage.send_as = yg7.s1(i2).j1(j);
        ConnectionsManager.getInstance(xgc.t0).sendRequest(sendgroupcallmessage, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                boolean z2 = tLObject instanceof TLRPC.Updates;
                od6 od6Var = od6.this;
                int i5 = i3;
                if (z2) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList z0 = yg7.z0(updates, TL_update.TL_updateMessageID.class);
                    int size = z0.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = z0.get(i6);
                        i6++;
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) obj;
                        if (sendgroupcallmessage.random_id == tL_updateMessageID.random_id) {
                            int i7 = tL_updateMessageID.id;
                            ArrayList arrayList = od6Var.r;
                            int size2 = arrayList.size();
                            int i8 = 0;
                            while (true) {
                                if (i8 < size2) {
                                    Object obj2 = arrayList.get(i8);
                                    i8++;
                                    md6 md6Var = (md6) obj2;
                                    if (md6Var.a == i5) {
                                        md6Var.a = i7;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    yg7.s1(od6Var.O).X3(updates, false);
                } else if (tL_error != null) {
                    ol.d3(new xd2(od6Var, i5, tL_error, j2, j, tL_textWithEntities));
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
                groupcalldonor2.peer_id = yg7.s1(i2).y1(j);
                groupcalldonor2.stars = j2;
                this.U.add(groupcalldonor2);
            }
        }
        int currentTime = ConnectionsManager.getInstance(xgc.t0).getCurrentTime();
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
        yc6 yc6Var = this.e0;
        if (t31Var == null || !t31Var.m) {
            w73 w73Var = new w73();
            n31 n31Var = new n31(getContext(), w73Var);
            this.b0 = n31Var;
            n31Var.a.f(2131624223, 32, 32, null);
            this.b0.b.setText(getStarsToastTitle());
            r31 r31Var = new r31(w73Var, getContext(), true, false);
            this.c0 = r31Var;
            r31Var.e(of6.M0(2131744666, null));
            this.c0.b = new yc6((aa8) this, (byte) 0);
            m31 m31Var = new m31(getContext(), w73Var);
            this.d0 = m31Var;
            m31Var.b = 5000L;
            m31Var.setColor(wtb.v0(wtb.xj, w73Var));
            this.c0.addView(this.d0, sye.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
            this.c0.e.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(30.0f), ol.M(8.0f));
            this.b0.setButton(this.c0);
            t31 f = t31.f(this.b, this.b0, -1);
            this.a0 = f;
            f.s = false;
            f.k(true);
            this.a0.w = yc6Var;
        }
        this.S++;
        g(getDefaultPeerId());
        h(getTotalMyStars(), (int) this.S, getDefaultPeerId());
        this.b0.b.setText(getStarsToastTitle());
        this.b0.c.setText(getStarsToastSubtitle());
        this.d0.b = 5000L;
        ol.r(yc6Var);
        ol.e3(yc6Var, 5000L);
        long j = this.S;
        zz7 zz7Var = ((aa8) this).j0.T1;
        yz7 yz7Var = zz7Var.a;
        yz7Var.c(zz7Var);
        if (yz7Var.s) {
            yz7Var.s = false;
            yz7Var.a(1.0f, null);
        }
        ArrayList arrayList = yz7Var.e;
        while (arrayList.size() > 4) {
            ((k79) arrayList.remove(0)).y(true);
        }
        int[] iArr2 = yz7Var.f;
        k79 k79Var = new k79(iArr2[Utilities.c.nextInt(iArr2.length)], ol.M(70.0f), ol.M(70.0f));
        k79Var.N(yz7Var);
        k79Var.F(true);
        k79Var.G(0);
        k79Var.start();
        arrayList.add(k79Var);
        yz7Var.invalidate();
        tn tnVar = yz7Var.c;
        tnVar.a();
        tnVar.t("+".concat(of6.E(j, ',')), true, true);
        wz7 wz7Var = yz7Var.d;
        ol.r(wz7Var);
        ol.e3(wz7Var, 1500L);
        zz7Var.getLocationInWindow(zz7Var.G);
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - zz7Var.E;
        int i = (j2 > 100L ? 1 : (j2 == 100L ? 0 : -1));
        float f2 = zz7Var.F;
        if (i < 0) {
            zz7Var.F = f2 + 0.5f;
        } else {
            zz7Var.F = Utilities.i(1.0f - (((float) (j2 - 100)) / 200.0f), 1.0f, 0.0f) * f2;
            LaunchActivity.a0((zz7Var.getWidth() / 2.0f) + iArr[0], (zz7Var.getHeight() / 2.0f) + iArr[1], Utilities.i(zz7Var.F, 0.9f, 0.3f));
            zz7Var.F = 0.0f;
            zz7Var.E = currentTimeMillis;
        }
        i();
    }

    @Override
    public final void onAttachedToWindow() {
        setAllowTouches(true);
        super.onAttachedToWindow();
        if (this.P != null) {
            yc6 yc6Var = this.W;
            ol.r(yc6Var);
            ol.d3(yc6Var);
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
        int i = ds7.G2;
        int i2 = this.O;
        if (inputGroupCall3 != null) {
            ds7.f(i2).n(this, i);
        }
        this.N = j;
        this.P = inputGroupCall;
        if (inputGroupCall != null) {
            ds7.f(i2).b(this, i);
        }
        if (z) {
            this.e0.run();
            yc6 yc6Var = this.W;
            if (inputGroupCall == null) {
                ol.r(yc6Var);
                return z;
            }
            yc6Var.run();
        }
        return z;
    }

    public final float r() {
        ru ruVar = this.c;
        return Math.max(Math.max(0.0f, this.L - ruVar.getTop()), getListViewContentTop()) + ruVar.getY();
    }

    public final void s() {
        ld6 ld6Var;
        nd6 nd6Var;
        hd6 hd6Var;
        md6 md6Var;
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
            if ((childAt instanceof hd6) && (md6Var = (hd6Var = (hd6) childAt).L) != null) {
                int d = d(md6Var.c);
                md6 md6Var2 = hd6Var.L;
                if (d != md6Var2.h) {
                    md6Var2.h = d;
                    hd6Var.set(md6Var2);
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
            md6 md6Var3 = (md6) arrayList3.get(i7);
            int d2 = d(md6Var3.c);
            if (d2 != md6Var3.h) {
                md6Var3.h = d2;
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            mub mubVar = this.f;
            if (i8 >= mubVar.getChildCount()) {
                break;
            }
            View childAt2 = mubVar.getChildAt(i8);
            if ((childAt2 instanceof ld6) && (nd6Var = (ld6Var = (ld6) childAt2).f) != null) {
                int d3 = d(nd6Var.b);
                nd6 nd6Var2 = ld6Var.f;
                if (d3 != nd6Var2.e) {
                    nd6Var2.e = d3;
                    ld6Var.set(nd6Var2);
                }
            }
            i8++;
        }
        while (true) {
            ArrayList arrayList4 = this.s;
            if (i < arrayList4.size()) {
                nd6 nd6Var3 = (nd6) arrayList4.get(i);
                int d4 = d(nd6Var3.b);
                if (d4 != nd6Var3.e) {
                    nd6Var3.e = d4;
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

    public void setLivePlayer(wd6 wd6Var) {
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
        this.Q = wd6Var;
        if (z && wd6Var != null && (arrayList = wd6Var.L) != null && (arrayList2 = wd6Var.M) != null && arrayList != (arrayList3 = this.r) && arrayList2 != (arrayList4 = this.s) && arrayList3.isEmpty() && arrayList4.isEmpty()) {
            arrayList3.addAll(wd6Var.L);
            arrayList4.addAll(wd6Var.M);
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
        mub mubVar = this.f;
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
            translationY.setInterpolator(j63Var).setUpdateListener(new xh4(this, (byte) 24)).setDuration(420L).start();
            ViewPropertyAnimator animate2 = mubVar.animate();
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
        mubVar.setTranslationY(M2);
        if (!this.K) {
            f = 0.0f;
        }
        mubVar.setAlpha(f);
        invalidate();
    }
}

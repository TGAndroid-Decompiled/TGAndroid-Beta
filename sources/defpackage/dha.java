package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
public abstract class dha extends o8 {
    public ArrayList A;
    public boolean B;
    public aha C;
    public wy9 D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public xga p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public v86 u;
    public View v;
    public gg9 w;
    public qb6 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        aha ahaVar = this.C;
        if (ahaVar != null && ahaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new c98(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 18));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, gw1 gw1Var, cf cfVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.z) {
            if (tL_sendAsPeer.premium_required && !ilc.h(ilc.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new aha(this, context);
                }
                wy9 wy9Var = this.D;
                if (wy9Var != null) {
                    bm.r(wy9Var);
                }
                if (this.C.getParent() == null) {
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.height = -1;
                    layoutParams.width = -1;
                    layoutParams.format = -3;
                    layoutParams.type = 99;
                    layoutParams.flags |= Integer.MIN_VALUE;
                    if (Build.VERSION.SDK_INT >= 28) {
                        layoutParams.layoutInDisplayCutoutMode = 1;
                    }
                    bm.v3(windowManager, this.C, layoutParams);
                    windowManager.addView(this.C, layoutParams);
                }
                if (gw1Var != null) {
                    aha ahaVar = this.C;
                    ew1 ew1Var = gw1Var.Ga;
                    wy9 wy9Var2 = new wy9(this, gw1Var, (byte) 22);
                    ?? q31Var = new q31(context, ew1Var);
                    Drawable drawable = context.getDrawable(2131232320);
                    mf0 mf0Var = q31Var.a;
                    mf0Var.setImageDrawable(drawable);
                    int themedColor = q31Var.getThemedColor(gyb.qj);
                    q31Var.c = themedColor;
                    mf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    q31Var.b.setText(bm.V2(ki6.M0(2131745289, null)));
                    c41 c41Var = new c41(ew1Var, context, true);
                    c41Var.e(ki6.M0(2131745288, null));
                    c41Var.b = wy9Var2;
                    q31Var.setButton(c41Var);
                    e41 f = e41.f(ahaVar, q31Var, 1500);
                    f.e.addCallback(new bha(this, f));
                    f.j();
                }
                wy9 wy9Var3 = new wy9(this, windowManager, (byte) 23);
                this.D = wy9Var3;
                bm.g3(wy9Var3, 2500L);
                return;
            }
            this.z = true;
            gg9 gg9Var = this.w;
            cha chaVar = (cha) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) cfVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) cfVar.c;
            oj7 oj7Var = (oj7) cfVar.d;
            int i2 = ChatActivityEnterView.U7;
            if (chatActivityEnterView.r0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.F2(true);
            e02 e02Var = chatActivityEnterView.O3;
            if (e02Var == null || !e02Var.s0(si3.n(peer))) {
                long j = chatActivityEnterView.F3;
                long n = si3.n(peer);
                TLRPC.ChatFull N0 = oj7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = oj7Var.y1(n);
                    oj7Var.getMessagesStorage().S1(N0, false);
                    oj7Var.getNotificationCenter().k(uv7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = oj7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = oj7Var.j1(n);
                oj7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new wd7(oj7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            pva pvaVar = chaVar.a;
            boolean isSelected = pvaVar.isSelected();
            pvaVar.getLocationInWindow(iArr);
            pvaVar.a(true, true);
            pva pvaVar2 = new pva(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = oj7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    pvaVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = oj7Var.X1(Long.valueOf(j4))) != null) {
                    pvaVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < gg9Var.getChildCount(); i3++) {
                View childAt = gg9Var.getChildAt(i3);
                if ((childAt instanceof cha) && childAt != chaVar) {
                    ((cha) childAt).a.a(false, true);
                }
            }
            kp1 kp1Var = new kp1(chatActivityEnterView, pvaVar2, iArr, chaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            bm.g3(kp1Var, j3);
        }
    }

    public final void l(pza... pzaVarArr) {
        xga xgaVar = this.p;
        v86 v86Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((pza) obj).d();
        }
        arrayList.clear();
        v86Var.setPivotX(bm.M(8.0f));
        v86Var.setPivotY(v86Var.getMeasuredHeight() - bm.M(8.0f));
        xgaVar.setPivotX(0.0f);
        xgaVar.setPivotY(0.0f);
        v86Var.setScaleX(1.0f);
        v86Var.setScaleY(1.0f);
        xgaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        pza pzaVar = new pza(v86Var, pza.q);
        pzaVar.m = ds1.n(0.25f, 750.0f, 1.0f);
        pzaVar.b(new rv3(this) {
            public final dha b;

            {
                this.b = this;
            }

            @Override
            public final void a(pza pzaVar2, float f, float f2) {
                byte b = r2;
                dha dhaVar = this.b;
                switch (b) {
                    case 0:
                        dhaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        dhaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        pza pzaVar2 = new pza(v86Var, pza.r);
        pzaVar2.m = ds1.n(0.25f, 750.0f, 1.0f);
        boolean z = true;
        pzaVar2.b(new rv3(this) {
            public final dha b;

            {
                this.b = this;
            }

            @Override
            public final void a(pza pzaVar22, float f, float f2) {
                byte b = r2;
                dha dhaVar = this.b;
                switch (b) {
                    case 0:
                        dhaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        dhaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        pv3 pv3Var = pza.v;
        pza pzaVar3 = new pza(v86Var, pv3Var);
        pzaVar3.m = ds1.n(0.0f, 750.0f, 1.0f);
        pza pzaVar4 = new pza(xgaVar, pv3Var);
        pzaVar4.m = ds1.n(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(pzaVar, pzaVar2, pzaVar3, pzaVar4));
        for (pza pzaVar5 : pzaVarArr) {
            if (pzaVar5 != null) {
                arrayList3.add(pzaVar5);
            }
        }
        if (pzaVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((pza) arrayList3.get(0)).a(new qx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            pza pzaVar6 = (pza) obj2;
            arrayList.add(pzaVar6);
            pzaVar6.a(new g31(this, pzaVar6, (byte) 5));
            pzaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}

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
public abstract class aha extends o8 {
    public ArrayList A;
    public boolean B;
    public xga C;
    public ty9 D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public uga p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public s86 u;
    public View v;
    public dg9 w;
    public nb6 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        xga xgaVar = this.C;
        if (xgaVar != null && xgaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new z88(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 18));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, gw1 gw1Var, cf cfVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.z) {
            if (tL_sendAsPeer.premium_required && !dlc.h(dlc.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new xga(this, context);
                }
                ty9 ty9Var = this.D;
                if (ty9Var != null) {
                    bm.r(ty9Var);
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
                    xga xgaVar = this.C;
                    ew1 ew1Var = gw1Var.Ga;
                    ty9 ty9Var2 = new ty9(this, gw1Var, (byte) 22);
                    ?? q31Var = new q31(context, ew1Var);
                    Drawable drawable = context.getDrawable(2131232320);
                    mf0 mf0Var = q31Var.a;
                    mf0Var.setImageDrawable(drawable);
                    int themedColor = q31Var.getThemedColor(cyb.qj);
                    q31Var.c = themedColor;
                    mf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    q31Var.b.setText(bm.V2(hi6.M0(2131745289, null)));
                    c41 c41Var = new c41(ew1Var, context, true);
                    c41Var.e(hi6.M0(2131745288, null));
                    c41Var.b = ty9Var2;
                    q31Var.setButton(c41Var);
                    e41 f = e41.f(xgaVar, q31Var, 1500);
                    f.e.addCallback(new yga(this, f));
                    f.j();
                }
                ty9 ty9Var3 = new ty9(this, windowManager, (byte) 23);
                this.D = ty9Var3;
                bm.g3(ty9Var3, 2500L);
                return;
            }
            this.z = true;
            dg9 dg9Var = this.w;
            zga zgaVar = (zga) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) cfVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) cfVar.c;
            lj7 lj7Var = (lj7) cfVar.d;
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
                TLRPC.ChatFull N0 = lj7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = lj7Var.y1(n);
                    lj7Var.getMessagesStorage().S1(N0, false);
                    lj7Var.getNotificationCenter().k(rv7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = lj7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = lj7Var.j1(n);
                lj7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new td7(lj7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            mva mvaVar = zgaVar.a;
            boolean isSelected = mvaVar.isSelected();
            mvaVar.getLocationInWindow(iArr);
            mvaVar.a(true, true);
            mva mvaVar2 = new mva(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = lj7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    mvaVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = lj7Var.X1(Long.valueOf(j4))) != null) {
                    mvaVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < dg9Var.getChildCount(); i3++) {
                View childAt = dg9Var.getChildAt(i3);
                if ((childAt instanceof zga) && childAt != zgaVar) {
                    ((zga) childAt).a.a(false, true);
                }
            }
            kp1 kp1Var = new kp1(chatActivityEnterView, mvaVar2, iArr, zgaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            bm.g3(kp1Var, j3);
        }
    }

    public final void l(mza... mzaVarArr) {
        uga ugaVar = this.p;
        s86 s86Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((mza) obj).d();
        }
        arrayList.clear();
        s86Var.setPivotX(bm.M(8.0f));
        s86Var.setPivotY(s86Var.getMeasuredHeight() - bm.M(8.0f));
        ugaVar.setPivotX(0.0f);
        ugaVar.setPivotY(0.0f);
        s86Var.setScaleX(1.0f);
        s86Var.setScaleY(1.0f);
        ugaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        mza mzaVar = new mza(s86Var, mza.q);
        mzaVar.m = ds1.n(0.25f, 750.0f, 1.0f);
        mzaVar.b(new qv3(this) {
            public final aha b;

            {
                this.b = this;
            }

            @Override
            public final void a(mza mzaVar2, float f, float f2) {
                byte b = r2;
                aha ahaVar = this.b;
                switch (b) {
                    case 0:
                        ahaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        ahaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        mza mzaVar2 = new mza(s86Var, mza.r);
        mzaVar2.m = ds1.n(0.25f, 750.0f, 1.0f);
        boolean z = true;
        mzaVar2.b(new qv3(this) {
            public final aha b;

            {
                this.b = this;
            }

            @Override
            public final void a(mza mzaVar22, float f, float f2) {
                byte b = r2;
                aha ahaVar = this.b;
                switch (b) {
                    case 0:
                        ahaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        ahaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        ov3 ov3Var = mza.v;
        mza mzaVar3 = new mza(s86Var, ov3Var);
        mzaVar3.m = ds1.n(0.0f, 750.0f, 1.0f);
        mza mzaVar4 = new mza(ugaVar, ov3Var);
        mzaVar4.m = ds1.n(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(mzaVar, mzaVar2, mzaVar3, mzaVar4));
        for (mza mzaVar5 : mzaVarArr) {
            if (mzaVar5 != null) {
                arrayList3.add(mzaVar5);
            }
        }
        if (mzaVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((mza) arrayList3.get(0)).a(new qx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            mza mzaVar6 = (mza) obj2;
            arrayList.add(mzaVar6);
            mzaVar6.a(new g31(this, mzaVar6, (byte) 5));
            mzaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}

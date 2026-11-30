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
public abstract class uba extends m8 {
    public boolean A;
    public rba B;
    public yaa C;
    public boolean D;
    public int E;
    public int F;
    public ArrayList G;
    public oba o;
    public TextView p;
    public boolean q;
    public TLRPC.Peer r;
    public TLRPC.TL_channels_sendAsPeers s;
    public i46 t;
    public View u;
    public ra9 v;
    public e76 w;
    public Boolean x;
    public boolean y;
    public ArrayList z;

    @Override
    public void dismiss() {
        if (this.A) {
            return;
        }
        rba rbaVar = this.B;
        if (rbaVar != null && rbaVar.getAlpha() == 1.0f) {
            this.B.animate().alpha(0.0f).setDuration(150L).setListener(new fh8(this, (WindowManager) this.B.getContext().getSystemService("window"), (byte) 16));
        }
        this.A = true;
        d(true);
    }

    public final void k(List list, Context context, cv1 cv1Var, ie ieVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.y) {
            if (tL_sendAsPeer.premium_required && !wec.h(wec.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.B == null) {
                    this.B = new rba(this, context);
                }
                yaa yaaVar = this.C;
                if (yaaVar != null) {
                    hl.r(yaaVar);
                }
                if (this.B.getParent() == null) {
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    layoutParams.height = -1;
                    layoutParams.width = -1;
                    layoutParams.format = -3;
                    layoutParams.type = 99;
                    layoutParams.flags |= Integer.MIN_VALUE;
                    if (Build.VERSION.SDK_INT >= 28) {
                        layoutParams.layoutInDisplayCutoutMode = 1;
                    }
                    hl.t3(windowManager, this.B, layoutParams);
                    windowManager.addView(this.B, layoutParams);
                }
                if (cv1Var != null) {
                    rba rbaVar = this.B;
                    av1 av1Var = cv1Var.Da;
                    yaa yaaVar2 = new yaa(this, cv1Var, (byte) 2);
                    ?? i21Var = new i21(context, av1Var);
                    Drawable drawable = context.getDrawable(2131232318);
                    de0 de0Var = i21Var.a;
                    de0Var.setImageDrawable(drawable);
                    int themedColor = i21Var.getThemedColor(xrb.yj);
                    i21Var.c = themedColor;
                    de0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    i21Var.b.setText(hl.T2(xd6.M0(2131745375, null)));
                    u21 u21Var = new u21(av1Var, context, true);
                    u21Var.e(xd6.M0(2131745374, null));
                    u21Var.b = yaaVar2;
                    i21Var.setButton(u21Var);
                    w21 f = w21.f(rbaVar, i21Var, 1500);
                    f.e.addCallback(new sba(this, f));
                    f.j();
                }
                yaa yaaVar3 = new yaa(this, windowManager, (byte) 3);
                this.C = yaaVar3;
                hl.e3(yaaVar3, 2500L);
                return;
            }
            this.y = true;
            ra9 ra9Var = this.v;
            tba tbaVar = (tba) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ieVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) ieVar.c;
            ef7 ef7Var = (ef7) ieVar.d;
            int i2 = ChatActivityEnterView.X7;
            if (chatActivityEnterView.r0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.I2(true);
            az1 az1Var = chatActivityEnterView.O3;
            if (az1Var == null || !az1Var.H0(ig3.n(peer))) {
                long j = chatActivityEnterView.F3;
                long n = ig3.n(peer);
                TLRPC.ChatFull N0 = ef7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = ef7Var.y1(n);
                    ef7Var.getMessagesStorage().P1(N0, false);
                    ef7Var.getNotificationCenter().k(lq7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = ef7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = ef7Var.j1(n);
                ef7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new n97(ef7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            ppa ppaVar = tbaVar.a;
            boolean isSelected = ppaVar.isSelected();
            ppaVar.getLocationInWindow(iArr);
            ppaVar.a(true, true);
            ppa ppaVar2 = new ppa(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = ef7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    ppaVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = ef7Var.X1(Long.valueOf(j4))) != null) {
                    ppaVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < ra9Var.getChildCount(); i3++) {
                View childAt = ra9Var.getChildAt(i3);
                if ((childAt instanceof tba) && childAt != tbaVar) {
                    ((tba) childAt).a.a(false, true);
                }
            }
            co1 co1Var = new co1(chatActivityEnterView, ppaVar2, iArr, tbaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            hl.e3(co1Var, j3);
        }
    }

    public final void l(pta... ptaVarArr) {
        oba obaVar = this.o;
        i46 i46Var = this.t;
        ArrayList arrayList = this.z;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((pta) obj).d();
        }
        arrayList.clear();
        i46Var.setPivotX(hl.M(8.0f));
        i46Var.setPivotY(i46Var.getMeasuredHeight() - hl.M(8.0f));
        obaVar.setPivotX(0.0f);
        obaVar.setPivotY(0.0f);
        i46Var.setScaleX(1.0f);
        i46Var.setScaleY(1.0f);
        obaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        pta ptaVar = new pta(i46Var, pta.q);
        ptaVar.m = dp1.j(0.25f, 750.0f, 1.0f);
        ptaVar.b(new et3(this) {
            public final uba b;

            {
                this.b = this;
            }

            @Override
            public final void a(pta ptaVar2, float f, float f2) {
                byte b = r2;
                uba ubaVar = this.b;
                switch (b) {
                    case 0:
                        ubaVar.o.setScaleX(1.0f / f);
                        return;
                    default:
                        ubaVar.o.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        pta ptaVar2 = new pta(i46Var, pta.r);
        ptaVar2.m = dp1.j(0.25f, 750.0f, 1.0f);
        boolean z = true;
        ptaVar2.b(new et3(this) {
            public final uba b;

            {
                this.b = this;
            }

            @Override
            public final void a(pta ptaVar22, float f, float f2) {
                byte b = r2;
                uba ubaVar = this.b;
                switch (b) {
                    case 0:
                        ubaVar.o.setScaleX(1.0f / f);
                        return;
                    default:
                        ubaVar.o.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        ct3 ct3Var = pta.v;
        pta ptaVar3 = new pta(i46Var, ct3Var);
        ptaVar3.m = dp1.j(0.0f, 750.0f, 1.0f);
        pta ptaVar4 = new pta(obaVar, ct3Var);
        ptaVar4.m = dp1.j(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(ptaVar, ptaVar2, ptaVar3, ptaVar4));
        for (pta ptaVar5 : ptaVarArr) {
            if (ptaVar5 != null) {
                arrayList3.add(ptaVar5);
            }
        }
        if (ptaVarArr.length <= 0) {
            z = false;
        }
        this.q = z;
        ((pta) arrayList3.get(0)).a(new iw0(this, (byte) 8));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            pta ptaVar6 = (pta) obj2;
            arrayList.add(ptaVar6);
            ptaVar6.a(new y11(this, ptaVar6, (byte) 6));
            ptaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.E = i2;
        this.F = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}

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
public abstract class uea extends n8 {
    public ArrayList A;
    public boolean B;
    public rea C;
    public r3a D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public oea p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public k66 u;
    public View v;
    public td9 w;
    public g96 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        rea reaVar = this.C;
        if (reaVar != null && reaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new ik8(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 16));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, bw1 bw1Var, qe qeVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.z) {
            if (tL_sendAsPeer.premium_required && !nic.h(nic.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new rea(this, context);
                }
                r3a r3aVar = this.D;
                if (r3aVar != null) {
                    pl.r(r3aVar);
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
                    pl.u3(windowManager, this.C, layoutParams);
                    windowManager.addView(this.C, layoutParams);
                }
                if (bw1Var != null) {
                    rea reaVar = this.C;
                    zv1 zv1Var = bw1Var.Da;
                    r3a r3aVar2 = new r3a(this, bw1Var, (byte) 13);
                    ?? g31Var = new g31(context, zv1Var);
                    Drawable drawable = context.getDrawable(2131232318);
                    bf0 bf0Var = g31Var.a;
                    bf0Var.setImageDrawable(drawable);
                    int themedColor = g31Var.getThemedColor(lvb.yj);
                    g31Var.c = themedColor;
                    bf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    g31Var.b.setText(pl.U2(ag6.M0(2131745327, null)));
                    s31 s31Var = new s31(zv1Var, context, true);
                    s31Var.e(ag6.M0(2131745326, null));
                    s31Var.b = r3aVar2;
                    g31Var.setButton(s31Var);
                    u31 f = u31.f(reaVar, g31Var, 1500);
                    f.e.addCallback(new sea(this, f));
                    f.j();
                }
                r3a r3aVar3 = new r3a(this, windowManager, (byte) 14);
                this.D = r3aVar3;
                pl.f3(r3aVar3, 2500L);
                return;
            }
            this.z = true;
            td9 td9Var = this.w;
            tea teaVar = (tea) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) qeVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) qeVar.c;
            kh7 kh7Var = (kh7) qeVar.d;
            int i2 = ChatActivityEnterView.Y7;
            if (chatActivityEnterView.r0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.F2(true);
            zz1 zz1Var = chatActivityEnterView.O3;
            if (zz1Var == null || !zz1Var.F0(uh3.n(peer))) {
                long j = chatActivityEnterView.F3;
                long n = uh3.n(peer);
                TLRPC.ChatFull N0 = kh7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = kh7Var.y1(n);
                    kh7Var.getMessagesStorage().Q1(N0, false);
                    kh7Var.getNotificationCenter().k(rt7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = kh7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = kh7Var.j1(n);
                kh7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new sb7(kh7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            ysa ysaVar = teaVar.a;
            boolean isSelected = ysaVar.isSelected();
            ysaVar.getLocationInWindow(iArr);
            ysaVar.a(true, true);
            ysa ysaVar2 = new ysa(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = kh7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    ysaVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = kh7Var.X1(Long.valueOf(j4))) != null) {
                    ysaVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < td9Var.getChildCount(); i3++) {
                View childAt = td9Var.getChildAt(i3);
                if ((childAt instanceof tea) && childAt != teaVar) {
                    ((tea) childAt).a.a(false, true);
                }
            }
            dp1 dp1Var = new dp1(chatActivityEnterView, ysaVar2, iArr, teaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            pl.f3(dp1Var, j3);
        }
    }

    public final void l(axa... axaVarArr) {
        oea oeaVar = this.p;
        k66 k66Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((axa) obj).d();
        }
        arrayList.clear();
        k66Var.setPivotX(pl.M(8.0f));
        k66Var.setPivotY(k66Var.getMeasuredHeight() - pl.M(8.0f));
        oeaVar.setPivotX(0.0f);
        oeaVar.setPivotY(0.0f);
        k66Var.setScaleX(1.0f);
        k66Var.setScaleY(1.0f);
        oeaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        axa axaVar = new axa(k66Var, axa.q);
        axaVar.m = cq1.k(0.25f, 750.0f, 1.0f);
        axaVar.b(new uu3(this) {
            public final uea b;

            {
                this.b = this;
            }

            @Override
            public final void a(axa axaVar2, float f, float f2) {
                byte b = r2;
                uea ueaVar = this.b;
                switch (b) {
                    case 0:
                        ueaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        ueaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        axa axaVar2 = new axa(k66Var, axa.r);
        axaVar2.m = cq1.k(0.25f, 750.0f, 1.0f);
        boolean z = true;
        axaVar2.b(new uu3(this) {
            public final uea b;

            {
                this.b = this;
            }

            @Override
            public final void a(axa axaVar22, float f, float f2) {
                byte b = r2;
                uea ueaVar = this.b;
                switch (b) {
                    case 0:
                        ueaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        ueaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        su3 su3Var = axa.v;
        axa axaVar3 = new axa(k66Var, su3Var);
        axaVar3.m = cq1.k(0.0f, 750.0f, 1.0f);
        axa axaVar4 = new axa(oeaVar, su3Var);
        axaVar4.m = cq1.k(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(axaVar, axaVar2, axaVar3, axaVar4));
        for (axa axaVar5 : axaVarArr) {
            if (axaVar5 != null) {
                arrayList3.add(axaVar5);
            }
        }
        if (axaVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((axa) arrayList3.get(0)).a(new gx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            axa axaVar6 = (axa) obj2;
            arrayList.add(axaVar6);
            axaVar6.a(new w21(this, axaVar6, (byte) 5));
            axaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}

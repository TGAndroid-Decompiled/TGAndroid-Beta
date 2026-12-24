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
import org.telegram.tlgen.TLMethod_messages_saveDefaultSendAs;
import org.telegram.ui.Components.ChatActivityEnterView;
public abstract class oqa extends o8 {
    public ArrayList A;
    public boolean B;
    public lqa C;
    public aha D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public iqa p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public if6 u;
    public View v;
    public uo9 w;
    public di6 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        lqa lqaVar = this.C;
        if (lqaVar != null && lqaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new fh8(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 18));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, yx1 yx1Var, eg egVar, View view, int i) {
        TLRPC.User a2;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.z) {
            if (tL_sendAsPeer.premium_required && !hwc.h(hwc.w0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new lqa(this, context);
                }
                aha ahaVar = this.D;
                if (ahaVar != null) {
                    cn.r(ahaVar);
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
                    cn.w3(windowManager, this.C, layoutParams);
                    windowManager.addView(this.C, layoutParams);
                }
                if (yx1Var != null) {
                    lqa lqaVar = this.C;
                    wx1 wx1Var = yx1Var.Ma;
                    aha ahaVar2 = new aha(this, yx1Var, (byte) 9);
                    ?? i51Var = new i51(context, wx1Var);
                    Drawable drawable = context.getDrawable(2131232325);
                    yg0 yg0Var = i51Var.a;
                    yg0Var.setImageDrawable(drawable);
                    int themedColor = i51Var.getThemedColor(l8c.qj);
                    i51Var.c = themedColor;
                    yg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    i51Var.b.setText(cn.W2(xo6.M0(2131745208, null)));
                    u51 u51Var = new u51(wx1Var, context, true);
                    u51Var.e(xo6.M0(2131745207, null));
                    u51Var.b = ahaVar2;
                    i51Var.setButton(u51Var);
                    w51 f = w51.f(lqaVar, i51Var, 1500);
                    f.e.addCallback(new mqa(this, f));
                    f.j();
                }
                aha ahaVar3 = new aha(this, windowManager, (byte) 10);
                this.D = ahaVar3;
                cn.h3(ahaVar3, 2500L);
                return;
            }
            this.z = true;
            uo9 uo9Var = this.w;
            nqa nqaVar = (nqa) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) egVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) egVar.c;
            pq7 pq7Var = (pq7) egVar.d;
            float f2 = ChatActivityEnterView.s9;
            if (chatActivityEnterView.u0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.O2(true);
            a22 a22Var = chatActivityEnterView.R3;
            if (a22Var == null || !a22Var.z0(km3.n(peer))) {
                long j = chatActivityEnterView.I3;
                long n = km3.n(peer);
                TLRPC.ChatFull O0 = pq7Var.O0(-j);
                if (O0 != null) {
                    O0.default_send_as = pq7Var.B1(n);
                    pq7Var.getMessagesStorage().S1(O0, false);
                    pq7Var.getNotificationCenter().k(j38.F, Long.valueOf(j), O0.default_send_as);
                }
                TLMethod_messages_saveDefaultSendAs tLMethod_messages_saveDefaultSendAs = new TLMethod_messages_saveDefaultSendAs();
                tLMethod_messages_saveDefaultSendAs.peer = pq7Var.m1(j);
                tLMethod_messages_saveDefaultSendAs.send_as = pq7Var.m1(n);
                pq7Var.getConnectionsManager().sendRequest(tLMethod_messages_saveDefaultSendAs, new wk7(pq7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            g5b g5bVar = nqaVar.a;
            boolean isSelected = g5bVar.isSelected();
            g5bVar.getLocationInWindow(iArr);
            g5bVar.a(true, true);
            g5b g5bVar2 = new g5b(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat N0 = pq7Var.N0(Long.valueOf(j2));
                if (N0 != null) {
                    g5bVar2.setAvatar(N0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (a2 = pq7Var.a2(Long.valueOf(j4))) != null) {
                    g5bVar2.setAvatar(a2);
                }
            }
            for (int i2 = 0; i2 < uo9Var.getChildCount(); i2++) {
                View childAt = uo9Var.getChildAt(i2);
                if ((childAt instanceof nqa) && childAt != nqaVar) {
                    ((nqa) childAt).a.a(false, true);
                }
            }
            dr1 dr1Var = new dr1(chatActivityEnterView, g5bVar2, iArr, nqaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            cn.h3(dr1Var, j3);
        }
    }

    public final void l(g9b... g9bVarArr) {
        iqa iqaVar = this.p;
        if6 if6Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((g9b) obj).d();
        }
        arrayList.clear();
        if6Var.setPivotX(cn.M(8.0f));
        if6Var.setPivotY(if6Var.getMeasuredHeight() - cn.M(8.0f));
        iqaVar.setPivotX(0.0f);
        iqaVar.setPivotY(0.0f);
        if6Var.setScaleX(1.0f);
        if6Var.setScaleY(1.0f);
        iqaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        g9b g9bVar = new g9b(if6Var, g9b.q);
        g9bVar.m = ds1.k(0.25f, 750.0f, 1.0f);
        g9bVar.b(new mz3(this) {
            public final oqa b;

            {
                this.b = this;
            }

            @Override
            public final void a(g9b g9bVar2, float f, float f2) {
                byte b = r2;
                oqa oqaVar = this.b;
                switch (b) {
                    case 0:
                        oqaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        oqaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        g9b g9bVar2 = new g9b(if6Var, g9b.r);
        g9bVar2.m = ds1.k(0.25f, 750.0f, 1.0f);
        boolean z = true;
        g9bVar2.b(new mz3(this) {
            public final oqa b;

            {
                this.b = this;
            }

            @Override
            public final void a(g9b g9bVar22, float f, float f2) {
                byte b = r2;
                oqa oqaVar = this.b;
                switch (b) {
                    case 0:
                        oqaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        oqaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        kz3 kz3Var = g9b.v;
        g9b g9bVar3 = new g9b(if6Var, kz3Var);
        g9bVar3.m = ds1.k(0.0f, 750.0f, 1.0f);
        g9b g9bVar4 = new g9b(iqaVar, kz3Var);
        g9bVar4.m = ds1.k(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(g9bVar, g9bVar2, g9bVar3, g9bVar4));
        for (g9b g9bVar5 : g9bVarArr) {
            if (g9bVar5 != null) {
                arrayList3.add(g9bVar5);
            }
        }
        if (g9bVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((g9b) arrayList3.get(0)).a(new dz0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            g9b g9bVar6 = (g9b) obj2;
            arrayList.add(g9bVar6);
            g9bVar6.a(new y41(this, g9bVar6, (byte) 5));
            g9bVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}

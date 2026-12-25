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
public abstract class opa extends o8 {
    public ArrayList A;
    public boolean B;
    public lpa C;
    public yka D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public ipa p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public ff6 u;
    public View v;
    public un9 w;
    public bi6 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        lpa lpaVar = this.C;
        if (lpaVar != null && lpaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new fg8(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 18));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, wx1 wx1Var, eg egVar, View view, int i) {
        TLRPC.User b2;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.z) {
            if (tL_sendAsPeer.premium_required && !yuc.h(yuc.w0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new lpa(this, context);
                }
                yka ykaVar = this.D;
                if (ykaVar != null) {
                    cn.r(ykaVar);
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
                if (wx1Var != null) {
                    lpa lpaVar = this.C;
                    ux1 ux1Var = wx1Var.Ma;
                    yka ykaVar2 = new yka(this, wx1Var, (byte) 5);
                    ?? g51Var = new g51(context, ux1Var);
                    Drawable drawable = context.getDrawable(2131232325);
                    yg0 yg0Var = g51Var.a;
                    yg0Var.setImageDrawable(drawable);
                    int themedColor = g51Var.getThemedColor(d7c.qj);
                    g51Var.c = themedColor;
                    yg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    g51Var.b.setText(cn.W2(uo6.M0(2131745211, null)));
                    s51 s51Var = new s51(ux1Var, context, true);
                    s51Var.e(uo6.M0(2131745210, null));
                    s51Var.b = ykaVar2;
                    g51Var.setButton(s51Var);
                    u51 f = u51.f(lpaVar, g51Var, 1500);
                    f.e.addCallback(new mpa(this, f));
                    f.j();
                }
                yka ykaVar3 = new yka(this, windowManager, (byte) 6);
                this.D = ykaVar3;
                cn.h3(ykaVar3, 2500L);
                return;
            }
            this.z = true;
            un9 un9Var = this.w;
            npa npaVar = (npa) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) egVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) egVar.c;
            cq7 cq7Var = (cq7) egVar.d;
            float f2 = ChatActivityEnterView.s9;
            if (chatActivityEnterView.u0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.P2(true);
            y12 y12Var = chatActivityEnterView.R3;
            if (y12Var == null || !y12Var.y0(im3.n(peer))) {
                long j = chatActivityEnterView.I3;
                long n = im3.n(peer);
                TLRPC.ChatFull P0 = cq7Var.P0(-j);
                if (P0 != null) {
                    P0.default_send_as = cq7Var.C1(n);
                    cq7Var.getMessagesStorage().S1(P0, false);
                    cq7Var.getNotificationCenter().k(v28.F, Long.valueOf(j), P0.default_send_as);
                }
                TLMethod_messages_saveDefaultSendAs tLMethod_messages_saveDefaultSendAs = new TLMethod_messages_saveDefaultSendAs();
                tLMethod_messages_saveDefaultSendAs.peer = cq7Var.n1(j);
                tLMethod_messages_saveDefaultSendAs.send_as = cq7Var.n1(n);
                cq7Var.getConnectionsManager().sendRequest(tLMethod_messages_saveDefaultSendAs, new hk7(cq7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            g4b g4bVar = npaVar.a;
            boolean isSelected = g4bVar.isSelected();
            g4bVar.getLocationInWindow(iArr);
            g4bVar.a(true, true);
            g4b g4bVar2 = new g4b(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat O0 = cq7Var.O0(Long.valueOf(j2));
                if (O0 != null) {
                    g4bVar2.setAvatar(O0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (b2 = cq7Var.b2(Long.valueOf(j4))) != null) {
                    g4bVar2.setAvatar(b2);
                }
            }
            for (int i2 = 0; i2 < un9Var.getChildCount(); i2++) {
                View childAt = un9Var.getChildAt(i2);
                if ((childAt instanceof npa) && childAt != npaVar) {
                    ((npa) childAt).a.a(false, true);
                }
            }
            br1 br1Var = new br1(chatActivityEnterView, g4bVar2, iArr, npaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            cn.h3(br1Var, j3);
        }
    }

    public final void l(h8b... h8bVarArr) {
        ipa ipaVar = this.p;
        ff6 ff6Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((h8b) obj).d();
        }
        arrayList.clear();
        ff6Var.setPivotX(cn.M(8.0f));
        ff6Var.setPivotY(ff6Var.getMeasuredHeight() - cn.M(8.0f));
        ipaVar.setPivotX(0.0f);
        ipaVar.setPivotY(0.0f);
        ff6Var.setScaleX(1.0f);
        ff6Var.setScaleY(1.0f);
        ipaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        h8b h8bVar = new h8b(ff6Var, h8b.q);
        h8bVar.m = bs1.k(0.25f, 750.0f, 1.0f);
        h8bVar.b(new kz3(this) {
            public final opa b;

            {
                this.b = this;
            }

            @Override
            public final void a(h8b h8bVar2, float f, float f2) {
                byte b = r2;
                opa opaVar = this.b;
                switch (b) {
                    case 0:
                        opaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        opaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        h8b h8bVar2 = new h8b(ff6Var, h8b.r);
        h8bVar2.m = bs1.k(0.25f, 750.0f, 1.0f);
        boolean z = true;
        h8bVar2.b(new kz3(this) {
            public final opa b;

            {
                this.b = this;
            }

            @Override
            public final void a(h8b h8bVar22, float f, float f2) {
                byte b = r2;
                opa opaVar = this.b;
                switch (b) {
                    case 0:
                        opaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        opaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        iz3 iz3Var = h8b.v;
        h8b h8bVar3 = new h8b(ff6Var, iz3Var);
        h8bVar3.m = bs1.k(0.0f, 750.0f, 1.0f);
        h8b h8bVar4 = new h8b(ipaVar, iz3Var);
        h8bVar4.m = bs1.k(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(h8bVar, h8bVar2, h8bVar3, h8bVar4));
        for (h8b h8bVar5 : h8bVarArr) {
            if (h8bVar5 != null) {
                arrayList3.add(h8bVar5);
            }
        }
        if (h8bVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((h8b) arrayList3.get(0)).a(new cz0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            h8b h8bVar6 = (h8b) obj2;
            arrayList.add(h8bVar6);
            h8bVar6.a(new w41(this, h8bVar6, (byte) 5));
            h8bVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}

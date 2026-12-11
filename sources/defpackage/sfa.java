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
public abstract class sfa extends o8 {
    public ArrayList A;
    public boolean B;
    public pfa C;
    public nx9 D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public mfa p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public u76 u;
    public View v;
    public ye9 w;
    public pa6 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        pfa pfaVar = this.C;
        if (pfaVar != null && pfaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new hj8(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 17));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, hw1 hw1Var, bf bfVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.z) {
            if (tL_sendAsPeer.premium_required && !djc.h(djc.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new pfa(this, context);
                }
                nx9 nx9Var = this.D;
                if (nx9Var != null) {
                    am.r(nx9Var);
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
                    am.v3(windowManager, this.C, layoutParams);
                    windowManager.addView(this.C, layoutParams);
                }
                if (hw1Var != null) {
                    pfa pfaVar = this.C;
                    fw1 fw1Var = hw1Var.Ha;
                    nx9 nx9Var2 = new nx9(this, hw1Var, (byte) 21);
                    ?? q31Var = new q31(context, fw1Var);
                    Drawable drawable = context.getDrawable(2131232320);
                    lf0 lf0Var = q31Var.a;
                    lf0Var.setImageDrawable(drawable);
                    int themedColor = q31Var.getThemedColor(jwb.wj);
                    q31Var.c = themedColor;
                    lf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    q31Var.b.setText(am.V2(jh6.M0(2131745305, null)));
                    c41 c41Var = new c41(fw1Var, context, true);
                    c41Var.e(jh6.M0(2131745304, null));
                    c41Var.b = nx9Var2;
                    q31Var.setButton(c41Var);
                    e41 f = e41.f(pfaVar, q31Var, 1500);
                    f.e.addCallback(new qfa(this, f));
                    f.j();
                }
                nx9 nx9Var3 = new nx9(this, windowManager, (byte) 22);
                this.D = nx9Var3;
                am.g3(nx9Var3, 2500L);
                return;
            }
            this.z = true;
            ye9 ye9Var = this.w;
            rfa rfaVar = (rfa) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) bfVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) bfVar.c;
            li7 li7Var = (li7) bfVar.d;
            int i2 = ChatActivityEnterView.W7;
            if (chatActivityEnterView.r0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.G2(true);
            e02 e02Var = chatActivityEnterView.O3;
            if (e02Var == null || !e02Var.M0(fi3.n(peer))) {
                long j = chatActivityEnterView.F3;
                long n = fi3.n(peer);
                TLRPC.ChatFull N0 = li7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = li7Var.y1(n);
                    li7Var.getMessagesStorage().Q1(N0, false);
                    li7Var.getNotificationCenter().k(ru7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = li7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = li7Var.j1(n);
                li7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new tc7(li7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            bua buaVar = rfaVar.a;
            boolean isSelected = buaVar.isSelected();
            buaVar.getLocationInWindow(iArr);
            buaVar.a(true, true);
            bua buaVar2 = new bua(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = li7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    buaVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = li7Var.X1(Long.valueOf(j4))) != null) {
                    buaVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < ye9Var.getChildCount(); i3++) {
                View childAt = ye9Var.getChildAt(i3);
                if ((childAt instanceof rfa) && childAt != rfaVar) {
                    ((rfa) childAt).a.a(false, true);
                }
            }
            lp1 lp1Var = new lp1(chatActivityEnterView, buaVar2, iArr, rfaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            am.g3(lp1Var, j3);
        }
    }

    public final void l(zxa... zxaVarArr) {
        mfa mfaVar = this.p;
        u76 u76Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((zxa) obj).d();
        }
        arrayList.clear();
        u76Var.setPivotX(am.M(8.0f));
        u76Var.setPivotY(u76Var.getMeasuredHeight() - am.M(8.0f));
        mfaVar.setPivotX(0.0f);
        mfaVar.setPivotY(0.0f);
        u76Var.setScaleX(1.0f);
        u76Var.setScaleY(1.0f);
        mfaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        zxa zxaVar = new zxa(u76Var, zxa.q);
        zxaVar.m = kq1.l(0.25f, 750.0f, 1.0f);
        zxaVar.b(new av3(this) {
            public final sfa b;

            {
                this.b = this;
            }

            @Override
            public final void a(zxa zxaVar2, float f, float f2) {
                byte b = r2;
                sfa sfaVar = this.b;
                switch (b) {
                    case 0:
                        sfaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        sfaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        zxa zxaVar2 = new zxa(u76Var, zxa.r);
        zxaVar2.m = kq1.l(0.25f, 750.0f, 1.0f);
        boolean z = true;
        zxaVar2.b(new av3(this) {
            public final sfa b;

            {
                this.b = this;
            }

            @Override
            public final void a(zxa zxaVar22, float f, float f2) {
                byte b = r2;
                sfa sfaVar = this.b;
                switch (b) {
                    case 0:
                        sfaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        sfaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        yu3 yu3Var = zxa.v;
        zxa zxaVar3 = new zxa(u76Var, yu3Var);
        zxaVar3.m = kq1.l(0.0f, 750.0f, 1.0f);
        zxa zxaVar4 = new zxa(mfaVar, yu3Var);
        zxaVar4.m = kq1.l(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(zxaVar, zxaVar2, zxaVar3, zxaVar4));
        for (zxa zxaVar5 : zxaVarArr) {
            if (zxaVar5 != null) {
                arrayList3.add(zxaVar5);
            }
        }
        if (zxaVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((zxa) arrayList3.get(0)).a(new qx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            zxa zxaVar6 = (zxa) obj2;
            arrayList.add(zxaVar6);
            zxaVar6.a(new g31(this, zxaVar6, (byte) 5));
            zxaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}

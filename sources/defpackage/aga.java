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
public abstract class aga extends o8 {
    public ArrayList A;
    public boolean B;
    public xfa C;
    public wx9 D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public ufa p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public i46 u;
    public View v;
    public hf9 w;
    public ra6 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        xfa xfaVar = this.C;
        if (xfaVar != null && xfaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new qj8(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 17));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, kw1 kw1Var, cf cfVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.z) {
            if (tL_sendAsPeer.premium_required && !njc.h(njc.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new xfa(this, context);
                }
                wx9 wx9Var = this.D;
                if (wx9Var != null) {
                    bm.r(wx9Var);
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
                if (kw1Var != null) {
                    xfa xfaVar = this.C;
                    iw1 iw1Var = kw1Var.Da;
                    wx9 wx9Var2 = new wx9(this, kw1Var, (byte) 21);
                    ?? q31Var = new q31(context, iw1Var);
                    Drawable drawable = context.getDrawable(2131232320);
                    lf0 lf0Var = q31Var.a;
                    lf0Var.setImageDrawable(drawable);
                    int themedColor = q31Var.getThemedColor(nwb.wj);
                    q31Var.c = themedColor;
                    lf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    q31Var.b.setText(bm.V2(kh6.M0(2131745319, null)));
                    c41 c41Var = new c41(iw1Var, context, true);
                    c41Var.e(kh6.M0(2131745318, null));
                    c41Var.b = wx9Var2;
                    q31Var.setButton(c41Var);
                    e41 f = e41.f(xfaVar, q31Var, 1500);
                    f.e.addCallback(new yfa(this, f));
                    f.j();
                }
                wx9 wx9Var3 = new wx9(this, windowManager, (byte) 22);
                this.D = wx9Var3;
                bm.g3(wx9Var3, 2500L);
                return;
            }
            this.z = true;
            hf9 hf9Var = this.w;
            zfa zfaVar = (zfa) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) cfVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) cfVar.c;
            xi7 xi7Var = (xi7) cfVar.d;
            int i2 = ChatActivityEnterView.W7;
            if (chatActivityEnterView.r0 == null) {
                return;
            }
            if (chatFull != null) {
                chatFull.default_send_as = peer;
            }
            chatActivityEnterView.F2(true);
            i02 i02Var = chatActivityEnterView.O3;
            if (i02Var == null || !i02Var.L0(gi3.n(peer))) {
                long j = chatActivityEnterView.F3;
                long n = gi3.n(peer);
                TLRPC.ChatFull N0 = xi7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = xi7Var.y1(n);
                    xi7Var.getMessagesStorage().Q1(N0, false);
                    xi7Var.getNotificationCenter().k(dv7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = xi7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = xi7Var.j1(n);
                xi7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new fd7(xi7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            iua iuaVar = zfaVar.a;
            boolean isSelected = iuaVar.isSelected();
            iuaVar.getLocationInWindow(iArr);
            iuaVar.a(true, true);
            iua iuaVar2 = new iua(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = xi7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    iuaVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = xi7Var.X1(Long.valueOf(j4))) != null) {
                    iuaVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < hf9Var.getChildCount(); i3++) {
                View childAt = hf9Var.getChildAt(i3);
                if ((childAt instanceof zfa) && childAt != zfaVar) {
                    ((zfa) childAt).a.a(false, true);
                }
            }
            np1 np1Var = new np1(chatActivityEnterView, iuaVar2, iArr, zfaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            bm.g3(np1Var, j3);
        }
    }

    public final void l(fya... fyaVarArr) {
        ufa ufaVar = this.p;
        i46 i46Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((fya) obj).d();
        }
        arrayList.clear();
        i46Var.setPivotX(bm.M(8.0f));
        i46Var.setPivotY(i46Var.getMeasuredHeight() - bm.M(8.0f));
        ufaVar.setPivotX(0.0f);
        ufaVar.setPivotY(0.0f);
        i46Var.setScaleX(1.0f);
        i46Var.setScaleY(1.0f);
        ufaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        fya fyaVar = new fya(i46Var, fya.q);
        fyaVar.m = nq1.l(0.25f, 750.0f, 1.0f);
        fyaVar.b(new cv3(this) {
            public final aga b;

            {
                this.b = this;
            }

            @Override
            public final void a(fya fyaVar2, float f, float f2) {
                byte b = r2;
                aga agaVar = this.b;
                switch (b) {
                    case 0:
                        agaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        agaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        fya fyaVar2 = new fya(i46Var, fya.r);
        fyaVar2.m = nq1.l(0.25f, 750.0f, 1.0f);
        boolean z = true;
        fyaVar2.b(new cv3(this) {
            public final aga b;

            {
                this.b = this;
            }

            @Override
            public final void a(fya fyaVar22, float f, float f2) {
                byte b = r2;
                aga agaVar = this.b;
                switch (b) {
                    case 0:
                        agaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        agaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        av3 av3Var = fya.v;
        fya fyaVar3 = new fya(i46Var, av3Var);
        fyaVar3.m = nq1.l(0.0f, 750.0f, 1.0f);
        fya fyaVar4 = new fya(ufaVar, av3Var);
        fyaVar4.m = nq1.l(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(fyaVar, fyaVar2, fyaVar3, fyaVar4));
        for (fya fyaVar5 : fyaVarArr) {
            if (fyaVar5 != null) {
                arrayList3.add(fyaVar5);
            }
        }
        if (fyaVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((fya) arrayList3.get(0)).a(new qx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            fya fyaVar6 = (fya) obj2;
            arrayList.add(fyaVar6);
            fyaVar6.a(new g31(this, fyaVar6, (byte) 5));
            fyaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}

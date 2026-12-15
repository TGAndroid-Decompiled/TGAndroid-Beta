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
public abstract class bha extends o8 {
    public ArrayList A;
    public boolean B;
    public yga C;
    public uy9 D;
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public vga p;
    public TextView q;
    public boolean r;
    public TLRPC.Peer s;
    public TLRPC.TL_channels_sendAsPeers t;
    public t86 u;
    public View v;
    public eg9 w;
    public ob6 x;
    public Boolean y;
    public boolean z;

    @Override
    public void dismiss() {
        if (this.B) {
            return;
        }
        yga ygaVar = this.C;
        if (ygaVar != null && ygaVar.getAlpha() == 1.0f) {
            this.C.animate().alpha(0.0f).setDuration(150L).setListener(new a98(this, (WindowManager) this.C.getContext().getSystemService("window"), (byte) 18));
        }
        this.B = true;
        d(true);
    }

    public final void k(List list, Context context, gw1 gw1Var, cf cfVar, View view, int i) {
        TLRPC.User X1;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) list.get(i);
        if (!this.z) {
            if (tL_sendAsPeer.premium_required && !glc.h(glc.t0).p()) {
                try {
                    view.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (this.C == null) {
                    this.C = new yga(this, context);
                }
                uy9 uy9Var = this.D;
                if (uy9Var != null) {
                    bm.r(uy9Var);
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
                    yga ygaVar = this.C;
                    ew1 ew1Var = gw1Var.Ga;
                    uy9 uy9Var2 = new uy9(this, gw1Var, (byte) 22);
                    ?? q31Var = new q31(context, ew1Var);
                    Drawable drawable = context.getDrawable(2131232320);
                    mf0 mf0Var = q31Var.a;
                    mf0Var.setImageDrawable(drawable);
                    int themedColor = q31Var.getThemedColor(eyb.qj);
                    q31Var.c = themedColor;
                    mf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
                    q31Var.b.setText(bm.V2(ii6.M0(2131745289, null)));
                    c41 c41Var = new c41(ew1Var, context, true);
                    c41Var.e(ii6.M0(2131745288, null));
                    c41Var.b = uy9Var2;
                    q31Var.setButton(c41Var);
                    e41 f = e41.f(ygaVar, q31Var, 1500);
                    f.e.addCallback(new zga(this, f));
                    f.j();
                }
                uy9 uy9Var3 = new uy9(this, windowManager, (byte) 23);
                this.D = uy9Var3;
                bm.g3(uy9Var3, 2500L);
                return;
            }
            this.z = true;
            eg9 eg9Var = this.w;
            aha ahaVar = (aha) view;
            TLRPC.Peer peer = tL_sendAsPeer.peer;
            ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) cfVar.b;
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) cfVar.c;
            mj7 mj7Var = (mj7) cfVar.d;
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
                TLRPC.ChatFull N0 = mj7Var.N0(-j);
                if (N0 != null) {
                    N0.default_send_as = mj7Var.y1(n);
                    mj7Var.getMessagesStorage().S1(N0, false);
                    mj7Var.getNotificationCenter().k(sv7.F, Long.valueOf(j), N0.default_send_as);
                }
                TLRPC.TL_messages_saveDefaultSendAs tL_messages_saveDefaultSendAs = new TLRPC.TL_messages_saveDefaultSendAs();
                tL_messages_saveDefaultSendAs.peer = mj7Var.j1(j);
                tL_messages_saveDefaultSendAs.send_as = mj7Var.j1(n);
                mj7Var.getConnectionsManager().sendRequest(tL_messages_saveDefaultSendAs, new ud7(mj7Var, j, (byte) 16), 64);
            }
            int[] iArr = new int[2];
            nva nvaVar = ahaVar.a;
            boolean isSelected = nvaVar.isSelected();
            nvaVar.getLocationInWindow(iArr);
            nvaVar.a(true, true);
            nva nvaVar2 = new nva(chatActivityEnterView.getContext());
            long j2 = peer.channel_id;
            long j3 = 0;
            if (j2 != 0) {
                TLRPC.Chat M0 = mj7Var.M0(Long.valueOf(j2));
                if (M0 != null) {
                    nvaVar2.setAvatar(M0);
                }
            } else {
                long j4 = peer.user_id;
                if (j4 != 0 && (X1 = mj7Var.X1(Long.valueOf(j4))) != null) {
                    nvaVar2.setAvatar(X1);
                }
            }
            for (int i3 = 0; i3 < eg9Var.getChildCount(); i3++) {
                View childAt = eg9Var.getChildAt(i3);
                if ((childAt instanceof aha) && childAt != ahaVar) {
                    ((aha) childAt).a.a(false, true);
                }
            }
            kp1 kp1Var = new kp1(chatActivityEnterView, nvaVar2, iArr, ahaVar, (byte) 3);
            if (!isSelected) {
                j3 = 200;
            }
            bm.g3(kp1Var, j3);
        }
    }

    public final void l(nza... nzaVarArr) {
        vga vgaVar = this.p;
        t86 t86Var = this.u;
        ArrayList arrayList = this.A;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((nza) obj).d();
        }
        arrayList.clear();
        t86Var.setPivotX(bm.M(8.0f));
        t86Var.setPivotY(t86Var.getMeasuredHeight() - bm.M(8.0f));
        vgaVar.setPivotX(0.0f);
        vgaVar.setPivotY(0.0f);
        t86Var.setScaleX(1.0f);
        t86Var.setScaleY(1.0f);
        vgaVar.setAlpha(1.0f);
        ArrayList arrayList3 = new ArrayList();
        nza nzaVar = new nza(t86Var, nza.q);
        nzaVar.m = ds1.n(0.25f, 750.0f, 1.0f);
        nzaVar.b(new rv3(this) {
            public final bha b;

            {
                this.b = this;
            }

            @Override
            public final void a(nza nzaVar2, float f, float f2) {
                byte b = r2;
                bha bhaVar = this.b;
                switch (b) {
                    case 0:
                        bhaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        bhaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        nza nzaVar2 = new nza(t86Var, nza.r);
        nzaVar2.m = ds1.n(0.25f, 750.0f, 1.0f);
        boolean z = true;
        nzaVar2.b(new rv3(this) {
            public final bha b;

            {
                this.b = this;
            }

            @Override
            public final void a(nza nzaVar22, float f, float f2) {
                byte b = r2;
                bha bhaVar = this.b;
                switch (b) {
                    case 0:
                        bhaVar.p.setScaleX(1.0f / f);
                        return;
                    default:
                        bhaVar.p.setScaleY(1.0f / f);
                        return;
                }
            }
        });
        pv3 pv3Var = nza.v;
        nza nzaVar3 = new nza(t86Var, pv3Var);
        nzaVar3.m = ds1.n(0.0f, 750.0f, 1.0f);
        nza nzaVar4 = new nza(vgaVar, pv3Var);
        nzaVar4.m = ds1.n(0.25f, 750.0f, 1.0f);
        arrayList3.addAll(Arrays.asList(nzaVar, nzaVar2, nzaVar3, nzaVar4));
        for (nza nzaVar5 : nzaVarArr) {
            if (nzaVar5 != null) {
                arrayList3.add(nzaVar5);
            }
        }
        if (nzaVarArr.length <= 0) {
            z = false;
        }
        this.r = z;
        ((nza) arrayList3.get(0)).a(new qx0(this, (byte) 9));
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            nza nzaVar6 = (nza) obj2;
            arrayList.add(nzaVar6);
            nzaVar6.a(new g31(this, nzaVar6, (byte) 5));
            nzaVar6.h();
        }
    }

    @Override
    public final void showAtLocation(View view, int i, int i2, int i3) {
        this.F = i2;
        this.G = i3;
        super.showAtLocation(view, i, i2, i3);
    }
}
